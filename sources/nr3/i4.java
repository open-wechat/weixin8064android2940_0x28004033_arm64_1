package nr3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.List;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class i4 {

    /* renamed from: a, reason: collision with root package name */
    public static final i4 f313689a = new i4();

    public static au3.x c(i4 i4Var, SnsInfo snsInfo, int i16, com.tencent.mm.plugin.sns.ui.listener.i iVar, View view, List list, List list2, au3.w wVar, au3.u uVar, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("createAdLandingPageJumpAnimInfo$default", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        View view2 = (i17 & 8) != 0 ? null : view;
        List list3 = (i17 & 16) != 0 ? null : list;
        List list4 = (i17 & 32) != 0 ? null : list2;
        au3.w wVar2 = (i17 & 64) != 0 ? null : wVar;
        au3.u uVar2 = (i17 & 128) != 0 ? null : uVar;
        i4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("createAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        e4 e4Var = new e4(snsInfo, i16, view2, list3, list4, wVar2, iVar, uVar2);
        SnsMethodCalculate.markEndTimeMs("createAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        SnsMethodCalculate.markEndTimeMs("createAdLandingPageJumpAnimInfo$default", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        return e4Var;
    }

    public final void a(View v16, String str, TimeLineObject timeLineObject, com.tencent.mm.plugin.sns.model.k4 k4Var, int i16, mt3.a1 a1Var, au3.n nVar, boolean z16) {
        r50 r50Var;
        com.tencent.mm.plugin.sns.statistics.o oVarA;
        SnsMethodCalculate.markStartTimeMs("clickAdAction", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        kotlin.jvm.internal.o.g(v16, "v");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("ClickActionHelper", "onsight click but info is null localid %s", str);
            SnsMethodCalculate.markEndTimeMs("clickAdAction", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        if (k4Var != null && (oVarA = k4Var.a()) != null) {
            oVarA.v(snsInfoJ1);
        }
        if (snsInfoJ1.field_type == 18) {
            lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
            String strT0 = pw3.x0.t0(snsInfoJ1.field_snsId);
            kotlin.jvm.internal.o.f(strT0, "longToString(...)");
            ((gr1.f) xVar).ga(12076, "ClickStreamVideoCount", strT0);
            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ma(12076, "BrowseForwardAdLongVideoTime");
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        String userName = snsInfoJ1.getUserName();
        kotlin.jvm.internal.o.f(userName, "getUserName(...)");
        String snsId = snsInfoJ1.getSnsId();
        kotlin.jvm.internal.o.f(snsId, "getSnsId(...)");
        int typeFlag = snsInfoJ1.getTypeFlag();
        SnsMethodCalculate.markStartTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        nf0.i.d(userName, snsId, typeFlag);
        SnsMethodCalculate.markEndTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
        boolean zIsAd = snsInfoJ1.isAd();
        if (((timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? null : r50Var.f408750h) == null || timeLineObject.ContentObj.f408750h.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("ClickActionHelper", "the obj.ContentObj.MediaObjList is null", null);
            SnsMethodCalculate.markEndTimeMs("clickAdAction", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
            return;
        }
        boolean z17 = false;
        q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
        if (z16) {
            if (zIsAd && !com.tencent.mm.plugin.sns.model.l4.Na().D(q84Var)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1910, 3);
            }
            if (snsInfoJ1.isAd() && snsInfoJ1.getAdXml().isLandingPagesAd() && mx3.z0.u(snsInfoJ1.getAdSnsInfo().field_adxml)) {
                z17 = true;
            }
            if (!z17 && zIsAd && com.tencent.mm.plugin.sns.model.l4.Na().F(q84Var)) {
                com.tencent.mm.plugin.sns.model.l4.Na().r0(q84Var);
                if (zIsAd) {
                    mt3.s1.a(mt3.o1.Sight, mt3.n1.PlayIcon, snsInfoJ1, i16);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1910, 6);
            }
            if (i16 == 0) {
                tv0.w.d(717);
            } else {
                tv0.w.c(717);
            }
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isAd();
            snsInfoJ1.getUxinfo();
            String str2 = q84Var.f408099d;
            if (i16 == 0) {
                tv0.w.d(745);
            } else {
                tv0.w.c(745);
            }
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isAd();
            if (zIsAd && (!snsInfoJ1.getAdXml().isLandingPagesAd() || !mx3.z0.u(snsInfoJ1.getAdSnsInfo().field_adxml))) {
                mt3.s1.a(mt3.o1.Sight, mt3.n1.EnterFullScreen, snsInfoJ1, i16);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 3);
        }
        if (i16 == 2) {
            snsInfoJ1.getAtAdInfo();
        } else {
            snsInfoJ1.getAdInfo();
        }
        if (nVar != null) {
            nVar.k(v16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("ClickActionHelper", "click cannot jump\uff01\uff01\uff01", null);
        }
        SnsMethodCalculate.markEndTimeMs("clickAdAction", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(android.view.View r24, android.app.Activity r25, com.tencent.mm.plugin.sns.storage.SnsInfo r26, int r27, com.tencent.mm.plugin.sns.storage.ADXml r28, mt3.a1 r29, zt3.d r30) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.i4.b(android.view.View, android.app.Activity, com.tencent.mm.plugin.sns.storage.SnsInfo, int, com.tencent.mm.plugin.sns.storage.ADXml, mt3.a1, zt3.d):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151 A[EDGE_INSN: B:83:0x0151->B:74:0x0151 BREAK  A[LOOP:1: B:47:0x00dc->B:73:0x014a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.view.View r18, com.tencent.mm.plugin.sns.storage.SnsInfo r19, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r20, int r21) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.i4.d(android.view.View, com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo, int):void");
    }
}
