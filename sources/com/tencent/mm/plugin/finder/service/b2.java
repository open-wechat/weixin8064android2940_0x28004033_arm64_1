package com.tencent.mm.plugin.finder.service;

import dz0.w6;

/* loaded from: classes2.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f118568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var) {
        super(0);
        this.f118568d = c2Var;
    }

    @Override // di5.a
    public Object invoke() {
        z1 z1Var = new z1(((w6) bv4.n0.c(w6.class)).Qd());
        z1Var.f221748f.add(new a2(this.f118568d));
        return z1Var;
    }
}
