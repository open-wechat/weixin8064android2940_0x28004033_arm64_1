package vi3;

/* loaded from: classes3.dex */
public final class b3 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ e3 f382480d;

    public b3(e3 e3Var) {
        this.f382480d = e3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.d) obj).f298299b != 0) {
            e3 e3Var = this.f382480d;
            if (e3Var.c().getVisibility() == 0) {
                e3Var.c().animate().alpha(0.0f).withEndAction(new a3(e3Var)).start();
            }
        }
    }
}
