package uw3;

import android.database.Cursor;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.x;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.LinkedList;
import mx3.f1;
import nr3.f3;
import nt0.ac;
import pw3.p;
import pw3.x0;
import qu3.d1;
import qu3.l0;
import qu3.x1;
import tv0.y;
import wq4.b4;
import wq4.b85;
import wq4.gx5;
import wq4.oh5;
import wq4.q84;
import wq4.r50;
import wq4.x4;
import yy0.j1;

/* loaded from: classes4.dex */
public class i implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        b4 b4Var;
        oh5 oh5Var;
        int iI1;
        AdSnsInfo adSnsInfoX0;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        if (p0Var == null || (b4Var = p0Var.f66635a) == null || (oh5Var = b4Var.f395287h) == null) {
            m2.j("MicroMsg.SimpleExperimentLsn", "recv null msg", null);
            SnsMethodCalculate.markEndTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return;
        }
        String strG = j1.g(oh5Var);
        String strB = b(strG, "<TimelineObject", "</TimelineObject>");
        if (x8.K0(strB)) {
            m2.j("MicroMsg.SimpleExperimentLsn", "recv addMsg has no  timelineObj tag", null);
            SnsMethodCalculate.markEndTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return;
        }
        String strB2 = b(strG, "<RecXml", "</RecXml>");
        if (x8.K0(strB2)) {
            m2.j("MicroMsg.SimpleExperimentLsn", "recv addMsg has no  RecXml tag", null);
            SnsMethodCalculate.markEndTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return;
        }
        String strB3 = b(strG, "<ADInfo", "</ADInfo>");
        if (x8.K0(strB3)) {
            m2.j("MicroMsg.SimpleExperimentLsn", "recv addMsg has no  ADInfo tag", null);
            SnsMethodCalculate.markEndTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return;
        }
        TimeLineObject timeLineObjectP = y.p(strB);
        b85 b85Var = new b85();
        b85Var.f395367e = j1.i(strB3);
        gx5 gx5Var = new gx5();
        b85Var.f395366d = gx5Var;
        gx5Var.f400364e = j1.i(strB2);
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        SnsObject snsObject = new SnsObject();
        snsObject.Id = new BigInteger(timeLineObjectP.Id).longValue();
        snsObject.CreateTime = timeLineObjectP.CreateTime;
        snsObject.Username = timeLineObjectP.UserName;
        snsObject.ObjectDesc = j1.a(strB.getBytes());
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        gx5Var.f400363d = snsObject;
        Object obj = x.f154994a;
        SnsMethodCalculate.markStartTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        x4 x4VarC = x.c(b85Var);
        if (x4VarC == null) {
            SnsMethodCalculate.markEndTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        } else {
            ADInfo aDInfo = new ADInfo(j1.g(x4VarC.f413982e));
            f3.f(aDInfo.adIPv4Url);
            int i16 = aDInfo.ad_sns_pos;
            int i17 = i16 <= 0 ? 1 : i16 + 1;
            int iN2 = l4.ic().N2("");
            m2.j("MicroMsg.AdSnsInfoStorageLogic", "ad.pos = %d, dbLimit = %d, createTime.limit = %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iN2));
            Cursor cursorM1 = l4.ic().m1("", iN2, i17);
            if (cursorM1 == null || cursorM1.getCount() <= 0) {
                m2.j("MicroMsg.AdSnsInfoStorageLogic", "db return nothing", null);
                iI1 = (int) x8.i1();
            } else {
                m2.j("MicroMsg.AdSnsInfoStorageLogic", "db return %d feeds", Integer.valueOf(cursorM1.getCount()));
                SnsInfo snsInfo = new SnsInfo();
                if (i16 < 0) {
                    i16 = 0;
                }
                if (cursorM1.moveToPosition(i16)) {
                    snsInfo.convertFrom(cursorM1);
                } else {
                    cursorM1.moveToLast();
                    snsInfo.convertFrom(cursorM1);
                }
                iI1 = snsInfo.getCreateTime() + 1;
            }
            cursorM1.close();
            m2.j("MicroMsg.AdSnsInfoStorageLogic", "inserting snsid  " + x4VarC.f413981d.f407656d.Id + " ,createTime " + iI1, null);
            x.o(x4VarC, iI1, (int) x8.i1());
            x.u(x4VarC.f413981d.f407656d.Id, aDInfo);
            try {
                adSnsInfoX0 = l4.Ba().x0(x4VarC.f413981d.f407656d.Id);
            } catch (Throwable th6) {
                m2.e("MicroMsg.AdSnsInfoStorageLogic", "adVideoPreload, preload test timeline online video,  exp=" + th6.toString(), null);
                p.c("adVideoPreloadInStorage", th6);
            }
            if (adSnsInfoX0 == null) {
                SnsMethodCalculate.markEndTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            } else {
                adSnsInfoX0.setLocalVisible();
                try {
                    TimeLineObject timeLine = adSnsInfoX0.getTimeLine();
                    r50 r50Var = timeLine.ContentObj;
                    if (r50Var != null && (linkedList = r50Var.f408750h) != null && linkedList.size() > 0) {
                        Iterator it = timeLine.ContentObj.f408750h.iterator();
                        while (it.hasNext()) {
                            ((q84) it.next()).N = true;
                        }
                        adSnsInfoX0.setTimeLine(timeLine);
                    }
                } catch (Exception e16) {
                    m2.j("MicroMsg.AdSnsInfoStorageLogic", "onRecieveMsg, exp=" + e16.toString(), null);
                }
                l4.Ba().e1(adSnsInfoX0.field_snsId, adSnsInfoX0);
                String strT0 = x0.t0(x4VarC.f413981d.f407656d.Id);
                if (!d1.b(aDInfo, strT0)) {
                    d1.c(1, strT0, aDInfo, x4VarC.f413981d.f407656d, adSnsInfoX0.convertToSnsInfo());
                }
                ADXml adXml = adSnsInfoX0.getAdXml();
                ADInfo adInfo = adSnsInfoX0.getAdInfo();
                m2.j("MicroMsg.AdSnsInfoStorageLogic", "adXml.usePreferedInfo" + adXml.usePreferedInfo, null);
                x1.d(adSnsInfoX0.getTimeLine(), adXml, adInfo, 2);
                SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
                if (l0.a(snsInfoConvertToSnsInfo)) {
                    m2.j("MicroMsg.AdSnsInfoStorageLogic", "adVideoPreload, preload test timeline online video, snsId=" + strT0, null);
                    l4.dd().k(snsInfoConvertToSnsInfo);
                    l4.dd().u();
                }
                f1.b(x4VarC, true);
                SnsMethodCalculate.markEndTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRecieveMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
        SnsMethodCalculate.markStartTimeMs("onDeleteMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        SnsMethodCalculate.markEndTimeMs("onDeleteMsg", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
    }

    public final String b(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        if (x8.K0(str) || x8.K0(str2) || x8.K0(str3)) {
            SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return "";
        }
        int iIndexOf = str.indexOf(str2);
        int iIndexOf2 = iIndexOf >= 0 ? str.indexOf(str3) : -1;
        if (iIndexOf < 0 || iIndexOf2 <= iIndexOf) {
            SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
            return "";
        }
        String strSubstring = str.substring(iIndexOf, iIndexOf2 + str3.length());
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.lucky.model.SimpleExperimentLsn");
        return strSubstring;
    }
}
