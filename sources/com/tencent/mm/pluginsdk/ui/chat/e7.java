package com.tencent.mm.pluginsdk.ui.chat;

import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f179991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(n7 n7Var) {
        super(0);
        this.f179991d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(this.f179991d.f180120b.getContext()).getScaledTouchSlop());
    }
}
