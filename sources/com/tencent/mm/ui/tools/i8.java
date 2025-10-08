package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.os.Message;

/* loaded from: classes9.dex */
public class i8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ ShareScreenImgUI f197168a;

    public i8(ShareScreenImgUI shareScreenImgUI) {
        this.f197168a = shareScreenImgUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        ShareScreenImgUI shareScreenImgUI = this.f197168a;
        ProgressDialog progressDialog = shareScreenImgUI.f196927e;
        if (progressDialog != null && progressDialog.isShowing()) {
            shareScreenImgUI.f196927e.dismiss();
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareScreenImgUI.f196929g)) {
            shareScreenImgUI.K6();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenImgUI", "launch : fail, filePath is null", null);
        shareScreenImgUI.L6();
        shareScreenImgUI.finish();
    }
}
