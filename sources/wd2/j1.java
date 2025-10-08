package wd2;

import android.view.View;

/* loaded from: classes.dex */
public final class j1 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390919d;

    public j1(x3 x3Var) {
        this.f390919d = x3Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        if (z16) {
            x3 x3Var = this.f390919d;
            x3Var.V3().postDelayed(new i1(x3Var), 200L);
        }
    }
}
