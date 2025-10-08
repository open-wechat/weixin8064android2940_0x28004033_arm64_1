package com.tencent.mm.plugin.appbrand.floatball;

/* loaded from: classes8.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f73677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f73678e;

    public h1(i1 i1Var, int i16) {
        this.f73678e = i1Var;
        this.f73677d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f73678e.f73684d.d2(this.f73677d);
    }
}
