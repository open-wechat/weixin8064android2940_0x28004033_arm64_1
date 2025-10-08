package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Message;

/* loaded from: classes13.dex */
public class b2 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174346a;

    public b2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174346a = fTSSOSHomeWebViewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 101) {
            int i16 = FTSSOSHomeWebViewUI.f174244y5;
            this.f174346a.la("2");
        }
    }
}
