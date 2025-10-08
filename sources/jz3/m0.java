package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dz0.a8;
import nt0.kc;
import pp2.i9;
import pp2.k4;
import pp2.y9;
import q90.b5;
import r90.t4;
import wq4.um2;

/* loaded from: classes4.dex */
public final class m0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f285041a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ um2 f285042b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nz3.p f285043c;

    public m0(n0 n0Var, um2 um2Var, nz3.p pVar) {
        this.f285041a = n0Var;
        this.f285042b = um2Var;
        this.f285043c = pVar;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$viewExposeReport$1");
        kotlin.jvm.internal.o.g(view, "view");
        long jHashCode = Long.hashCode(this.f285043c.G0()) + view.hashCode();
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$viewExposeReport$1");
        return jHashCode;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String strC1;
        nz3.p pVarK;
        nz3.p pVarK2;
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$viewExposeReport$1");
        kotlin.jvm.internal.o.g(view, "view");
        strC1 = "";
        nz3.p pVar = this.f285043c;
        um2 um2Var = this.f285042b;
        n0 n0Var = this.f285041a;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$isVideoPlayStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            boolean z17 = n0Var.f285063y1;
            SnsMethodCalculate.markEndTimeMs("access$isVideoPlayStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            if (!z17) {
                SnsMethodCalculate.markStartTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0Var.C1 = 0L;
                SnsMethodCalculate.markEndTimeMs("access$setStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0.Z(n0Var, 0L);
                SnsMethodCalculate.markStartTimeMs("access$setClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0Var.A1 = 0L;
                SnsMethodCalculate.markEndTimeMs("access$setClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                long jC = kc.c();
                SnsMethodCalculate.markStartTimeMs("access$setBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0Var.f285064z1 = jC;
                SnsMethodCalculate.markEndTimeMs("access$setBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            }
            SnsMethodCalculate.markStartTimeMs("access$setExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var.f285062x1 = true;
            SnsMethodCalculate.markEndTimeMs("access$setExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            ((wi2.o) ((y9) bv4.n0.c(y9.class))).fa(ah0.v.Y(um2Var.getString(0)), um2Var.getString(8), 37, null, n0Var.getContext(), false, null);
            String userName = pVar.getUserName();
            pz3.a data = n0Var.getData();
            TimeLineObject timeLineObjectM1 = (data == null || (pVarK2 = data.k()) == null) ? null : pVarK2.m1();
            ((a8) ((i9) bv4.n0.c(i9.class))).getClass();
            fk2.j0 j0Var = fk2.j0.f230371d;
            kotlin.jvm.internal.o.d(userName);
            String string = um2Var.getString(0);
            String str = string == null ? "" : string;
            int integer = um2Var.getInteger(29);
            long j18 = timeLineObjectM1 != null ? timeLineObjectM1.CreateTime : 0L;
            t4 t4Var = (t4) bv4.n0.c(t4.class);
            pz3.a data2 = n0Var.getData();
            if (data2 != null && (pVarK = data2.k()) != null) {
                strC1 = pVarK.c1();
            }
            String strGa = ((b5) t4Var).ga(strC1);
            kotlin.jvm.internal.o.f(strGa, "getSnsPublishId(...)");
            j0Var.f(3, 1, userName, null, str, integer, userName, null, j18, strGa);
        } else {
            StringBuilder sb6 = new StringBuilder("expose end ");
            k4 k4VarV = n0.V(n0Var);
            sb6.append(k4VarV != null ? Boolean.valueOf(k4VarV.isPlaying()) : null);
            n0Var.x("MicroMsg.Improve.FinderMediaTimelineItem", sb6.toString());
            SnsMethodCalculate.markStartTimeMs("access$setExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var.f285062x1 = false;
            SnsMethodCalculate.markEndTimeMs("access$setExposeStart$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            if (n0.V(n0Var) != null) {
                SnsMethodCalculate.markStartTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                long j19 = n0Var.C1;
                SnsMethodCalculate.markEndTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                if (j19 != 0) {
                    SnsMethodCalculate.markStartTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                    long j26 = n0Var.B1;
                    SnsMethodCalculate.markEndTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                    long jC2 = kc.c();
                    SnsMethodCalculate.markStartTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                    long j27 = n0Var.C1;
                    SnsMethodCalculate.markEndTimeMs("access$getStartPlayMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                    n0.Z(n0Var, j26 + (jC2 - j27));
                }
            }
            long jC3 = kc.c();
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[11];
            lVarArr[0] = new oh5.l("view_id", "sns_finder_feed_card");
            lVarArr[1] = new oh5.l("enter_publishid", n0.W(n0Var));
            String string2 = um2Var.getString(0);
            lVarArr[2] = new oh5.l("feed_id", string2 != null ? string2 : "");
            lVarArr[3] = new oh5.l("source_username", pVar.getUserName());
            lVarArr[4] = new oh5.l("source_commentscene", Integer.valueOf(um2Var.getInteger(29)));
            lVarArr[5] = new oh5.l("share_username", pVar.getUserName());
            SnsMethodCalculate.markStartTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            long j28 = n0Var.B1;
            SnsMethodCalculate.markEndTimeMs("access$getPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            lVarArr[6] = new oh5.l("play_time", Long.valueOf(j28));
            SnsMethodCalculate.markStartTimeMs("access$getBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            long j29 = n0Var.f285064z1;
            SnsMethodCalculate.markEndTimeMs("access$getBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            lVarArr[7] = new oh5.l("expose_time_ms", Long.valueOf(jC3 - j29));
            SnsMethodCalculate.markStartTimeMs("access$getClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            long j36 = n0Var.A1;
            SnsMethodCalculate.markEndTimeMs("access$getClickTimeStampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            lVarArr[8] = new oh5.l("click_timestamp", Long.valueOf(j36));
            SnsMethodCalculate.markStartTimeMs("access$getBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            long j37 = n0Var.f285064z1;
            SnsMethodCalculate.markEndTimeMs("access$getBeginTimestampMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            lVarArr[9] = new oh5.l("begin_timestamp", Long.valueOf(j37));
            lVarArr[10] = new oh5.l("end_timestamp", Long.valueOf(jC3));
            ((kq1.a) vVar).hc("view_unexp", view, ph5.c1.j(lVarArr), 25496);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$viewExposeReport$1");
    }
}
