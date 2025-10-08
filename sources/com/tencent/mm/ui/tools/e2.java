package com.tencent.mm.ui.tools;

import android.os.Message;

/* loaded from: classes13.dex */
public class e2 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ CropImageView f197100a;

    public e2(CropImageView cropImageView) {
        this.f197100a = cropImageView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 4653) {
            return;
        }
        int i16 = CropImageView.F;
        CropImageView cropImageView = this.f197100a;
        cropImageView.getClass();
        cropImageView.setImageBitmap(cropImageView.f196790e);
        cropImageView.invalidate();
    }
}
