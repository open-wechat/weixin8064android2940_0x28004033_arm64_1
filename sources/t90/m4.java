package t90;

import android.database.Cursor;
import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderShareMomentReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dl.uc;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.r50;
import wq4.um2;

/* loaded from: classes4.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderPostStatusEvent f362534d;

    public m4(n4 n4Var, FinderPostStatusEvent finderPostStatusEvent) {
        this.f362534d = finderPostStatusEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        TimeLineObject timeLine;
        r50 r50Var;
        um2 um2Var;
        um2 um2Var2;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener$1");
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("findoutHoldingFeed", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = a2VarIc.f156212d.a("select *,rowid from SnsInfo  where " + com.tencent.mm.plugin.sns.storage.a2.f156205t, null, 2);
        while (cursorA.moveToNext()) {
            SnsInfo snsInfo = new SnsInfo();
            snsInfo.convertFrom(cursorA);
            arrayList.add(snsInfo);
        }
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("findoutHoldingFeed", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SnsInfo snsInfo2 = (SnsInfo) it.next();
            if (snsInfo2 != null && (timeLine = snsInfo2.getTimeLine()) != null && (r50Var = timeLine.ContentObj) != null && (um2Var = r50Var.f408754o) != null) {
                long j16 = um2Var.getLong(9);
                uc ucVar = this.f362534d.f51661g;
                if (j16 == ucVar.f214234a) {
                    if (!ucVar.f214235b || (um2Var2 = ucVar.f214236c) == null) {
                        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                        l0Var.x().f54985g = 1L;
                        l0Var.d();
                        l0Var.S = 0;
                        snsInfo2.cleanPostHolding();
                        snsInfo2.setItemDie();
                    } else {
                        timeLine.ContentObj.f408754o = um2Var2;
                        FinderShareMomentReportStruct finderShareMomentReportStructX = com.tencent.mm.plugin.sns.statistics.l0.f155111l0.x();
                        finderShareMomentReportStructX.f54983e = finderShareMomentReportStructX.b("Feedid", timeLine.ContentObj.f408754o.getString(0), true);
                        snsInfo2.setTimeLine(timeLine);
                        snsInfo2.cleanPostHolding();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18941, "", 5, 1, "", timeLine.ContentObj.f408754o.getString(0));
                    }
                    com.tencent.mm.plugin.sns.model.l4.ic().s4(snsInfo2);
                    com.tencent.mm.plugin.sns.model.l4.Vc().d();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.listener.FinderPostFinishListener$1");
    }
}
