package nr3;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public static final d3 f313599a = new d3();

    public static final JSONObject a() {
        JSONObject jSONObjectA;
        SnsMethodCalculate.markStartTimeMs("getAdLocalRecordJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = null;
        try {
            d3 d3Var = f313599a;
            SnsMethodCalculate.markStartTimeMs("getTimeConfig", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            int iSa = e0Var != null ? ((oy1.e) e0Var).sa(iw1.c0.clicfg_sns_ad_passthrough_report_local_ads_time_config, 0) : 0;
            SnsMethodCalculate.markEndTimeMs("getTimeConfig", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            SnsMethodCalculate.markStartTimeMs("getLimitConfig", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            iw1.e0 e0Var2 = (iw1.e0) bv4.n0.c(iw1.e0.class);
            int iSa2 = e0Var2 != null ? ((oy1.e) e0Var2).sa(iw1.c0.clicfg_sns_ad_passthrough_report_local_ads_limit_config, 50) : 50;
            SnsMethodCalculate.markEndTimeMs("getLimitConfig", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "the time config is " + iSa + ", limit config is " + iSa2, null);
            a3 a3VarB = d3Var.b(iSa, iSa2);
            jSONObjectA = a3VarB != null ? a3VarB.a() : null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "obtain local record json takes " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th7) {
            th = th7;
            jSONObject = jSONObjectA;
            pw3.p.c("getAdLocalRecordJSON", th);
            jSONObjectA = jSONObject;
            SnsMethodCalculate.markEndTimeMs("getAdLocalRecordJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            return jSONObjectA;
        }
        SnsMethodCalculate.markEndTimeMs("getAdLocalRecordJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        return jSONObjectA;
    }

    public final a3 b(int i16, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i18;
        int i19;
        Cursor cursorO0;
        Cursor cursorM1;
        SnsMethodCalculate.markStartTimeMs("getLocalAdRecordJson", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        if (i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAd.AdLocalRecordHelper", "the time config is 0", null);
            SnsMethodCalculate.markEndTimeMs("getLocalAdRecordJson", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            return null;
        }
        int iE = kc.e();
        int i26 = iE - (86400 * i16);
        if (i26 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAd.AdLocalRecordHelper", "the time is invalid!!!", null);
            SnsMethodCalculate.markEndTimeMs("getLocalAdRecordJson", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
            return null;
        }
        int i27 = i17 <= 0 ? -1 : i17;
        SnsMethodCalculate.markStartTimeMs("fetchAdRecords", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
        b3 b3Var = c3.f313568i;
        if (a2VarIc == null || (cursorM1 = a2VarIc.m1("", i26, i27)) == null) {
            i18 = iE;
            i19 = 0;
        } else {
            int i28 = 0;
            int i29 = 0;
            while (cursorM1.moveToNext()) {
                try {
                    SnsInfo snsInfo = new SnsInfo();
                    snsInfo.convertFrom(cursorM1);
                    SnsMethodCalculate.markStartTimeMs("isAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                    boolean z16 = snsInfo.isAd();
                    SnsMethodCalculate.markEndTimeMs("isAd", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
                    if (z16) {
                        AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
                        if (adSnsInfo != null) {
                            arrayList.add(b3Var.a(adSnsInfo, i28, i29));
                            linkedHashSet.add(Long.valueOf(adSnsInfo.field_snsId));
                            i28++;
                            i29++;
                            iE = iE;
                        }
                    } else {
                        i28++;
                    }
                } finally {
                }
            }
            i18 = iE;
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "the getAdCursorForTimeLine ad absolute pos is " + i28 + ", ad relative pos is " + i29, null);
            ai5.b.a(cursorM1, null);
            i19 = i29;
        }
        com.tencent.mm.plugin.sns.storage.v0 v0VarBa = com.tencent.mm.plugin.sns.model.l4.Ba();
        if (v0VarBa != null && (cursorO0 = v0VarBa.O0(i18, i26)) != null) {
            while (cursorO0.moveToNext()) {
                try {
                    AdSnsInfo adSnsInfo2 = new AdSnsInfo();
                    adSnsInfo2.convertFrom(cursorO0);
                    if (!linkedHashSet.contains(Long.valueOf(adSnsInfo2.field_snsId))) {
                        int i36 = i19 + 1;
                        arrayList.add(b3Var.a(adSnsInfo2, -1, i19));
                        i19 = i36;
                    }
                } finally {
                }
            }
            ai5.b.a(cursorO0, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "the getAdInTime cursor ad relative pos is " + i19, null);
        SnsMethodCalculate.markEndTimeMs("fetchAdRecords", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        a3 a3Var = new a3(i16, arrayList, 0, 4, null);
        SnsMethodCalculate.markEndTimeMs("getLocalAdRecordJson", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper");
        return a3Var;
    }
}
