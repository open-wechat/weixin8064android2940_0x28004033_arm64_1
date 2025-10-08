package com.google.android.material.textfield;

import android.view.View;

/* loaded from: classes12.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f26255d;

    public e(TextInputLayout textInputLayout) {
        this.f26255d = textInputLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f26255d.h(false);
    }
}
