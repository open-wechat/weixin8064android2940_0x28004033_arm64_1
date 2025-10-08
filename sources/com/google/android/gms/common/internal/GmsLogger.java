package com.google.android.gms.common.internal;

import android.util.Log;

/* loaded from: classes11.dex */
public final class GmsLogger {
    public static final int MAX_PII_TAG_LENGTH = 15;
    public static final int MAX_TAG_LENGTH = 23;
    private static final String zzub = null;
    private final String zzuc;
    private final String zzud;

    public GmsLogger(String str) {
        this(str, null);
    }

    public static boolean isBuildPiiEnabled() {
        return false;
    }

    private final String zza(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        String str3 = this.zzud;
        return str3 == null ? str2 : str3.concat(str2);
    }

    private final String zzl(String str) {
        String str2 = this.zzud;
        return str2 == null ? str : str2.concat(str);
    }

    public final boolean canLog(int i16) {
        return Log.isLoggable(this.zzuc, i16);
    }

    public final boolean canLogPii() {
        return false;
    }

    public final void d(String str, String str2) {
        if (canLog(3)) {
            zzl(str2);
        }
    }

    public final void dfmt(String str, String str2, Object... objArr) {
        if (canLog(3)) {
            zza(str2, objArr);
        }
    }

    public final void e(String str, String str2) {
        if (canLog(6)) {
            zzl(str2);
        }
    }

    public final void efmt(String str, String str2, Object... objArr) {
        if (canLog(6)) {
            zza(str2, objArr);
        }
    }

    public final String getTag() {
        return this.zzuc;
    }

    public final void i(String str, String str2) {
        if (canLog(4)) {
            zzl(str2);
        }
    }

    public final void ifmt(String str, String str2, Object... objArr) {
        if (canLog(4)) {
            zza(str2, objArr);
        }
    }

    public final void pii(String str, String str2) {
        if (canLogPii()) {
            String strValueOf = String.valueOf(str);
            if (" PII_LOG".length() != 0) {
                strValueOf.concat(" PII_LOG");
            }
            zzl(str2);
        }
    }

    public final void piifmt(String str, String str2, Object... objArr) {
        if (canLogPii()) {
            String strValueOf = String.valueOf(str);
            if (" PII_LOG".length() != 0) {
                strValueOf.concat(" PII_LOG");
            }
            zza(str2, objArr);
        }
    }

    public final void v(String str, String str2) {
        if (canLog(2)) {
            zzl(str2);
        }
    }

    public final void vfmt(String str, String str2, Object... objArr) {
        if (canLog(2)) {
            zza(str2, objArr);
        }
    }

    public final void w(String str, String str2) {
        if (canLog(5)) {
            zzl(str2);
        }
    }

    public final void wfmt(String str, String str2, Object... objArr) {
        if (canLog(5)) {
            zza(str2, objArr);
        }
    }

    public final GmsLogger withMessagePrefix(String str) {
        return new GmsLogger(this.zzuc, str);
    }

    public final void wtf(String str, String str2, Throwable th6) {
        if (canLog(7)) {
            zzl(str2);
            Log.wtf(str, zzl(str2), th6);
        }
    }

    public GmsLogger(String str, String str2) {
        Preconditions.checkNotNull(str, "log tag cannot be null");
        Preconditions.checkArgument(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.zzuc = str;
        if (str2 == null || str2.length() <= 0) {
            this.zzud = null;
        } else {
            this.zzud = str2;
        }
    }

    public final void d(String str, String str2, Throwable th6) {
        if (canLog(3)) {
            zzl(str2);
        }
    }

    public final void e(String str, String str2, Throwable th6) {
        if (canLog(6)) {
            zzl(str2);
        }
    }

    public final void i(String str, String str2, Throwable th6) {
        if (canLog(4)) {
            zzl(str2);
        }
    }

    public final void pii(String str, String str2, Throwable th6) {
        if (canLogPii()) {
            String strValueOf = String.valueOf(str);
            if (" PII_LOG".length() != 0) {
                strValueOf.concat(" PII_LOG");
            }
            zzl(str2);
        }
    }

    public final void v(String str, String str2, Throwable th6) {
        if (canLog(2)) {
            zzl(str2);
        }
    }

    public final void w(String str, String str2, Throwable th6) {
        if (canLog(5)) {
            zzl(str2);
        }
    }
}
