package fk;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class b1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f229948d;

    public b1(q0 q0Var, i1 i1Var) {
        this.f229948d = i1Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f229948d.a();
    }
}
