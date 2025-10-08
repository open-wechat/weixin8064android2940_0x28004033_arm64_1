package com.tencent.mm.plugin.finder.live.plugin;

import wq4.rh2;

/* loaded from: classes3.dex */
public final class yp extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f109164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(nr nrVar) {
        super(4);
        this.f109164d = nrVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        y62.se seVar;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        nr nrVar = this.f109164d;
        if (iIntValue == 0 && iIntValue2 == 0 && (seVar = (y62.se) nrVar.T0(y62.se.class)) != null) {
            seVar.N3("doSendLocationMsg");
        }
        String string = resp.getString(1);
        xp xpVar = new xp(nrVar);
        nrVar.getClass();
        ah0.v.V(new wp(iIntValue, iIntValue2, nrVar, "", string, xpVar));
        return oh5.f0.f319900a;
    }
}
