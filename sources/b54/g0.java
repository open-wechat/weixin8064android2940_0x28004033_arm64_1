package b54;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import h21.e3;
import h21.f3;
import j11.w0;
import java.util.List;
import java.util.Objects;
import rg0.j1;
import v55.c1;

/* loaded from: classes8.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f12695a = new g0();

    public final w0 a(String str) {
        w0 w0Var = new w0();
        w0Var.f275950a = "gh_390359b3fd13@app";
        w0Var.f275967k = 1209;
        w0Var.f275954c = kotlin.jvm.internal.o.b(c1.f378898a.d(v55.y.RepairerConfig_TextStatus_UsePreviewMiniApp_Int, 0), 1) ? 2 : 0;
        w0Var.f275960f = "pages/detail/detail.html";
        w0Var.H = f3.TRANSPARENT;
        e3 e3Var = e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        w0Var.T = true;
        w0Var.I = str;
        return w0Var;
    }

    public final void b(Context context, String str, String str2, y44.e eVar) {
        kotlin.jvm.internal.o.g(context, "context");
        context.toString();
        String str3 = "";
        if (((oc) ((b5) n0.c(b5.class))).ma()) {
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                try {
                    View decorView = mMActivity.getWindow().getDecorView();
                    kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
                    Bitmap bitmapD = r35.g.d(decorView, decorView.getWidth(), decorView.getHeight(), false, Bitmap.Config.RGB_565);
                    if (bitmapD != null) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(vj0.b.e());
                        sb6.append("textstatus/");
                        String strK = j1.b().k();
                        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
                        byte[] bytes = strK.getBytes(wk5.c.f393260a);
                        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                        sb6.append(rj.k.g(bytes));
                        String string = sb6.toString();
                        if (!w6.k(string)) {
                            w6.v(string);
                        }
                        String str4 = string + "/snapshot";
                        if (w6.k(str4)) {
                            w6.h(str4);
                        }
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapD, 100, Bitmap.CompressFormat.JPEG, str4, true);
                        str3 = str4;
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.TextStatus.TextStatusMiniAppService", th6, "getSnapShot err", new Object[0]);
                }
            }
        }
        w0 w0VarA = a(str3);
        w0VarA.f275965i = new d0(str, eVar, str2);
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0VarA);
    }

    public final void c(Context context, List list, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        context.toString();
        Objects.toString(list);
        w0 w0VarA = a("");
        w0VarA.f275965i = new f0(list, str);
        ((oc) ((b5) n0.c(b5.class))).Pa(w0VarA, new e0());
    }
}
