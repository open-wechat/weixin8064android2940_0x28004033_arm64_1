package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class qk extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(rk rkVar) {
        super(2);
        this.f107997d = rkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        rk rkVar = this.f107997d;
        if (jLongValue2 != rkVar.I) {
            com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "updateWecoinBalance: requestId not match, requestId:" + jLongValue2 + ", wecoinBalanceRequestId:" + rkVar.I, null);
        } else {
            ah0.v.V(new fk(rkVar, jLongValue));
        }
        return oh5.f0.f319900a;
    }
}
