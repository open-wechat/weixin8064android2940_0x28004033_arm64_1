package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f105936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f105937e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(ViewGroup viewGroup, q7 q7Var) {
        super(0);
        this.f105936d = viewGroup;
        this.f105937e = q7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f105936d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q7 q7Var = this.f105937e;
        return new ba2.g0(context, q7Var.C, q7Var.F);
    }
}
