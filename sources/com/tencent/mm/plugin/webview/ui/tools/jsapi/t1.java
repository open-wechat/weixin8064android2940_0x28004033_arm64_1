package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes15.dex */
public class t1 implements e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f175297a;

    public t1(u1 u1Var) {
        this.f175297a = u1Var;
    }

    public void a(boolean z16, boolean z17, boolean z18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        u1 u1Var = this.f175297a;
        if (z17) {
            com.tencent.mm.plugin.webview.model.c4.b(u1Var.f175322g.f175344f);
            v1 v1Var = u1Var.f175322g;
            y0 y0Var = v1Var.f175352q;
            y0.L3(y0Var, v1Var.f175342d, y0Var.f175440n, 1);
        } else if (z18) {
            v1 v1Var2 = u1Var.f175322g;
            y0 y0Var2 = v1Var2.f175352q;
            y0.L3(y0Var2, v1Var2.f175342d, y0Var2.f175440n, 2);
        } else {
            v1 v1Var3 = u1Var.f175322g;
            y0 y0Var3 = v1Var3.f175352q;
            y0.L3(y0Var3, v1Var3.f175342d, y0Var3.f175440n, 3);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u1Var.f175322g.f175345g)) {
            if (z16) {
                v1 v1Var4 = u1Var.f175322g;
                v1Var4.f175352q.j5(v1Var4.f175343e, "launchApplication:ok", null);
                return;
            } else {
                v1 v1Var5 = u1Var.f175322g;
                v1Var5.f175352q.j5(v1Var5.f175343e, "launchApplication:fail", null);
                return;
            }
        }
        if (z17) {
            v1 v1Var6 = u1Var.f175322g;
            v1Var6.f175352q.j5(v1Var6.f175343e, "launchApplication:ok", null);
        } else if (z18) {
            v1 v1Var7 = u1Var.f175322g;
            v1Var7.f175352q.j5(v1Var7.f175343e, "launchApplication:cancel", null);
        } else {
            v1 v1Var8 = u1Var.f175322g;
            v1Var8.f175352q.j5(v1Var8.f175343e, "launchApplication:fail", null);
        }
    }
}
