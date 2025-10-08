package com.tencent.mm.plugin.appbrand.widget;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f86508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f86509e;

    public n(q qVar, Runnable runnable) {
        this.f86509e = qVar;
        this.f86508d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f86509e.a(this.f86508d);
    }
}
