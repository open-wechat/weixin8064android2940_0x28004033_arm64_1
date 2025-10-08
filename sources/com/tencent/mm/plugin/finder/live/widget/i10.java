package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class i10 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f112043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f112044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f112045f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i10(k20 k20Var, String str, int i16) {
        super(2);
        this.f112043d = k20Var;
        this.f112044e = str;
        this.f112045f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "getRewardWishList wecoinBalance: " + jLongValue, null);
        k20 k20Var = this.f112043d;
        ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).t5(jLongValue);
        k20.m(this.f112044e, k20Var, this.f112045f);
        return oh5.f0.f319900a;
    }
}
