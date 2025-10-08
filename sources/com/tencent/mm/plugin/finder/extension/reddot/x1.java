package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes2.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f100203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g32.r2 f100204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f100205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ra f100206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(long j16, g32.r2 r2Var, int i16, ra raVar) {
        super(0);
        this.f100203d = j16;
        this.f100204e = r2Var;
        this.f100205f = i16;
        this.f100206g = raVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("redDotFeedId = ");
        sb6.append(ah0.v.t(this.f100203d));
        sb6.append(", requestFeedId=");
        g32.r2 r2Var = this.f100204e;
        sb6.append(ah0.v.t(r2Var.getLong(12)));
        sb6.append(", tabType = ");
        sb6.append(this.f100205f);
        sb6.append(", findPageRedDotTipsId = ");
        sb6.append(this.f100206g.field_tipsId);
        sb6.append(", requestRedDotTipsId = ");
        sb6.append(r2Var.f235666e);
        return sb6.toString();
    }
}
