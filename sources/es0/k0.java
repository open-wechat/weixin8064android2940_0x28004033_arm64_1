package es0;

import j1.d5;
import j1.u2;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f223418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f223419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f223420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f223421g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(d5 d5Var, b1 b1Var, u2 u2Var, d5 d5Var2) {
        super(1);
        this.f223418d = d5Var;
        this.f223419e = b1Var;
        this.f223420f = u2Var;
        this.f223421g = d5Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyRow = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyRow, "$this$LazyRow");
        d5 d5Var = this.f223418d;
        a1.r0.b(LazyRow, z0.h(d5Var).size(), new i0(d5Var), null, q1.i.c(866122223, true, new j0(this.f223419e, d5Var, this.f223420f, this.f223421g)), 4, null);
        return oh5.f0.f319900a;
    }
}
