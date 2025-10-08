package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes3.dex */
public final class n0 implements ib1.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f85263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f85264b;

    public n0(Runnable runnable, Runnable runnable2) {
        this.f85263a = runnable;
        this.f85264b = runnable2;
    }

    @Override // ib1.m0
    public final void a(int i16) {
        ue.e.e(new m0(i16, this.f85263a, this.f85264b));
    }
}
