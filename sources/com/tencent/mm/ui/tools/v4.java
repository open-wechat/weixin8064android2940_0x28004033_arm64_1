package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class v4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w4 f197460d;

    public v4(w4 w4Var) {
        this.f197460d = w4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w4 w4Var = this.f197460d;
        w4Var.f197485c.f196834e.getImageMatrix().getValues(w4Var.f197484b);
        float scale = w4Var.f197485c.f196834e.getScale() * w4Var.f197485c.f196834e.getImageWidth();
        float f16 = w4Var.f197484b[2] + scale;
        int i16 = w4Var.f197485c.f196835f;
        float f17 = i16;
        if (scale < i16) {
            f17 = (i16 / 2.0f) + (scale / 2.0f);
        }
        float fAbs = f17 - f16;
        if (fAbs > 0.0f && Math.abs(fAbs) > 5.0f) {
            fAbs = ((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d))) * 2.0f;
        } else {
            w4Var.f197148a = true;
        }
        w4Var.f197485c.f196834e.c(fAbs, 0.0f);
    }
}
