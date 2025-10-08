package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class z6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f109221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(ViewGroup viewGroup, q7 q7Var) {
        super(0);
        this.f109220d = viewGroup;
        this.f109221e = q7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f109220d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q7 q7Var = this.f109221e;
        return new ba2.k0(context, q7Var.C, q7Var.F);
    }
}
