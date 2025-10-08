package com.tencent.mm.plugin.finder.profile.widget;

import wq4.h40;

/* loaded from: classes2.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h40 f117693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f117694f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(s1 s1Var, h40 h40Var, String str) {
        super(0);
        this.f117692d = s1Var;
        this.f117693e = h40Var;
        this.f117694f = str;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        s1 s1Var = this.f117692d;
        s00.x0.Ib(x0Var, s1Var.f117849b, this.f117693e, s1Var.f117850c, this.f117694f, null, 16, null);
        return oh5.f0.f319900a;
    }
}
