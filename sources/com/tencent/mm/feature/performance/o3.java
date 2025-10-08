package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f63676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63677e;

    public o3(int i16, long j16) {
        this.f63676d = i16;
        this.f63677e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl0.t tVar = gl0.t0.f254211j;
        gl0.t0.f254212k.i().collectMarsStatus(this.f63676d, this.f63677e);
    }
}
