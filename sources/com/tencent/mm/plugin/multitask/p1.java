package com.tencent.mm.plugin.multitask;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.MulitTaskEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.repairer.config.multitask.RepairerConfigMultiTaskEducationAnim;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.x2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import dl.zj;
import gl.d4;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import wq4.dg4;
import wq4.eg4;
import wq4.gx6;

@cv4.b
/* loaded from: classes9.dex */
public final class p1 extends bv4.w implements l0 {

    /* renamed from: d */
    public final String f141668d = "MicroMsg.MultiTask.PluginMultiTaskService";

    /* renamed from: e */
    public final com.tencent.mm.app.k2 f141669e = new m1(this);

    /* renamed from: f */
    public final PluginMultiTaskService$multiTaskLatestDeleteListener$1 f141670f;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.multitask.PluginMultiTaskService$multiTaskLatestDeleteListener$1] */
    public p1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f141670f = new IListener<MulitTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitask.PluginMultiTaskService$multiTaskLatestDeleteListener$1
            {
                this.__eventId = -1085760746;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MulitTaskEvent event = (MulitTaskEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                zj zjVar = event.f51848g;
                if (zjVar == null || zjVar.f214748c != 6) {
                    return true;
                }
                m2.j(this.f141595d.f141668d, "NotifyLatestMultiTaskDeleteEvent callback", null);
                l93.t.f296880o.a().m(0);
                return true;
            }
        };
    }

    public void Ba(int i16, String id6, int i17, String processName) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(processName, "processName");
        if (a3.q()) {
            if ((processName.length() == 0) || kotlin.jvm.internal.o.b(processName, com.tencent.mm.app.z.f51272c)) {
                MulitTaskEvent mulitTaskEvent = new MulitTaskEvent();
                zj zjVar = mulitTaskEvent.f51848g;
                zjVar.f214748c = i16;
                zjVar.f214747b = i17;
                zjVar.f214746a = id6;
                mulitTaskEvent.b(Looper.getMainLooper());
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_ID, id6);
        bundle.putInt("type", i17);
        bundle.putInt("event_type", i16);
        if (processName.length() == 0) {
            processName = z9.f182649a;
        }
        com.tencent.mm.ipcinvoker.d0.d(processName, bundle, p0.class, new o1(this));
    }

    public void Ca(String id6, int i16, eg4 showData, Bitmap bitmap, byte[] bArr) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(showData, "showData");
        i1 i1Var = (i1) ((j0) bv4.n0.c(j0.class));
        i1Var.getClass();
        StringBuilder sb6 = new StringBuilder("updateTaskInfoByBitmap id:");
        sb6.append(id6);
        sb6.append(" type:");
        sb6.append(i16);
        sb6.append(" bitmap:");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getByteCount()) : null);
        String string = sb6.toString();
        String str = i1Var.f141636d;
        m2.j(str, string, null);
        if (a3.q()) {
            showData.set(7, Boolean.FALSE);
            u0 u0Var = u0.f141695a;
            String strB = u0Var.b(id6);
            if (bitmap != null) {
                if (w6.k(strB)) {
                    w6.h(strB);
                }
                vu0.a.b().p(s0.f141690a.a(strB, u0.f141696b));
                if (!u0Var.a(bitmap, "", strB)) {
                    try {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, strB, false);
                    } catch (IOException e16) {
                        m2.n(str, e16, "", new Object[0]);
                        showData.set(7, Boolean.TRUE);
                    }
                }
            } else {
                showData.set(7, Boolean.valueOf(!w6.k(strB)));
                m2.j(str, "updateTaskInfoByBitmap showData defaultBg mainProcess", null);
            }
            i1Var.lb(id6, i16, showData, bArr);
            return;
        }
        Bundle bundle = new Bundle();
        showData.set(7, Boolean.FALSE);
        if (bitmap != null) {
            StringBuilder sb7 = new StringBuilder();
            r7 r7Var = q7.f199827a;
            sb7.append(vj0.b.i0("multitask").o());
            sb7.append('/');
            sb7.append(id6);
            String string2 = sb7.toString();
            if (w6.k(string2)) {
                w6.h(string2);
            }
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, string2, false);
            } catch (IOException e17) {
                m2.n(str, e17, "", new Object[0]);
                showData.set(7, Boolean.TRUE);
            }
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, string2);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(str, "updateTaskInfoByBitmap showData defaultBg", null);
        }
        bundle.putString(d4.COL_ID, id6);
        bundle.putInt("type", i16);
        bundle.putByteArray("showData", showData.toByteArray());
        bundle.putByteArray("data", bArr);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, l2.class, new g1(i1Var));
    }

    public void Fa(String id6, int i16, eg4 showData, byte[] bArr) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(showData, "showData");
        i1 i1Var = (i1) ((j0) bv4.n0.c(j0.class));
        i1Var.getClass();
        if (a3.q()) {
            i1Var.lb(id6, i16, showData, bArr);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_ID, id6);
        bundle.putInt("type", i16);
        bundle.putByteArray("showData", showData.toByteArray());
        bundle.putByteArray("data", bArr);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, k2.class, new h1(i1Var));
    }

    public void aa(String id6, int i16, eg4 showData, Bitmap bitmap, byte[] bArr, dg4 dg4Var) throws JSONException {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(showData, "showData");
        ((i1) ((j0) bv4.n0.c(j0.class))).da(id6, i16, showData, bitmap, bArr, new e93.a(dg4Var, false, false, 6, null));
    }

    public boolean da() {
        return ((i1) bv4.n0.c(i1.class)).ga();
    }

    public Point fa() {
        ((i1) ((j0) bv4.n0.c(j0.class))).getClass();
        return new Point(0, q0.f141683k);
    }

    public int ga(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        Iterator it = ((i1) bv4.n0.c(i1.class)).f141639g.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            a93.r rVar = (a93.r) it.next();
            if (rVar.f1797b == i16 && kotlin.jvm.internal.o.b(rVar.f1796a, id6)) {
                break;
            }
            i17++;
        }
        if (i17 == -1) {
            return 0;
        }
        return i17;
    }

    public m0 ma() {
        if (((vg0.c) rg0.j1.p().a()).a()) {
            return s1.f141691d.a();
        }
        t1 t1Var = h2.f141629d;
        h2 h2Var = h2.f141630e;
        if (h2Var == null) {
            synchronized (t1Var) {
                h2Var = h2.f141630e;
                if (h2Var == null) {
                    h2Var = new h2();
                    h2.f141630e = h2Var;
                }
            }
        }
        return h2Var;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f141669e.alive();
        if (((vg0.c) rg0.j1.p().a()).a()) {
            alive();
            if (v55.c1.f378898a.h(new RepairerConfigMultiTaskEducationAnim(), 0) == 1) {
                r4.H("multitask_tips_config").putBoolean(((i1) bv4.n0.c(i1.class)).ga() ? "multitask_new_tips_show" : "multitask_tips_show", false);
            }
        }
        m2.j(this.f141668d, "onAccountInitialized", null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f141669e.dead();
        if (((vg0.c) rg0.j1.p().a()).a()) {
            dead();
            l93.t.f296880o.a().m(0);
        }
        m2.j(this.f141668d, "onAccountReleased", null);
    }

    public boolean sa(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        return ((i1) ((j0) bv4.n0.c(j0.class))).Ka(multiTaskInfo);
    }

    public void ya(Bundle bundle, gx6 webMultiTaskData) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        kotlin.jvm.internal.o.g(webMultiTaskData, "webMultiTaskData");
        webMultiTaskData.set(4, bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        webMultiTaskData.set(5, bundle.getString("webpageTitle"));
        webMultiTaskData.set(6, Boolean.valueOf(bundle.getBoolean("hide_option_menu")));
        webMultiTaskData.set(7, Boolean.valueOf(bundle.getBoolean("translate_webview")));
        webMultiTaskData.set(8, bundle.getString("srcUsername"));
        webMultiTaskData.set(9, bundle.getString("srcDisplayname"));
        webMultiTaskData.set(10, Integer.valueOf(bundle.getInt("mode")));
        webMultiTaskData.set(11, bundle.getString("KTemplateId"));
        webMultiTaskData.set(12, bundle.getString("KPublisherId"));
        webMultiTaskData.set(13, Integer.valueOf(bundle.getInt("KOpenArticleSceneFromScene")));
        webMultiTaskData.set(14, Integer.valueOf(bundle.getInt(x2.f199138g)));
        webMultiTaskData.set(15, Integer.valueOf(bundle.getInt("pay_channel")));
        webMultiTaskData.set(16, Integer.valueOf(bundle.getInt("key_download_restrict")));
        webMultiTaskData.set(17, Integer.valueOf(bundle.getInt("key_wallet_region")));
        webMultiTaskData.set(18, bundle.getString("key_function_id"));
        webMultiTaskData.set(19, Integer.valueOf(bundle.getInt(x2.f199141j, -1)));
        webMultiTaskData.set(20, Integer.valueOf(bundle.getInt("geta8key_scene")));
        webMultiTaskData.set(25, bundle.getString("ad_ux_info_for_jsapi_pay"));
        webMultiTaskData.set(26, Boolean.valueOf(bundle.getBoolean("key_menu_hide_expose")));
        webMultiTaskData.set(27, bundle.getString("webviewCurrentProcess"));
        webMultiTaskData.set(1, bundle.getString("rawUrl"));
    }
}
