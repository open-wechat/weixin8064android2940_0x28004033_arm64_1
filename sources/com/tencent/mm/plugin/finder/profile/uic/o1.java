package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f117185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(x1 x1Var) {
        super(0);
        this.f117185d = x1Var;
    }

    @Override // di5.a
    public Object invoke() {
        x1 x1Var = this.f117185d;
        return new com.tencent.mm.plugin.finder.profile.d(x1Var.getContext(), 6, x1Var.isSelfFlag());
    }
}
