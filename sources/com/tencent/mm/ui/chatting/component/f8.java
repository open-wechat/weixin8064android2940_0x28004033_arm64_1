package com.tencent.mm.ui.chatting.component;

import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public final class f8 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j8 f187373a;

    public f8(j8 j8Var) {
        this.f187373a = j8Var;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f187373a.l0();
    }
}
