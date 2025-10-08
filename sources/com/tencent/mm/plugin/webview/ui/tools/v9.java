package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class v9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176776d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f176777e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176778f;

    /* renamed from: g */
    public final /* synthetic */ String f176779g;

    /* renamed from: h */
    public final /* synthetic */ int f176780h;

    /* renamed from: i */
    public final /* synthetic */ Boolean f176781i;

    public v9(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, String str, int i16, Boolean bool) {
        this.f176776d = webViewUI;
        this.f176777e = mVar;
        this.f176778f = vVar;
        this.f176779g = str;
        this.f176780h = i16;
        this.f176781i = bool;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f176776d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        int i16 = this.f176780h;
        String str = this.f176779g;
        com.tencent.mm.plugin.webview.permission.v vVar = this.f176778f;
        gj4.m mVar = this.f176777e;
        if (mVar != null && vVar != null) {
            vVar.c().getClass();
            mVar.s0(str, i16);
        } else {
            if (mVar != null && this.f176781i.booleanValue()) {
                mVar.s0(str, i16);
                return;
            }
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(mVar == null);
            objArr[1] = Boolean.valueOf(vVar == null);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewStubCallbackAIDLStub", "something null, %s, %s", objArr);
        }
    }
}
