package com.tencent.mm.pluginsdk.ui.chat;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(n7 n7Var) {
        super(0);
        this.f180347d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f180347d.f180120b.getContext().getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }
}
