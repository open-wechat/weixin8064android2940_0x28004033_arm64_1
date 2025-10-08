package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f141277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f141278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, boolean z16) {
        super(0);
        this.f141277d = s0Var;
        this.f141278e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0Var = this.f141277d;
        s0Var.g();
        if (this.f141278e) {
            com.tencent.mm.app.x.INSTANCE.b(s0Var.f141322s);
        }
        return oh5.f0.f319900a;
    }
}
