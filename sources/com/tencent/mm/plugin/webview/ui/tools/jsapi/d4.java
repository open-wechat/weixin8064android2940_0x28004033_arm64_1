package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class d4 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f174942b;

    public d4(y0 y0Var, gj4.y2 y2Var) {
        this.f174942b = y0Var;
        this.f174941a = y2Var;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] showRechargeFoodsDialog onFailed,errorType:%s,errorCode:%s, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        y0 y0Var = this.f174942b;
        gj4.y2 y2Var = this.f174941a;
        if (i17 == -3) {
            y0Var.j5(y2Var, y2Var.f247564i + ":cancel", null);
            return;
        }
        y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] showRechargeFoodsDialog onSuccess,data:%s", (Void) obj);
        StringBuilder sb6 = new StringBuilder();
        gj4.y2 y2Var = this.f174941a;
        sb6.append(y2Var.f247564i);
        sb6.append(":ok");
        this.f174942b.j5(y2Var, sb6.toString(), null);
    }
}
