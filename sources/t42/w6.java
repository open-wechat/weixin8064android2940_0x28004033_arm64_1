package t42;

/* loaded from: classes2.dex */
public final class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.g0 f361349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e6 f361350e;

    public w6(androidx.lifecycle.g0 g0Var, e6 e6Var) {
        this.f361349d = g0Var;
        this.f361350e = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f361349d.removeObserver(this.f361350e);
    }
}
