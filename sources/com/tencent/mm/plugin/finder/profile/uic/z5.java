package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f117549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(a6 a6Var) {
        super(0);
        this.f117549d = a6Var;
    }

    @Override // di5.a
    public Object invoke() {
        a6 a6Var = this.f117549d;
        return Boolean.valueOf(a6Var.getFragment() != null || j45.t.c(a6Var.getIntent()));
    }
}
