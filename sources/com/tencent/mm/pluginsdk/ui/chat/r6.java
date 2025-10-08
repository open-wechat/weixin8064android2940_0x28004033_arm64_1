package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;

/* loaded from: classes3.dex */
public final class r6 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180204d;

    public r6(n7 n7Var) {
        this.f180204d = n7Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        n7 n7Var = this.f180204d;
        n7Var.l(n7Var.f180121c.getLineCount());
    }
}
