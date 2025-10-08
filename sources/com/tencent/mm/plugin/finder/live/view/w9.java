package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class w9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zd2.y6 f110363e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(FinderLiveProductRecordView finderLiveProductRecordView, zd2.y6 y6Var) {
        super(2);
        this.f110362d = finderLiveProductRecordView;
        this.f110363e = y6Var;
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
            FinderLiveProductRecordView finderLiveProductRecordView = this.f110362d;
            FinderLiveProductRecordView.d(finderLiveProductRecordView, this.f110363e, 0);
            zd2.y6 y6Var = finderLiveProductRecordView.f109705h;
            if (y6Var != null) {
                FinderLiveProductRecordView.c(finderLiveProductRecordView, 105, y6Var, new v9(y6Var, finderLiveProductRecordView));
            }
        }
        return oh5.f0.f319900a;
    }
}
