package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f81865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f81866e;

    public p2(u2 u2Var, Runnable runnable) {
        this.f81866e = u2Var;
        this.f81865d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81866e.M(this.f81865d);
    }
}
