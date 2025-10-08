package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.ReportDelGameMsgEvent;
import com.tencent.mm.plugin.sns.model.k6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.p6;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.p1;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.lr;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.zp;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.LinkedList;
import rg0.j1;
import vr.v1;
import wq4.d8;
import wq4.q84;
import wq4.r50;
import wq4.um2;

/* loaded from: classes4.dex */
public class w implements t1 {

    /* renamed from: a */
    public final /* synthetic */ View f159853a;

    /* renamed from: b */
    public final /* synthetic */ x f159854b;

    public w(x xVar, View view) {
        this.f159854b = xVar;
        this.f159853a = view;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        boolean z17;
        boolean z18;
        r50 r50Var;
        um2 um2Var;
        r50 r50Var2;
        um2 um2Var2;
        r50 r50Var3;
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
        View view = this.f159853a;
        if (!(view.getTag() instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
            return;
        }
        String str2 = (String) view.getTag();
        m2.j("MicroMsg.TimelineClickListener", "onItemDelClick:" + str2, null);
        SnsInfo snsInfoJ1 = l4.ic().J1(str2);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
            return;
        }
        boolean zIsDieItem = snsInfoJ1.isDieItem();
        x xVar = this.f159854b;
        if (zIsDieItem) {
            m2.j("MicroMsg.TimelineClickListener", "dead item", null);
            l4.ic().S0(snsInfoJ1.localid);
            zp zpVarL = i.l(xVar.f159856d);
            i iVar = xVar.f159856d;
            if (zpVarL != null) {
                lr lrVar = (lr) i.l(iVar);
                lrVar.getClass();
                SnsMethodCalculate.markStartTimeMs("onPostError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$49");
                lrVar.f159869a.K6().f(c14.i.class);
                SnsMethodCalculate.markEndTimeMs("onPostError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$49");
            }
            if (i.o(iVar) == 0) {
                tv0.w.d(739);
            } else {
                tv0.w.c(739);
            }
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isDieItem();
            if (snsInfoJ1.getTypeFlag() == 21) {
                uw3.h.a().d();
            }
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
            return;
        }
        p6 p6Var = p6.f154818a;
        SnsMethodCalculate.markStartTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
        LinkedList linkedList = (timeLine == null || (r50Var3 = timeLine.ContentObj) == null) ? null : r50Var3.f408750h;
        if (linkedList == null || linkedList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
            z17 = false;
        } else {
            z17 = ((q84) linkedList.get(0)).f408100e == 8;
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        }
        if (z17) {
            m2.j("MicroMsg.TimelineClickListener", "delete video is fake video", null);
            l4.ic().S0(snsInfoJ1.localid);
            if (x8.H1(snsInfoJ1.getCreateTime()) < k6.f154599k) {
                l4.yc().d(snsInfoJ1);
            }
            xVar.f159856d.C();
            p6Var.a(snsInfoJ1.localid, snsInfoJ1.getCreateTime());
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
            return;
        }
        if (snsInfoJ1.isInValid()) {
            lp1.g.f299044a.j("SnsPublishProcess", "opresult_", 5, jp1.u.f281696d);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.d(snsInfoJ1.localid + "");
            ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).ga(16, snsInfoJ1.localid + "", null);
            StringBuilder sb6 = new StringBuilder("cancel item ");
            sb6.append(snsInfoJ1.getLocalid());
            m2.j("MicroMsg.TimelineClickListener", sb6.toString(), null);
            l4.Vc().c(snsInfoJ1);
            TimeLineObject timeLine2 = snsInfoJ1.getTimeLine();
            z18 = (timeLine2 == null || (r50Var2 = timeLine2.ContentObj) == null || (um2Var2 = r50Var2.f408754o) == null || um2Var2.getLong(9) == 0) ? false : true;
            if (x8.H1(snsInfoJ1.getCreateTime()) < k6.f154599k && !z18) {
                l4.yc().d(snsInfoJ1);
            }
            xVar.f159856d.C();
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
            return;
        }
        m2.j("MicroMsg.TimelineClickListener", "delete by server", null);
        String snsId = snsInfoJ1.getSnsId();
        l4.Hb().c(r2.n(snsId));
        j1.i();
        j1.n().f345592b.g(new q2(r2.n(snsId), 1));
        TimeLineObject timeLine3 = snsInfoJ1.getTimeLine();
        z18 = (timeLine3 == null || (r50Var = timeLine3.ContentObj) == null || (um2Var = r50Var.f408754o) == null || um2Var.getLong(9) == 0) ? false : true;
        if (x8.H1(snsInfoJ1.getCreateTime()) < k6.f154599k && !z18) {
            l4.yc().d(snsInfoJ1);
        }
        l4.ic().delete(r2.n(snsId));
        l4.Qb().x0(r2.n(snsId));
        p1.a(r2.n(snsId));
        xVar.f159856d.C();
        if (timeLine3 != null) {
            d8 d8Var = timeLine3.AppInfo;
            String str3 = d8Var != null ? d8Var.f397209d : null;
            if (!x8.K0(str3) && ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).ga(str3)) {
                ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(str3, false);
                ReportDelGameMsgEvent reportDelGameMsgEvent = new ReportDelGameMsgEvent();
                reportDelGameMsgEvent.f52031g.getClass();
                reportDelGameMsgEvent.e();
            }
        }
        if (i.o(xVar.f159856d) == 0) {
            tv0.w.d(739);
        } else {
            tv0.w.c(739);
        }
        pw3.x0.V(snsInfoJ1);
        snsInfoJ1.isDieItem();
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20$2");
    }
}
