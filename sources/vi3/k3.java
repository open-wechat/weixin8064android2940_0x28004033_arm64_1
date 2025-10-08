package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y3 f382602d;

    public k3(y3 y3Var) {
        this.f382602d = y3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        y3 y3Var = this.f382602d;
        if (z16) {
            y3Var.e().setBackground(y3Var.f382790t);
            y3Var.d().s(R.raw.icons_menu_countdown, R.color.f35610gs);
        } else {
            y3Var.e().setBackground(y3Var.f382791u);
            y3Var.d().s(R.raw.icons_menu_countdown, R.color.f35611gt);
        }
    }
}
