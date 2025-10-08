package com.google.android.gms.common;

import com.google.android.gms.common.GoogleCertificates;

/* loaded from: classes11.dex */
class zzg {
    private static final zzg zzbk = new zzg(true, null, null);
    private final Throwable cause;
    final boolean zzbl;
    private final String zzbm;

    public zzg(boolean z16, String str, Throwable th6) {
        this.zzbl = z16;
        this.zzbm = str;
        this.cause = th6;
    }

    public static zzg zza(String str, GoogleCertificates.CertData certData, boolean z16, boolean z17) {
        return new zzi(str, certData, z16, z17);
    }

    public static zzg zze(String str) {
        return new zzg(false, str, null);
    }

    public static zzg zzg() {
        return zzbk;
    }

    public String getErrorMessage() {
        return this.zzbm;
    }

    public final void zzh() {
        if (this.zzbl) {
            return;
        }
        String strValueOf = String.valueOf(getErrorMessage());
        String strConcat = strValueOf.length() != 0 ? "GoogleCertificatesRslt: ".concat(strValueOf) : new String("GoogleCertificatesRslt: ");
        if (this.cause == null) {
            throw new SecurityException(strConcat);
        }
        throw new SecurityException(strConcat, this.cause);
    }

    public final void zzi() {
        if (this.zzbl) {
            return;
        }
        Throwable th6 = this.cause;
        getErrorMessage();
        if (th6 != null) {
        }
    }

    public static zzg zza(String str, Throwable th6) {
        return new zzg(false, str, th6);
    }
}
