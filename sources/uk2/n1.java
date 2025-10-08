package uk2;

import android.view.View;

/* loaded from: classes3.dex */
public final class n1 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f373787d;

    public n1(s1 s1Var) {
        this.f373787d = s1Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        if (z16) {
            return;
        }
        this.f373787d.c();
    }
}
