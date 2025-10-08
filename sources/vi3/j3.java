package vi3;

/* loaded from: classes3.dex */
public final class j3 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ y3 f382592d;

    public j3(y3 y3Var) {
        this.f382592d = y3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.d) obj).f298299b != 0) {
            y3 y3Var = this.f382592d;
            if (y3Var.c().getVisibility() == 0) {
                y3Var.c().animate().alpha(0.0f).withEndAction(new i3(y3Var)).start();
            }
        }
    }
}
