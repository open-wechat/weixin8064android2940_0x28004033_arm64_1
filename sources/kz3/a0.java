package kz3;

import android.view.View;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.ReportDelGameMsgEvent;
import com.tencent.mm.plugin.sns.model.k6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.p6;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.p1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.LinkedList;
import vr.v1;
import wq4.d8;
import wq4.q84;
import wq4.r50;
import wq4.um2;

/* loaded from: classes4.dex */
public final class a0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nz3.p f294679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f294680b;

    public a0(nz3.p pVar, c0 c0Var) {
        this.f294679a = pVar;
        this.f294680b = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        boolean z17;
        r50 r50Var;
        um2 um2Var;
        r50 r50Var2;
        um2 um2Var2;
        r50 r50Var3;
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick$click$1");
        nz3.p pVar = this.f294679a;
        m2.j("MicroMsg.Improve.DeleteClick", "onItemDelClick:" + pVar.c1() + ", snsId:" + pVar.G0(), null);
        if (pVar.isDieItem()) {
            m2.j("MicroMsg.Improve.DeleteClick", "dead item", null);
            tv0.w.d(739);
            pVar.f1();
            pVar.isDieItem();
            if (pVar.getType() == 21) {
                uw3.h.a().d();
            }
            this.f294680b.n(pVar.Z0(), pVar.G0(), pVar.getCreateTime());
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick$click$1");
            return;
        }
        TimeLineObject timeLineObjectM1 = pVar.m1();
        SnsMethodCalculate.markStartTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        LinkedList linkedList = (timeLineObjectM1 == null || (r50Var3 = timeLineObjectM1.ContentObj) == null) ? null : r50Var3.f408750h;
        boolean z18 = false;
        if (linkedList == null || linkedList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
            z17 = false;
        } else {
            z17 = ((q84) linkedList.get(0)).f408100e == 8;
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        }
        if (z17) {
            m2.j("MicroMsg.Improve.DeleteClick", "delete video is fake video", null);
            l4.ic().S0((int) pVar.Z0());
            if (x8.H1(pVar.getCreateTime()) < k6.f154599k) {
                l4.yc().d(pVar.g1());
            }
            p6.f154818a.a((int) pVar.Z0(), pVar.getCreateTime());
            this.f294680b.n(pVar.Z0(), pVar.G0(), pVar.getCreateTime());
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick$click$1");
            return;
        }
        if (pVar.isInValid()) {
            lp1.g.f299044a.j("SnsPublishProcess", "opresult_", 5, jp1.u.f281696d);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.d(pVar.Z0() + "");
            ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).ga(16, String.valueOf(pVar.Z0()), null);
            l4.Vc().c(pVar.g1());
            TimeLineObject timeLineObjectM12 = pVar.m1();
            if (timeLineObjectM12 != null && (r50Var2 = timeLineObjectM12.ContentObj) != null && (um2Var2 = r50Var2.f408754o) != null && um2Var2.getLong(9) != 0) {
                z18 = true;
            }
            if (x8.H1(pVar.getCreateTime()) < k6.f154599k && !z18) {
                l4.yc().d(pVar.g1());
            }
            this.f294680b.n(pVar.Z0(), pVar.G0(), pVar.getCreateTime());
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick$click$1");
            return;
        }
        qz3.g gVar = qz3.g.f341232a;
        c0 c0Var = this.f294680b;
        c0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getHolder", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        c75.s0 s0Var = c0Var.f294710d;
        SnsMethodCalculate.markEndTimeMs("getHolder", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        View view = s0Var != null ? s0Var.itemView : null;
        SnsMethodCalculate.markStartTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        gVar.a(view, 0);
        SnsMethodCalculate.markEndTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        m2.j("MicroMsg.Improve.DeleteClick", "delete by server", null);
        l4.Hb().c(pVar.G0());
        rg0.j1.n().f345592b.g(new q2(pVar.G0(), 1));
        TimeLineObject timeLineObjectM13 = pVar.m1();
        boolean z19 = (timeLineObjectM13 == null || (r50Var = timeLineObjectM13.ContentObj) == null || (um2Var = r50Var.f408754o) == null || um2Var.getLong(9) == 0) ? false : true;
        if (x8.H1(pVar.getCreateTime()) < k6.f154599k && !z19) {
            l4.yc().d(pVar.g1());
        }
        l4.Qb().x0(pVar.G0());
        p1.a(pVar.G0());
        if (timeLineObjectM13 != null) {
            d8 d8Var = timeLineObjectM13.AppInfo;
            String str2 = d8Var != null ? d8Var.f397209d : null;
            if (!x8.K0(str2) && ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).ga(str2)) {
                ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(str2, false);
                ReportDelGameMsgEvent reportDelGameMsgEvent = new ReportDelGameMsgEvent();
                reportDelGameMsgEvent.f52031g.getClass();
                reportDelGameMsgEvent.e();
            }
        }
        this.f294680b.n(pVar.Z0(), pVar.G0(), pVar.getCreateTime());
        tv0.w.d(739);
        pVar.f1();
        pVar.isDieItem();
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveDeleteClick$click$1");
    }
}
