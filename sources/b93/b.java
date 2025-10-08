package b93;

import android.graphics.Bitmap;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.finder.live.view.q8;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.r0;
import com.tencent.mm.pluginsdk.ui.tools.g3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import gl.d4;
import nt0.kc;
import rd5.t0;
import rg0.j1;
import wq4.bg4;
import wq4.cg4;
import wq4.dg4;
import wq4.eg4;
import wq4.r30;
import wq4.xf4;
import wq4.zf4;
import x34.a0;
import x34.c0;
import x34.e0;
import x34.h0;
import x34.j0;
import x34.w;
import x34.x;

/* loaded from: classes9.dex */
public abstract class b implements e {

    /* renamed from: a */
    public MultiTaskInfo f13397a;

    /* renamed from: b */
    public r30 f13398b;

    /* renamed from: c */
    public dg4 f13399c;

    public void A() {
        zf4 zf4Var;
        Object[] objArr = new Object[1];
        MultiTaskInfo multiTaskInfo = this.f13397a;
        objArr[0] = multiTaskInfo != null ? multiTaskInfo.field_id : null;
        m2.j("MicroMsg.AbsMultiTaskHelper", "onExitPage, type:", objArr);
        dg4 dg4Var = this.f13399c;
        if (dg4Var != null && (zf4Var = (zf4) dg4Var.getCustom(5)) != null) {
            ((p1) ((l0) n0.c(l0.class))).getClass();
            long jC = kc.c();
            if (jC >= zf4Var.getLong(0)) {
                zf4Var.set(1, Long.valueOf(zf4Var.getLong(1) + (jC - zf4Var.getLong(0))));
            }
        }
        if (a() && s()) {
            ((t0) t0.f344539d).b(new a(this), "MultiTasklLoopTag");
        }
    }

    public void B(boolean z16) {
        C(z16, 8);
    }

    public void C(boolean z16, int i16) {
    }

    public void D() {
        MultiTaskInfo multiTaskInfoO;
        if (t() || (multiTaskInfoO = o()) == null) {
            return;
        }
        com.tencent.mm.plugin.multitask.n0 n0Var = (com.tencent.mm.plugin.multitask.n0) n0.c(com.tencent.mm.plugin.multitask.n0.class);
        String str = multiTaskInfoO.field_id;
        ((h0) n0Var).getClass();
        ((e0) ((x34.s) n0.c(x34.s.class))).ya(str, true, 2);
    }

    public boolean E() {
        return true;
    }

    public boolean F(int i16) {
        return !(this instanceof r74.l);
    }

    public boolean G() {
        return !(this instanceof q8);
    }

    public void H(Bitmap bitmap, boolean z16) {
        if (t()) {
            return;
        }
        m2.j("MicroMsg.AbsMultiTaskHelper", "updateCurrentHistoryTaskInfo", null);
        MultiTaskInfo multiTaskInfoO = o();
        if (multiTaskInfoO != null) {
            com.tencent.mm.plugin.multitask.n0 n0Var = (com.tencent.mm.plugin.multitask.n0) n0.c(com.tencent.mm.plugin.multitask.n0.class);
            String str = multiTaskInfoO.field_id;
            int i16 = multiTaskInfoO.field_type;
            eg4 eg4VarE0 = multiTaskInfoO.E0();
            byte[] bArr = multiTaskInfoO.field_data;
            ((h0) n0Var).getClass();
            e0 e0Var = (e0) ((x34.s) n0.c(x34.s.class));
            e0Var.getClass();
            StringBuilder sb6 = new StringBuilder("updateTaskInfoByBitmap id:");
            sb6.append(str);
            sb6.append(" type:");
            sb6.append(i16);
            sb6.append(" bitmap:");
            sb6.append(bitmap != null ? Integer.valueOf(bitmap.getByteCount()) : null);
            sb6.append(" updateBitmapOnly:");
            sb6.append(z16);
            m2.j("MicroMsg.TaskBar.PluginTaskBar", sb6.toString(), null);
            if (str == null) {
                return;
            }
            if (a3.q()) {
                if (j1.a()) {
                    if (bitmap != null) {
                        x34.l0 l0Var = x34.l0.f419878a;
                        String strC = l0Var.c(str);
                        e0Var.sa(str);
                        e0Var.Ba(bitmap, strC, a0.f419853d);
                        if (c44.k.f19554e.b(i16)) {
                            wu0.g SNAPSHOT_LOADER_OPTION = j0.f419874b;
                            kotlin.jvm.internal.o.f(SNAPSHOT_LOADER_OPTION, "SNAPSHOT_LOADER_OPTION");
                            vu0.a.b().o(l0Var.b(strC, SNAPSHOT_LOADER_OPTION), bitmap);
                        }
                    }
                    e0Var.Ca(str, i16, eg4VarE0, bArr, z16);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("addType", 2);
            bundle.putString(d4.COL_ID, str);
            bundle.putInt("type", i16);
            bundle.putByteArray("showData", eg4VarE0 != null ? eg4VarE0.toByteArray() : null);
            bundle.putByteArray("data", bArr);
            bundle.putBoolean("updateBitmapOnly", z16);
            if (bitmap == null) {
                d0.d(z9.f182649a, bundle, x34.a.class, x34.d0.f419858d);
                return;
            }
            StringBuilder sb7 = new StringBuilder();
            r7 r7Var = q7.f199827a;
            sb7.append(vj0.b.i0("taskbar").o());
            sb7.append('/');
            sb7.append(str);
            String string = sb7.toString();
            if (w6.k(string)) {
                w6.h(string);
            }
            e0Var.Ba(bitmap, string, new c0(bundle, string));
        }
    }

    public void I() {
        MultiTaskInfo multiTaskInfo;
        if (!s() || (multiTaskInfo = this.f13397a) == null) {
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        String field_id = multiTaskInfo.field_id;
        kotlin.jvm.internal.o.f(field_id, "field_id");
        int i16 = multiTaskInfo.field_type;
        eg4 eg4VarE0 = multiTaskInfo.E0();
        kotlin.jvm.internal.o.f(eg4VarE0, "getShowData(...)");
        ((p1) l0Var).Fa(field_id, i16, eg4VarE0, multiTaskInfo.field_data);
    }

    public void J() {
        MultiTaskInfo multiTaskInfo;
        if (!s() || (multiTaskInfo = this.f13397a) == null) {
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        String field_id = multiTaskInfo.field_id;
        kotlin.jvm.internal.o.f(field_id, "field_id");
        int i16 = multiTaskInfo.field_type;
        eg4 eg4VarE0 = multiTaskInfo.E0();
        kotlin.jvm.internal.o.f(eg4VarE0, "getShowData(...)");
        ((p1) l0Var).Ca(field_id, i16, eg4VarE0, null, multiTaskInfo.field_data);
    }

    public void K(String str) {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
        if (eg4VarE0 != null) {
            eg4VarE0.set(5, str);
        }
        I();
    }

    public void L(String str) {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
        if (eg4VarE0 != null) {
            eg4VarE0.set(1, str);
        }
        I();
    }

    @Override // b93.e
    public boolean a() {
        return false;
    }

    @Override // b93.e
    public Bitmap b() {
        return null;
    }

    @Override // b93.e
    public boolean c(int i16) {
        return !(this instanceof g3);
    }

    @Override // b93.e
    public boolean d() {
        return false;
    }

    @Override // b93.e
    public String e() {
        return null;
    }

    @Override // b93.e
    public boolean f() {
        return false;
    }

    @Override // b93.e
    public void g(Bitmap bitmap) {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo != null) {
            l0 l0Var = (l0) n0.c(l0.class);
            String field_id = multiTaskInfo.field_id;
            kotlin.jvm.internal.o.f(field_id, "field_id");
            int i16 = multiTaskInfo.field_type;
            eg4 eg4VarE0 = multiTaskInfo.E0();
            kotlin.jvm.internal.o.f(eg4VarE0, "getShowData(...)");
            ((p1) l0Var).Ca(field_id, i16, eg4VarE0, bitmap, multiTaskInfo.field_data);
        }
    }

    @Override // b93.e
    public String getPosition() {
        return null;
    }

    @Override // b93.e
    public Bitmap h(Bitmap bitmap) {
        return null;
    }

    @Override // b93.e
    public Boolean i() {
        return Boolean.FALSE;
    }

    @Override // b93.e
    public void j() {
    }

    @Override // b93.e
    public void k() {
    }

    public void l(Bitmap bitmap, boolean z16) {
        m2.j("MicroMsg.AbsMultiTaskHelper", "addCurrentMultiTaskInfoWithBlt, forceUpdate:" + z16, null);
        if (!s()) {
            dg4 dg4Var = this.f13399c;
            xf4 xf4Var = dg4Var != null ? (xf4) dg4Var.getCustom(6) : null;
            if (xf4Var != null) {
                xf4Var.set(1, 2L);
            }
            MultiTaskInfo multiTaskInfo = this.f13397a;
            if (multiTaskInfo != null) {
                l0 l0Var = (l0) n0.c(l0.class);
                String field_id = multiTaskInfo.field_id;
                kotlin.jvm.internal.o.f(field_id, "field_id");
                int i16 = multiTaskInfo.field_type;
                eg4 eg4VarE0 = multiTaskInfo.E0();
                kotlin.jvm.internal.o.f(eg4VarE0, "getShowData(...)");
                MultiTaskInfo multiTaskInfo2 = this.f13397a;
                ((p1) l0Var).aa(field_id, i16, eg4VarE0, bitmap, multiTaskInfo2 != null ? multiTaskInfo2.field_data : null, this.f13399c);
                return;
            }
            return;
        }
        if (!z16) {
            dg4 dg4Var2 = this.f13399c;
            xf4 xf4Var2 = dg4Var2 != null ? (xf4) dg4Var2.getCustom(6) : null;
            if (xf4Var2 != null) {
                xf4Var2.set(1, 1L);
            }
            g(bitmap);
            return;
        }
        dg4 dg4Var3 = this.f13399c;
        xf4 xf4Var3 = dg4Var3 != null ? (xf4) dg4Var3.getCustom(6) : null;
        if (xf4Var3 != null) {
            xf4Var3.set(1, 1L);
        }
        MultiTaskInfo multiTaskInfo3 = this.f13397a;
        if (multiTaskInfo3 != null) {
            l0 l0Var2 = (l0) n0.c(l0.class);
            String field_id2 = multiTaskInfo3.field_id;
            kotlin.jvm.internal.o.f(field_id2, "field_id");
            int i17 = multiTaskInfo3.field_type;
            eg4 eg4VarE02 = multiTaskInfo3.E0();
            kotlin.jvm.internal.o.f(eg4VarE02, "getShowData(...)");
            ((p1) l0Var2).aa(field_id2, i17, eg4VarE02, bitmap, multiTaskInfo3.field_data, this.f13399c);
        }
    }

    public void m(Bitmap bitmap) {
        if (t()) {
            return;
        }
        m2.j("MicroMsg.AbsMultiTaskHelper", "add or update taskInfo", null);
        MultiTaskInfo multiTaskInfoO = o();
        if (multiTaskInfoO != null) {
            com.tencent.mm.plugin.multitask.n0 n0Var = (com.tencent.mm.plugin.multitask.n0) n0.c(com.tencent.mm.plugin.multitask.n0.class);
            String str = multiTaskInfoO.field_id;
            int i16 = multiTaskInfoO.field_type;
            eg4 eg4VarE0 = multiTaskInfoO.E0();
            byte[] bArr = multiTaskInfoO.field_data;
            ((h0) n0Var).getClass();
            e0 e0Var = (e0) ((x34.s) n0.c(x34.s.class));
            e0Var.getClass();
            StringBuilder sb6 = new StringBuilder("addTaskInfoByBitmap id:");
            sb6.append(str);
            sb6.append(" type:");
            sb6.append(i16);
            sb6.append(" bitmap:");
            sb6.append(bitmap != null ? Integer.valueOf(bitmap.getByteCount()) : null);
            m2.j("MicroMsg.TaskBar.PluginTaskBar", sb6.toString(), null);
            if (str == null) {
                return;
            }
            if (a3.q()) {
                if (j1.a()) {
                    if (bitmap != null) {
                        x34.l0 l0Var = x34.l0.f419878a;
                        String strC = l0Var.c(str);
                        e0Var.sa(str);
                        e0Var.Ba(bitmap, strC, x34.u.f419898d);
                        if (c44.k.f19554e.b(i16)) {
                            wu0.g SNAPSHOT_LOADER_OPTION = j0.f419874b;
                            kotlin.jvm.internal.o.f(SNAPSHOT_LOADER_OPTION, "SNAPSHOT_LOADER_OPTION");
                            String strB = l0Var.b(strC, SNAPSHOT_LOADER_OPTION);
                            vu0.a.b().p(strB);
                            vu0.a.b().o(strB, bitmap);
                        }
                    }
                    e0Var.aa(str, i16, eg4VarE0, bArr);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("addType", 1);
            bundle.putString(d4.COL_ID, str);
            bundle.putInt("type", i16);
            bundle.putByteArray("showData", eg4VarE0 != null ? eg4VarE0.toByteArray() : null);
            bundle.putByteArray("data", bArr);
            if (bitmap == null) {
                d0.d(z9.f182649a, bundle, x34.a.class, x.f419905d);
                return;
            }
            StringBuilder sb7 = new StringBuilder();
            r7 r7Var = q7.f199827a;
            sb7.append(vj0.b.i0("taskbar").o());
            sb7.append('/');
            sb7.append(str);
            String string = sb7.toString();
            if (w6.k(string)) {
                w6.h(string);
            }
            e0Var.Ba(bitmap, string, new w(bundle, string));
        }
    }

    public long n() {
        return 500L;
    }

    public MultiTaskInfo o() {
        return this.f13397a;
    }

    public int p() {
        return -1;
    }

    public String q(int i16) {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo == null) {
            return "";
        }
        l0 l0Var = (l0) n0.c(l0.class);
        String field_id = multiTaskInfo.field_id;
        kotlin.jvm.internal.o.f(field_id, "field_id");
        int i17 = multiTaskInfo.field_type;
        int iP = p();
        ((p1) l0Var).getClass();
        i1 i1Var = (i1) ((com.tencent.mm.plugin.multitask.j0) n0.c(com.tencent.mm.plugin.multitask.j0.class));
        i1Var.getClass();
        if (a3.q()) {
            return i1Var.sa(field_id, i17, iP, i16);
        }
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_ID, field_id);
        bundle.putInt("type", i17);
        bundle.putInt("curPos", iP);
        bundle.putInt("way", i16);
        IPCString iPCString = (IPCString) d0.f(z9.f182649a, bundle, r0.class);
        if (iPCString != null) {
            return iPCString.f64406d;
        }
        return null;
    }

    public void r(Bitmap bitmap, boolean z16) {
        if (t()) {
            return;
        }
        if (z16) {
            m2.j("MicroMsg.AbsMultiTaskHelper", "ended, remove historyTaskInfo", null);
            D();
        } else {
            m2.j("MicroMsg.AbsMultiTaskHelper", "not ended update historyTaskInfo", null);
            H(bitmap, false);
        }
    }

    public boolean s() {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo != null) {
            return ((p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo);
        }
        return false;
    }

    public boolean t() {
        return this instanceof fa1.c;
    }

    public boolean u() {
        return true;
    }

    public boolean v() {
        return !(this instanceof fa1.a);
    }

    public boolean w() {
        return this instanceof s94.a;
    }

    public boolean x() {
        return this instanceof fa1.a;
    }

    public void y(int i16, String str) {
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        this.f13397a = multiTaskInfo;
        ((p1) ((l0) n0.c(l0.class))).getClass();
        multiTaskInfo.field_updateTime = kc.c();
        MultiTaskInfo multiTaskInfo2 = this.f13397a;
        if (multiTaskInfo2 != null) {
            multiTaskInfo2.field_id = str;
        }
        if (multiTaskInfo2 != null) {
            multiTaskInfo2.field_type = i16;
        }
        dg4 dg4Var = new dg4();
        this.f13399c = dg4Var;
        dg4Var.set(6, new xf4());
        dg4 dg4Var2 = this.f13399c;
        if (dg4Var2 != null) {
            dg4Var2.set(5, new zf4());
        }
        dg4 dg4Var3 = this.f13399c;
        if (dg4Var3 != null) {
            dg4Var3.set(7, new bg4());
        }
        dg4 dg4Var4 = this.f13399c;
        if (dg4Var4 != null) {
            dg4Var4.set(8, new cg4());
        }
        dg4 dg4Var5 = this.f13399c;
        cg4 cg4Var = dg4Var5 != null ? (cg4) dg4Var5.getCustom(8) : null;
        if (cg4Var == null) {
            return;
        }
        cg4Var.set(1, Boolean.TRUE);
    }

    public void z() {
        zf4 zf4Var;
        Object[] objArr = new Object[1];
        MultiTaskInfo multiTaskInfo = this.f13397a;
        objArr[0] = multiTaskInfo != null ? multiTaskInfo.field_id : null;
        m2.j("MicroMsg.AbsMultiTaskHelper", "onEnterPage, type:", objArr);
        dg4 dg4Var = this.f13399c;
        if (dg4Var == null || (zf4Var = (zf4) dg4Var.getCustom(5)) == null) {
            return;
        }
        ((p1) ((l0) n0.c(l0.class))).getClass();
        zf4Var.set(0, Long.valueOf(kc.c()));
    }
}
