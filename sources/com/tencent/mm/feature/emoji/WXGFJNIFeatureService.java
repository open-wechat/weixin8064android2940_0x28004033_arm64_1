package com.tencent.mm.feature.emoji;

import android.graphics.Bitmap;
import com.tencent.mm.feature.emoji.api.IWXGFJNIService;
import com.tencent.mm.plugin.gif.MMWXGFJNI;

@cv4.b
/* loaded from: classes10.dex */
public class WXGFJNIFeatureService extends bv4.w implements IWXGFJNIService {
    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int getErrorCode() {
        return MMWXGFJNI.getErrorCode();
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int nativeDecodeBufferFrame(long j16, byte[] bArr, int i16, Bitmap bitmap, int[] iArr) {
        return MMWXGFJNI.nativeDecodeBufferFrame(j16, bArr, i16, bitmap, iArr);
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int nativeDecodeBufferHeader(long j16, byte[] bArr, int i16) {
        return MMWXGFJNI.nativeDecodeBufferHeader(j16, bArr, i16);
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int nativeGetOption(long j16, byte[] bArr, int i16, int[] iArr) {
        return MMWXGFJNI.nativeGetOption(j16, bArr, i16, iArr);
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public long nativeInitWxAMDecoder() {
        return MMWXGFJNI.nativeInitWxAMDecoder();
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int nativeRewindBuffer(long j16) {
        return MMWXGFJNI.nativeRewindBuffer(j16);
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int nativeUninit(long j16) {
        return MMWXGFJNI.nativeUninit(j16);
    }

    @Override // com.tencent.mm.feature.emoji.api.IWXGFJNIService
    public int pic2WxamWithWH(String str, byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37) {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wxam_fasthb_a, 0);
        int iSa2 = i37 == 1 ? ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wxam_c2c_roi_a, 0) : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wxam_other_roi_a, 0);
        int i38 = iSa != 0 ? 1 : 0;
        int i39 = iSa2 != 0 ? 1 : 0;
        ((wm4.l2) ((lb0.o) bv4.n0.c(lb0.o.class))).da(((wm4.l2) ((lb0.o) bv4.n0.c(lb0.o.class))).aa("roi_saliencymap"), i39);
        return MMWXGFJNI.pic2WxamWithWH(str, bArr, i16, i17, i18, i19, i26, i27, i28, i29, i36, i37, (i38 << 8) + i39, 0, 0, 0);
    }
}
