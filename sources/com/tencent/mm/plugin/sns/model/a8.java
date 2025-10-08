package com.tencent.mm.plugin.sns.model;

import android.database.Cursor;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dl.uz;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.j14;
import wq4.ky5;
import wq4.q84;
import wq4.r50;
import wq4.r84;

/* loaded from: classes4.dex */
public class a8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x7 f154268d;

    public a8(x7 x7Var) {
        this.f154268d = x7Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsInfo snsInfo;
        boolean z16;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
        Object[] objArr = null;
        if (l4.Fd()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "is invalid to getSnsInfoStorage", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
            return;
        }
        String str = "com.tencent.mm.plugin.sns.model.UploadManager";
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.UploadManager");
        x7 x7Var = this.f154268d;
        x7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkTLE", "com.tencent.mm.plugin.sns.model.UploadManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "checkTLE: ", null);
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = l4.ic();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getAllUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorJ = a2VarIc.f156212d.j("select *,rowid from SnsInfo  where " + com.tencent.mm.plugin.sns.storage.a2.f156204s + " order by SnsInfo.rowid asc ", null);
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            SnsMethodCalculate.markEndTimeMs("getAllUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            cursorJ = null;
        } else {
            cursorJ.moveToFirst();
            SnsMethodCalculate.markEndTimeMs("getAllUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        SnsInfo snsInfo2 = new SnsInfo();
        if (cursorJ == null) {
            SnsMethodCalculate.markEndTimeMs("checkTLE", "com.tencent.mm.plugin.sns.model.UploadManager");
        } else {
            cursorJ.moveToFirst();
            while (true) {
                snsInfo2.convertFrom(cursorJ);
                try {
                    r84 r84Var = (r84) new r84().parseFrom(snsInfo2.getPostBuf());
                    String str2 = str;
                    if (snsInfo2.isTimeLimit(r84Var.f408862n, r84Var.f408863o)) {
                        str = str2;
                        SnsMethodCalculate.markStartTimeMs("cleanUploadAndPost", str);
                        for (Iterator it = r84Var.f408859h.iterator(); it.hasNext(); it = it) {
                            l4.Hb().C(((j14) it.next()).f402033d);
                        }
                        SnsMethodCalculate.markEndTimeMs("cleanUploadAndPost", str);
                        x7Var.m(snsInfo2, 6, "snsinfo is tle");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "checkTLE snsinfo localId it time limit " + snsInfo2.getLocalid() + " is die ", null);
                    } else {
                        str = str2;
                    }
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "startPost parseFrom MediaPostInfo Exception", objArr);
                    x7Var.m(snsInfo2, 2, "MediaPostInfo parser error");
                }
                if (!cursorJ.moveToNext()) {
                    break;
                } else {
                    objArr = null;
                }
            }
            cursorJ.close();
            SnsMethodCalculate.markEndTimeMs("checkTLE", str);
        }
        SnsMethodCalculate.markEndTimeMs("access$100", str);
        if (l4.Fd()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "is invalid after checkTLE", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
            return;
        }
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc2 = l4.ic();
        a2VarIc2.getClass();
        SnsMethodCalculate.markStartTimeMs("getLastUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsInfo snsInfo3 = new SnsInfo();
        Cursor cursorA = a2VarIc2.f156212d.a("select *,rowid from SnsInfo  where " + com.tencent.mm.plugin.sns.storage.a2.f156204s + " order by SnsInfo.rowid asc ", null, 2);
        if (cursorA.moveToFirst()) {
            snsInfo3.convertFrom(cursorA);
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("getLastUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            snsInfo = snsInfo3;
        } else {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("getLastUpload", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            snsInfo = null;
        }
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "All has post", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
            return;
        }
        if (l4.Hb().r(snsInfo.localid)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "checking isPosting " + snsInfo.localid, null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        TimeLineObject timeLine = snsInfo.getTimeLine();
        LinkedList linkedList = (timeLine == null || (r50Var = timeLine.ContentObj) == null) ? null : r50Var.f408750h;
        if (linkedList == null || linkedList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
            z16 = false;
        } else {
            z16 = ((q84) linkedList.get(0)).f408100e == 8;
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "checking startPost " + snsInfo.getLocalid(), null);
            SnsMethodCalculate.markStartTimeMs("access$200", str);
            boolean z17 = x7Var.f155014c;
            SnsMethodCalculate.markEndTimeMs("access$200", str);
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("access$202", str);
                x7Var.f155014c = false;
                SnsMethodCalculate.markEndTimeMs("access$202", str);
                SnsMethodCalculate.markStartTimeMs("access$300", str);
                x7Var.getClass();
                SnsMethodCalculate.markStartTimeMs("sdkReportShare", str);
                UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
                long j16 = snsInfo.localid;
                uz uzVar = updateForwardMsgIdEvent.f52257g;
                uzVar.f214304a = j16;
                uzVar.f214305b = 1;
                uzVar.f214306c = snsInfo.getUserName();
                updateForwardMsgIdEvent.e();
                SnsMethodCalculate.markEndTimeMs("sdkReportShare", str);
                SnsMethodCalculate.markEndTimeMs("access$300", str);
            }
            x7.a(x7Var, snsInfo);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "feed is fake video " + snsInfo.localid, null);
        int createTime = snsInfo.getCreateTime();
        a8$$a a8__a = new a8$$a(this, snsInfo);
        SnsMethodCalculate.markStartTimeMs("checkFakeVideoIsError", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        int i16 = snsInfo.localid;
        boolean z18 = snsInfo.getTimeLine().videoTemplate != null;
        StringBuilder sb6 = new StringBuilder("checkFakeVideoIsError >> localId: ");
        sb6.append(i16);
        sb6.append(", isTemplateVideo:");
        sb6.append(z18);
        sb6.append(", templateId:");
        ky5 ky5Var = snsInfo.getTimeLine().videoTemplate;
        sb6.append(ky5Var != null ? ky5Var.f403605e : null);
        sb6.append(", createTime: ");
        sb6.append(createTime);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", sb6.toString(), null);
        o6 o6Var = new o6(a8__a, i16, createTime, z18);
        SnsMethodCalculate.markStartTimeMs("getBackgroundVideoBasicInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        if (z18) {
            js0.g8 g8Var = (js0.g8) ((zj0.o0) bv4.n0.c(zj0.o0.class));
            g8Var.getClass();
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new js0.a8(i16, createTime, g8Var, o6Var, null), 2, null);
        } else {
            oc4.x xVar = (oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class));
            xVar.getClass();
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new oc4.r(i16, createTime, xVar, o6Var, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("getBackgroundVideoBasicInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        SnsMethodCalculate.markEndTimeMs("checkFakeVideoIsError", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$3");
    }
}
