package io1;

import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class t implements vl1.n0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f271676a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271677b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f271678c;

    public t(CancellationSignal cancellationSignal, o oVar) {
        this.f271677b = cancellationSignal;
        this.f271678c = oVar;
    }

    @Override // vl1.n0
    public void a(boolean z16, long j16, int i16, int i17) {
        this.f271676a = z16;
    }

    @Override // vl1.n0
    public void onProgress(long j16, long j17) throws InterruptedException {
        ho1.l0.f(2, this.f271677b);
        int i16 = (int) j17;
        this.f271678c.b(4, (int) j16, i16);
    }
}
