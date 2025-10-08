package rg0;

import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public class k0 implements Runnable, de5.d {

    /* renamed from: d, reason: collision with root package name */
    public Future f345530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f345531e;

    public k0(b0 b0Var, d0 d0Var) {
        this.f345531e = b0Var;
    }

    @Override // de5.d
    public void f(Future future) {
        this.f345530d = future;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f345531e;
        b0Var.f345470q = Boolean.valueOf(b0Var.l());
    }
}
