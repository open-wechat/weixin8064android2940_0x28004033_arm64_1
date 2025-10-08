package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class nj0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f107574d;

    /* renamed from: e */
    public final /* synthetic */ mk0 f107575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj0(ViewGroup viewGroup, mk0 mk0Var) {
        super(0);
        this.f107574d = viewGroup;
        this.f107575e = mk0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f107574d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        mk0 mk0Var = this.f107575e;
        return new ne2.c(context, mk0Var, mk0Var, mk0Var);
    }
}
