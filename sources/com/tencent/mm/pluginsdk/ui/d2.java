package com.tencent.mm.pluginsdk.ui;

import android.view.View;

/* loaded from: classes.dex */
public class d2 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ f2 f180370d;

    public d2(f2 f2Var, MultiSelectContactView multiSelectContactView) {
        this.f180370d = f2Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        i2 i2Var = this.f180370d.f180405e.f179498m;
        if (i2Var != null) {
            i2Var.F3(z16);
        }
    }
}
