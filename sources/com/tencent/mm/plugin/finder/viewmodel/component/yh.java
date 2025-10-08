package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class yh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e32.c0 f128394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f128395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f128396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(e32.c0 c0Var, long j16, boolean z16) {
        super(0);
        this.f128394d = c0Var;
        this.f128395e = j16;
        this.f128396f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        e32.c0 c0Var = this.f128394d;
        c0Var.getBulletManager().j(this.f128395e, this.f128396f);
        c0Var.setReuse(false);
        return oh5.f0.f319900a;
    }
}
