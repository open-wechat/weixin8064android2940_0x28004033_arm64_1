package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import oa.a;
import t0.b;

/* loaded from: classes14.dex */
public class zzjr implements zzec {
    private zzgl zzacw;
    zzgf zzaqa;
    zzfk zzaqb;
    private zzei zzaqc;
    private zzfp zzaqd;
    private zzjn zzaqe;
    private zzeb zzaqf;
    private boolean zzaqg;
    private long zzaqh;
    private List<Runnable> zzaqi;
    private int zzaqj;
    private int zzaqk;
    private boolean zzaql;
    private boolean zzaqm;
    private boolean zzaqn;
    private FileLock zzaqo;
    private FileChannel zzaqp;
    private List<Long> zzaqq;
    private List<Long> zzaqr;
    long zzaqs;
    private boolean zzvo = false;

    private final int zza(FileChannel fileChannel) throws IOException {
        zzab();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzge().zzim().log("Bad channel to read from");
            return 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int i16 = fileChannel.read(byteBufferAllocate);
            if (i16 == 4) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.getInt();
            }
            if (i16 != -1) {
                zzge().zzip().zzg("Unexpected data length. Bytes read", Integer.valueOf(i16));
            }
            return 0;
        } catch (IOException e16) {
            zzge().zzim().zzg("Failed to read from channel", e16);
            return 0;
        }
    }

    private final void zzb(zzdy zzdyVar) {
        b bVar;
        zzab();
        if (TextUtils.isEmpty(zzdyVar.getGmpAppId())) {
            zzb(zzdyVar.zzah(), 204, null, null, null);
            return;
        }
        String gmpAppId = zzdyVar.getGmpAppId();
        String appInstanceId = zzdyVar.getAppInstanceId();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderEncodedAuthority = builder.scheme(zzew.zzagm.get()).encodedAuthority(zzew.zzagn.get());
        String strValueOf = String.valueOf(gmpAppId);
        builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", appInstanceId).appendQueryParameter("platform", Platform.ANDROID).appendQueryParameter("gmp_version", "12451");
        String string = builder.build().toString();
        try {
            URL url = new URL(string);
            zzge().zzit().zzg("Fetching remote configuration", zzdyVar.zzah());
            zzkk zzkkVarZzbu = zzkm().zzbu(zzdyVar.zzah());
            String strZzbv = zzkm().zzbv(zzdyVar.zzah());
            if (zzkkVarZzbu == null || TextUtils.isEmpty(strZzbv)) {
                bVar = null;
            } else {
                bVar = new b();
                bVar.put("If-Modified-Since", strZzbv);
            }
            this.zzaql = true;
            zzfk zzfkVarZzkn = zzkn();
            String strZzah = zzdyVar.zzah();
            zzjt zzjtVar = new zzjt(this);
            zzfkVarZzkn.zzab();
            zzfkVarZzkn.zzch();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzjtVar);
            zzfkVarZzkn.zzgd().zzd(new zzfo(zzfkVarZzkn, strZzah, url, null, bVar, zzjtVar));
        } catch (MalformedURLException unused) {
            zzge().zzim().zze("Failed to parse config URL. Not fetching. appId", zzfg.zzbm(zzdyVar.zzah()), string);
        }
    }

    private final Boolean zzc(zzdy zzdyVar) {
        try {
            if (zzdyVar.zzgm() != -2147483648L) {
                if (zzdyVar.zzgm() == Wrappers.packageManager(getContext()).getPackageInfo(zzdyVar.zzah(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = Wrappers.packageManager(getContext()).getPackageInfo(zzdyVar.zzah(), 0).versionName;
                if (zzdyVar.zzag() != null && zzdyVar.zzag().equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzdy zzg(com.google.android.gms.internal.measurement.zzdz r8) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zzg(com.google.android.gms.internal.measurement.zzdz):com.google.android.gms.internal.measurement.zzdy");
    }

    private final zzgf zzkm() {
        zza(this.zzaqa);
        return this.zzaqa;
    }

    private final zzfp zzko() {
        zzfp zzfpVar = this.zzaqd;
        if (zzfpVar != null) {
            return zzfpVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final zzjn zzkp() {
        zza(this.zzaqe);
        return this.zzaqe;
    }

    private final long zzkr() {
        long jCurrentTimeMillis = zzbt().currentTimeMillis();
        zzfr zzfrVarZzgf = zzgf();
        zzfrVarZzgf.zzch();
        zzfrVarZzgf.zzab();
        long jNextInt = zzfrVarZzgf.zzajy.get();
        if (jNextInt == 0) {
            jNextInt = zzfrVarZzgf.zzgb().zzlc().nextInt(Downloads.MAX_RETYR_AFTER) + 1;
            zzfrVarZzgf.zzajy.set(jNextInt);
        }
        return ((((jCurrentTimeMillis + jNextInt) / 1000) / 60) / 60) / 24;
    }

    private final boolean zzkt() {
        zzab();
        zzkq();
        return zzix().zzhs() || !TextUtils.isEmpty(zzix().zzhn());
    }

    private final void zzku() {
        zzex<Long> zzexVar;
        long jMax;
        zzab();
        zzkq();
        if (zzky()) {
            if (this.zzaqh > 0) {
                long jAbs = 3600000 - Math.abs(zzbt().elapsedRealtime() - this.zzaqh);
                if (jAbs > 0) {
                    zzge().zzit().zzg("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                    zzko().unregister();
                    zzkp().cancel();
                    return;
                }
                this.zzaqh = 0L;
            }
            if (!this.zzacw.zzjv() || !zzkt()) {
                zzge().zzit().log("Nothing to upload or uploading impossible");
                zzko().unregister();
                zzkp().cancel();
                return;
            }
            long jCurrentTimeMillis = zzbt().currentTimeMillis();
            long jMax2 = Math.max(0L, zzew.zzahi.get().longValue());
            boolean z16 = zzix().zzht() || zzix().zzho();
            if (z16) {
                String strZzhj = zzgg().zzhj();
                zzexVar = (TextUtils.isEmpty(strZzhj) || ".none.".equals(strZzhj)) ? zzew.zzahc : zzew.zzahd;
            } else {
                zzexVar = zzew.zzahb;
            }
            long jMax3 = Math.max(0L, zzexVar.get().longValue());
            long j16 = zzgf().zzaju.get();
            long j17 = zzgf().zzajv.get();
            long jMax4 = Math.max(zzix().zzhq(), zzix().zzhr());
            if (jMax4 == 0) {
                jMax = 0;
            } else {
                long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
                long jAbs3 = jCurrentTimeMillis - Math.abs(j16 - jCurrentTimeMillis);
                long jAbs4 = jCurrentTimeMillis - Math.abs(j17 - jCurrentTimeMillis);
                long jMax5 = Math.max(jAbs3, jAbs4);
                jMax = jAbs2 + jMax2;
                if (z16 && jMax5 > 0) {
                    jMax = Math.min(jAbs2, jMax5) + jMax3;
                }
                if (!zzgb().zza(jMax5, jMax3)) {
                    jMax = jMax5 + jMax3;
                }
                if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                    for (int i16 = 0; i16 < Math.min(20, Math.max(0, zzew.zzahk.get().intValue())); i16++) {
                        jMax += Math.max(0L, zzew.zzahj.get().longValue()) * (1 << i16);
                        if (jMax > jAbs4) {
                            break;
                        }
                    }
                    jMax = 0;
                }
            }
            if (jMax == 0) {
                zzge().zzit().log("Next upload time is 0");
                zzko().unregister();
                zzkp().cancel();
                return;
            }
            if (!zzkn().zzex()) {
                zzge().zzit().log("No network");
                zzko().zzeu();
                zzkp().cancel();
                return;
            }
            long j18 = zzgf().zzajw.get();
            long jMax6 = Math.max(0L, zzew.zzagz.get().longValue());
            if (!zzgb().zza(j18, jMax6)) {
                jMax = Math.max(jMax, j18 + jMax6);
            }
            zzko().unregister();
            long jCurrentTimeMillis2 = jMax - zzbt().currentTimeMillis();
            if (jCurrentTimeMillis2 <= 0) {
                jCurrentTimeMillis2 = Math.max(0L, zzew.zzahe.get().longValue());
                zzgf().zzaju.set(zzbt().currentTimeMillis());
            }
            zzge().zzit().zzg("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
            zzkp().zzh(jCurrentTimeMillis2);
        }
    }

    private final void zzkv() {
        zzab();
        if (this.zzaql || this.zzaqm || this.zzaqn) {
            zzge().zzit().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzaql), Boolean.valueOf(this.zzaqm), Boolean.valueOf(this.zzaqn));
            return;
        }
        zzge().zzit().log("Stopping uploading service(s)");
        List<Runnable> list = this.zzaqi;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.zzaqi.clear();
    }

    private final boolean zzkw() throws IOException {
        zzfi zzfiVarZzim;
        String str;
        zzab();
        try {
            FileChannel channel = new RandomAccessFile(new File(getContext().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.zzaqp = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.zzaqo = fileLockTryLock;
            if (fileLockTryLock != null) {
                zzge().zzit().log("Storage concurrent access okay");
                return true;
            }
            zzge().zzim().log("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e16) {
            e = e16;
            zzfiVarZzim = zzge().zzim();
            str = "Failed to acquire storage lock";
            zzfiVarZzim.zzg(str, e);
            return false;
        } catch (IOException e17) {
            e = e17;
            zzfiVarZzim = zzge().zzim();
            str = "Failed to access storage lock file";
            zzfiVarZzim.zzg(str, e);
            return false;
        }
    }

    private final boolean zzky() {
        zzab();
        zzkq();
        return this.zzaqg;
    }

    @Override // com.google.android.gms.internal.measurement.zzec
    public Context getContext() {
        return this.zzacw.getContext();
    }

    public void start() {
        zzab();
        zzix().zzhp();
        if (zzgf().zzaju.get() == 0) {
            zzgf().zzaju.set(zzbt().currentTimeMillis());
        }
        zzku();
    }

    public void zzab() {
        zzgd().zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzec
    public Clock zzbt() {
        return this.zzacw.zzbt();
    }

    public final zzdz zzcb(String str) {
        String str2;
        zzfi zzfiVarZzis;
        Object objZzbm;
        String str3 = str;
        zzdy zzdyVarZzbc = zzix().zzbc(str3);
        if (zzdyVarZzbc == null || TextUtils.isEmpty(zzdyVarZzbc.zzag())) {
            str2 = "No app data available; dropping";
            objZzbm = str3;
            zzfiVarZzis = zzge().zzis();
        } else {
            Boolean boolZzc = zzc(zzdyVarZzbc);
            if (boolZzc == null || boolZzc.booleanValue()) {
                return new zzdz(str, zzdyVarZzbc.getGmpAppId(), zzdyVarZzbc.zzag(), zzdyVarZzbc.zzgm(), zzdyVarZzbc.zzgn(), zzdyVarZzbc.zzgo(), zzdyVarZzbc.zzgp(), (String) null, zzdyVarZzbc.isMeasurementEnabled(), false, zzdyVarZzbc.zzgj(), zzdyVarZzbc.zzhc(), 0L, 0, zzdyVarZzbc.zzhd(), zzdyVarZzbc.zzhe(), false);
            }
            zzfi zzfiVarZzim = zzge().zzim();
            str2 = "App version does not match; dropping. appId";
            objZzbm = zzfg.zzbm(str);
            zzfiVarZzis = zzfiVarZzim;
        }
        zzfiVarZzis.zzg(str2, objZzbm);
        return null;
    }

    public final void zzd(zzdz zzdzVar) {
        if (this.zzaqq != null) {
            ArrayList arrayList = new ArrayList();
            this.zzaqr = arrayList;
            arrayList.addAll(this.zzaqq);
        }
        zzei zzeiVarZzix = zzix();
        String str = zzdzVar.packageName;
        Preconditions.checkNotEmpty(str);
        zzeiVarZzix.zzab();
        zzeiVarZzix.zzch();
        try {
            SQLiteDatabase writableDatabase = zzeiVarZzix.getWritableDatabase();
            String[] strArr = {str};
            int iDelete = writableDatabase.delete("apps", "app_id=?", strArr) + 0 + writableDatabase.delete("events", "app_id=?", strArr) + writableDatabase.delete("user_attributes", "app_id=?", strArr) + writableDatabase.delete("conditional_properties", "app_id=?", strArr) + writableDatabase.delete("raw_events", "app_id=?", strArr) + writableDatabase.delete("raw_events_metadata", "app_id=?", strArr) + writableDatabase.delete("queue", "app_id=?", strArr) + writableDatabase.delete("audience_filter_values", "app_id=?", strArr) + writableDatabase.delete("main_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                zzeiVarZzix.zzge().zzit().zze("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e16) {
            zzeiVarZzix.zzge().zzim().zze("Error resetting analytics data. appId, error", zzfg.zzbm(str), e16);
        }
        zzdz zzdzVarZza = zza(getContext(), zzdzVar.packageName, zzdzVar.zzadm, zzdzVar.zzadw, zzdzVar.zzady, zzdzVar.zzadz, zzdzVar.zzaem);
        if (!zzgg().zzaz(zzdzVar.packageName) || zzdzVar.zzadw) {
            zzf(zzdzVarZza);
        }
    }

    public final void zze(zzdz zzdzVar) {
        zzab();
        zzkq();
        Preconditions.checkNotEmpty(zzdzVar.packageName);
        zzg(zzdzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x01eb A[Catch: all -> 0x03ca, TRY_LEAVE, TryCatch #2 {all -> 0x03ca, blocks: (B:155:0x0095, B:157:0x00a3, B:159:0x00a9, B:161:0x00b5, B:162:0x00db, B:164:0x0124, B:167:0x0137, B:170:0x014c, B:173:0x0159, B:175:0x0166, B:183:0x01ca, B:185:0x01cf, B:186:0x01d7, B:191:0x01eb, B:194:0x01fc, B:196:0x0247, B:198:0x024b, B:199:0x0250, B:201:0x025a, B:230:0x02fe, B:232:0x0319, B:233:0x031c, B:234:0x032d, B:243:0x0381, B:244:0x039c, B:248:0x03bb, B:203:0x026f, B:208:0x0297, B:210:0x029f, B:212:0x02a5, B:214:0x02ab, B:218:0x02b5, B:219:0x02c3, B:224:0x02ec, B:226:0x02f2, B:227:0x02f5, B:229:0x02fb, B:222:0x02d6, B:206:0x0280, B:237:0x0337, B:239:0x0368, B:241:0x036c, B:242:0x036f, B:245:0x03a0, B:247:0x03a4, B:188:0x01de, B:177:0x018d, B:179:0x0198, B:181:0x01a4), top: B:258:0x0095, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03a0 A[Catch: all -> 0x03ca, TryCatch #2 {all -> 0x03ca, blocks: (B:155:0x0095, B:157:0x00a3, B:159:0x00a9, B:161:0x00b5, B:162:0x00db, B:164:0x0124, B:167:0x0137, B:170:0x014c, B:173:0x0159, B:175:0x0166, B:183:0x01ca, B:185:0x01cf, B:186:0x01d7, B:191:0x01eb, B:194:0x01fc, B:196:0x0247, B:198:0x024b, B:199:0x0250, B:201:0x025a, B:230:0x02fe, B:232:0x0319, B:233:0x031c, B:234:0x032d, B:243:0x0381, B:244:0x039c, B:248:0x03bb, B:203:0x026f, B:208:0x0297, B:210:0x029f, B:212:0x02a5, B:214:0x02ab, B:218:0x02b5, B:219:0x02c3, B:224:0x02ec, B:226:0x02f2, B:227:0x02f5, B:229:0x02fb, B:222:0x02d6, B:206:0x0280, B:237:0x0337, B:239:0x0368, B:241:0x036c, B:242:0x036f, B:245:0x03a0, B:247:0x03a4, B:188:0x01de, B:177:0x018d, B:179:0x0198, B:181:0x01a4), top: B:258:0x0095, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzf(com.google.android.gms.internal.measurement.zzdz r23) {
        /*
            Method dump skipped, instructions count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zzf(com.google.android.gms.internal.measurement.zzdz):void");
    }

    public zzeo zzfw() {
        return this.zzacw.zzfw();
    }

    public zzfe zzga() {
        return this.zzacw.zzga();
    }

    public zzka zzgb() {
        return this.zzacw.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzec
    public zzgg zzgd() {
        return this.zzacw.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzec
    public zzfg zzge() {
        return this.zzacw.zzge();
    }

    public zzfr zzgf() {
        return this.zzacw.zzgf();
    }

    public zzef zzgg() {
        return this.zzacw.zzgg();
    }

    public final String zzh(zzdz zzdzVar) {
        try {
            return (String) zzgd().zzb(new zzju(this, zzdzVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e16) {
            zzge().zzim().zze("Failed to get app instance id. appId", zzfg.zzbm(zzdzVar.packageName), e16);
            return null;
        }
    }

    public final zzeb zziw() {
        zza(this.zzaqf);
        return this.zzaqf;
    }

    public final zzei zzix() {
        zza(this.zzaqc);
        return this.zzaqc;
    }

    public final zzfk zzkn() {
        zza(this.zzaqb);
        return this.zzaqb;
    }

    public final void zzkq() {
        if (!this.zzvo) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final void zzks() {
        zzdy zzdyVarZzbc;
        String str;
        zzfi zzfiVarZzit;
        String str2;
        zzab();
        zzkq();
        this.zzaqn = true;
        try {
            Boolean boolZzkf = this.zzacw.zzfx().zzkf();
            if (boolZzkf == null) {
                zzfiVarZzit = zzge().zzip();
                str2 = "Upload data called on the client side before use of service was decided";
            } else {
                if (!boolZzkf.booleanValue()) {
                    if (this.zzaqh > 0) {
                        zzku();
                    } else {
                        zzab();
                        if (this.zzaqq != null) {
                            zzfiVarZzit = zzge().zzit();
                            str2 = "Uploading requested multiple times";
                        } else if (zzkn().zzex()) {
                            long jCurrentTimeMillis = zzbt().currentTimeMillis();
                            zzd(null, jCurrentTimeMillis - zzef.zzhi());
                            long j16 = zzgf().zzaju.get();
                            if (j16 != 0) {
                                zzge().zzis().zzg("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - j16)));
                            }
                            String strZzhn = zzix().zzhn();
                            if (TextUtils.isEmpty(strZzhn)) {
                                this.zzaqs = -1L;
                                String strZzab = zzix().zzab(jCurrentTimeMillis - zzef.zzhi());
                                if (!TextUtils.isEmpty(strZzab) && (zzdyVarZzbc = zzix().zzbc(strZzab)) != null) {
                                    zzb(zzdyVarZzbc);
                                }
                            } else {
                                if (this.zzaqs == -1) {
                                    this.zzaqs = zzix().zzhu();
                                }
                                List<Pair<zzkq, Long>> listZzb = zzix().zzb(strZzhn, zzgg().zzb(strZzhn, zzew.zzago), Math.max(0, zzgg().zzb(strZzhn, zzew.zzagp)));
                                if (!listZzb.isEmpty()) {
                                    Iterator<Pair<zzkq, Long>> it = listZzb.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            str = null;
                                            break;
                                        }
                                        zzkq zzkqVar = (zzkq) it.next().first;
                                        if (!TextUtils.isEmpty(zzkqVar.zzatv)) {
                                            str = zzkqVar.zzatv;
                                            break;
                                        }
                                    }
                                    if (str != null) {
                                        int i16 = 0;
                                        while (true) {
                                            if (i16 >= listZzb.size()) {
                                                break;
                                            }
                                            zzkq zzkqVar2 = (zzkq) listZzb.get(i16).first;
                                            if (!TextUtils.isEmpty(zzkqVar2.zzatv) && !zzkqVar2.zzatv.equals(str)) {
                                                listZzb = listZzb.subList(0, i16);
                                                break;
                                            }
                                            i16++;
                                        }
                                    }
                                    zzkp zzkpVar = new zzkp();
                                    zzkpVar.zzatf = new zzkq[listZzb.size()];
                                    ArrayList arrayList = new ArrayList(listZzb.size());
                                    boolean z16 = zzef.zzhk() && zzgg().zzat(strZzhn);
                                    int i17 = 0;
                                    while (true) {
                                        zzkq[] zzkqVarArr = zzkpVar.zzatf;
                                        if (i17 >= zzkqVarArr.length) {
                                            break;
                                        }
                                        zzkqVarArr[i17] = (zzkq) listZzb.get(i17).first;
                                        arrayList.add((Long) listZzb.get(i17).second);
                                        zzkpVar.zzatf[i17].zzatu = 12451L;
                                        zzkpVar.zzatf[i17].zzatk = Long.valueOf(jCurrentTimeMillis);
                                        zzkq zzkqVar3 = zzkpVar.zzatf[i17];
                                        zzkqVar3.zzatz = Boolean.FALSE;
                                        if (!z16) {
                                            zzkqVar3.zzauh = null;
                                        }
                                        i17++;
                                    }
                                    String strZza = zzge().isLoggable(2) ? zzga().zza(zzkpVar) : null;
                                    byte[] bArrZzb = zzgb().zzb(zzkpVar);
                                    String str3 = zzew.zzagy.get();
                                    try {
                                        URL url = new URL(str3);
                                        Preconditions.checkArgument(!arrayList.isEmpty());
                                        if (this.zzaqq != null) {
                                            zzge().zzim().log("Set uploading progress before finishing the previous upload");
                                        } else {
                                            this.zzaqq = new ArrayList(arrayList);
                                        }
                                        zzgf().zzajv.set(jCurrentTimeMillis);
                                        zzkq[] zzkqVarArr2 = zzkpVar.zzatf;
                                        zzge().zzit().zzd("Uploading data. app, uncompressed size, data", zzkqVarArr2.length > 0 ? zzkqVarArr2[0].zzti : "?", Integer.valueOf(bArrZzb.length), strZza);
                                        this.zzaqm = true;
                                        zzfk zzfkVarZzkn = zzkn();
                                        zzjs zzjsVar = new zzjs(this, strZzhn);
                                        zzfkVarZzkn.zzab();
                                        zzfkVarZzkn.zzch();
                                        Preconditions.checkNotNull(url);
                                        Preconditions.checkNotNull(bArrZzb);
                                        Preconditions.checkNotNull(zzjsVar);
                                        zzfkVarZzkn.zzgd().zzd(new zzfo(zzfkVarZzkn, strZzhn, url, bArrZzb, null, zzjsVar));
                                    } catch (MalformedURLException unused) {
                                        zzge().zzim().zze("Failed to parse upload URL. Not uploading. appId", zzfg.zzbm(strZzhn), str3);
                                    }
                                }
                            }
                        } else {
                            zzge().zzit().log("Network not connected, ignoring upload request");
                            zzku();
                        }
                    }
                }
                zzfiVarZzit = zzge().zzim();
                str2 = "Upload called in the client side when service should be used";
            }
            zzfiVarZzit.log(str2);
        } finally {
            this.zzaqn = false;
            zzkv();
        }
    }

    public final void zzkx() {
        zzfi zzfiVarZzim;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        zzab();
        zzkq();
        if (this.zzaqg) {
            return;
        }
        zzge().zzir().log("This instance being marked as an uploader");
        zzab();
        zzkq();
        if (zzky() && zzkw()) {
            int iZza = zza(this.zzaqp);
            int iZzij = this.zzacw.zzfv().zzij();
            zzab();
            if (iZza > iZzij) {
                zzfiVarZzim = zzge().zzim();
                numValueOf = Integer.valueOf(iZza);
                numValueOf2 = Integer.valueOf(iZzij);
                str = "Panic: can't downgrade version. Previous, current version";
            } else if (iZza < iZzij) {
                if (zza(iZzij, this.zzaqp)) {
                    zzfiVarZzim = zzge().zzit();
                    numValueOf = Integer.valueOf(iZza);
                    numValueOf2 = Integer.valueOf(iZzij);
                    str = "Storage version upgraded. Previous, current version";
                } else {
                    zzfiVarZzim = zzge().zzim();
                    numValueOf = Integer.valueOf(iZza);
                    numValueOf2 = Integer.valueOf(iZzij);
                    str = "Storage version upgrade failed. Previous, current version";
                }
            }
            zzfiVarZzim.zze(str, numValueOf, numValueOf2);
        }
        this.zzaqg = true;
        zzku();
    }

    public final void zzkz() {
        this.zzaqk++;
    }

    public final zzgl zzla() {
        return this.zzacw;
    }

    public final void zzm(boolean z16) {
        zzku();
    }

    /* JADX WARN: Removed duplicated region for block: B:495:0x0116 A[Catch: all -> 0x012c, SQLiteException -> 0x0131, TRY_ENTER, TRY_LEAVE, TryCatch #16 {SQLiteException -> 0x0131, all -> 0x012c, blocks: (B:495:0x0116, B:506:0x014d, B:510:0x0169), top: B:874:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0233 A[Catch: all -> 0x0ae2, PHI: r9
  0x0233: PHI (r9v2 android.database.Cursor) = (r9v3 android.database.Cursor), (r9v47 android.database.Cursor) binds: [B:562:0x026f, B:539:0x0222] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0276 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0282 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:599:0x035a A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x03ea A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x04da A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0508 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0514 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x052d A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:667:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x0773 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:741:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x0785 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:746:0x07a3 A[Catch: all -> 0x0ae2, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:848:0x0ac9 A[Catch: all -> 0x0ae2, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:854:0x0ade A[Catch: all -> 0x0ae2, TRY_ENTER, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:859:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:880:0x03a3 A[EDGE_INSN: B:880:0x03a3->B:612:0x03a3 BREAK  A[LOOP:1: B:602:0x0368->B:611:0x039a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:909:? A[Catch: all -> 0x0ae2, SYNTHETIC, TRY_LEAVE, TryCatch #3 {all -> 0x0ae2, blocks: (B:458:0x000b, B:472:0x0076, B:564:0x0272, B:566:0x0276, B:572:0x0282, B:573:0x029d, B:575:0x02a5, B:578:0x02bf, B:580:0x02ee, B:586:0x0302, B:588:0x030a, B:669:0x0588, B:590:0x032a, B:592:0x033c, B:654:0x052d, B:656:0x0537, B:658:0x053b, B:661:0x053f, B:663:0x054c, B:664:0x055e, B:665:0x0562, B:668:0x0582, B:666:0x056b, B:597:0x0356, B:599:0x035a, B:600:0x035f, B:605:0x0372, B:607:0x037e, B:611:0x039a, B:608:0x0389, B:610:0x0391, B:614:0x03a7, B:617:0x03ea, B:618:0x0422, B:621:0x0454, B:623:0x0459, B:625:0x0463, B:627:0x046c, B:629:0x0472, B:630:0x047a, B:631:0x047d, B:633:0x0482, B:636:0x048c, B:638:0x04bd, B:640:0x04da, B:646:0x04ef, B:643:0x04e6, B:649:0x04f6, B:651:0x0508, B:652:0x0514, B:670:0x0592, B:672:0x05a5, B:674:0x05b1, B:676:0x05bf, B:679:0x05c4, B:681:0x0602, B:682:0x061e, B:684:0x0623, B:686:0x062d, B:690:0x0639, B:693:0x0655, B:687:0x0633, B:680:0x05e7, B:694:0x066b, B:696:0x0687, B:698:0x06a0, B:701:0x06b0, B:703:0x06c3, B:704:0x06d2, B:706:0x06d6, B:708:0x06e2, B:709:0x06ef, B:711:0x06f3, B:713:0x06f9, B:714:0x070a, B:781:0x08e2, B:717:0x071a, B:721:0x072b, B:723:0x0735, B:725:0x0743, B:727:0x074b, B:729:0x074f, B:731:0x0757, B:733:0x075b, B:740:0x0773, B:743:0x0785, B:746:0x07a3, B:748:0x07ad, B:750:0x07bd, B:751:0x07f3, B:755:0x0803, B:757:0x080a, B:759:0x0814, B:761:0x0818, B:763:0x081c, B:765:0x0820, B:766:0x082c, B:768:0x0832, B:770:0x084d, B:771:0x0856, B:772:0x086a, B:774:0x0885, B:776:0x08b1, B:777:0x08bc, B:778:0x08cd, B:780:0x08d6, B:736:0x0765, B:782:0x08ee, B:784:0x08f3, B:785:0x08fb, B:786:0x0903, B:788:0x0909, B:789:0x091d, B:790:0x0931, B:792:0x0936, B:794:0x0948, B:795:0x094c, B:797:0x095c, B:798:0x0960, B:799:0x0963, B:801:0x0971, B:817:0x09e3, B:819:0x09e8, B:821:0x09f6, B:824:0x09fb, B:829:0x0a24, B:825:0x09fe, B:827:0x0a08, B:828:0x0a0f, B:830:0x0a2d, B:831:0x0a44, B:834:0x0a4c, B:835:0x0a51, B:836:0x0a61, B:838:0x0a7b, B:839:0x0a94, B:840:0x0a9c, B:845:0x0ab9, B:844:0x0aa8, B:802:0x0987, B:804:0x098c, B:806:0x0996, B:808:0x099c, B:814:0x09ae, B:816:0x09b4, B:848:0x0ac9, B:496:0x0127, B:520:0x01cb, B:854:0x0ade, B:855:0x0ae1, B:540:0x0233), top: B:860:0x000b, inners: #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzd(java.lang.String r40, long r41) {
        /*
            Method dump skipped, instructions count: 2796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zzd(java.lang.String, long):boolean");
    }

    public final void zzb(zzed zzedVar, zzdz zzdzVar) {
        zzfi zzfiVarZzim;
        String str;
        Object objZzbm;
        String strZzbl;
        Object value;
        zzfi zzfiVarZzim2;
        String str2;
        Object objZzbm2;
        String strZzbl2;
        Object obj;
        boolean z16;
        Preconditions.checkNotNull(zzedVar);
        Preconditions.checkNotEmpty(zzedVar.packageName);
        Preconditions.checkNotNull(zzedVar.origin);
        Preconditions.checkNotNull(zzedVar.zzaep);
        Preconditions.checkNotEmpty(zzedVar.zzaep.name);
        zzab();
        zzkq();
        if (TextUtils.isEmpty(zzdzVar.zzadm)) {
            return;
        }
        if (!zzdzVar.zzadw) {
            zzg(zzdzVar);
            return;
        }
        zzed zzedVar2 = new zzed(zzedVar);
        boolean z17 = false;
        zzedVar2.active = false;
        zzix().beginTransaction();
        try {
            zzed zzedVarZzi = zzix().zzi(zzedVar2.packageName, zzedVar2.zzaep.name);
            if (zzedVarZzi != null && !zzedVarZzi.origin.equals(zzedVar2.origin)) {
                zzge().zzip().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", zzga().zzbl(zzedVar2.zzaep.name), zzedVar2.origin, zzedVarZzi.origin);
            }
            if (zzedVarZzi != null && (z16 = zzedVarZzi.active)) {
                zzedVar2.origin = zzedVarZzi.origin;
                zzedVar2.creationTimestamp = zzedVarZzi.creationTimestamp;
                zzedVar2.triggerTimeout = zzedVarZzi.triggerTimeout;
                zzedVar2.triggerEventName = zzedVarZzi.triggerEventName;
                zzedVar2.zzaer = zzedVarZzi.zzaer;
                zzedVar2.active = z16;
                zzjx zzjxVar = zzedVar2.zzaep;
                zzedVar2.zzaep = new zzjx(zzjxVar.name, zzedVarZzi.zzaep.zzaqz, zzjxVar.getValue(), zzedVarZzi.zzaep.origin);
            } else if (TextUtils.isEmpty(zzedVar2.triggerEventName)) {
                zzjx zzjxVar2 = zzedVar2.zzaep;
                zzedVar2.zzaep = new zzjx(zzjxVar2.name, zzedVar2.creationTimestamp, zzjxVar2.getValue(), zzedVar2.zzaep.origin);
                z17 = true;
                zzedVar2.active = true;
            }
            if (zzedVar2.active) {
                zzjx zzjxVar3 = zzedVar2.zzaep;
                zzjz zzjzVar = new zzjz(zzedVar2.packageName, zzedVar2.origin, zzjxVar3.name, zzjxVar3.zzaqz, zzjxVar3.getValue());
                if (zzix().zza(zzjzVar)) {
                    zzfiVarZzim2 = zzge().zzis();
                    str2 = "User property updated immediately";
                    objZzbm2 = zzedVar2.packageName;
                    strZzbl2 = zzga().zzbl(zzjzVar.name);
                    obj = zzjzVar.value;
                } else {
                    zzfiVarZzim2 = zzge().zzim();
                    str2 = "(2)Too many active user properties, ignoring";
                    objZzbm2 = zzfg.zzbm(zzedVar2.packageName);
                    strZzbl2 = zzga().zzbl(zzjzVar.name);
                    obj = zzjzVar.value;
                }
                zzfiVarZzim2.zzd(str2, objZzbm2, strZzbl2, obj);
                if (z17 && zzedVar2.zzaer != null) {
                    zzc(new zzeu(zzedVar2.zzaer, zzedVar2.creationTimestamp), zzdzVar);
                }
            }
            if (zzix().zza(zzedVar2)) {
                zzfiVarZzim = zzge().zzis();
                str = "Conditional property added";
                objZzbm = zzedVar2.packageName;
                strZzbl = zzga().zzbl(zzedVar2.zzaep.name);
                value = zzedVar2.zzaep.getValue();
            } else {
                zzfiVarZzim = zzge().zzim();
                str = "Too many conditional properties, ignoring";
                objZzbm = zzfg.zzbm(zzedVar2.packageName);
                strZzbl = zzga().zzbl(zzedVar2.zzaep.name);
                value = zzedVar2.zzaep.getValue();
            }
            zzfiVarZzim.zzd(str, objZzbm, strZzbl, value);
            zzix().setTransactionSuccessful();
        } finally {
            zzix().endTransaction();
        }
    }

    public final void zzc(zzed zzedVar, zzdz zzdzVar) {
        Preconditions.checkNotNull(zzedVar);
        Preconditions.checkNotEmpty(zzedVar.packageName);
        Preconditions.checkNotNull(zzedVar.zzaep);
        Preconditions.checkNotEmpty(zzedVar.zzaep.name);
        zzab();
        zzkq();
        if (TextUtils.isEmpty(zzdzVar.zzadm)) {
            return;
        }
        if (!zzdzVar.zzadw) {
            zzg(zzdzVar);
            return;
        }
        zzix().beginTransaction();
        try {
            zzg(zzdzVar);
            zzed zzedVarZzi = zzix().zzi(zzedVar.packageName, zzedVar.zzaep.name);
            if (zzedVarZzi != null) {
                zzge().zzis().zze("Removing conditional user property", zzedVar.packageName, zzga().zzbl(zzedVar.zzaep.name));
                zzix().zzj(zzedVar.packageName, zzedVar.zzaep.name);
                if (zzedVarZzi.active) {
                    zzix().zzg(zzedVar.packageName, zzedVar.zzaep.name);
                }
                zzeu zzeuVar = zzedVar.zzaes;
                if (zzeuVar != null) {
                    zzer zzerVar = zzeuVar.zzafq;
                    Bundle bundleZzif = zzerVar != null ? zzerVar.zzif() : null;
                    zzka zzkaVarZzgb = zzgb();
                    zzeu zzeuVar2 = zzedVar.zzaes;
                    zzc(zzkaVarZzgb.zza(zzeuVar2.name, bundleZzif, zzedVarZzi.origin, zzeuVar2.zzagb, true, false), zzdzVar);
                }
            } else {
                zzge().zzip().zze("Conditional user property doesn't exist", zzfg.zzbm(zzedVar.packageName), zzga().zzbl(zzedVar.zzaep.name));
            }
            zzix().setTransactionSuccessful();
        } finally {
            zzix().endTransaction();
        }
    }

    public final void zzg(Runnable runnable) {
        zzab();
        if (this.zzaqi == null) {
            this.zzaqi = new ArrayList();
        }
        this.zzaqi.add(runnable);
    }

    private final zzdz zza(Context context, String str, String str2, boolean z16, boolean z17, boolean z18, long j16) {
        String installerPackageName;
        int i16;
        String str3;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            zzge().zzim().log("PackageManager is null, can not log app install information");
            return null;
        }
        try {
            installerPackageName = packageManager.getInstallerPackageName(str);
        } catch (IllegalArgumentException unused) {
            zzge().zzim().zzg("Error retrieving installer package name. appId", zzfg.zzbm(str));
            installerPackageName = "Unknown";
        }
        if (installerPackageName == null) {
            installerPackageName = "manual_install";
        } else if ("com.android.vending".equals(installerPackageName)) {
            installerPackageName = "";
        }
        String str4 = installerPackageName;
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 0);
            if (packageInfo != null) {
                CharSequence applicationLabel = Wrappers.packageManager(context).getApplicationLabel(str);
                if (!TextUtils.isEmpty(applicationLabel)) {
                    applicationLabel.toString();
                }
                String str5 = packageInfo.versionName;
                i16 = packageInfo.versionCode;
                str3 = str5;
            } else {
                i16 = Integer.MIN_VALUE;
                str3 = "Unknown";
            }
            return new zzdz(str, str2, str3, i16, str4, 12451L, zzgb().zzd(context, str), (String) null, z16, false, "", 0L, zzgg().zzba(str) ? j16 : 0L, 0, z17, z18, false);
        } catch (PackageManager.NameNotFoundException unused2) {
            zzge().zzim().zze("Error retrieving newly installed package info. appId, appName", zzfg.zzbm(str), "Unknown");
            return null;
        }
    }

    public final void zzb(zzeu zzeuVar, zzdz zzdzVar) {
        List<zzed> listZzb;
        List<zzed> listZzb2;
        List<zzed> listZzb3;
        zzfi zzfiVarZzim;
        String str;
        Object objZzbm;
        String strZzbl;
        Object obj;
        Preconditions.checkNotNull(zzdzVar);
        Preconditions.checkNotEmpty(zzdzVar.packageName);
        zzab();
        zzkq();
        String str2 = zzdzVar.packageName;
        long j16 = zzeuVar.zzagb;
        zzgb();
        if (zzka.zzd(zzeuVar, zzdzVar)) {
            if (!zzdzVar.zzadw) {
                zzg(zzdzVar);
                return;
            }
            zzix().beginTransaction();
            try {
                zzei zzeiVarZzix = zzix();
                Preconditions.checkNotEmpty(str2);
                zzeiVarZzix.zzab();
                zzeiVarZzix.zzch();
                if (j16 < 0) {
                    zzeiVarZzix.zzge().zzip().zze("Invalid time querying timed out conditional properties", zzfg.zzbm(str2), Long.valueOf(j16));
                    listZzb = Collections.emptyList();
                } else {
                    listZzb = zzeiVarZzix.zzb("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j16)});
                }
                for (zzed zzedVar : listZzb) {
                    if (zzedVar != null) {
                        zzge().zzis().zzd("User property timed out", zzedVar.packageName, zzga().zzbl(zzedVar.zzaep.name), zzedVar.zzaep.getValue());
                        if (zzedVar.zzaeq != null) {
                            zzc(new zzeu(zzedVar.zzaeq, j16), zzdzVar);
                        }
                        zzix().zzj(str2, zzedVar.zzaep.name);
                    }
                }
                zzei zzeiVarZzix2 = zzix();
                Preconditions.checkNotEmpty(str2);
                zzeiVarZzix2.zzab();
                zzeiVarZzix2.zzch();
                if (j16 < 0) {
                    zzeiVarZzix2.zzge().zzip().zze("Invalid time querying expired conditional properties", zzfg.zzbm(str2), Long.valueOf(j16));
                    listZzb2 = Collections.emptyList();
                } else {
                    listZzb2 = zzeiVarZzix2.zzb("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j16)});
                }
                ArrayList arrayList = new ArrayList(listZzb2.size());
                for (zzed zzedVar2 : listZzb2) {
                    if (zzedVar2 != null) {
                        zzge().zzis().zzd("User property expired", zzedVar2.packageName, zzga().zzbl(zzedVar2.zzaep.name), zzedVar2.zzaep.getValue());
                        zzix().zzg(str2, zzedVar2.zzaep.name);
                        zzeu zzeuVar2 = zzedVar2.zzaes;
                        if (zzeuVar2 != null) {
                            arrayList.add(zzeuVar2);
                        }
                        zzix().zzj(str2, zzedVar2.zzaep.name);
                    }
                }
                int size = arrayList.size();
                int i16 = 0;
                while (i16 < size) {
                    Object obj2 = arrayList.get(i16);
                    i16++;
                    zzc(new zzeu((zzeu) obj2, j16), zzdzVar);
                }
                zzei zzeiVarZzix3 = zzix();
                String str3 = zzeuVar.name;
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str3);
                zzeiVarZzix3.zzab();
                zzeiVarZzix3.zzch();
                if (j16 < 0) {
                    zzeiVarZzix3.zzge().zzip().zzd("Invalid time querying triggered conditional properties", zzfg.zzbm(str2), zzeiVarZzix3.zzga().zzbj(str3), Long.valueOf(j16));
                    listZzb3 = Collections.emptyList();
                } else {
                    listZzb3 = zzeiVarZzix3.zzb("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j16)});
                }
                ArrayList arrayList2 = new ArrayList(listZzb3.size());
                for (zzed zzedVar3 : listZzb3) {
                    if (zzedVar3 != null) {
                        zzjx zzjxVar = zzedVar3.zzaep;
                        zzjz zzjzVar = new zzjz(zzedVar3.packageName, zzedVar3.origin, zzjxVar.name, j16, zzjxVar.getValue());
                        if (zzix().zza(zzjzVar)) {
                            zzfiVarZzim = zzge().zzis();
                            str = "User property triggered";
                            objZzbm = zzedVar3.packageName;
                            strZzbl = zzga().zzbl(zzjzVar.name);
                            obj = zzjzVar.value;
                        } else {
                            zzfiVarZzim = zzge().zzim();
                            str = "Too many active user properties, ignoring";
                            objZzbm = zzfg.zzbm(zzedVar3.packageName);
                            strZzbl = zzga().zzbl(zzjzVar.name);
                            obj = zzjzVar.value;
                        }
                        zzfiVarZzim.zzd(str, objZzbm, strZzbl, obj);
                        zzeu zzeuVar3 = zzedVar3.zzaer;
                        if (zzeuVar3 != null) {
                            arrayList2.add(zzeuVar3);
                        }
                        zzedVar3.zzaep = new zzjx(zzjzVar);
                        zzedVar3.active = true;
                        zzix().zza(zzedVar3);
                    }
                }
                zzc(zzeuVar, zzdzVar);
                int size2 = arrayList2.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj3 = arrayList2.get(i17);
                    i17++;
                    zzc(new zzeu((zzeu) obj3, j16), zzdzVar);
                }
                zzix().setTransactionSuccessful();
            } finally {
                zzix().endTransaction();
            }
        }
    }

    public final void zzc(zzeu zzeuVar, String str) {
        zzdy zzdyVarZzbc = zzix().zzbc(str);
        if (zzdyVarZzbc == null || TextUtils.isEmpty(zzdyVarZzbc.zzag())) {
            zzge().zzis().zzg("No app data available; dropping event", str);
            return;
        }
        Boolean boolZzc = zzc(zzdyVarZzbc);
        if (boolZzc == null) {
            if (!"_ui".equals(zzeuVar.name)) {
                zzge().zzip().zzg("Could not find package. appId", zzfg.zzbm(str));
            }
        } else if (!boolZzc.booleanValue()) {
            zzge().zzim().zzg("App version does not match; dropping event. appId", zzfg.zzbm(str));
            return;
        }
        zzb(zzeuVar, new zzdz(str, zzdyVarZzbc.getGmpAppId(), zzdyVarZzbc.zzag(), zzdyVarZzbc.zzgm(), zzdyVarZzbc.zzgn(), zzdyVarZzbc.zzgo(), zzdyVarZzbc.zzgp(), (String) null, zzdyVarZzbc.isMeasurementEnabled(), false, zzdyVarZzbc.zzgj(), zzdyVarZzbc.zzhc(), 0L, 0, zzdyVarZzbc.zzhd(), zzdyVarZzbc.zzhe(), false));
    }

    public final void zza(int i16, Throwable th6, byte[] bArr, String str) {
        zzei zzeiVarZzix;
        long jLongValue;
        zzab();
        zzkq();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzaqm = false;
                zzkv();
            }
        }
        List<Long> list = this.zzaqq;
        this.zzaqq = null;
        boolean z16 = true;
        if ((i16 == 200 || i16 == 204) && th6 == null) {
            try {
                zzgf().zzaju.set(zzbt().currentTimeMillis());
                zzgf().zzajv.set(0L);
                zzku();
                zzge().zzit().zze("Successful upload. Got network response. code, size", Integer.valueOf(i16), Integer.valueOf(bArr.length));
                zzix().beginTransaction();
                try {
                    for (Long l16 : list) {
                        try {
                            zzeiVarZzix = zzix();
                            jLongValue = l16.longValue();
                            zzeiVarZzix.zzab();
                            zzeiVarZzix.zzch();
                        } catch (SQLiteException e16) {
                            List<Long> list2 = this.zzaqr;
                            if (list2 == null || !list2.contains(l16)) {
                                throw e16;
                            }
                        }
                        try {
                            if (zzeiVarZzix.getWritableDatabase().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                        } catch (SQLiteException e17) {
                            zzeiVarZzix.zzge().zzim().zzg("Failed to delete a bundle in a queue table", e17);
                            throw e17;
                        }
                    }
                    zzix().setTransactionSuccessful();
                    zzix().endTransaction();
                    this.zzaqr = null;
                    if (zzkn().zzex() && zzkt()) {
                        zzks();
                    } else {
                        this.zzaqs = -1L;
                        zzku();
                    }
                    this.zzaqh = 0L;
                } catch (Throwable th7) {
                    zzix().endTransaction();
                    throw th7;
                }
            } catch (SQLiteException e18) {
                zzge().zzim().zzg("Database error while trying to delete uploaded bundles", e18);
                this.zzaqh = zzbt().elapsedRealtime();
                zzge().zzit().zzg("Disable upload, time", Long.valueOf(this.zzaqh));
            }
        } else {
            zzge().zzit().zze("Network upload failed. Will retry later. code, error", Integer.valueOf(i16), th6);
            zzgf().zzajv.set(zzbt().currentTimeMillis());
            if (i16 != 503 && i16 != 429) {
                z16 = false;
            }
            if (z16) {
                zzgf().zzajw.set(zzbt().currentTimeMillis());
            }
            if (zzgg().zzax(str)) {
                zzix().zzc(list);
            }
            zzku();
        }
    }

    public final void zzb(zzjq zzjqVar) {
        this.zzaqj++;
    }

    public final void zzc(zzjx zzjxVar, zzdz zzdzVar) {
        zzab();
        zzkq();
        if (TextUtils.isEmpty(zzdzVar.zzadm)) {
            return;
        }
        if (!zzdzVar.zzadw) {
            zzg(zzdzVar);
            return;
        }
        zzge().zzis().zzg("Removing user property", zzga().zzbl(zzjxVar.name));
        zzix().beginTransaction();
        try {
            zzg(zzdzVar);
            zzix().zzg(zzdzVar.packageName, zzjxVar.name);
            zzix().setTransactionSuccessful();
            zzge().zzis().zzg("User property removed", zzga().zzbl(zzjxVar.name));
        } finally {
            zzix().endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05aa A[Catch: all -> 0x0612, TryCatch #0 {all -> 0x0612, blocks: (B:196:0x00f6, B:198:0x0103, B:205:0x0122, B:207:0x015f, B:209:0x0164, B:210:0x017b, B:214:0x018c, B:216:0x01a2, B:218:0x01a7, B:219:0x01be, B:224:0x01e1, B:228:0x0205, B:229:0x021c, B:233:0x022c, B:236:0x024b, B:237:0x0263, B:239:0x026f, B:240:0x0284, B:242:0x02ae, B:245:0x02be, B:248:0x02f4, B:250:0x031c, B:254:0x036d, B:258:0x0389, B:260:0x0397, B:262:0x03a1, B:264:0x03a5, B:276:0x042b, B:278:0x0472, B:280:0x0478, B:281:0x047a, B:283:0x0486, B:284:0x04e6, B:285:0x0506, B:287:0x050c, B:289:0x053f, B:290:0x0547, B:292:0x054f, B:293:0x0553, B:295:0x0559, B:304:0x05a4, B:306:0x05aa, B:309:0x05c1, B:311:0x05d3, B:298:0x0568, B:300:0x0590, B:308:0x05ae, B:265:0x03b3, B:267:0x03c1, B:269:0x03c5, B:271:0x03fa, B:275:0x0429, B:272:0x0410, B:274:0x0416, B:257:0x0385, B:253:0x0368, B:249:0x030e, B:200:0x010d, B:202:0x0113), top: B:317:0x00f6, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzc(com.google.android.gms.internal.measurement.zzeu r34, com.google.android.gms.internal.measurement.zzdz r35) {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zzc(com.google.android.gms.internal.measurement.zzeu, com.google.android.gms.internal.measurement.zzdz):void");
    }

    public final void zza(zzgl zzglVar) {
        this.zzacw = zzglVar;
    }

    public final void zzb(zzjx zzjxVar, zzdz zzdzVar) {
        zzab();
        zzkq();
        if (TextUtils.isEmpty(zzdzVar.zzadm)) {
            return;
        }
        if (!zzdzVar.zzadw) {
            zzg(zzdzVar);
            return;
        }
        int iZzcf = zzgb().zzcf(zzjxVar.name);
        int length = 0;
        if (iZzcf != 0) {
            zzgb();
            String strZza = zzka.zza(zzjxVar.name, 24, true);
            String str = zzjxVar.name;
            zzgb().zza(zzdzVar.packageName, iZzcf, "_ev", strZza, str != null ? str.length() : 0);
            return;
        }
        int iZzi = zzgb().zzi(zzjxVar.name, zzjxVar.getValue());
        if (iZzi != 0) {
            zzgb();
            String strZza2 = zzka.zza(zzjxVar.name, 24, true);
            Object value = zzjxVar.getValue();
            if (value != null && ((value instanceof String) || (value instanceof CharSequence))) {
                length = String.valueOf(value).length();
            }
            zzgb().zza(zzdzVar.packageName, iZzi, "_ev", strZza2, length);
            return;
        }
        Object objZzj = zzgb().zzj(zzjxVar.name, zzjxVar.getValue());
        if (objZzj == null) {
            return;
        }
        zzjz zzjzVar = new zzjz(zzdzVar.packageName, zzjxVar.origin, zzjxVar.name, zzjxVar.zzaqz, objZzj);
        zzge().zzis().zze("Setting user property", zzga().zzbl(zzjzVar.name), objZzj);
        zzix().beginTransaction();
        try {
            zzg(zzdzVar);
            boolean zZza = zzix().zza(zzjzVar);
            zzix().setTransactionSuccessful();
            if (zZza) {
                zzge().zzis().zze("User property set", zzga().zzbl(zzjzVar.name), zzjzVar.value);
            } else {
                zzge().zzim().zze("Too many unique user properties are set. Ignoring user property", zzga().zzbl(zzjzVar.name), zzjzVar.value);
                zzgb().zza(zzdzVar.packageName, 9, (String) null, (String) null, 0);
            }
        } finally {
            zzix().endTransaction();
        }
    }

    private static void zza(zzjq zzjqVar) {
        if (zzjqVar == null) {
            throw new IllegalStateException("Upload component not created");
        }
        if (zzjqVar.isInitialized()) {
            return;
        }
        String strValueOf = String.valueOf(zzjqVar.getClass());
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 27);
        sb6.append("Component not initialized: ");
        sb6.append(strValueOf);
        throw new IllegalStateException(sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0120 A[Catch: all -> 0x0163, TryCatch #0 {all -> 0x0163, blocks: (B:79:0x0027, B:88:0x0043, B:135:0x0157, B:93:0x005d, B:100:0x00a4, B:101:0x00b5, B:104:0x00bd, B:107:0x00c9, B:109:0x00cf, B:114:0x00dc, B:126:0x010c, B:128:0x0120, B:130:0x0144, B:132:0x014e, B:134:0x0154, B:129:0x012e, B:120:0x00f3, B:122:0x00fd), top: B:143:0x0027, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x012e A[Catch: all -> 0x0163, TryCatch #0 {all -> 0x0163, blocks: (B:79:0x0027, B:88:0x0043, B:135:0x0157, B:93:0x005d, B:100:0x00a4, B:101:0x00b5, B:104:0x00bd, B:107:0x00c9, B:109:0x00cf, B:114:0x00dc, B:126:0x010c, B:128:0x0120, B:130:0x0144, B:132:0x014e, B:134:0x0154, B:129:0x012e, B:120:0x00f3, B:122:0x00fd), top: B:143:0x0027, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzb(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zzb(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    public final void zza(zzjw zzjwVar) {
        zzab();
        zzei zzeiVar = new zzei(this.zzacw);
        zzeiVar.zzm();
        this.zzaqc = zzeiVar;
        zzgg().zza(this.zzaqa);
        zzeb zzebVar = new zzeb(this.zzacw);
        zzebVar.zzm();
        this.zzaqf = zzebVar;
        zzjn zzjnVar = new zzjn(this.zzacw);
        zzjnVar.zzm();
        this.zzaqe = zzjnVar;
        this.zzaqd = new zzfp(this.zzacw);
        if (this.zzaqj != this.zzaqk) {
            zzge().zzim().zze("Not all upload components initialized", Integer.valueOf(this.zzaqj), Integer.valueOf(this.zzaqk));
        }
        this.zzvo = true;
    }

    private final boolean zza(int i16, FileChannel fileChannel) throws IOException {
        zzab();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzge().zzim().log("Bad channel to read from");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i16);
        byteBufferAllocate.flip();
        try {
            fileChannel.truncate(0L);
            fileChannel.write(byteBufferAllocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                zzge().zzim().zzg("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e16) {
            zzge().zzim().zzg("Failed to write to channel", e16);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zza(java.lang.String r14, com.google.android.gms.internal.measurement.zzeu r15) throws android.database.SQLException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjr.zza(java.lang.String, com.google.android.gms.internal.measurement.zzeu):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final byte[] zza(zzeu zzeuVar, String str) {
        zzjz zzjzVarZzh;
        zzkq zzkqVar;
        zzkp zzkpVar;
        zzdy zzdyVar;
        byte[] bArr;
        Bundle bundle;
        long j16;
        zzfi zzfiVarZzip;
        String str2;
        Object objZzbm;
        zzkq();
        zzab();
        zzgl.zzfr();
        Preconditions.checkNotNull(zzeuVar);
        Preconditions.checkNotEmpty(str);
        zzkp zzkpVar2 = new zzkp();
        zzix().beginTransaction();
        try {
            zzdy zzdyVarZzbc = zzix().zzbc(str);
            if (zzdyVarZzbc == null) {
                zzge().zzis().zzg("Log and bundle not available. package_name", str);
            } else {
                if (zzdyVarZzbc.isMeasurementEnabled()) {
                    if (("_iap".equals(zzeuVar.name) || a.ECOMMERCE_PURCHASE.equals(zzeuVar.name)) && !zza(str, zzeuVar)) {
                        zzge().zzip().zzg("Failed to handle purchase event at single event bundle creation. appId", zzfg.zzbm(str));
                    }
                    boolean zZzav = zzgg().zzav(str);
                    Long l16 = 0L;
                    if (zZzav && "_e".equals(zzeuVar.name)) {
                        zzer zzerVar = zzeuVar.zzafq;
                        if (zzerVar == null || zzerVar.size() == 0) {
                            zzfiVarZzip = zzge().zzip();
                            str2 = "The engagement event does not contain any parameters. appId";
                            objZzbm = zzfg.zzbm(str);
                        } else if (zzeuVar.zzafq.getLong("_et") == null) {
                            zzfiVarZzip = zzge().zzip();
                            str2 = "The engagement event does not include duration. appId";
                            objZzbm = zzfg.zzbm(str);
                        } else {
                            l16 = zzeuVar.zzafq.getLong("_et");
                        }
                        zzfiVarZzip.zzg(str2, objZzbm);
                    }
                    zzkq zzkqVar2 = new zzkq();
                    zzkpVar2.zzatf = new zzkq[]{zzkqVar2};
                    zzkqVar2.zzath = 1;
                    zzkqVar2.zzatp = Platform.ANDROID;
                    zzkqVar2.zzti = zzdyVarZzbc.zzah();
                    zzkqVar2.zzadt = zzdyVarZzbc.zzgn();
                    zzkqVar2.zzth = zzdyVarZzbc.zzag();
                    long jZzgm = zzdyVarZzbc.zzgm();
                    zzkqVar2.zzaub = jZzgm == -2147483648L ? null : Integer.valueOf((int) jZzgm);
                    zzkqVar2.zzatt = Long.valueOf(zzdyVarZzbc.zzgo());
                    zzkqVar2.zzadm = zzdyVarZzbc.getGmpAppId();
                    zzkqVar2.zzatx = Long.valueOf(zzdyVarZzbc.zzgp());
                    if (this.zzacw.isEnabled() && zzef.zzhk() && zzgg().zzat(zzkqVar2.zzti)) {
                        zzkqVar2.zzauh = null;
                    }
                    Pair<String, Boolean> pairZzbo = zzgf().zzbo(zzdyVarZzbc.zzah());
                    if (zzdyVarZzbc.zzhd() && pairZzbo != null && !TextUtils.isEmpty((CharSequence) pairZzbo.first)) {
                        zzkqVar2.zzatv = (String) pairZzbo.first;
                        zzkqVar2.zzatw = (Boolean) pairZzbo.second;
                    }
                    zzfw().zzch();
                    zzkqVar2.zzatr = Build.MODEL;
                    zzfw().zzch();
                    zzkqVar2.zzatq = Build.VERSION.RELEASE;
                    zzkqVar2.zzats = Integer.valueOf((int) zzfw().zzic());
                    zzkqVar2.zzafn = zzfw().zzid();
                    zzkqVar2.zzadl = zzdyVarZzbc.getAppInstanceId();
                    zzkqVar2.zzado = zzdyVarZzbc.zzgj();
                    List<zzjz> listZzbb = zzix().zzbb(zzdyVarZzbc.zzah());
                    zzkqVar2.zzatj = new zzks[listZzbb.size()];
                    if (zZzav) {
                        zzjzVarZzh = zzix().zzh(zzkqVar2.zzti, "_lte");
                        if (zzjzVarZzh == null || zzjzVarZzh.value == null) {
                            zzjzVarZzh = new zzjz(zzkqVar2.zzti, "auto", "_lte", zzbt().currentTimeMillis(), l16);
                        } else if (l16.longValue() > 0) {
                            zzjzVarZzh = new zzjz(zzkqVar2.zzti, "auto", "_lte", zzbt().currentTimeMillis(), Long.valueOf(((Long) zzjzVarZzh.value).longValue() + l16.longValue()));
                        }
                    } else {
                        zzjzVarZzh = null;
                    }
                    int i16 = 0;
                    zzks zzksVar = null;
                    while (i16 < listZzbb.size()) {
                        zzks zzksVar2 = new zzks();
                        zzkqVar2.zzatj[i16] = zzksVar2;
                        zzksVar2.name = listZzbb.get(i16).name;
                        zzdy zzdyVar2 = zzdyVarZzbc;
                        zzkp zzkpVar3 = zzkpVar2;
                        zzksVar2.zzaun = Long.valueOf(listZzbb.get(i16).zzaqz);
                        zzgb().zza(zzksVar2, listZzbb.get(i16).value);
                        if (zZzav && "_lte".equals(zzksVar2.name)) {
                            zzksVar2.zzate = (Long) zzjzVarZzh.value;
                            zzksVar2.zzaun = Long.valueOf(zzbt().currentTimeMillis());
                            zzksVar = zzksVar2;
                        }
                        i16++;
                        zzkpVar2 = zzkpVar3;
                        zzdyVarZzbc = zzdyVar2;
                    }
                    zzdy zzdyVar3 = zzdyVarZzbc;
                    zzkp zzkpVar4 = zzkpVar2;
                    if (zZzav && zzksVar == null) {
                        zzks zzksVar3 = new zzks();
                        zzksVar3.name = "_lte";
                        zzksVar3.zzaun = Long.valueOf(zzbt().currentTimeMillis());
                        zzksVar3.zzate = (Long) zzjzVarZzh.value;
                        zzks[] zzksVarArr = zzkqVar2.zzatj;
                        zzks[] zzksVarArr2 = (zzks[]) Arrays.copyOf(zzksVarArr, zzksVarArr.length + 1);
                        zzkqVar2.zzatj = zzksVarArr2;
                        zzksVarArr2[zzksVarArr2.length - 1] = zzksVar3;
                    }
                    if (l16.longValue() > 0) {
                        zzix().zza(zzjzVarZzh);
                    }
                    Bundle bundleZzif = zzeuVar.zzafq.zzif();
                    if ("_iap".equals(zzeuVar.name)) {
                        bundleZzif.putLong("_c", 1L);
                        zzge().zzis().log("Marking in-app purchase as real-time");
                        bundleZzif.putLong("_r", 1L);
                    }
                    bundleZzif.putString("_o", zzeuVar.origin);
                    if (zzgb().zzcj(zzkqVar2.zzti)) {
                        zzgb().zza(bundleZzif, "_dbg", (Object) 1L);
                        zzgb().zza(bundleZzif, "_r", (Object) 1L);
                    }
                    zzeq zzeqVarZzf = zzix().zzf(str, zzeuVar.name);
                    if (zzeqVarZzf == null) {
                        bArr = null;
                        zzkqVar = zzkqVar2;
                        zzdyVar = zzdyVar3;
                        zzkpVar = zzkpVar4;
                        bundle = bundleZzif;
                        zzix().zza(new zzeq(str, zzeuVar.name, 1L, 0L, zzeuVar.zzagb, 0L, null, null, null));
                        j16 = 0;
                    } else {
                        zzkqVar = zzkqVar2;
                        zzkpVar = zzkpVar4;
                        zzdyVar = zzdyVar3;
                        bArr = null;
                        bundle = bundleZzif;
                        long j17 = zzeqVarZzf.zzaft;
                        zzix().zza(zzeqVarZzf.zzac(zzeuVar.zzagb).zzie());
                        j16 = j17;
                    }
                    zzep zzepVar = new zzep(this.zzacw, zzeuVar.origin, str, zzeuVar.name, zzeuVar.zzagb, j16, bundle);
                    zzkn zzknVar = new zzkn();
                    zzkq zzkqVar3 = zzkqVar;
                    zzkqVar3.zzati = new zzkn[]{zzknVar};
                    zzknVar.zzatb = Long.valueOf(zzepVar.timestamp);
                    zzknVar.name = zzepVar.name;
                    zzknVar.zzatc = Long.valueOf(zzepVar.zzafp);
                    zzknVar.zzata = new zzko[zzepVar.zzafq.size()];
                    Iterator<String> it = zzepVar.zzafq.iterator();
                    int i17 = 0;
                    while (it.hasNext()) {
                        String next = it.next();
                        zzko zzkoVar = new zzko();
                        zzknVar.zzata[i17] = zzkoVar;
                        zzkoVar.name = next;
                        zzgb().zza(zzkoVar, zzepVar.zzafq.get(next));
                        i17++;
                    }
                    zzkqVar3.zzaua = zza(zzdyVar.zzah(), zzkqVar3.zzatj, zzkqVar3.zzati);
                    Long l17 = zzknVar.zzatb;
                    zzkqVar3.zzatl = l17;
                    zzkqVar3.zzatm = l17;
                    long jZzgl = zzdyVar.zzgl();
                    zzkqVar3.zzato = jZzgl != 0 ? Long.valueOf(jZzgl) : bArr;
                    long jZzgk = zzdyVar.zzgk();
                    if (jZzgk != 0) {
                        jZzgl = jZzgk;
                    }
                    zzkqVar3.zzatn = jZzgl != 0 ? Long.valueOf(jZzgl) : bArr;
                    zzdyVar.zzgt();
                    zzkqVar3.zzaty = Integer.valueOf((int) zzdyVar.zzgq());
                    zzkqVar3.zzatu = 12451L;
                    zzkqVar3.zzatk = Long.valueOf(zzbt().currentTimeMillis());
                    zzkqVar3.zzatz = Boolean.TRUE;
                    zzdy zzdyVar4 = zzdyVar;
                    zzdyVar4.zzm(zzkqVar3.zzatl.longValue());
                    zzdyVar4.zzn(zzkqVar3.zzatm.longValue());
                    zzix().zza(zzdyVar4);
                    zzix().setTransactionSuccessful();
                    try {
                        int iZzvm = zzkpVar.zzvm();
                        byte[] bArr2 = new byte[iZzvm];
                        zzabw zzabwVarZzb = zzabw.zzb(bArr2, 0, iZzvm);
                        zzkpVar.zza(zzabwVarZzb);
                        zzabwVarZzb.zzve();
                        return zzgb().zza(bArr2);
                    } catch (IOException e16) {
                        zzge().zzim().zze("Data loss. Failed to bundle and serialize. appId", zzfg.zzbm(str), e16);
                        return bArr;
                    }
                }
                zzge().zzis().zzg("Log and bundle disabled. package_name", str);
            }
            return new byte[0];
        } finally {
            zzix().endTransaction();
        }
    }

    private final zzkm[] zza(String str, zzks[] zzksVarArr, zzkn[] zzknVarArr) {
        Preconditions.checkNotEmpty(str);
        return zziw().zza(str, zzknVarArr, zzksVarArr);
    }
}
