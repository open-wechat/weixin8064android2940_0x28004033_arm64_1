package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class f5 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174990a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f174991b;

    public f5(y0 y0Var, String str) {
        this.f174991b = y0Var;
        this.f174990a = str;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doLaunch3RdAppImpl launchSuccess:" + z16 + "pkg:" + this.f174990a, null);
        y0 y0Var = this.f174991b;
        if (z16) {
            y0Var.j5(y0Var.f175433e, "launch_3rdApp:ok", null);
        } else {
            y0Var.j5(y0Var.f175433e, "launch_3rdApp:fail", null);
        }
    }
}
