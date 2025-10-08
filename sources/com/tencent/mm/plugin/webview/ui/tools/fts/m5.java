package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes6.dex */
public class m5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ SosWebViewUI f174507a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(SosWebViewUI sosWebViewUI, Looper looper) {
        super(looper);
        this.f174507a = sosWebViewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 0) {
            try {
                SosWebViewUI sosWebViewUI = this.f174507a;
                int i16 = SosWebViewUI.A3;
                sosWebViewUI.f173760g.evaluateJavascript("javascript:window.SosJSApi.onHtmlContentReport('<body>'+document.getElementsByTagName('body')[0].innerHTML+'</body>');", null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.SosWebViewUI", th6, "pageHandler", new Object[0]);
            }
        }
    }
}
