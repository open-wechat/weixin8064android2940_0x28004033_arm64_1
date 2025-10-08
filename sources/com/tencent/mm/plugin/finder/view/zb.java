package com.tencent.mm.plugin.finder.view;

import wq4.cz1;

/* loaded from: classes3.dex */
public final class zb extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f125423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f125424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dc f125425f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wb f125426g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(qd2.k0 k0Var, FinderLiveShoppingCouponView finderLiveShoppingCouponView, dc dcVar, wb wbVar) {
        super(3);
        this.f125423d = k0Var;
        this.f125424e = finderLiveShoppingCouponView;
        this.f125425f = dcVar;
        this.f125426g = wbVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errString = (String) obj2;
        cz1 cz1Var = (cz1) obj3;
        kotlin.jvm.internal.o.g(errString, "errString");
        StringBuilder sb6 = new StringBuilder("#runCgiFinderLiveReceiveCoupon isSuccess=");
        sb6.append(zBooleanValue);
        sb6.append(" errString=");
        sb6.append(errString);
        sb6.append(" wording=");
        sb6.append(cz1Var != null ? cz1Var.getString(2) : null);
        sb6.append(" coupon_status=");
        sb6.append(cz1Var != null ? Integer.valueOf(cz1Var.getInteger(3)) : null);
        sb6.append(" style=");
        sb6.append(cz1Var != null ? Integer.valueOf(cz1Var.getInteger(5)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeSuccessView", sb6.toString(), null);
        if (zBooleanValue) {
            String string = cz1Var != null ? cz1Var.getString(2) : null;
            int integer = cz1Var != null ? cz1Var.getInteger(3) : 0;
            Integer numValueOf = cz1Var != null ? Integer.valueOf(cz1Var.getInteger(4)) : null;
            int integer2 = cz1Var != null ? cz1Var.getInteger(5) : 0;
            qd2.k0 k0Var = this.f125423d;
            k0Var.j(string, integer, numValueOf, integer2);
            this.f125424e.c(k0Var, false, false);
            di5.l lVar = this.f125425f.f124042s;
            if (lVar != null) {
                lVar.invoke(this.f125426g);
            }
        }
        return oh5.f0.f319900a;
    }
}
