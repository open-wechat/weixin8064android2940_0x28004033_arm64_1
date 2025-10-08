package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class b3 implements m8 {

    /* renamed from: a */
    public final /* synthetic */ c3 f174879a;

    public b3(c3 c3Var) {
        this.f174879a = c3Var;
    }

    public final void a(int i16, String str) {
        c3 c3Var = this.f174879a;
        y0 y0Var = c3Var.f174911i;
        char[] cArr = y0.f175424t1;
        d8 d8VarB7 = y0Var.b7(i16);
        if (d8VarB7 == null || d8VarB7.f174952a == null || d8VarB7.f174953b == null) {
            return;
        }
        y0 y0Var2 = c3Var.f174911i;
        com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var2.f175455x;
        gj4.y2 y2Var = y0Var2.f175433e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "fail";
        }
        y0.N3(y0Var2, z0Var, y2Var, "openMapNavigateMenu:".concat(str), null, true, true);
    }
}
