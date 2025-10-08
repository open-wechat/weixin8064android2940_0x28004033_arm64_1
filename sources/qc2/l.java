package qc2;

import android.view.View;

/* loaded from: classes.dex */
public final class l implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f335493d;

    public l(f0 f0Var) {
        this.f335493d = f0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        Object tag = view.getTag();
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        this.f335493d.f335475v = num != null ? num.intValue() : -1;
    }
}
