package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class r4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s4 f197387d;

    public r4(s4 s4Var) {
        this.f197387d = s4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s4 s4Var = this.f197387d;
        s4Var.f197404c.f196834e.getImageMatrix().getValues(s4Var.f197403b);
        float f16 = s4Var.f197403b[2];
        float scale = s4Var.f197404c.f196834e.getScale() * s4Var.f197404c.f196834e.getImageWidth();
        int i16 = s4Var.f197404c.f196835f;
        float f17 = (scale < ((float) i16) ? (i16 / 2.0f) - (scale / 2.0f) : 0.0f) - f16;
        if (f17 < 0.0f && Math.abs(f17) > 5.0f) {
            f17 = (-((float) (Math.abs(f17) - Math.pow(Math.sqrt(Math.abs(f17)) - 1.0d, 2.0d)))) * 2.0f;
        } else {
            s4Var.f197148a = true;
        }
        s4Var.f197404c.f196834e.c(f17, 0.0f);
    }
}
