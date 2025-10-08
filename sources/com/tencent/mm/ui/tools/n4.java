package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o4 f197298d;

    public n4(o4 o4Var) {
        this.f197298d = o4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o4 o4Var = this.f197298d;
        o4Var.f197314c.f196834e.getImageMatrix().getValues(o4Var.f197313b);
        float scale = o4Var.f197314c.f196834e.getScale() * o4Var.f197314c.f196834e.getImageHeight();
        float f16 = o4Var.f197313b[5] + scale;
        int i16 = o4Var.f197314c.f196836g;
        float f17 = i16;
        if (scale < i16) {
            f17 = (i16 / 2.0f) + (scale / 2.0f);
        }
        float fAbs = f17 - f16;
        if (fAbs > 0.0f && Math.abs(fAbs) > 5.0f) {
            fAbs = ((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d))) * 2.0f;
        } else {
            o4Var.f197148a = true;
        }
        o4Var.f197314c.f196834e.c(0.0f, fAbs);
    }
}
