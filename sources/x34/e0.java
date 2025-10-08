package x34;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import gl.d4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import wq4.eg4;

@cv4.b
/* loaded from: classes9.dex */
public final class e0 extends bv4.w implements s, m1 {

    /* renamed from: d, reason: collision with root package name */
    public o0 f419859d;

    /* renamed from: e, reason: collision with root package name */
    public final l1 f419860e = new l1();

    public final void Ba(Bitmap bitmap, String str, di5.a aVar) {
        ((rd5.t0) rd5.t0.f344539d).p(new z(bitmap, str, aVar));
    }

    public final void Ca(String id6, int i16, eg4 eg4Var, byte[] bArr, boolean z16) {
        kotlin.jvm.internal.o.g(id6, "id");
        MultiTaskInfo multiTaskInfoDa = da(id6);
        if (multiTaskInfoDa != null) {
            m2.j("MicroMsg.TaskBar.PluginTaskBar", "updateTaskInfo id:" + id6 + " type:" + i16 + " updateBitmapOnly:" + z16, null);
            multiTaskInfoDa.field_updateTime = System.currentTimeMillis();
            if (!z16) {
                multiTaskInfoDa.field_showData = eg4Var;
                if (bArr != null) {
                    multiTaskInfoDa.field_data = bArr;
                }
            }
            o0 o0VarFa = fa();
            if (o0VarFa != null) {
                o0VarFa.update(multiTaskInfoDa, new String[0]);
            }
        }
    }

    public final void aa(String id6, int i16, eg4 eg4Var, byte[] bArr) {
        kotlin.jvm.internal.o.g(id6, "id");
        MultiTaskInfo multiTaskInfoDa = da(id6);
        if (multiTaskInfoDa != null) {
            m2.j("MicroMsg.TaskBar.PluginTaskBar", "updateTaskInfo id:" + id6 + " type:" + i16, null);
            multiTaskInfoDa.field_updateTime = System.currentTimeMillis();
            multiTaskInfoDa.field_showData = eg4Var;
            if (bArr != null) {
                multiTaskInfoDa.field_data = bArr;
            }
            o0 o0VarFa = fa();
            if ((o0VarFa != null ? Boolean.valueOf(o0VarFa.update(multiTaskInfoDa, new String[0])) : null) != null) {
                return;
            }
        }
        m2.j("MicroMsg.TaskBar.PluginTaskBar", "addTaskInfo id:" + id6 + " type:" + i16, null);
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = id6;
        multiTaskInfo.field_type = i16;
        multiTaskInfo.field_createTime = System.currentTimeMillis();
        multiTaskInfo.field_updateTime = System.currentTimeMillis();
        multiTaskInfo.field_showData = eg4Var;
        multiTaskInfo.field_data = bArr;
        o0 o0VarFa2 = fa();
        if (o0VarFa2 != null) {
            o0VarFa2.insert(multiTaskInfo);
        }
    }

    public final MultiTaskInfo da(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        o0 o0VarFa = fa();
        if (o0VarFa != null) {
            return o0VarFa.x0(id6);
        }
        return null;
    }

    public final o0 fa() {
        if (this.f419859d == null && j1.a()) {
            synchronized (this) {
                if (this.f419859d == null) {
                    xu4.a0 a0Var = j1.u().f345459f;
                    kotlin.jvm.internal.o.f(a0Var, "getDataDB(...)");
                    this.f419859d = new o0(a0Var);
                }
            }
        }
        return this.f419859d;
    }

    public List ga(int i16) {
        o0 o0VarFa = fa();
        if (o0VarFa == null) {
            return new ArrayList();
        }
        Cursor cursorJ = o0VarFa.f419886d.j("SELECT * FROM TaskBarInfo WHERE type = ? ORDER BY updateTime DESC;", new String[]{String.valueOf(i16)});
        ArrayList arrayList = new ArrayList();
        while (cursorJ.moveToNext()) {
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.convertFrom(cursorJ);
            arrayList.add(multiTaskInfo);
        }
        cursorJ.close();
        return arrayList;
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f419860e;
    }

    public final void ma(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        r0 r0Var = (r0) bv4.n0.c(r0.class);
        r0Var.getClass();
        m2.j("MicroMsg.TaskBarViewService", "notifyRemoveTaskBarItem " + multiTaskInfo.E0().getString(1) + ' ' + multiTaskInfo.field_id + ' ' + multiTaskInfo.field_type, null);
        HashSet hashSet = (HashSet) r0Var.f419893d.get(multiTaskInfo.field_type);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((y34.k) it.next()).h0(multiTaskInfo);
            }
        }
        Integer numValueOf = Integer.valueOf(multiTaskInfo.field_type);
        for (zq.q qVar : ((zq.c) zq.g.f(y34.j.class)).all()) {
            if (qVar.hasKey(numValueOf) && zq.g.d(zq.g.f446839c, qVar)) {
                ((y34.j) ((zq.n) qVar.get())).h0(multiTaskInfo);
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.TaskBar.PluginTaskBar", "onAccountRelease", null);
        this.f419859d = null;
    }

    public final void sa(String str) {
        if (str != null) {
            StringBuilder sb6 = new StringBuilder();
            String str2 = m0.f419879a;
            sb6.append(m0.f419880b);
            sb6.append(str);
            String string = sb6.toString();
            if (w6.k(string)) {
                w6.h(string);
            }
            StringBuilder sb7 = new StringBuilder();
            String str3 = m0.f419879a;
            sb7.append(m0.f419879a);
            sb7.append(str);
            String string2 = sb7.toString();
            if (w6.k(string2)) {
                w6.h(string2);
            }
        }
    }

    public void ya(String str, boolean z16, int i16) {
        MultiTaskInfo multiTaskInfoX0;
        m2.j("MicroMsg.TaskBar.PluginTaskBar", "removeTaskInfo " + str + ' ' + z16 + ' ' + i16, null);
        if (!a3.q()) {
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_ID, str);
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, b.class, y.f419906d);
            return;
        }
        if (j1.a() && str != null) {
            sa(str);
            o0 o0VarFa = fa();
            if (o0VarFa == null || (multiTaskInfoX0 = o0VarFa.x0(str)) == null) {
                return;
            }
            m2.j("MicroMsg.TaskBarStorage", ShareConstants.RES_DEL_TITLE + multiTaskInfoX0.field_type + ' ' + multiTaskInfoX0.field_id + ' ' + multiTaskInfoX0.E0().getString(1) + ' ' + i16, null);
            o0VarFa.delete((ht4.f0) multiTaskInfoX0, false, new String[0]);
            if (z16) {
                n0 n0Var = new n0();
                n0Var.f419883a = multiTaskInfoX0;
                n0Var.f419884b = i16;
                o0VarFa.doNotify("single", 5, n0Var);
            }
        }
    }
}
