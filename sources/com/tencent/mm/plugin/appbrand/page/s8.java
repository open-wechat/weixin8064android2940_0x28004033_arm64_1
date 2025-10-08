package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a9 f81988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(a9 a9Var) {
        super(0);
        this.f81988d = a9Var;
    }

    @Override // di5.a
    public Object invoke() {
        a9 a9Var = this.f81988d;
        ViewGroup.LayoutParams layoutParams = a9Var.f81352e.f302041m.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        m21.b bVar = a9Var.f81352e;
        bVar.f302041m.setVisibility(8);
        bVar.f302034f.setVisibility(0);
        return oh5.f0.f319900a;
    }
}
