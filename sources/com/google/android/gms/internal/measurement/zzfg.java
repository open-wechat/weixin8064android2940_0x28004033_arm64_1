package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.AppMeasurement;

/* loaded from: classes14.dex */
public final class zzfg extends zzhh {
    private long zzadu;
    private char zzaim;
    private String zzain;
    private final zzfi zzaio;
    private final zzfi zzaip;
    private final zzfi zzaiq;
    private final zzfi zzair;
    private final zzfi zzais;
    private final zzfi zzait;
    private final zzfi zzaiu;
    private final zzfi zzaiv;
    private final zzfi zzaiw;

    public zzfg(zzgl zzglVar) {
        super(zzglVar);
        this.zzaim = (char) 0;
        this.zzadu = -1L;
        this.zzaio = new zzfi(this, 6, false, false);
        this.zzaip = new zzfi(this, 6, true, false);
        this.zzaiq = new zzfi(this, 6, false, true);
        this.zzair = new zzfi(this, 5, false, false);
        this.zzais = new zzfi(this, 5, true, false);
        this.zzait = new zzfi(this, 5, false, true);
        this.zzaiu = new zzfi(this, 4, false, false);
        this.zzaiv = new zzfi(this, 3, false, false);
        this.zzaiw = new zzfi(this, 2, false, false);
    }

    public static Object zzbm(String str) {
        if (str == null) {
            return null;
        }
        return new zzfj(str);
    }

    private static String zzbn(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    private final String zziu() {
        String str;
        synchronized (this) {
            if (this.zzain == null) {
                this.zzain = zzew.zzagi.get();
            }
            str = this.zzain;
        }
        return str;
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final boolean isLoggable(int i16) {
        return Log.isLoggable(zziu(), i16);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfr() {
        super.zzfr();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfs() {
        super.zzfs();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzdu zzft() {
        return super.zzft();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzhk zzfu() {
        return super.zzfu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfb zzfv() {
        return super.zzfv();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzeo zzfw() {
        return super.zzfw();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzii zzfx() {
        return super.zzfx();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzif zzfy() {
        return super.zzfy();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfc zzfz() {
        return super.zzfz();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfe zzga() {
        return super.zzga();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzka zzgb() {
        return super.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzjh zzgc() {
        return super.zzgc();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzgg zzgd() {
        return super.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzfg zzge() {
        return super.zzge();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfr zzgf() {
        return super.zzgf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzef zzgg() {
        return super.zzgg();
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return false;
    }

    public final zzfi zzim() {
        return this.zzaio;
    }

    public final zzfi zzin() {
        return this.zzaip;
    }

    public final zzfi zzio() {
        return this.zzaiq;
    }

    public final zzfi zzip() {
        return this.zzair;
    }

    public final zzfi zziq() {
        return this.zzait;
    }

    public final zzfi zzir() {
        return this.zzaiu;
    }

    public final zzfi zzis() {
        return this.zzaiv;
    }

    public final zzfi zzit() {
        return this.zzaiw;
    }

    public final String zziv() {
        Pair<String, Long> pairZzfi = zzgf().zzajt.zzfi();
        if (pairZzfi == null || pairZzfi == zzfr.zzajs) {
            return null;
        }
        String strValueOf = String.valueOf(pairZzfi.second);
        String str = (String) pairZzfi.first;
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
        sb6.append(strValueOf);
        sb6.append(":");
        sb6.append(str);
        return sb6.toString();
    }

    public static /* synthetic */ long zza(zzfg zzfgVar, long j16) {
        zzfgVar.zzadu = 12451L;
        return 12451L;
    }

    private static String zza(boolean z16, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z16) {
                return String.valueOf(obj);
            }
            Long l16 = (Long) obj;
            if (Math.abs(l16.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l16.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb6 = new StringBuilder(str.length() + 43 + str.length());
            sb6.append(str);
            sb6.append(jRound);
            sb6.append("...");
            sb6.append(str);
            sb6.append(jRound2);
            return sb6.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof zzfj ? ((zzfj) obj).zzajf : z16 ? "-" : String.valueOf(obj);
        }
        Throwable th6 = (Throwable) obj;
        StringBuilder sb7 = new StringBuilder(z16 ? th6.getClass().getName() : th6.toString());
        String strZzbn = zzbn(AppMeasurement.class.getCanonicalName());
        String strZzbn2 = zzbn(zzgl.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                String strZzbn3 = zzbn(className);
                if (strZzbn3.equals(strZzbn) || strZzbn3.equals(strZzbn2)) {
                    sb7.append(": ");
                    sb7.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb7.toString();
    }

    public static String zza(boolean z16, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strZza = zza(z16, obj);
        String strZza2 = zza(z16, obj2);
        String strZza3 = zza(z16, obj3);
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb6.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strZza)) {
            sb6.append(str2);
            sb6.append(strZza);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strZza2)) {
            str3 = str2;
        } else {
            sb6.append(str2);
            sb6.append(strZza2);
        }
        if (!TextUtils.isEmpty(strZza3)) {
            sb6.append(str3);
            sb6.append(strZza3);
        }
        return sb6.toString();
    }

    public final void zza(int i16, String str) {
        Log.println(i16, zziu(), str);
    }

    public final void zza(int i16, boolean z16, boolean z17, String str, Object obj, Object obj2, Object obj3) {
        String str2;
        if (!z16 && isLoggable(i16)) {
            zza(i16, zza(false, str, obj, obj2, obj3));
        }
        if (z17 || i16 < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        zzgg zzggVarZzjq = this.zzacw.zzjq();
        if (zzggVarZzjq == null) {
            str2 = "Scheduler not set. Not logging error/warn";
        } else {
            if (zzggVarZzjq.isInitialized()) {
                if (i16 < 0) {
                    i16 = 0;
                }
                if (i16 >= 9) {
                    i16 = 8;
                }
                zzggVarZzjq.zzc(new zzfh(this, i16, str, obj, obj2, obj3));
                return;
            }
            str2 = "Scheduler not initialized. Not logging error/warn";
        }
        zza(6, str2);
    }
}
