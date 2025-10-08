package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f110998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(w4 w4Var) {
        super(1);
        this.f110998d = w4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        bh0.a aVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb6 = new StringBuilder("prepare shopping:");
        sb6.append(zBooleanValue);
        sb6.append(",list empty:");
        w4 w4Var = this.f110998d;
        zd2.c6 c6Var = (zd2.c6) w4Var.business(zd2.c6.class);
        sb6.append((c6Var == null || (aVar = c6Var.f443652o) == null) ? null : Boolean.valueOf(aVar.f15864a.isEmpty()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", sb6.toString(), null);
        if (zBooleanValue) {
            uk2.e2 e2Var = uk2.e2.f373655a;
            tb2.e liveRoomData = w4Var.getStore().getLiveRoomData();
            md2.k4 k4Var = md2.k4.f304092a;
            zd2.c6 c6Var2 = (zd2.c6) w4Var.business(zd2.c6.class);
            uk2.e2.d(e2Var, liveRoomData, k4Var.X(c6Var2 != null ? c6Var2.f443651n : null), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
