package od2;

import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes3.dex */
public final class d5 implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f6 f318078a;

    public d5(f6 f6Var) {
        this.f318078a = f6Var;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        if (i16 != 0) {
            f6 f6Var = this.f318078a;
            f6Var.getClass();
            f6Var.f318139h.post(new e6(f6Var));
        }
    }
}
