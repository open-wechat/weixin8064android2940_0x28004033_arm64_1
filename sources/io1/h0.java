package io1;

import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class h0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xl1.h f271526e;

    public h0(long j16, xl1.h hVar) {
        this.f271525d = j16;
        this.f271526e = hVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        l0 l0Var = l0.f271564a;
        xl1.h hdVideoIndex = this.f271526e;
        kotlin.jvm.internal.o.f(hdVideoIndex, "$hdVideoIndex");
        return Long.valueOf(l0Var.b(this.f271525d, hdVideoIndex, true));
    }
}
