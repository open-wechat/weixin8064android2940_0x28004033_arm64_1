package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class yj0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mk0 f109151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj0(mk0 mk0Var) {
        super(2);
        this.f109151d = mk0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "getRewardWishList wecoinBalance: " + jLongValue, null);
        ((zd2.v0) this.f109151d.P0(zd2.v0.class)).t5(jLongValue);
        return oh5.f0.f319900a;
    }
}
