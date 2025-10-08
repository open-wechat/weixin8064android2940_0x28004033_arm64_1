package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f111079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(o9 o9Var) {
        super(0);
        this.f111079d = o9Var;
    }

    @Override // di5.a
    public Object invoke() {
        o9 o9Var = this.f111079d;
        o9Var.F3();
        o9Var.getActivity().finish();
        o9Var.getActivity().overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
        return oh5.f0.f319900a;
    }
}
