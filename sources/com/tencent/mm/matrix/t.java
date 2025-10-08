package com.tencent.mm.matrix;

/* loaded from: classes11.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f64837d;

    public t(o oVar) {
        this.f64837d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f64837d;
        o.i(oVar, "ENABLE_FPS", true);
        o.i(oVar, "ENABLE_FPS_FLOAT", true);
    }
}
