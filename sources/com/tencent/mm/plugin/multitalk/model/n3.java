package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f141251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f141252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(p3 p3Var, b3 b3Var) {
        super(0);
        this.f141251d = p3Var;
        this.f141252e = b3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        b3 b3Var = this.f141252e;
        e0 e0Var = new e0(b3Var.f141089c);
        e0Var.f141131u = new m3(b3Var);
        int i17 = e0Var.f141129s;
        if (i17 != 0 && (i16 = e0Var.f141130t) != 0) {
            b3Var.f141093g = i17;
            b3Var.f141094h = i16;
        }
        this.f141251d.f141272g = e0Var;
        return oh5.f0.f319900a;
    }
}
