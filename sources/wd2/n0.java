package wd2;

/* loaded from: classes.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390973d;

    public n0(x3 x3Var) {
        this.f390973d = x3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3 x3Var = this.f390973d;
        x3Var.N1 = x3Var.V3().getMeasuredHeight();
    }
}
