package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f197559d;

    public z4(a5 a5Var) {
        this.f197559d = a5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f197559d;
        a5Var.f197023c.f196834e.getImageMatrix().getValues(a5Var.f197022b);
        float f16 = a5Var.f197022b[5];
        float scale = a5Var.f197023c.f196834e.getScale() * a5Var.f197023c.f196834e.getImageHeight();
        int i16 = a5Var.f197023c.f196836g;
        float f17 = (scale < ((float) i16) ? (i16 / 2.0f) - (scale / 2.0f) : 0.0f) - f16;
        if (f17 < 0.0f && Math.abs(f17) > 5.0f) {
            f17 = (-((float) (Math.abs(f17) - Math.pow(Math.sqrt(Math.abs(f17)) - 1.0d, 2.0d)))) * 2.0f;
        } else {
            a5Var.f197148a = true;
        }
        a5Var.f197023c.f196834e.c(0.0f, f17);
    }
}
