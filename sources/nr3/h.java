package nr3;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.kc;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public static final h f313653a = new h();

    /* renamed from: b */
    public static int f313654b = 90;

    /* renamed from: c */
    public static int f313655c = 200;

    public static final void a() {
        h hVar = f313653a;
        SnsMethodCalculate.markStartTimeMs("cleanAdStorage", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 35);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            hVar.c();
        } catch (Throwable th6) {
            pw3.p.c("cleanPullAdRecords", th6);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            hVar.b();
        } catch (Throwable th7) {
            pw3.p.c("cleanOldAdTask", th7);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "cleanAdStorage, cleanPullAdCost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ", cleanOldAdCost=" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        SnsMethodCalculate.markEndTimeMs("cleanAdStorage", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
    }

    public final void b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AdSnsInfo adSnsInfo;
        SnsMethodCalculate.markStartTimeMs("cleanOldAdTask", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
        if (!d()) {
            com.tencent.mm.sdk.platformtools.m2.s("AdCleanStorageManager", "cleanOldAdTask, !enable", null);
            SnsMethodCalculate.markEndTimeMs("cleanOldAdTask", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1907, 36);
        int iE = kc.e();
        int iL0 = pw3.l0.l0(iw1.c0.clicfg_ad_auto_clean_limit_day, f313654b);
        com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "cleanOldAdTask, limitDay=" + iL0, null);
        if (iL0 < 30) {
            iL0 = 30;
        }
        int i16 = (int) (iE - (iL0 * 86400));
        int i17 = 0;
        if (i16 < 0) {
            i16 = 0;
        }
        com.tencent.mm.plugin.sns.storage.v0 v0VarBa = com.tencent.mm.plugin.sns.model.l4.Ba();
        int i18 = f313655c;
        v0VarBa.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdLimitIndexForClean", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        Cursor cursorA = v0VarBa.f156412d.a(("select *,rowid from AdSnsInfo  where createTime <= " + iE + " and " + com.tencent.mm.plugin.sns.storage.a2.f156211z) + " order by  createTime desc  limit " + i18 + ",1", null, 2);
        if (cursorA.moveToFirst()) {
            adSnsInfo = new AdSnsInfo();
            adSnsInfo.convertFrom(cursorA);
        } else {
            adSnsInfo = null;
        }
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getAdLimitIndexForClean", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        if (adSnsInfo == null) {
            g0Var.y(1907, 37);
            com.tencent.mm.sdk.platformtools.m2.s("AdCleanStorageManager", "cleanOldAdTask not enough ad, limit=" + f313655c, null);
            SnsMethodCalculate.markEndTimeMs("cleanOldAdTask", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            return;
        }
        int i19 = adSnsInfo.field_createTime;
        if (i16 > i19) {
            g0Var.y(1907, 38);
            i16 = i19;
        }
        int iL02 = pw3.l0.l0(iw1.c0.clicfg_ad_auto_clean_max_del_num, 300);
        com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "cleanOldAdTask, maxDelNum=" + iL02, null);
        int i26 = iL02 <= 300 ? iL02 : 300;
        if (i26 < 0) {
            i26 = 0;
        }
        Cursor cursorR0 = com.tencent.mm.plugin.sns.model.l4.Ba().R0(i16, 0, i26);
        SnsMethodCalculate.markStartTimeMs("deleteByCursor", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
        String strS = nt0.w1.s();
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cursorR0 != null) {
            try {
                if (cursorR0.moveToFirst()) {
                    do {
                        AdSnsInfo adSnsInfo2 = new AdSnsInfo();
                        adSnsInfo2.convertFrom(cursorR0);
                        SnsInfo snsInfoConvertToSnsInfo = adSnsInfo2.convertToSnsInfo();
                        i17++;
                        if (pw3.l0.N(com.tencent.mm.plugin.sns.model.s5.e(snsInfoConvertToSnsInfo), strS)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 39);
                        } else {
                            arrayList.add(Long.valueOf(snsInfoConvertToSnsInfo.field_snsId));
                        }
                    } while (cursorR0.moveToNext());
                }
                com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "delete ad size = " + arrayList.size() + "  checkedAdCount = " + i17, null);
                ai5.b.a(cursorR0, null);
            } finally {
            }
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "deleteAdWithNoCheck, id=" + pw3.x0.t0(jLongValue), null);
                com.tencent.mm.plugin.sns.model.x.f(jLongValue, 7);
            }
            arrayList.clear();
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "deleteByCursor, delAdNum=" + size + ", queryAdNum=" + i17 + ", timeCost=" + strValueOf + ", topAdTime=" + i16, null);
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(size);
        pw3.d0.b("auto_clean_ad_info", sb6.toString(), i16, i17, strValueOf);
        SnsMethodCalculate.markEndTimeMs("deleteByCursor", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
        SnsMethodCalculate.markEndTimeMs("cleanOldAdTask", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
    }

    public final void c() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.sns.storage.r0 r0Var;
        SnsMethodCalculate.markStartTimeMs("cleanPullAdRecords", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
        com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "cleanPullAdRecords", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = kc.e();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int i16 = (int) (iE - 864000);
        f0Var.f292775d = i16;
        if (i16 < 0) {
            f0Var.f292775d = 0;
        }
        com.tencent.mm.plugin.sns.storage.s0 s0VarYa = com.tencent.mm.plugin.sns.model.l4.ya();
        s0VarYa.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdRecordLimitIndexForClean", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        String str = ("select *, rowid from AdPullRecordsInfo  where storeTime <= " + iE) + " order by  storeTime desc  limit 1000,1";
        ht4.i0 i0Var = s0VarYa.f156387d;
        Cursor cursorA = i0Var != null ? i0Var.a(str, null, 2) : null;
        if (cursorA == null) {
            SnsMethodCalculate.markEndTimeMs("getAdRecordLimitIndexForClean", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
            r0Var = null;
        } else {
            if (cursorA.moveToFirst()) {
                r0Var = new com.tencent.mm.plugin.sns.storage.r0();
                r0Var.convertFrom(cursorA);
            } else {
                r0Var = null;
            }
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("getAdRecordLimitIndexForClean", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        }
        if (r0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdCleanStorageManager", "cleanPullAdRecords called but limit ad is not greater than 1000!", null);
            SnsMethodCalculate.markEndTimeMs("cleanPullAdRecords", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
            return;
        }
        long j16 = f0Var.f292775d;
        long j17 = r0Var.field_storeTime;
        if (j16 > j17) {
            f0Var.f292775d = (int) j17;
        }
        com.tencent.mm.plugin.sns.storage.s0 s0VarYa2 = com.tencent.mm.plugin.sns.model.l4.ya();
        int i17 = f0Var.f292775d;
        s0VarYa2.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdRecordInTimeWithLimit", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        String str2 = ("select *, rowid from AdPullRecordsInfo where storeTime > 0 and storeTime < " + i17) + " order by  storeTime desc limit 300";
        com.tencent.mm.sdk.platformtools.m2.j("AdPullRecordsInfoStorage", "getAdRecordInTimeWithLimit " + str2, null);
        ht4.i0 i0Var2 = s0VarYa2.f156387d;
        Cursor cursorA2 = i0Var2 != null ? i0Var2.a(str2, null, 2) : null;
        SnsMethodCalculate.markEndTimeMs("getAdRecordInTimeWithLimit", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        f fVar = f.f313614d;
        g gVar = new g(jCurrentTimeMillis, f0Var, iE);
        SnsMethodCalculate.markStartTimeMs("traverseCursor", "com.tencent.mm.plugin.sns.ad.utils.SnsAdDBUtils");
        ArrayList arrayList = new ArrayList();
        if (cursorA2 != null) {
            try {
                if (cursorA2.moveToFirst()) {
                    do {
                        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$1");
                        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$1");
                        com.tencent.mm.plugin.sns.storage.r0 r0Var2 = new com.tencent.mm.plugin.sns.storage.r0();
                        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$1");
                        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$1");
                        r0Var2.convertFrom(cursorA2);
                        arrayList.add(r0Var2);
                    } while (cursorA2.moveToNext());
                }
                ai5.b.a(cursorA2, null);
            } finally {
            }
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fVar.invoke((ht4.f0) it.next());
            }
            arrayList.clear();
        }
        gVar.invoke(Integer.valueOf(size));
        SnsMethodCalculate.markEndTimeMs("traverseCursor", "com.tencent.mm.plugin.sns.ad.utils.SnsAdDBUtils");
        SnsMethodCalculate.markEndTimeMs("cleanPullAdRecords", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d() {
        /*
            r9 = this;
            java.lang.String r0 = "AdCleanStorageManager"
            java.lang.String r1 = "isAdAutoCleanEnable called "
            java.lang.String r2 = "isAdAutoCleanEnable"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_sns_ad_auto_clean_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isAdAutoCleanEnable, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.h.d():boolean");
    }
}
