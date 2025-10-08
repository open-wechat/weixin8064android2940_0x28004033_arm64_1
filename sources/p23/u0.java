package p23;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class u0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l23.d0 f323911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l23.a0 f323912e;

    public u0(l23.d0 d0Var, l23.a0 a0Var) {
        this.f323911d = d0Var;
        this.f323912e = a0Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f323911d.q(this.f323912e);
    }
}
