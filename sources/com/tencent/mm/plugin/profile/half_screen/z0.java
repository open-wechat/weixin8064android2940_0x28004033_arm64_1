package com.tencent.mm.plugin.profile.half_screen;

import android.view.View;

/* loaded from: classes.dex */
public final class z0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkUI f144783d;

    public z0(ModRemarkUI modRemarkUI) {
        this.f144783d = modRemarkUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f144783d.getClass();
        }
    }
}
