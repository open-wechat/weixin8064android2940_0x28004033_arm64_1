package com.tencent.mm.ui.tools;

import android.os.Message;

/* loaded from: classes9.dex */
public class y7 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197530a;

    public y7(ShareImgUI shareImgUI) {
        this.f197530a = shareImgUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        ShareImgUI shareImgUI = this.f197530a;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareImgUI.f196914m)) {
            ShareImgUI.O6(shareImgUI, message.what == shareImgUI.f196921t);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch : fail, filePath is null", null);
        shareImgUI.S6(shareImgUI.f196913i);
        shareImgUI.finish();
    }
}
