package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class o70 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y70 f107691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f107692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cu2 f107693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f107694g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f107695h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o70(y70 y70Var, j11.w0 w0Var, cu2 cu2Var, qd2.m0 m0Var, boolean z16) {
        super(2);
        this.f107691d = y70Var;
        this.f107692e = w0Var;
        this.f107693f = cu2Var;
        this.f107694g = m0Var;
        this.f107695h = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        md2.k4 k4Var = md2.k4.f304092a;
        y70 y70Var = this.f107691d;
        Context context = y70Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.g3(context, false);
        y70.s1(y70Var, this.f107694g, this.f107695h, this.f107692e, this.f107693f);
        return oh5.f0.f319900a;
    }
}
