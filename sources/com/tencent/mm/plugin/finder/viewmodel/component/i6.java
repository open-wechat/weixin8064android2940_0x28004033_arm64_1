package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f126616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f126617f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f126618g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(FinderBulletUIC finderBulletUIC, String str, int i16, long j16) {
        super(0);
        this.f126615d = finderBulletUIC;
        this.f126616e = str;
        this.f126617f = i16;
        this.f126618g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        e32.l0 bulletManager;
        FinderBulletUIC finderBulletUIC = this.f126615d;
        e32.c0 c0Var = finderBulletUIC.f125472r;
        if (c0Var != null && (bulletManager = c0Var.getBulletManager()) != null) {
            e32.l0.i(bulletManager, this.f126616e, finderBulletUIC.O3(), this.f126617f, 0L, this.f126618g, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
