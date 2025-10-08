package vi3;

/* loaded from: classes3.dex */
public final class v4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ i5 f382746d;

    public v4(i5 i5Var) {
        this.f382746d = i5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.d) obj).f298299b != 0) {
            i5 i5Var = this.f382746d;
            if (i5Var.b().getVisibility() == 0) {
                i5Var.b().animate().alpha(0.0f).withEndAction(new u4(i5Var)).start();
            }
        }
    }
}
