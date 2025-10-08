package com.tencent.mm.plugin.appbrand.jsapi.lbs;

/* loaded from: classes8.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f76692d;

    public w0(y0 y0Var) {
        this.f76692d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f76692d;
        if (y0Var.f76696b == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - y0Var.f76695a;
        if (jCurrentTimeMillis >= 3000) {
            y0Var.f76696b.dismiss();
            y0Var.f76696b = null;
            y0Var.f76698d = null;
        } else {
            Runnable runnable = y0Var.f76698d;
            if (runnable != null) {
                y0Var.f76697c.removeCallbacks(runnable);
            }
            v0 v0Var = new v0(this);
            y0Var.f76698d = v0Var;
            y0Var.f76697c.postDelayed(v0Var, 3000 - jCurrentTimeMillis);
        }
    }
}
