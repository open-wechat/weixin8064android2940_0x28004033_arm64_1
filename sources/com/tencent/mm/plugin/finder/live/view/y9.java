package com.tencent.mm.plugin.finder.live.view;

import wq4.j15;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ zd2.y6 f110416d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveProductRecordView f110417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(zd2.y6 y6Var, FinderLiveProductRecordView finderLiveProductRecordView) {
        super(2);
        this.f110416d = y6Var;
        this.f110417e = finderLiveProductRecordView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jp1 jp1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).longValue();
        if (zBooleanValue) {
            j15 j15Var = new j15();
            j15Var.set(2, Integer.valueOf(nt0.kc.e()));
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            j15Var.set(0, Long.valueOf((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0)));
            zd2.y6 y6Var = this.f110416d;
            y6Var.a(j15Var);
            zd2.d5 d5Var = (zd2.d5) ncVar.i(zd2.d5.class);
            if (d5Var != null) {
                d5Var.A3(y6Var);
            }
            FinderLiveProductRecordView.d(this.f110417e, y6Var, 1000);
        }
        return oh5.f0.f319900a;
    }
}
