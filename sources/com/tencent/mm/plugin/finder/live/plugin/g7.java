package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f106716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(ViewGroup viewGroup, q7 q7Var) {
        super(0);
        this.f106715d = viewGroup;
        this.f106716e = q7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f106715d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q7 q7Var = this.f106716e;
        return new ya2.h(context, q7Var.S0(), q7Var.F, q7Var.C);
    }
}
