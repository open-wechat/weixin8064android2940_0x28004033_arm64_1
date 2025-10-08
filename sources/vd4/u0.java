package vd4;

/* loaded from: classes13.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381133d;

    public u0(p1 p1Var) {
        this.f381133d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = this.f381133d;
        if (p1Var.h() || p1Var.g()) {
            p1Var.m();
        }
    }
}
