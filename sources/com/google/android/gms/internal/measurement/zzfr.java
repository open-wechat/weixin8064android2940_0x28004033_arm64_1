package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes14.dex */
final class zzfr extends zzhh {
    static final Pair<String, Long> zzajs = new Pair<>("", 0L);
    private SharedPreferences zzabf;
    public zzfv zzajt;
    public final zzfu zzaju;
    public final zzfu zzajv;
    public final zzfu zzajw;
    public final zzfu zzajx;
    public final zzfu zzajy;
    public final zzfu zzajz;
    public final zzfu zzaka;
    public final zzfw zzakb;
    private String zzakc;
    private boolean zzakd;
    private long zzake;
    private String zzakf;
    private long zzakg;
    private final Object zzakh;
    public final zzfu zzaki;
    public final zzfu zzakj;
    public final zzft zzakk;
    public final zzfu zzakl;
    public final zzfu zzakm;
    public boolean zzakn;

    public zzfr(zzgl zzglVar) {
        super(zzglVar);
        this.zzaju = new zzfu(this, "last_upload", 0L);
        this.zzajv = new zzfu(this, "last_upload_attempt", 0L);
        this.zzajw = new zzfu(this, "backoff", 0L);
        this.zzajx = new zzfu(this, "last_delete_stale", 0L);
        this.zzaki = new zzfu(this, "time_before_start", 10000L);
        this.zzakj = new zzfu(this, "session_timeout", 1800000L);
        this.zzakk = new zzft(this, "start_new_session", true);
        this.zzakl = new zzfu(this, "last_pause_time", 0L);
        this.zzakm = new zzfu(this, "time_active", 0L);
        this.zzajy = new zzfu(this, "midnight_offset", 0L);
        this.zzajz = new zzfu(this, "first_open_time", 0L);
        this.zzaka = new zzfu(this, "app_install_time", 0L);
        this.zzakb = new zzfw(this, "app_instance_id", null);
        this.zzakh = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences zziy() {
        zzab();
        zzch();
        return this.zzabf;
    }

    public final void setMeasurementEnabled(boolean z16) {
        zzab();
        zzge().zzit().zzg("Setting measurementEnabled", Boolean.valueOf(z16));
        SharedPreferences.Editor editorEdit = zziy().edit();
        editorEdit.putBoolean("measurement_enabled", z16);
        editorEdit.apply();
    }

    public final Pair<String, Boolean> zzbo(String str) {
        zzab();
        long jElapsedRealtime = zzbt().elapsedRealtime();
        if (this.zzakc != null && jElapsedRealtime < this.zzake) {
            return new Pair<>(this.zzakc, Boolean.valueOf(this.zzakd));
        }
        this.zzake = jElapsedRealtime + zzgg().zza(str, zzew.zzagj);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(getContext());
            if (advertisingIdInfo != null) {
                this.zzakc = advertisingIdInfo.getId();
                this.zzakd = advertisingIdInfo.isLimitAdTrackingEnabled();
            }
            if (this.zzakc == null) {
                this.zzakc = "";
            }
        } catch (Exception e16) {
            zzge().zzis().zzg("Unable to get advertising id", e16);
            this.zzakc = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.zzakc, Boolean.valueOf(this.zzakd));
    }

    public final String zzbp(String str) {
        zzab();
        String str2 = (String) zzbo(str).first;
        MessageDigest messageDigest = zzka.getMessageDigest("MD5");
        if (messageDigest == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest(str2.getBytes())));
    }

    public final void zzbq(String str) {
        zzab();
        SharedPreferences.Editor editorEdit = zziy().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }

    public final void zzbr(String str) {
        synchronized (this.zzakh) {
            this.zzakf = str;
            this.zzakg = zzbt().elapsedRealtime();
        }
    }

    public final void zzf(boolean z16) {
        zzab();
        zzge().zzit().zzg("Setting useService", Boolean.valueOf(z16));
        SharedPreferences.Editor editorEdit = zziy().edit();
        editorEdit.putBoolean("use_service", z16);
        editorEdit.apply();
    }

    public final boolean zzg(boolean z16) {
        zzab();
        return zziy().getBoolean("measurement_enabled", z16);
    }

    public final void zzh(boolean z16) {
        zzab();
        zzge().zzit().zzg("Updating deferred analytics collection", Boolean.valueOf(z16));
        SharedPreferences.Editor editorEdit = zziy().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z16);
        editorEdit.apply();
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final void zzih() {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzabf = sharedPreferences;
        boolean z16 = sharedPreferences.getBoolean("has_been_opened", false);
        this.zzakn = z16;
        if (!z16) {
            SharedPreferences.Editor editorEdit = this.zzabf.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.zzajt = new zzfv(this, "health_monitor", Math.max(0L, zzew.zzagk.get().longValue()));
    }

    public final String zziz() {
        zzab();
        return zziy().getString("gmp_app_id", null);
    }

    public final String zzja() {
        synchronized (this.zzakh) {
            if (Math.abs(zzbt().elapsedRealtime() - this.zzakg) >= 1000) {
                return null;
            }
            return this.zzakf;
        }
    }

    public final Boolean zzjb() {
        zzab();
        if (zziy().contains("use_service")) {
            return Boolean.valueOf(zziy().getBoolean("use_service", false));
        }
        return null;
    }

    public final void zzjc() {
        zzab();
        zzge().zzit().log("Clearing collection preferences.");
        boolean zContains = zziy().contains("measurement_enabled");
        boolean zZzg = zContains ? zzg(true) : true;
        SharedPreferences.Editor editorEdit = zziy().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (zContains) {
            setMeasurementEnabled(zZzg);
        }
    }

    public final String zzjd() {
        zzab();
        String string = zziy().getString("previous_os_version", null);
        zzfw().zzch();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor editorEdit = zziy().edit();
            editorEdit.putString("previous_os_version", str);
            editorEdit.apply();
        }
        return string;
    }

    public final boolean zzje() {
        zzab();
        return zziy().getBoolean("deferred_analytics_collection", false);
    }

    public final boolean zzjf() {
        return this.zzabf.contains("deferred_analytics_collection");
    }
}
