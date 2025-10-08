package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class v0 extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f156410e = {ht4.l0.getCreateSQLs(AdSnsInfo.info, "adsnsinfo")};

    /* renamed from: f */
    public static final String[] f156411f = {"CREATE INDEX IF NOT EXISTS serverAdSnsNameIndex ON AdSnsInfo ( snsId )", "CREATE INDEX IF NOT EXISTS serverAdSnsTimeHeadIndex ON AdSnsInfo ( head )", "DROP INDEX IF EXISTS serverAdSnsTimeIndex", "DROP INDEX IF EXISTS serverAdSnsTimeSourceTypeIndex", "CREATE INDEX IF NOT EXISTS adsnsMultiIndex1 ON AdSnsInfo ( createTime,snsId,sourceType,type)", "CREATE INDEX IF NOT EXISTS adsnsMultiIndex2 ON AdSnsInfo ( sourceType,type,userName)"};

    /* renamed from: d */
    public final ht4.i0 f156412d;

    static {
        String.format("select  %s %s,rowid from AdSnsInfo ", "snsId", "createTime");
    }

    public v0(ht4.i0 i0Var) {
        super(i0Var, AdSnsInfo.info, "adsnsinfo", f156411f);
        this.f156412d = i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0035 A[PHI: r1 r4
  0x0035: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:50:0x004e, B:43:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r4v2 int) = (r4v0 int), (r4v4 int) binds: [B:50:0x004e, B:43:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int G0() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "getAdCount, exp="
            java.lang.String r1 = "select count(*) from AdSnsInfo where "
            java.lang.String r2 = "getAdCount"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r1 = com.tencent.mm.plugin.sns.storage.a2.f156211z     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r6.append(r1)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            ht4.i0 r6 = r9.f156412d     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r7 = 2
            android.database.Cursor r1 = r6.a(r1, r5, r7)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            if (r1 == 0) goto L33
            boolean r6 = r1.moveToFirst()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L55
            if (r6 == 0) goto L33
            int r0 = r1.getInt(r4)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L55
            r4 = r0
            goto L33
        L31:
            r6 = move-exception
            goto L3d
        L33:
            if (r1 == 0) goto L51
        L35:
            r1.close()
            goto L51
        L39:
            r0 = move-exception
            goto L57
        L3b:
            r6 = move-exception
            r1 = r5
        L3d:
            java.lang.String r7 = "MicroMsg.AdSnsInfoStorage"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L55
            r8.append(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Throwable -> L55
            com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r5)     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L51
            goto L35
        L51:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r4
        L55:
            r0 = move-exception
            r5 = r1
        L57:
            if (r5 == 0) goto L5c
            r5.close()
        L5c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.v0.G0():int");
    }

    public Cursor O0(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getAdInTime", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        Cursor cursorA = this.f156412d.a(("select *,rowid from AdSnsInfo  where createTime > " + i17 + " and createTime <= " + i16 + " and " + a2.f156211z) + " order by  createTime desc", null, 2);
        SnsMethodCalculate.markEndTimeMs("getAdInTime", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return cursorA;
    }

    public Cursor R0(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("getAdInTimeWithLimit", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        Cursor cursorA = this.f156412d.a(("select *,rowid from AdSnsInfo  where createTime > " + i17 + " and createTime <= " + i16 + " and " + a2.f156211z) + " order by  createTime desc limit " + i18, null, 2);
        SnsMethodCalculate.markEndTimeMs("getAdInTimeWithLimit", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return cursorA;
    }

    public AdSnsInfo S0(int i16) {
        SnsMethodCalculate.markStartTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        AdSnsInfo adSnsInfo = new AdSnsInfo();
        Cursor cursorA = this.f156412d.a("select *,rowid from AdSnsInfo  where AdSnsInfo.rowid=" + i16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
            return null;
        }
        adSnsInfo.convertFrom(cursorA);
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return adSnsInfo;
    }

    public boolean d1(long j16) {
        SnsMethodCalculate.markStartTimeMs("isSnsIdExist", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        Cursor cursorA = this.f156412d.a("select *,rowid from AdSnsInfo  where AdSnsInfo.snsId=" + j16, null, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("isSnsIdExist", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return zMoveToFirst;
    }

    /* JADX WARN: Finally extract failed */
    @Override // ht4.l0
    public boolean delete(long j16) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("delete", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        String strT0 = pw3.x0.t0(j16);
        HashMap map = rq3.o.f348634a;
        SnsMethodCalculate.markStartTimeMs("delAd", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.isEmpty(strT0)) {
                HashMap map2 = rq3.o.f348634a;
                synchronized (map2) {
                    try {
                        map2.remove(strT0);
                        rq3.o.f348635b.remove(strT0);
                        r4 r4VarH = r4.H("sns_ad_mmkv");
                        r4VarH.getClass();
                        r4VarH.remove(strT0);
                    } catch (Throwable th6) {
                        SnsMethodCalculate.markEndTimeMs("delAd", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                        throw th6;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdLocalStoreage", "delAd, snsId=" + strT0 + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdLocalStoreage", "delAd, exp=" + th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("delAd", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).S3(j16, kt4.b.f294022e);
        int iDelete = this.f156412d.delete(gl.m.TABLE_NAME, "snsId=?", new String[]{"" + j16});
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorage", "del msg " + j16 + " res " + iDelete, null);
        boolean z16 = iDelete > 0;
        SnsMethodCalculate.markEndTimeMs("delete", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return z16;
    }

    public boolean e1(long j16, AdSnsInfo adSnsInfo) {
        int iC;
        SnsMethodCalculate.markStartTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        if (d1(j16)) {
            boolean zG1 = g1(j16, adSnsInfo);
            SnsMethodCalculate.markEndTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
            return zG1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorage", "added SnsId " + j16, null);
        SnsMethodCalculate.markStartTimeMs("set", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        if (adSnsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
            iC = -1;
        } else {
            iC = (int) this.f156412d.c(gl.m.TABLE_NAME, "", adSnsInfo.convertTo());
            SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        }
        boolean z16 = iC != -1;
        SnsMethodCalculate.markEndTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return z16;
    }

    public boolean g1(long j16, AdSnsInfo adSnsInfo) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        ContentValues contentValuesConvertTo = adSnsInfo.convertTo();
        contentValuesConvertTo.remove("rowid");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z16 = this.f156412d.e(gl.m.TABLE_NAME, contentValuesConvertTo, "snsId=?", new String[]{sb6.toString()}) > 0;
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return z16;
    }

    @Override // ht4.l0
    public /* bridge */ /* synthetic */ boolean update(long j16, ht4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        boolean zG1 = g1(j16, (AdSnsInfo) f0Var);
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return zG1;
    }

    public AdSnsInfo x0(long j16) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        AdSnsInfo adSnsInfo = new AdSnsInfo();
        Cursor cursorA = this.f156412d.a("select *,rowid from AdSnsInfo  where AdSnsInfo.snsId=" + j16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
            return null;
        }
        adSnsInfo.convertFrom(cursorA);
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.AdSnsInfoStorage");
        return adSnsInfo;
    }
}
