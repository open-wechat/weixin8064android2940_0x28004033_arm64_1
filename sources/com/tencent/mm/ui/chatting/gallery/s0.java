package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class s0 implements com.tencent.mm.pluginsdk.model.app.s0 {

    /* renamed from: a */
    public final /* synthetic */ t0 f189314a;

    public s0(t0 t0Var) {
        this.f189314a = t0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.s0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        Bitmap bitmapDa;
        if (j16 == j17) {
            t0 t0Var = this.f189314a;
            t0Var.f189346d.getMsgId();
            ga gaVar = t0Var.f189347e;
            gaVar.f(gaVar.f188975y, 8);
            try {
                bitmapDa = yy0.w0.c(t0Var.f189348f);
            } catch (OutOfMemoryError unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryAdapter", "[tomys] Oops, app img [%s] is too large, use resample version.", t0Var.f189348f);
                Runtime.getRuntime().gc();
                Runtime.getRuntime().runFinalization();
                bitmapDa = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da(t0Var.f189348f);
            }
            if (bitmapDa != null) {
                t0Var.f189347e.C.setEnableHorLongBmpMode(false);
                MultiTouchImageView multiTouchImageView = t0Var.f189347e.C;
                int width = bitmapDa.getWidth();
                int height = bitmapDa.getHeight();
                multiTouchImageView.f186055o = width;
                multiTouchImageView.f186056p = height;
                t0Var.f189347e.C.setImageBitmap(bitmapDa);
                t0Var.f189347e.C.invalidate();
            }
        }
    }
}
