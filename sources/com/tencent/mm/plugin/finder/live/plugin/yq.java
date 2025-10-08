package com.tencent.mm.plugin.finder.live.plugin;

import wq4.rh2;

/* loaded from: classes3.dex */
public final class yq extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f109165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(nr nrVar) {
        super(4);
        this.f109165d = nrVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        y62.se seVar;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (iIntValue == 0 && iIntValue2 == 0 && (seVar = (y62.se) this.f109165d.T0(y62.se.class)) != null) {
            seVar.N3("doSendLocationMsg");
        }
        nr.G1(this.f109165d, iIntValue, iIntValue2, "", resp.getString(1), null, 16, null);
        return oh5.f0.f319900a;
    }
}
