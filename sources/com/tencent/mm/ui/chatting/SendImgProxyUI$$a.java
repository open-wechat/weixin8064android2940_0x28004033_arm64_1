package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public final /* synthetic */ class SendImgProxyUI$$a implements mz4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendImgProxyUI f186688a;

    public final void a() {
        boolean z16 = SendImgProxyUI.f186685h;
        SendImgProxyUI sendImgProxyUI = this.f186688a;
        if (!sendImgProxyUI.isFinishing()) {
            sendImgProxyUI.f186686f.dismiss();
        }
        SendImgProxyUI.f186685h = false;
        sendImgProxyUI.setResult(-1, sendImgProxyUI.getIntent());
        if (sendImgProxyUI.isFinishing()) {
            return;
        }
        sendImgProxyUI.finish();
    }
}
