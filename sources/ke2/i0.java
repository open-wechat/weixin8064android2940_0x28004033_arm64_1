package ke2;

/* loaded from: classes9.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f288873d;

    /* renamed from: e */
    public final /* synthetic */ k0 f288874e;

    public i0(j0 j0Var, k0 k0Var) {
        this.f288873d = j0Var;
        this.f288874e = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f288873d.onPageSelected(0);
        k0.Q(this.f288874e);
    }
}
