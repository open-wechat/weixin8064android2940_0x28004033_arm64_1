package wd2;

import android.view.View;

/* loaded from: classes.dex */
public final class m0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390959d;

    public m0(x3 x3Var) {
        this.f390959d = x3Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        if (z16) {
            x3 x3Var = this.f390959d;
            x3Var.V3().postDelayed(new l0(x3Var), 200L);
        }
    }
}
