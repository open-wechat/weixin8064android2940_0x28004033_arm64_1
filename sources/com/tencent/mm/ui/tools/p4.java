package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q4 f197329d;

    public p4(q4 q4Var) {
        this.f197329d = q4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        float f16;
        float f17;
        float f18;
        q4 q4Var = this.f197329d;
        q4Var.f197362c.f196834e.getImageMatrix().getValues(q4Var.f197361b);
        float scale = q4Var.f197362c.f196834e.getScale() * q4Var.f197362c.f196834e.getImageWidth();
        float scale2 = q4Var.f197362c.f196834e.getScale() * q4Var.f197362c.f196834e.getImageHeight();
        float[] fArr = q4Var.f197361b;
        float f19 = fArr[2];
        float f26 = fArr[5];
        float f27 = f19 + scale;
        float f28 = f26 + scale2;
        MMGestureGallery mMGestureGallery = q4Var.f197362c;
        int i16 = mMGestureGallery.f196836g;
        float f29 = i16;
        int i17 = mMGestureGallery.f196835f;
        float f36 = i17;
        if (scale2 < i16) {
            float f37 = scale2 / 2.0f;
            f17 = (i16 / 2.0f) - f37;
            f16 = f37 + (i16 / 2.0f);
        } else {
            f16 = f29;
            f17 = 0.0f;
        }
        float fAbs = f17 - f26;
        float f38 = f16 - f28;
        if (fAbs >= 0.0f) {
            fAbs = f38 > 0.0f ? f38 : 0.0f;
        }
        if (scale < i17) {
            float f39 = scale / 2.0f;
            f18 = (i17 / 2.0f) - f39;
            f36 = (i17 / 2.0f) + f39;
        } else {
            f18 = 0.0f;
        }
        float fAbs2 = f18 - f19;
        float f46 = f36 - f27;
        if (fAbs2 >= 0.0f) {
            fAbs2 = f46 > 0.0f ? f46 : 0.0f;
        }
        if (Math.abs(fAbs2) > 5.0f || Math.abs(fAbs) > 5.0f) {
            fAbs2 = (fAbs2 >= 0.0f ? (float) (Math.abs(fAbs2) - Math.pow(Math.sqrt(Math.abs(fAbs2)) - 1.0d, 2.0d)) : -((float) (Math.abs(fAbs2) - Math.pow(Math.sqrt(Math.abs(fAbs2)) - 1.0d, 2.0d)))) * 2.0f;
            fAbs = (fAbs >= 0.0f ? (float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d)) : -((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d)))) * 2.0f;
        } else {
            q4Var.f197148a = true;
        }
        q4Var.f197362c.f196834e.c(fAbs2, fAbs);
    }
}
