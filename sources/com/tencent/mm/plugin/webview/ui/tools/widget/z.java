package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes6.dex */
public final class z implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ d0 f177454d;

    /* renamed from: e */
    public final /* synthetic */ JsapiPermissionWrapper f177455e;

    public z(d0 d0Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        this.f177454d = d0Var;
        this.f177455e = jsapiPermissionWrapper;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        d0 d0Var = this.f177454d;
        Context contextD = d0Var.d();
        Activity activity = contextD instanceof Activity ? (Activity) contextD : null;
        boolean z16 = false;
        if (activity != null && activity.isFinishing()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        d0Var.getClass();
        g4Var.clear();
        JsapiPermissionWrapper jsapiPermissionWrapper = this.f177455e;
        if (d0.a(d0Var, jsapiPermissionWrapper, 21) && d0Var.c(1)) {
            g4Var.j(1, d0Var.d().getString(R.string.hr_), R.raw.icons_filled_share, d0Var.d().getResources().getColor(R.color.m), d0.b(d0Var, jsapiPermissionWrapper, 21));
            if (!d0.b(d0Var, jsapiPermissionWrapper, 21)) {
                Context contextD2 = d0Var.d();
                com.tencent.mm.plugin.webview.core.q0 q0VarE = d0Var.e();
                com.tencent.mm.ui.widget.dialog.i1 i1Var = d0Var.f176985a;
                vk4.m0 recentForwardReporter = d0Var.f176988d;
                d0Var.getClass();
                kotlin.jvm.internal.o.g(recentForwardReporter, "recentForwardReporter");
                if (i1Var != null) {
                    ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
                    com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
                    i1Var.f198464n = new p(i1Var, mVar, contextD2, q0VarE, recentForwardReporter, null);
                    i1Var.f198477u = new r(mVar, recentForwardReporter, null, q0VarE);
                    i1Var.f198479v = new s(mVar, i1Var);
                }
            }
        }
        if (d0.a(d0Var, jsapiPermissionWrapper, 23) && d0Var.c(2)) {
            g4Var.j(2, d0Var.d().getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0, d0.b(d0Var, jsapiPermissionWrapper, 23));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = d0Var.f176985a;
        kotlin.jvm.internal.o.d(i1Var2);
        i1Var2.j();
    }
}
