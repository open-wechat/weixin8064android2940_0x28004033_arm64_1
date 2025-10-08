package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f382488d;

    public c3(e3 e3Var) {
        this.f382488d = e3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        e3 e3Var = this.f382488d;
        if (z16) {
            e3Var.e().setBackground(e3Var.f382518m);
            e3Var.d().s(R.raw.icons_menu_beauty, R.color.f35610gs);
        } else {
            e3Var.e().setBackground(e3Var.f382519n);
            e3Var.d().s(R.raw.icons_menu_beauty, R.color.f35611gt);
        }
    }
}
