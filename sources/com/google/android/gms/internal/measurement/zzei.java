package com.google.android.gms.internal.measurement;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oa.b;

/* loaded from: classes14.dex */
final class zzei extends zzjq {
    private static final String[] zzaev = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;"};
    private static final String[] zzaew = {b.ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzaex = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;"};
    private static final String[] zzaey = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zzaez = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzafa = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final zzel zzafb;
    private final zzjm zzafc;

    public zzei(zzjr zzjrVar) {
        super(zzjrVar);
        this.zzafc = new zzjm(zzbt());
        this.zzafb = new zzel(this, getContext(), "google_app_measurement.db");
    }

    private final boolean zzhv() {
        return getContext().getDatabasePath("google_app_measurement.db").exists();
    }

    public final void beginTransaction() {
        zzch();
        getWritableDatabase().beginTransaction();
    }

    public final void endTransaction() {
        zzch();
        getWritableDatabase().endTransaction();
    }

    public final SQLiteDatabase getWritableDatabase() {
        zzab();
        try {
            return this.zzafb.getWritableDatabase();
        } catch (SQLiteException e16) {
            zzge().zzip().zzg("Error opening database", e16);
            throw e16;
        }
    }

    public final void setTransactionSuccessful() {
        zzch();
        getWritableDatabase().setTransactionSuccessful();
    }

    public final long zza(zzkq zzkqVar) throws NoSuchAlgorithmException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        long jZzc;
        zzab();
        zzch();
        Preconditions.checkNotNull(zzkqVar);
        Preconditions.checkNotEmpty(zzkqVar.zzti);
        try {
            int iZzvm = zzkqVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzkqVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            zzka zzkaVarZzgb = zzgb();
            Preconditions.checkNotNull(bArr);
            zzkaVarZzgb.zzab();
            MessageDigest messageDigest = zzka.getMessageDigest("MD5");
            if (messageDigest == null) {
                zzkaVarZzgb.zzge().zzim().log("Failed to get MD5");
                jZzc = 0;
            } else {
                jZzc = zzka.zzc(messageDigest.digest(bArr));
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzkqVar.zzti);
            contentValues.put("metadata_fingerprint", Long.valueOf(jZzc));
            contentValues.put("metadata", bArr);
            try {
                getWritableDatabase().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jZzc;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Error storing raw event metadata. appId", zzfg.zzbm(zzkqVar.zzti), e16);
                throw e16;
            }
        } catch (IOException e17) {
            zzge().zzim().zze("Data loss. Failed to serialize event metadata. appId", zzfg.zzbm(zzkqVar.zzti), e17);
            throw e17;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzab(long r5) throws java.lang.Throwable {
        /*
            r4 = this;
            r4.zzab()
            r4.zzch()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            boolean r1 = r5.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            if (r1 != 0) goto L32
            com.google.android.gms.internal.measurement.zzfg r6 = r4.zzge()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            com.google.android.gms.internal.measurement.zzfi r6 = r6.zzit()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.log(r1)     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            r5.close()
            return r0
        L32:
            java.lang.String r6 = r5.getString(r6)     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            r5.close()
            return r6
        L3a:
            r6 = move-exception
            goto L40
        L3c:
            r6 = move-exception
            goto L55
        L3e:
            r6 = move-exception
            r5 = r0
        L40:
            com.google.android.gms.internal.measurement.zzfg r1 = r4.zzge()     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.internal.measurement.zzfi r1 = r1.zzim()     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "Error selecting expired configs"
            r1.zzg(r2, r6)     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L52
            r5.close()
        L52:
            return r0
        L53:
            r6 = move-exception
            r0 = r5
        L55:
            if (r0 == 0) goto L5a
            r0.close()
        L5a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzab(long):java.lang.String");
    }

    public final List<Pair<zzkq, Long>> zzb(String str, int i16, int i17) {
        byte[] bArrZzb;
        zzab();
        zzch();
        Preconditions.checkArgument(i16 > 0);
        Preconditions.checkArgument(i17 > 0);
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = getWritableDatabase().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i16));
                if (!cursorQuery.moveToFirst()) {
                    List<Pair<zzkq, Long>> listEmptyList = Collections.emptyList();
                    cursorQuery.close();
                    return listEmptyList;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                do {
                    long j16 = cursorQuery.getLong(0);
                    try {
                        bArrZzb = zzgb().zzb(cursorQuery.getBlob(1));
                    } catch (IOException e16) {
                        zzge().zzim().zze("Failed to unzip queued bundle. appId", zzfg.zzbm(str), e16);
                    }
                    if (!arrayList.isEmpty() && bArrZzb.length + length > i17) {
                        break;
                    }
                    zzabv zzabvVarZza = zzabv.zza(bArrZzb, 0, bArrZzb.length);
                    zzkq zzkqVar = new zzkq();
                    try {
                        zzkqVar.zzb(zzabvVarZza);
                        if (!cursorQuery.isNull(2)) {
                            zzkqVar.zzauj = Integer.valueOf(cursorQuery.getInt(2));
                        }
                        length += bArrZzb.length;
                        arrayList.add(Pair.create(zzkqVar, Long.valueOf(j16)));
                    } catch (IOException e17) {
                        zzge().zzim().zze("Failed to merge queued bundle. appId", zzfg.zzbm(str), e17);
                    }
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                } while (length <= i17);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e18) {
                zzge().zzim().zze("Error querying bundles. appId", zzfg.zzbm(str), e18);
                List<Pair<zzkq, Long>> listEmptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return listEmptyList2;
            }
        } catch (Throwable th6) {
            if (0 != 0) {
                cursor.close();
            }
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzjz> zzbb(java.lang.String r17) throws java.lang.Throwable {
        /*
            r16 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r17)
            r16.zzab()
            r16.zzch()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r16.getWritableDatabase()     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r3 = "user_attributes"
            r4 = 4
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r5 = "name"
            r11 = 0
            r4[r11] = r5     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r5 = "origin"
            r12 = 1
            r4[r12] = r5     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r5 = "set_timestamp"
            r13 = 2
            r4[r13] = r5     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r5 = "value"
            r14 = 3
            r4[r14] = r5     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r17}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L94
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L88 android.database.sqlite.SQLiteException -> L8c
            if (r3 != 0) goto L46
            r2.close()
            return r0
        L46:
            java.lang.String r7 = r2.getString(r11)     // Catch: java.lang.Throwable -> L88 android.database.sqlite.SQLiteException -> L8c
            java.lang.String r3 = r2.getString(r12)     // Catch: java.lang.Throwable -> L88 android.database.sqlite.SQLiteException -> L8c
            if (r3 != 0) goto L52
            java.lang.String r3 = ""
        L52:
            r6 = r3
            long r8 = r2.getLong(r13)     // Catch: java.lang.Throwable -> L88 android.database.sqlite.SQLiteException -> L8c
            r3 = r16
            java.lang.Object r10 = r3.zza(r2, r14)     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            if (r10 != 0) goto L71
            com.google.android.gms.internal.measurement.zzfg r4 = r16.zzge()     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            com.google.android.gms.internal.measurement.zzfi r4 = r4.zzim()     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            java.lang.String r5 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r6 = com.google.android.gms.internal.measurement.zzfg.zzbm(r17)     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            r4.zzg(r5, r6)     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            goto L7c
        L71:
            com.google.android.gms.internal.measurement.zzjz r15 = new com.google.android.gms.internal.measurement.zzjz     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            r4 = r15
            r5 = r17
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            r0.add(r15)     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
        L7c:
            boolean r4 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L86 java.lang.Throwable -> Laf
            if (r4 != 0) goto L46
            r2.close()
            return r0
        L86:
            r0 = move-exception
            goto L98
        L88:
            r0 = move-exception
            r3 = r16
            goto Lb0
        L8c:
            r0 = move-exception
            r3 = r16
            goto L98
        L90:
            r0 = move-exception
            r3 = r16
            goto Lb1
        L94:
            r0 = move-exception
            r3 = r16
            r2 = r1
        L98:
            com.google.android.gms.internal.measurement.zzfg r4 = r16.zzge()     // Catch: java.lang.Throwable -> Laf
            com.google.android.gms.internal.measurement.zzfi r4 = r4.zzim()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r5 = "Error querying user properties. appId"
            java.lang.Object r6 = com.google.android.gms.internal.measurement.zzfg.zzbm(r17)     // Catch: java.lang.Throwable -> Laf
            r4.zze(r5, r6, r0)     // Catch: java.lang.Throwable -> Laf
            if (r2 == 0) goto Lae
            r2.close()
        Lae:
            return r1
        Laf:
            r0 = move-exception
        Lb0:
            r1 = r2
        Lb1:
            if (r1 == 0) goto Lb6
            r1.close()
        Lb6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzbb(java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzdy zzbc(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzbc(java.lang.String):com.google.android.gms.internal.measurement.zzdy");
    }

    public final long zzbd(String str) {
        Preconditions.checkNotEmpty(str);
        zzab();
        zzch();
        try {
            return getWritableDatabase().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, zzgg().zzb(str, zzew.zzagx))))});
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Error deleting over the limit events. appId", zzfg.zzbm(str), e16);
            return 0L;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x006c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:56:0x006c */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] zzbe(java.lang.String r11) throws java.lang.Throwable {
        /*
            r10 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r11)
            r10.zzab()
            r10.zzch()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.getWritableDatabase()     // Catch: java.lang.Throwable -> L50 android.database.sqlite.SQLiteException -> L52
            java.lang.String r2 = "apps"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L50 android.database.sqlite.SQLiteException -> L52
            java.lang.String r4 = "remote_config"
            r9 = 0
            r3[r9] = r4     // Catch: java.lang.Throwable -> L50 android.database.sqlite.SQLiteException -> L52
            java.lang.String r4 = "app_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L50 android.database.sqlite.SQLiteException -> L52
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L50 android.database.sqlite.SQLiteException -> L52
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            if (r2 != 0) goto L2f
            r1.close()
            return r0
        L2f:
            byte[] r2 = r1.getBlob(r9)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            if (r3 == 0) goto L4a
            com.google.android.gms.internal.measurement.zzfg r3 = r10.zzge()     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.internal.measurement.zzfg.zzbm(r11)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
            r3.zzg(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L6b
        L4a:
            r1.close()
            return r2
        L4e:
            r2 = move-exception
            goto L54
        L50:
            r11 = move-exception
            goto L6d
        L52:
            r2 = move-exception
            r1 = r0
        L54:
            com.google.android.gms.internal.measurement.zzfg r3 = r10.zzge()     // Catch: java.lang.Throwable -> L6b
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.internal.measurement.zzfg.zzbm(r11)     // Catch: java.lang.Throwable -> L6b
            r3.zze(r4, r11, r2)     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L6a
            r1.close()
        L6a:
            return r0
        L6b:
            r11 = move-exception
            r0 = r1
        L6d:
            if (r0 == 0) goto L72
            r0.close()
        L72:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzbe(java.lang.String):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0098  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzkr> zzbf(java.lang.String r12) {
        /*
            r11 = this;
            r11.zzch()
            r11.zzab()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.getWritableDatabase()
            r8 = 0
            java.lang.String r1 = "audience_filter_values"
            r2 = 2
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r3 = "audience_id"
            r9 = 0
            r2[r9] = r3     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r3 = "current_results"
            r10 = 1
            r2[r10] = r3     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r3 = "app_id=?"
            java.lang.String[] r4 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7a
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7a
            boolean r1 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            if (r1 != 0) goto L34
            r0.close()
            return r8
        L34:
            t0.b r1 = new t0.b     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            r1.<init>()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
        L39:
            int r2 = r0.getInt(r9)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            byte[] r3 = r0.getBlob(r10)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            int r4 = r3.length     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            com.google.android.gms.internal.measurement.zzabv r3 = com.google.android.gms.internal.measurement.zzabv.zza(r3, r9, r4)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            com.google.android.gms.internal.measurement.zzkr r4 = new com.google.android.gms.internal.measurement.zzkr     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            r4.<init>()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            r4.zzb(r3)     // Catch: java.io.IOException -> L56 android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            r1.put(r2, r4)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            goto L6c
        L56:
            r3 = move-exception
            com.google.android.gms.internal.measurement.zzfg r4 = r11.zzge()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            com.google.android.gms.internal.measurement.zzfi r4 = r4.zzim()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.internal.measurement.zzfg.zzbm(r12)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            r4.zzd(r5, r6, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
        L6c:
            boolean r2 = r0.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L76 java.lang.Throwable -> L94
            if (r2 != 0) goto L39
            r0.close()
            return r1
        L76:
            r1 = move-exception
            goto L7d
        L78:
            r12 = move-exception
            goto L96
        L7a:
            r0 = move-exception
            r1 = r0
            r0 = r8
        L7d:
            com.google.android.gms.internal.measurement.zzfg r2 = r11.zzge()     // Catch: java.lang.Throwable -> L94
            com.google.android.gms.internal.measurement.zzfi r2 = r2.zzim()     // Catch: java.lang.Throwable -> L94
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r12 = com.google.android.gms.internal.measurement.zzfg.zzbm(r12)     // Catch: java.lang.Throwable -> L94
            r2.zze(r3, r12, r1)     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L93
            r0.close()
        L93:
            return r8
        L94:
            r12 = move-exception
            r8 = r0
        L96:
            if (r8 == 0) goto L9b
            r8.close()
        L9b:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzbf(java.lang.String):java.util.Map");
    }

    public final long zzbg(String str) {
        Preconditions.checkNotEmpty(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final List<zzed> zzc(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzab();
        zzch();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb6 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb6.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb6.append(" and name glob ?");
        }
        return zzb(sb6.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzeq zzf(java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzf(java.lang.String, java.lang.String):com.google.android.gms.internal.measurement.zzeq");
    }

    public final void zzg(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzab();
        zzch();
        try {
            zzge().zzit().zzg("Deleted user attribute rows", Integer.valueOf(getWritableDatabase().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e16) {
            zzge().zzim().zzd("Error deleting user attribute. appId", zzfg.zzbm(str), zzga().zzbl(str2), e16);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0091: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:56:0x0091 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzjz zzh(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r15)
            r13.zzab()
            r13.zzch()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.getWritableDatabase()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r3 = "user_attributes"
            r0 = 3
            java.lang.String[] r4 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r0 = "set_timestamp"
            r10 = 0
            r4[r10] = r0     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r0 = "value"
            r11 = 1
            r4[r11] = r0     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r0 = "origin"
            r12 = 2
            r4[r12] = r0     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r14, r15}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            boolean r0 = r2.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            if (r0 != 0) goto L3c
            r2.close()
            return r1
        L3c:
            long r7 = r2.getLong(r10)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            java.lang.Object r9 = r13.zza(r2, r11)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            java.lang.String r5 = r2.getString(r12)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            com.google.android.gms.internal.measurement.zzjz r0 = new com.google.android.gms.internal.measurement.zzjz     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            r3 = r0
            r4 = r14
            r6 = r15
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            boolean r3 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            if (r3 == 0) goto L67
            com.google.android.gms.internal.measurement.zzfg r3 = r13.zzge()     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            java.lang.String r4 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.internal.measurement.zzfg.zzbm(r14)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
            r3.zzg(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L6b java.lang.Throwable -> L90
        L67:
            r2.close()
            return r0
        L6b:
            r0 = move-exception
            goto L71
        L6d:
            r0 = move-exception
            goto L92
        L6f:
            r0 = move-exception
            r2 = r1
        L71:
            com.google.android.gms.internal.measurement.zzfg r3 = r13.zzge()     // Catch: java.lang.Throwable -> L90
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: java.lang.Throwable -> L90
            java.lang.String r4 = "Error querying user property. appId"
            java.lang.Object r5 = com.google.android.gms.internal.measurement.zzfg.zzbm(r14)     // Catch: java.lang.Throwable -> L90
            com.google.android.gms.internal.measurement.zzfe r6 = r13.zzga()     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = r6.zzbl(r15)     // Catch: java.lang.Throwable -> L90
            r3.zzd(r4, r5, r6, r0)     // Catch: java.lang.Throwable -> L90
            if (r2 == 0) goto L8f
            r2.close()
        L8f:
            return r1
        L90:
            r0 = move-exception
            r1 = r2
        L92:
            if (r1 == 0) goto L97
            r1.close()
        L97:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzh(java.lang.String, java.lang.String):com.google.android.gms.internal.measurement.zzjz");
    }

    @Override // com.google.android.gms.internal.measurement.zzjq
    public final boolean zzhf() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x003d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzhn() throws java.lang.Throwable {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.getWritableDatabase()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L25
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            if (r2 == 0) goto L1a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            r0.close()
            return r1
        L1a:
            r0.close()
            return r1
        L1e:
            r2 = move-exception
            goto L27
        L20:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3b
        L25:
            r2 = move-exception
            r0 = r1
        L27:
            com.google.android.gms.internal.measurement.zzfg r3 = r6.zzge()     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.zzg(r4, r2)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L39
            r0.close()
        L39:
            return r1
        L3a:
            r1 = move-exception
        L3b:
            if (r0 == 0) goto L40
            r0.close()
        L40:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzhn():java.lang.String");
    }

    public final boolean zzho() {
        return zza("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    public final void zzhp() {
        int iDelete;
        zzab();
        zzch();
        if (zzhv()) {
            long j16 = zzgf().zzajx.get();
            long jElapsedRealtime = zzbt().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - j16) > zzew.zzahg.get().longValue()) {
                zzgf().zzajx.set(jElapsedRealtime);
                zzab();
                zzch();
                if (!zzhv() || (iDelete = getWritableDatabase().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzbt().currentTimeMillis()), String.valueOf(zzef.zzhh())})) <= 0) {
                    return;
                }
                zzge().zzit().zzg("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    public final long zzhq() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    public final long zzhr() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public final boolean zzhs() {
        return zza("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean zzht() {
        return zza("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    public final long zzhu() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j16 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j16;
            } catch (SQLiteException e16) {
                zzge().zzim().zzg("Error querying raw events", e16);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzed zzi(java.lang.String r36, java.lang.String r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzi(java.lang.String, java.lang.String):com.google.android.gms.internal.measurement.zzed");
    }

    public final int zzj(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzab();
        zzch();
        try {
            return getWritableDatabase().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e16) {
            zzge().zzim().zzd("Error deleting conditional property", zzfg.zzbm(str), zzga().zzbl(str2), e16);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00af  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzke>> zzk(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.zzch()
            r12.zzab()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r13)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            t0.b r0 = new t0.b
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.getWritableDatabase()
            r9 = 0
            java.lang.String r2 = "event_filters"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "audience_id"
            r10 = 0
            r3[r10] = r4     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "data"
            r11 = 1
            r3[r11] = r4     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "app_id=? AND event_name=?"
            java.lang.String[] r5 = new java.lang.String[]{r13, r14}     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r1 != 0) goto L40
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r14.close()
            return r13
        L40:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            int r2 = r1.length     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzabv r1 = com.google.android.gms.internal.measurement.zzabv.zza(r1, r10, r2)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzke r2 = new com.google.android.gms.internal.measurement.zzke     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.<init>()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.zzb(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.io.IOException -> L73 java.lang.Throwable -> Lab
            int r1 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Object r3 = r0.getOrDefault(r3, r9)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r3 != 0) goto L6d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r0.put(r1, r3)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
        L6d:
            r3.add(r2)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            goto L85
        L71:
            r0 = move-exception
            goto L94
        L73:
            r1 = move-exception
            com.google.android.gms.internal.measurement.zzfg r2 = r12.zzge()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzfi r2 = r2.zzim()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.internal.measurement.zzfg.zzbm(r13)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.zze(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
        L85:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r1 != 0) goto L40
            r14.close()
            return r0
        L8f:
            r13 = move-exception
            goto Lad
        L91:
            r14 = move-exception
            r0 = r14
            r14 = r9
        L94:
            com.google.android.gms.internal.measurement.zzfg r1 = r12.zzge()     // Catch: java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzfi r1 = r1.zzim()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.internal.measurement.zzfg.zzbm(r13)     // Catch: java.lang.Throwable -> Lab
            r1.zze(r2, r13, r0)     // Catch: java.lang.Throwable -> Lab
            if (r14 == 0) goto Laa
            r14.close()
        Laa:
            return r9
        Lab:
            r13 = move-exception
            r9 = r14
        Lad:
            if (r9 == 0) goto Lb2
            r9.close()
        Lb2:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzk(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00af  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzkh>> zzl(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.zzch()
            r12.zzab()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r13)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            t0.b r0 = new t0.b
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.getWritableDatabase()
            r9 = 0
            java.lang.String r2 = "property_filters"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "audience_id"
            r10 = 0
            r3[r10] = r4     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "data"
            r11 = 1
            r3[r11] = r4     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r4 = "app_id=? AND property_name=?"
            java.lang.String[] r5 = new java.lang.String[]{r13, r14}     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r1 != 0) goto L40
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r14.close()
            return r13
        L40:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            int r2 = r1.length     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzabv r1 = com.google.android.gms.internal.measurement.zzabv.zza(r1, r10, r2)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzkh r2 = new com.google.android.gms.internal.measurement.zzkh     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.<init>()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.zzb(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.io.IOException -> L73 java.lang.Throwable -> Lab
            int r1 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Object r3 = r0.getOrDefault(r3, r9)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r3 != 0) goto L6d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r0.put(r1, r3)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
        L6d:
            r3.add(r2)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            goto L85
        L71:
            r0 = move-exception
            goto L94
        L73:
            r1 = move-exception
            com.google.android.gms.internal.measurement.zzfg r2 = r12.zzge()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzfi r2 = r2.zzim()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.internal.measurement.zzfg.zzbm(r13)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            r2.zze(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
        L85:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> Lab
            if (r1 != 0) goto L40
            r14.close()
            return r0
        L8f:
            r13 = move-exception
            goto Lad
        L91:
            r14 = move-exception
            r0 = r14
            r14 = r9
        L94:
            com.google.android.gms.internal.measurement.zzfg r1 = r12.zzge()     // Catch: java.lang.Throwable -> Lab
            com.google.android.gms.internal.measurement.zzfi r1 = r1.zzim()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.internal.measurement.zzfg.zzbm(r13)     // Catch: java.lang.Throwable -> Lab
            r1.zze(r2, r13, r0)     // Catch: java.lang.Throwable -> Lab
            if (r14 == 0) goto Laa
            r14.close()
        Laa:
            return r9
        Lab:
            r13 = move-exception
            r9 = r14
        Lad:
            if (r9 == 0) goto Lb2
            r9.close()
        Lb2:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzl(java.lang.String, java.lang.String):java.util.Map");
    }

    public final long zzm(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzab();
        zzch();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        long j16 = 0;
        try {
            try {
                StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 32);
                sb6.append("select ");
                sb6.append(str2);
                sb6.append(" from app2 where app_id=?");
                long jZza = zza(sb6.toString(), new String[]{str}, -1L);
                if (jZza == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (writableDatabase.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzge().zzim().zze("Failed to insert column (got -1). appId", zzfg.zzbm(str), str2);
                        return -1L;
                    }
                    jZza = 0;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(ConstantsKinda.INTENT_LITEAPP_APPID, str);
                    contentValues2.put(str2, Long.valueOf(1 + jZza));
                    if (writableDatabase.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        zzge().zzim().zze("Failed to update column (got 0). appId", zzfg.zzbm(str), str2);
                        return -1L;
                    }
                    writableDatabase.setTransactionSuccessful();
                    return jZza;
                } catch (SQLiteException e16) {
                    long j17 = jZza;
                    e = e16;
                    j16 = j17;
                    zzge().zzim().zzd("Error inserting column. appId", zzfg.zzbm(str), str2, e);
                    writableDatabase.endTransaction();
                    return j16;
                }
            } catch (SQLiteException e17) {
                e = e17;
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    private final long zza(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j16 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j16;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Database error", str, e16);
                throw e16;
            }
        } catch (Throwable th6) {
            if (0 != 0) {
                cursor.close();
            }
            throw th6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0098, code lost:
    
        zzge().zzim().zzg("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzjz> zzb(java.lang.String r22, java.lang.String r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzb(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final void zzc(List<Long> list) throws SQLException {
        zzab();
        zzch();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzhv()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb6.append("(");
            sb6.append(strJoin);
            sb6.append(")");
            String string = sb6.toString();
            StringBuilder sb7 = new StringBuilder(String.valueOf(string).length() + 80);
            sb7.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb7.append(string);
            sb7.append(" AND retry_count =  2147483647 LIMIT 1");
            if (zza(sb7.toString(), (String[]) null) > 0) {
                zzge().zzip().log("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                StringBuilder sb8 = new StringBuilder(String.valueOf(string).length() + 127);
                sb8.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb8.append(string);
                sb8.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                writableDatabase.execSQL(sb8.toString());
            } catch (SQLiteException e16) {
                zzge().zzim().zzg("Error incrementing retry count. error", e16);
            }
        }
    }

    private final long zza(String str, String[] strArr, long j16) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j16;
                }
                long j17 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j17;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Database error", str, e16);
                throw e16;
            }
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008a, code lost:
    
        zzge().zzim().zzg("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzed> zzb(java.lang.String r40, java.lang.String[] r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zzb(java.lang.String, java.lang.String[]):java.util.List");
    }

    private static Set<String> zzb(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 22);
        sb6.append("SELECT * FROM ");
        sb6.append(str);
        sb6.append(" LIMIT 0");
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb6.toString(), null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0086: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:67:0x0086 */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzkn, java.lang.Long> zza(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.zzab()
            r7.zzch()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.getWritableDatabase()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            r4 = 0
            r3[r4] = r8     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            java.lang.String r5 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            r6 = 1
            r3[r6] = r5     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L70
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            if (r2 != 0) goto L35
            com.google.android.gms.internal.measurement.zzfg r8 = r7.zzge()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            com.google.android.gms.internal.measurement.zzfi r8 = r8.zzit()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            java.lang.String r9 = "Main event not found"
            r8.log(r9)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r1.close()
            return r0
        L35:
            byte[] r2 = r1.getBlob(r4)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            long r5 = r1.getLong(r6)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            int r5 = r2.length     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            com.google.android.gms.internal.measurement.zzabv r2 = com.google.android.gms.internal.measurement.zzabv.zza(r2, r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            com.google.android.gms.internal.measurement.zzkn r4 = new com.google.android.gms.internal.measurement.zzkn     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r4.<init>()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r4.zzb(r2)     // Catch: java.io.IOException -> L56 android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            android.util.Pair r8 = android.util.Pair.create(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r1.close()
            return r8
        L56:
            r2 = move-exception
            com.google.android.gms.internal.measurement.zzfg r3 = r7.zzge()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            com.google.android.gms.internal.measurement.zzfi r3 = r3.zzim()     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.internal.measurement.zzfg.zzbm(r8)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r3.zzd(r4, r8, r9, r2)     // Catch: android.database.sqlite.SQLiteException -> L6c java.lang.Throwable -> L85
            r1.close()
            return r0
        L6c:
            r8 = move-exception
            goto L72
        L6e:
            r8 = move-exception
            goto L87
        L70:
            r8 = move-exception
            r1 = r0
        L72:
            com.google.android.gms.internal.measurement.zzfg r9 = r7.zzge()     // Catch: java.lang.Throwable -> L85
            com.google.android.gms.internal.measurement.zzfi r9 = r9.zzim()     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = "Error selecting main event"
            r9.zzg(r2, r8)     // Catch: java.lang.Throwable -> L85
            if (r1 == 0) goto L84
            r1.close()
        L84:
            return r0
        L85:
            r8 = move-exception
            r0 = r1
        L87:
            if (r0 == 0) goto L8c
            r0.close()
        L8c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zza(java.lang.String, java.lang.Long):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzej zza(long r23, java.lang.String r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzei.zza(long, java.lang.String, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.internal.measurement.zzej");
    }

    private final Object zza(Cursor cursor, int i16) {
        int type = cursor.getType(i16);
        if (type == 0) {
            zzge().zzim().log("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i16));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i16));
        }
        if (type == 3) {
            return cursor.getString(i16);
        }
        if (type != 4) {
            zzge().zzim().zzg("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        zzge().zzim().log("Loaded invalid blob type value, ignoring it");
        return null;
    }

    private static void zza(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    public final void zza(zzdy zzdyVar) {
        Preconditions.checkNotNull(zzdyVar);
        zzab();
        zzch();
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzdyVar.zzah());
        contentValues.put("app_instance_id", zzdyVar.getAppInstanceId());
        contentValues.put("gmp_app_id", zzdyVar.getGmpAppId());
        contentValues.put("resettable_device_id_hash", zzdyVar.zzgi());
        contentValues.put("last_bundle_index", Long.valueOf(zzdyVar.zzgq()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzdyVar.zzgk()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzdyVar.zzgl()));
        contentValues.put("app_version", zzdyVar.zzag());
        contentValues.put("app_store", zzdyVar.zzgn());
        contentValues.put("gmp_version", Long.valueOf(zzdyVar.zzgo()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzdyVar.zzgp()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzdyVar.isMeasurementEnabled()));
        contentValues.put("day", Long.valueOf(zzdyVar.zzgu()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzdyVar.zzgv()));
        contentValues.put("daily_events_count", Long.valueOf(zzdyVar.zzgw()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzdyVar.zzgx()));
        contentValues.put("config_fetched_time", Long.valueOf(zzdyVar.zzgr()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzdyVar.zzgs()));
        contentValues.put("app_version_int", Long.valueOf(zzdyVar.zzgm()));
        contentValues.put("firebase_instance_id", zzdyVar.zzgj());
        contentValues.put("daily_error_events_count", Long.valueOf(zzdyVar.zzgz()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzdyVar.zzgy()));
        contentValues.put("health_monitor_sample", zzdyVar.zzha());
        contentValues.put("android_id", Long.valueOf(zzdyVar.zzhc()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzdyVar.zzhd()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(zzdyVar.zzhe()));
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase.update("apps", contentValues, "app_id = ?", new String[]{zzdyVar.zzah()}) == 0 && writableDatabase.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzge().zzim().zzg("Failed to insert/update app (got -1). appId", zzfg.zzbm(zzdyVar.zzah()));
            }
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Error storing app. appId", zzfg.zzbm(zzdyVar.zzah()), e16);
        }
    }

    public final void zza(zzeq zzeqVar) {
        Preconditions.checkNotNull(zzeqVar);
        zzab();
        zzch();
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzeqVar.zzti);
        contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzeqVar.name);
        contentValues.put("lifetime_count", Long.valueOf(zzeqVar.zzafr));
        contentValues.put("current_bundle_count", Long.valueOf(zzeqVar.zzafs));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzeqVar.zzaft));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzeqVar.zzafu));
        contentValues.put("last_sampled_complex_event_id", zzeqVar.zzafv);
        contentValues.put("last_sampling_rate", zzeqVar.zzafw);
        Boolean bool = zzeqVar.zzafx;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (getWritableDatabase().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                zzge().zzim().zzg("Failed to insert/update event aggregates (got -1). appId", zzfg.zzbm(zzeqVar.zzti));
            }
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Error storing event aggregates. appId", zzfg.zzbm(zzeqVar.zzti), e16);
        }
    }

    public static void zza(zzfg zzfgVar, SQLiteDatabase sQLiteDatabase) {
        if (zzfgVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            zzfgVar.zzip().log("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzfgVar.zzip().log("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzfgVar.zzip().log("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzfgVar.zzip().log("Failed to turn on database write permission for owner");
    }

    public static void zza(zzfg zzfgVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws SQLException {
        if (zzfgVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        if (!zza(zzfgVar, sQLiteDatabase, str)) {
            sQLiteDatabase.execSQL(str2);
        }
        try {
            Set<String> setZzb = zzb(sQLiteDatabase, str);
            for (String str4 : str3.split(",")) {
                if (!setZzb.remove(str4)) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 35 + String.valueOf(str4).length());
                    sb6.append("Table ");
                    sb6.append(str);
                    sb6.append(" is missing required column: ");
                    sb6.append(str4);
                    throw new SQLiteException(sb6.toString());
                }
            }
            if (strArr != null) {
                for (int i16 = 0; i16 < strArr.length; i16 += 2) {
                    if (!setZzb.remove(strArr[i16])) {
                        sQLiteDatabase.execSQL(strArr[i16 + 1]);
                    }
                }
            }
            if (setZzb.isEmpty()) {
                return;
            }
            zzfgVar.zzip().zze("Table has extra columns. table, columns", str, TextUtils.join(", ", setZzb));
        } catch (SQLiteException e16) {
            zzfgVar.zzim().zzg("Failed to verify columns on table that was just created", str);
            throw e16;
        }
    }

    public final void zza(String str, zzkd[] zzkdVarArr) {
        boolean z16;
        zzfi zzfiVarZzip;
        String str2;
        Object objZzbm;
        Object obj;
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzkdVarArr);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            zzch();
            zzab();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase writableDatabase2 = getWritableDatabase();
            writableDatabase2.delete("property_filters", "app_id=?", new String[]{str});
            writableDatabase2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzkd zzkdVar : zzkdVarArr) {
                zzch();
                zzab();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzkdVar);
                Preconditions.checkNotNull(zzkdVar.zzarn);
                Preconditions.checkNotNull(zzkdVar.zzarm);
                Integer num = zzkdVar.zzarl;
                if (num != null) {
                    int iIntValue = num.intValue();
                    zzke[] zzkeVarArr = zzkdVar.zzarn;
                    int length = zzkeVarArr.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length) {
                            for (zzkh zzkhVar : zzkdVar.zzarm) {
                                if (zzkhVar.zzarp == null) {
                                    zzfiVarZzip = zzge().zzip();
                                    str2 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
                                    objZzbm = zzfg.zzbm(str);
                                    obj = zzkdVar.zzarl;
                                }
                            }
                            zzke[] zzkeVarArr2 = zzkdVar.zzarn;
                            int length2 = zzkeVarArr2.length;
                            int i17 = 0;
                            while (true) {
                                if (i17 >= length2) {
                                    z16 = true;
                                    break;
                                } else {
                                    if (!zza(str, iIntValue, zzkeVarArr2[i17])) {
                                        z16 = false;
                                        break;
                                    }
                                    i17++;
                                }
                            }
                            if (z16) {
                                zzkh[] zzkhVarArr = zzkdVar.zzarm;
                                int length3 = zzkhVarArr.length;
                                int i18 = 0;
                                while (true) {
                                    if (i18 >= length3) {
                                        break;
                                    }
                                    if (!zza(str, iIntValue, zzkhVarArr[i18])) {
                                        z16 = false;
                                        break;
                                    }
                                    i18++;
                                }
                            }
                            if (!z16) {
                                zzch();
                                zzab();
                                Preconditions.checkNotEmpty(str);
                                SQLiteDatabase writableDatabase3 = getWritableDatabase();
                                writableDatabase3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iIntValue)});
                                writableDatabase3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iIntValue)});
                            }
                        } else {
                            if (zzkeVarArr[i16].zzarp == null) {
                                zzfiVarZzip = zzge().zzip();
                                str2 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
                                objZzbm = zzfg.zzbm(str);
                                obj = zzkdVar.zzarl;
                                break;
                            }
                            i16++;
                        }
                    }
                    zzfiVarZzip.zze(str2, objZzbm, obj);
                    break;
                } else {
                    zzge().zzip().zzg("Audience with no ID. appId", zzfg.zzbm(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzkd zzkdVar2 : zzkdVarArr) {
                arrayList.add(zzkdVar2.zzarl);
            }
            zza(str, arrayList);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public final boolean zza(zzed zzedVar) {
        Preconditions.checkNotNull(zzedVar);
        zzab();
        zzch();
        if (zzh(zzedVar.packageName, zzedVar.zzaep.name) == null && zza("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzedVar.packageName}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzedVar.packageName);
        contentValues.put(b.ORIGIN, zzedVar.origin);
        contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzedVar.zzaep.name);
        zza(contentValues, "value", zzedVar.zzaep.getValue());
        contentValues.put("active", Boolean.valueOf(zzedVar.active));
        contentValues.put("trigger_event_name", zzedVar.triggerEventName);
        contentValues.put("trigger_timeout", Long.valueOf(zzedVar.triggerTimeout));
        zzgb();
        contentValues.put("timed_out_event", zzka.zza(zzedVar.zzaeq));
        contentValues.put("creation_timestamp", Long.valueOf(zzedVar.creationTimestamp));
        zzgb();
        contentValues.put("triggered_event", zzka.zza(zzedVar.zzaer));
        contentValues.put("triggered_timestamp", Long.valueOf(zzedVar.zzaep.zzaqz));
        contentValues.put("time_to_live", Long.valueOf(zzedVar.timeToLive));
        zzgb();
        contentValues.put("expired_event", zzka.zza(zzedVar.zzaes));
        try {
            if (getWritableDatabase().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzge().zzim().zzg("Failed to insert/update conditional user property (got -1)", zzfg.zzbm(zzedVar.packageName));
            return true;
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Error storing conditional user property", zzfg.zzbm(zzedVar.packageName), e16);
            return true;
        }
    }

    public final boolean zza(zzep zzepVar, long j16, boolean z16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzfi zzfiVarZzim;
        Object objZzbm;
        String str;
        zzab();
        zzch();
        Preconditions.checkNotNull(zzepVar);
        Preconditions.checkNotEmpty(zzepVar.zzti);
        zzkn zzknVar = new zzkn();
        zzknVar.zzatc = Long.valueOf(zzepVar.zzafp);
        zzknVar.zzata = new zzko[zzepVar.zzafq.size()];
        Iterator<String> it = zzepVar.zzafq.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            String next = it.next();
            zzko zzkoVar = new zzko();
            zzknVar.zzata[i16] = zzkoVar;
            zzkoVar.name = next;
            zzgb().zza(zzkoVar, zzepVar.zzafq.get(next));
            i16++;
        }
        try {
            int iZzvm = zzknVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzknVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            zzge().zzit().zze("Saving event, name, data size", zzga().zzbj(zzepVar.name), Integer.valueOf(iZzvm));
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzepVar.zzti);
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzepVar.name);
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(zzepVar.timestamp));
            contentValues.put("metadata_fingerprint", Long.valueOf(j16));
            contentValues.put("data", bArr);
            contentValues.put("realtime", Integer.valueOf(z16 ? 1 : 0));
            try {
                if (getWritableDatabase().insert("raw_events", null, contentValues) != -1) {
                    return true;
                }
                zzge().zzim().zzg("Failed to insert raw event (got -1). appId", zzfg.zzbm(zzepVar.zzti));
                return false;
            } catch (SQLiteException e16) {
                e = e16;
                zzfiVarZzim = zzge().zzim();
                objZzbm = zzfg.zzbm(zzepVar.zzti);
                str = "Error storing raw event. appId";
                zzfiVarZzim.zze(str, objZzbm, e);
                return false;
            }
        } catch (IOException e17) {
            e = e17;
            zzfiVarZzim = zzge().zzim();
            objZzbm = zzfg.zzbm(zzepVar.zzti);
            str = "Data loss. Failed to serialize event params/data. appId";
        }
    }

    private static boolean zza(zzfg zzfgVar, SQLiteDatabase sQLiteDatabase, String str) {
        if (zzfgVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{TPReportKeys.PlayerStep.PLAYER_TRACK_NAME}, "name=?", new String[]{str}, null, null, null);
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
                return zMoveToFirst;
            } catch (SQLiteException e16) {
                zzfgVar.zzip().zze("Error querying for table", str, e16);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th6) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th6;
        }
    }

    public final boolean zza(zzjz zzjzVar) {
        Preconditions.checkNotNull(zzjzVar);
        zzab();
        zzch();
        if (zzh(zzjzVar.zzti, zzjzVar.name) == null) {
            if (zzka.zzcc(zzjzVar.name)) {
                if (zza("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzjzVar.zzti}) >= 25) {
                    return false;
                }
            } else if (zza("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzjzVar.zzti, zzjzVar.origin}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzjzVar.zzti);
        contentValues.put(b.ORIGIN, zzjzVar.origin);
        contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zzjzVar.name);
        contentValues.put("set_timestamp", Long.valueOf(zzjzVar.zzaqz));
        zza(contentValues, "value", zzjzVar.value);
        try {
            if (getWritableDatabase().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            zzge().zzim().zzg("Failed to insert/update user property (got -1). appId", zzfg.zzbm(zzjzVar.zzti));
            return true;
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Error storing user property. appId", zzfg.zzbm(zzjzVar.zzti), e16);
            return true;
        }
    }

    public final boolean zza(zzkq zzkqVar, boolean z16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzfi zzfiVarZzim;
        Object objZzbm;
        String str;
        zzab();
        zzch();
        Preconditions.checkNotNull(zzkqVar);
        Preconditions.checkNotEmpty(zzkqVar.zzti);
        Preconditions.checkNotNull(zzkqVar.zzatm);
        zzhp();
        long jCurrentTimeMillis = zzbt().currentTimeMillis();
        if (zzkqVar.zzatm.longValue() < jCurrentTimeMillis - zzef.zzhh() || zzkqVar.zzatm.longValue() > zzef.zzhh() + jCurrentTimeMillis) {
            zzge().zzip().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzfg.zzbm(zzkqVar.zzti), Long.valueOf(jCurrentTimeMillis), zzkqVar.zzatm);
        }
        try {
            int iZzvm = zzkqVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzkqVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            byte[] bArrZza = zzgb().zza(bArr);
            zzge().zzit().zzg("Saving bundle, size", Integer.valueOf(bArrZza.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, zzkqVar.zzti);
            contentValues.put("bundle_end_timestamp", zzkqVar.zzatm);
            contentValues.put("data", bArrZza);
            contentValues.put("has_realtime", Integer.valueOf(z16 ? 1 : 0));
            Integer num = zzkqVar.zzauj;
            if (num != null) {
                contentValues.put("retry_count", num);
            }
            try {
                if (getWritableDatabase().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzge().zzim().zzg("Failed to insert bundle (got -1). appId", zzfg.zzbm(zzkqVar.zzti));
                return false;
            } catch (SQLiteException e16) {
                e = e16;
                zzfiVarZzim = zzge().zzim();
                objZzbm = zzfg.zzbm(zzkqVar.zzti);
                str = "Error storing bundle. appId";
                zzfiVarZzim.zze(str, objZzbm, e);
                return false;
            }
        } catch (IOException e17) {
            e = e17;
            zzfiVarZzim = zzge().zzim();
            objZzbm = zzfg.zzbm(zzkqVar.zzti);
            str = "Data loss. Failed to serialize bundle. appId";
        }
    }

    private final boolean zza(String str, int i16, zzke zzkeVar) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzkeVar);
        if (TextUtils.isEmpty(zzkeVar.zzarq)) {
            zzge().zzip().zzd("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzfg.zzbm(str), Integer.valueOf(i16), String.valueOf(zzkeVar.zzarp));
            return false;
        }
        try {
            int iZzvm = zzkeVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzkeVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, str);
            contentValues.put("audience_id", Integer.valueOf(i16));
            contentValues.put("filter_id", zzkeVar.zzarp);
            contentValues.put("event_name", zzkeVar.zzarq);
            contentValues.put("data", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                    return true;
                }
                zzge().zzim().zzg("Failed to insert event filter (got -1). appId", zzfg.zzbm(str));
                return true;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Error storing event filter. appId", zzfg.zzbm(str), e16);
                return false;
            }
        } catch (IOException e17) {
            zzge().zzim().zze("Configuration loss. Failed to serialize event filter. appId", zzfg.zzbm(str), e17);
            return false;
        }
    }

    private final boolean zza(String str, int i16, zzkh zzkhVar) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        zzch();
        zzab();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzkhVar);
        if (TextUtils.isEmpty(zzkhVar.zzasf)) {
            zzge().zzip().zzd("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzfg.zzbm(str), Integer.valueOf(i16), String.valueOf(zzkhVar.zzarp));
            return false;
        }
        try {
            int iZzvm = zzkhVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzkhVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, str);
            contentValues.put("audience_id", Integer.valueOf(i16));
            contentValues.put("filter_id", zzkhVar.zzarp);
            contentValues.put("property_name", zzkhVar.zzasf);
            contentValues.put("data", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                    return true;
                }
                zzge().zzim().zzg("Failed to insert property filter (got -1). appId", zzfg.zzbm(str));
                return false;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Error storing property filter. appId", zzfg.zzbm(str), e16);
                return false;
            }
        } catch (IOException e17) {
            zzge().zzim().zze("Configuration loss. Failed to serialize property filter. appId", zzfg.zzbm(str), e17);
            return false;
        }
    }

    public final boolean zza(String str, Long l16, long j16, zzkn zzknVar) {
        zzab();
        zzch();
        Preconditions.checkNotNull(zzknVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l16);
        try {
            int iZzvm = zzknVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzknVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            zzge().zzit().zze("Saving complex main event, appId, data size", zzga().zzbj(str), Integer.valueOf(iZzvm));
            ContentValues contentValues = new ContentValues();
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, str);
            contentValues.put("event_id", l16);
            contentValues.put("children_to_process", Long.valueOf(j16));
            contentValues.put("main_event", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                    return true;
                }
                zzge().zzim().zzg("Failed to insert complex main event (got -1). appId", zzfg.zzbm(str));
                return false;
            } catch (SQLiteException e16) {
                zzge().zzim().zze("Error storing complex main event. appId", zzfg.zzbm(str), e16);
                return false;
            }
        } catch (IOException e17) {
            zzge().zzim().zzd("Data loss. Failed to serialize event params/data. appId, eventId", zzfg.zzbm(str), l16, e17);
            return false;
        }
    }

    private final boolean zza(String str, List<Integer> list) {
        Preconditions.checkNotEmpty(str);
        zzch();
        zzab();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            long jZza = zza("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, zzgg().zzb(str, zzew.zzahn)));
            if (jZza <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < list.size(); i16++) {
                Integer num = list.get(i16);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String strJoin = TextUtils.join(",", arrayList);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb6.append("(");
            sb6.append(strJoin);
            sb6.append(")");
            String string = sb6.toString();
            StringBuilder sb7 = new StringBuilder(String.valueOf(string).length() + 140);
            sb7.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb7.append(string);
            sb7.append(" order by rowid desc limit -1 offset ?)");
            return writableDatabase.delete("audience_filter_values", sb7.toString(), new String[]{str, Integer.toString(iMax)}) > 0;
        } catch (SQLiteException e16) {
            zzge().zzim().zze("Database error querying filters. appId", zzfg.zzbm(str), e16);
            return false;
        }
    }
}
