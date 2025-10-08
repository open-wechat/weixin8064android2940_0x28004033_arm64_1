package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f107792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(q7 q7Var, ViewGroup viewGroup) {
        super(0);
        this.f107792d = q7Var;
        this.f107793e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        q7 q7Var = this.f107792d;
        if (!((zd2.x0) q7Var.P0(zd2.x0.class)).S3()) {
            return null;
        }
        Context context = this.f107793e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ya2.y(context, q7Var.S0(), q7Var.F, q7Var.C);
    }
}
