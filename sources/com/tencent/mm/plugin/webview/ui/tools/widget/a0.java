package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.Iterator;
import vj.ma;

/* loaded from: classes6.dex */
public final class a0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ d0 f176925d;

    /* renamed from: e */
    public final /* synthetic */ JsapiPermissionWrapper f176926e;

    public a0(d0 d0Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        this.f176925d = d0Var;
        this.f176926e = jsapiPermissionWrapper;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        d0 d0Var = this.f176925d;
        Context contextD = d0Var.d();
        Activity activity = contextD instanceof Activity ? (Activity) contextD : null;
        boolean z16 = false;
        if (activity != null && activity.isFinishing()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        g4Var.clear();
        com.tencent.mm.plugin.webview.core.p1 p1Var = com.tencent.mm.plugin.webview.core.r1.f171936a;
        if (ma.a()) {
            JsapiPermissionWrapper jsapiPermissionWrapper = this.f176926e;
            if (d0.a(d0Var, jsapiPermissionWrapper, 44) && d0Var.c(6)) {
                g4Var.l(6, d0Var.d().getString(R.string.la_), R.raw.icons_outlined_link, d0.b(d0Var, jsapiPermissionWrapper, 44));
            }
        }
        Iterator it = d0Var.f176995k.iterator();
        while (it.hasNext()) {
            g4Var.v((MenuItem) it.next());
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = d0Var.f176985a;
        if (i1Var != null) {
            i1Var.j();
        }
    }
}
