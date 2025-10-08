package bv4;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class z implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f18447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f18448e;

    public z(w wVar, Throwable th6) {
        this.f18447d = wVar;
        this.f18448e = th6;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        this.f18447d.setLastCallerStack(this.f18448e);
        n0.j(null, this.f18447d, r.ACTIVATED, true, true, false);
        return null;
    }
}
