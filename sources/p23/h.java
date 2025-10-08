package p23;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class h implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l23.d0 f323822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l23.a0 f323823e;

    public h(l23.d0 d0Var, l23.a0 a0Var) {
        this.f323822d = d0Var;
        this.f323823e = a0Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f323822d.q(this.f323823e);
    }
}
