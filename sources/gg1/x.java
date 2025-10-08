package gg1;

import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CancellationSignal f246870d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f246871e;

    public x(CancellationSignal cancellationSignal, di5.a aVar) {
        this.f246870d = cancellationSignal;
        this.f246871e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        vl1.x.f384279a.r(new w(this.f246871e), this.f246870d);
    }
}
