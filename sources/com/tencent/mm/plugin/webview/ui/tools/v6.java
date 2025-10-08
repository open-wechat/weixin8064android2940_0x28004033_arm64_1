package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes6.dex */
public class v6 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ JsapiPermissionWrapper f176772d;

    /* renamed from: e */
    public final /* synthetic */ a6 f176773e;

    public v6(a6 a6Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        this.f176773e = a6Var;
        this.f176772d = jsapiPermissionWrapper;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        a6 a6Var = this.f176773e;
        JsapiPermissionWrapper jsapiPermissionWrapper = this.f176772d;
        if (a6Var.y(jsapiPermissionWrapper, 21, 1)) {
            g4Var.l(1, a6Var.c().getString(R.string.hr_), R.raw.bottomsheet_icon_transmit, false);
        }
        if (a6Var.y(jsapiPermissionWrapper, 23, 2)) {
            g4Var.l(2, a6Var.c().getString(R.string.hra), R.raw.bottomsheet_icon_moment, false);
        }
    }
}
