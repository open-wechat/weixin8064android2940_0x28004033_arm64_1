package qe;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.dialog.i1;
import ne.f2;

/* loaded from: classes6.dex */
public final class j implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (str == null) {
            return;
        }
        i1 i1Var = new i1(context, 1, false);
        i1Var.f198461i = d.f335810d;
        i1Var.f198469q = new i(str, context, pageView);
        i1Var.u();
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "Switch Render";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        f2 f2Var = (f2) pageView.T1().T(f2.class, false);
        boolean z16 = f2Var != null ? f2Var.f310568h : false;
        if (!vs4.c.a()) {
            String str2 = z.f182616a;
            if (!g0.a(pageView.T1().f70472o.f72851g)) {
                return false;
            }
        }
        return z16;
    }
}
