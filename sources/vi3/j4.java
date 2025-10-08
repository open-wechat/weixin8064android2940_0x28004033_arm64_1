package vi3;

/* loaded from: classes3.dex */
public final class j4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m4 f382593d;

    public j4(m4 m4Var) {
        this.f382593d = m4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.d) obj).f298299b != 0) {
            m4 m4Var = this.f382593d;
            if (m4Var.a().getVisibility() == 0) {
                m4Var.a().animate().alpha(0.0f).withEndAction(new i4(m4Var)).start();
            }
        }
    }
}
