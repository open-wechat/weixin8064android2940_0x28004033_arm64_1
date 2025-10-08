package com.tencent.mm.plugin.sns.statistics;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes15.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f155247a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static volatile long f155248b = 0;

    public static void a() {
        SnsMethodCalculate.markStartTimeMs("cleanExpiredObjectIfNeeded", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        Map map = f155247a;
        synchronized (map) {
            try {
                long j16 = f155248b;
                boolean z16 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - j16 <= 120000) {
                    SnsMethodCalculate.markEndTimeMs("cleanExpiredObjectIfNeeded", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
                    return;
                }
                f155248b = SystemClock.elapsedRealtime();
                ((ConcurrentHashMap) map).clear();
                SnsMethodCalculate.markEndTimeMs("cleanExpiredObjectIfNeeded", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("cleanExpiredObjectIfNeeded", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
                throw th6;
            }
        }
    }

    public static String b(String str) {
        SnsMethodCalculate.markStartTimeMs("getPartialUrl", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        int iIndexOf = str.indexOf(63);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf("://");
        if (iIndexOf2 >= 0) {
            str = str.substring(iIndexOf2 + 3);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 < 0) {
            SnsMethodCalculate.markEndTimeMs("getPartialUrl", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
            return str;
        }
        String strSubstring = str.substring(iIndexOf3 + 1);
        SnsMethodCalculate.markEndTimeMs("getPartialUrl", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        return strSubstring;
    }

    public static void c(String str, String str2, int i16, String str3, int i17, int i18, int i19, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("prepareReportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        try {
            q qVar = new q(null);
            String strB = b(str2);
            SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155230a = strB;
            SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155231b = i16;
            SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1102", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155232c = str3;
            SnsMethodCalculate.markEndTimeMs("access$1102", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155233d = i17;
            SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155234e = i18;
            SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155235f = i19;
            SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155236g = j16;
            SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            qVar.f155237h = j17;
            SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
            ((ConcurrentHashMap) f155247a).put(str, qVar);
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("prepareReportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
    }

    public static void d(String str, long j16) {
        q qVar;
        SnsMethodCalculate.markStartTimeMs("reportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        try {
            qVar = (q) ((ConcurrentHashMap) f155247a).remove(str);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            a();
            SnsMethodCalculate.markEndTimeMs("reportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
            throw th6;
        }
        if (qVar == null) {
            a();
            SnsMethodCalculate.markEndTimeMs("reportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        qVar.f155238i = j16;
        SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        String strA = q.a(qVar);
        m2.j("MicroMsg.SnsImgStats", "report dl: " + strA, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13513, strA);
        a();
        SnsMethodCalculate.markEndTimeMs("reportImgDownloadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
    }

    public static void e(String str, String str2, String str3, int i16, int i17, int i18, long j16) {
        SnsMethodCalculate.markStartTimeMs("reportImgUploadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
        try {
            r rVar = new r(null);
            String strB = b(str2);
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155240a = strB;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155241b = str3;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155242c = i16;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155243d = i17;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155244e = i18;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            rVar.f155245f = j16;
            SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
            String strA = r.a(rVar);
            m2.j("MicroMsg.SnsImgStats", "report up: " + strA, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13512, strA);
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("reportImgUploadInfo", "com.tencent.mm.plugin.sns.statistics.SnsImgStats");
    }
}
