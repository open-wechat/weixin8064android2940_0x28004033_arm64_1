package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class le implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yd f195924e;

    public le(yd ydVar, Runnable runnable) {
        this.f195924e = ydVar;
        this.f195923d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        yd ydVar = this.f195924e;
        ydVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ge(ydVar));
        ol.j.f320412g.a(new me(ydVar));
        ydVar.b();
        Runnable runnable = this.f195923d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
