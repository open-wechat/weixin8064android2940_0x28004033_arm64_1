package vi3;

/* loaded from: classes3.dex */
public final class y implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f382769d;

    public y(i0 i0Var) {
        this.f382769d = i0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = ((li3.d) obj).f298299b;
        i0 i0Var = this.f382769d;
        if (i16 != 0) {
            i0Var.a().animate().alpha(0.0f).withEndAction(new t(i0Var)).start();
            i0Var.b();
        } else {
            i0Var.a().setVisibility(0);
            i0Var.a().animate().alpha(1.0f).start();
            i0Var.b();
        }
    }
}
