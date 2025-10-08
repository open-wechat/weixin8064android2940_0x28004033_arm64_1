package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dz0.a8;
import pp2.i9;
import pp2.y9;
import q90.b5;
import r90.t4;
import wq4.um2;

/* loaded from: classes4.dex */
public class t extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ um2 f159511a;

    /* renamed from: b */
    public final /* synthetic */ u f159512b;

    /* renamed from: c */
    public final /* synthetic */ SnsInfo f159513c;

    /* renamed from: d */
    public final /* synthetic */ TimeLineObject f159514d;

    public t(v vVar, um2 um2Var, u uVar, SnsInfo snsInfo, TimeLineObject timeLineObject) {
        this.f159511a = um2Var;
        this.f159512b = uVar;
        this.f159513c = snsInfo;
        this.f159514d = timeLineObject;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem$1");
        long jHashCode = this.f159513c.getSnsId().hashCode() + view.hashCode();
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem$1");
        return jHashCode;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem$1");
        if (z16) {
            y9 y9Var = (y9) bv4.n0.c(y9.class);
            um2 um2Var = this.f159511a;
            ((wi2.o) y9Var).fa(ah0.v.Y(um2Var.getString(0)), um2Var.getString(8), 37, null, this.f159512b.I0.getContext(), false, null);
            SnsInfo snsInfo = this.f159513c;
            String userName = snsInfo.getUserName();
            ((a8) ((i9) bv4.n0.c(i9.class))).getClass();
            fk2.j0.f230371d.f(3, 1, userName, null, um2Var.getString(0), um2Var.getInteger(29), userName, null, this.f159514d.CreateTime, ((b5) ((t4) bv4.n0.c(t4.class))).ga(snsInfo.getLocalid()));
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.FinderMediaTimeLineItem$1");
    }
}
