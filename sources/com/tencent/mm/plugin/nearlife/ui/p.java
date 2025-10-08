package com.tencent.mm.plugin.nearlife.ui;

import android.graphics.Bitmap;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class p extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LogoImageView f143517a;

    public p(LogoImageView logoImageView) {
        this.f143517a = logoImageView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Throwable {
        int i16;
        int i17;
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            m2.e("MicroMsg.LogoImageView", "handleMsg fail, data is null", null);
            return;
        }
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
        StringBuilder sb6 = new StringBuilder();
        LogoImageView logoImageView = this.f143517a;
        sb6.append(logoImageView.f143436d);
        sb6.append(rj.k.g(logoImageView.f143437e.getBytes()));
        w6.T(sb6.toString(), bArr, 0, bArr.length);
        if (bitmapC != null && (i16 = logoImageView.f143438f) > 0 && (i17 = logoImageView.f143439g) > 0) {
            bitmapC = com.tencent.mm.sdk.platformtools.x.N(bitmapC, i17, i16, true, false);
        }
        logoImageView.setImageBitmap(bitmapC);
    }
}
