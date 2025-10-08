package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class q9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zd2.y6 f110236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(FinderLiveProductRecordView finderLiveProductRecordView, zd2.y6 y6Var) {
        super(2);
        this.f110235d = finderLiveProductRecordView;
        this.f110236e = y6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        zk2 zk2Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).longValue();
        if (zBooleanValue) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.h0 h0Var = (yc2.h0) mVarC;
            zd2.c6 c6Var = (zd2.c6) qb2.nc.f334681a.i(zd2.c6.class);
            yc2.h0.dd(h0Var, 5, (c6Var == null || (zk2Var = c6Var.D) == null) ? 0 : zk2Var.getInteger(1), 0L, 0, 12, null);
            FinderLiveProductRecordView finderLiveProductRecordView = this.f110235d;
            FinderLiveProductRecordView.d(finderLiveProductRecordView, this.f110236e, 4);
            tw4.u7.i(finderLiveProductRecordView.getContext(), finderLiveProductRecordView.getContext().getString(R.string.f47661e70), R.raw.icons_filled_done);
        }
        return oh5.f0.f319900a;
    }
}
