package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class l9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveProductRecordView f110097d;

    /* renamed from: e */
    public final /* synthetic */ zd2.y6 f110098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(FinderLiveProductRecordView finderLiveProductRecordView, zd2.y6 y6Var) {
        super(2);
        this.f110097d = finderLiveProductRecordView;
        this.f110098e = y6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).longValue();
        if (zBooleanValue) {
            zd2.d5 d5Var = (zd2.d5) qb2.nc.f334681a.i(zd2.d5.class);
            if (d5Var != null) {
                d5Var.A3(null);
            }
            FinderLiveProductRecordView.d(this.f110097d, this.f110098e, 0);
        }
        return oh5.f0.f319900a;
    }
}
