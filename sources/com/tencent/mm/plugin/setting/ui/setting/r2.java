package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f151952d;

    /* renamed from: e */
    public final /* synthetic */ PreviewHdHeadImg f151953e;

    public r2(PreviewHdHeadImg previewHdHeadImg, Bitmap bitmap) {
        this.f151953e = previewHdHeadImg;
        this.f151952d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        rg0.j1.a();
        nt0.w1.s();
        if (rg0.j1.a()) {
            Bitmap bitmap = this.f151952d;
            if (bitmap != null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                PreviewHdHeadImg.K6(bitmap, com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".last", true, false));
            }
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strS = nt0.w1.s();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            nt0.l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, true));
            ((fr2.e) ((b10.c0) bv4.n0.c(b10.c0.class))).aa();
        }
        int i16 = PreviewHdHeadImg.f150786m;
        this.f151953e.M6();
    }
}
