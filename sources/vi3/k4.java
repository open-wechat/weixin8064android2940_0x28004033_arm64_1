package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k4 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f382603d;

    public k4(m4 m4Var) {
        this.f382603d = m4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        m4 m4Var = this.f382603d;
        if (z16) {
            m4Var.c().setBackground(m4Var.f382632m);
            m4Var.b().s(R.raw.icons_menu_filter, R.color.f35610gs);
        } else {
            m4Var.c().setBackground(m4Var.f382633n);
            m4Var.b().s(R.raw.icons_menu_filter, R.color.f35611gt);
        }
    }
}
