package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class xj0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f109015d;

    /* renamed from: e */
    public final /* synthetic */ mk0 f109016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj0(ViewGroup viewGroup, mk0 mk0Var) {
        super(0);
        this.f109015d = viewGroup;
        this.f109016e = mk0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f109015d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        mk0 mk0Var = this.f109016e;
        return new ne2.p(context, mk0Var, mk0Var, mk0Var, mk0Var.R0());
    }
}
