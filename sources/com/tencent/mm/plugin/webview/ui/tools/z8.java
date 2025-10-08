package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class z8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177536d;

    /* renamed from: e */
    public final /* synthetic */ n7 f177537e;

    public z8(n7 n7Var, String str) {
        this.f177537e = n7Var;
        this.f177536d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f177537e;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewStubCallbackAIDLStub", "setPageOwner, null url", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("setPageOwner, userName = ");
        String str = this.f177536d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewStubCallbackAIDLStub", sb6.toString(), null);
        ((WebViewUI) n7Var.f175795e.get()).F1.put(((WebViewUI) n7Var.f175795e.get()).f173760g.getUrl(), str);
    }
}
