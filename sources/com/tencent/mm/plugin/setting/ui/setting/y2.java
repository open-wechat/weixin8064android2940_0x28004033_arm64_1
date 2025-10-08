package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class y2 implements rt.g0 {

    /* renamed from: a */
    public final /* synthetic */ Bitmap f152211a;

    /* renamed from: b */
    public final /* synthetic */ PreviewHdHeadImg f152212b;

    public y2(PreviewHdHeadImg previewHdHeadImg, Bitmap bitmap) {
        this.f152212b = previewHdHeadImg;
        this.f152211a = bitmap;
    }

    @Override // rt.g0
    public int a(int i16, int i17) {
        PreviewHdHeadImg previewHdHeadImg = this.f152212b;
        ((com.tencent.mm.modelavatar.l0) previewHdHeadImg.f150789g).c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "onSceneEnd: errType=%d, errCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        Bitmap bitmap = this.f152211a;
        if (i16 != 0 || i17 != 0) {
            previewHdHeadImg.L6(bitmap, null);
            return 0;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(previewHdHeadImg.f150788f);
        if (bitmapJ != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            previewHdHeadImg.L6(bitmapJ, com.tencent.mm.modelavatar.b1.da().g(previewHdHeadImg.f150788f, true));
        } else {
            previewHdHeadImg.L6(bitmap, null);
        }
        return 0;
    }
}
