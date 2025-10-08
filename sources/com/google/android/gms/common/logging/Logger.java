package com.google.android.gms.common.logging;

import android.util.Log;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.Locale;

/* loaded from: classes11.dex */
public class Logger {
    private final String mTag;
    private final String zzud;
    private final GmsLogger zzvd;
    private final int zzve;

    private Logger(String str, String str2) {
        this.zzud = str2;
        this.mTag = str;
        this.zzvd = new GmsLogger(str);
        int i16 = 2;
        while (7 >= i16 && !Log.isLoggable(this.mTag, i16)) {
            i16++;
        }
        this.zzve = i16;
    }

    public void d(String str, Throwable th6, Object... objArr) {
        if (isLoggable(3)) {
            format(str, objArr);
        }
    }

    public void e(String str, Throwable th6, Object... objArr) {
        format(str, objArr);
    }

    public String elidePii(Object obj) {
        boolean zCanLogPii = this.zzvd.canLogPii();
        if (obj == null) {
            return "<NULL>";
        }
        String strTrim = obj.toString().trim();
        return strTrim.isEmpty() ? "<EMPTY>" : zCanLogPii ? strTrim : String.format("<ELLIDED:%s>", Integer.valueOf(strTrim.hashCode()));
    }

    public String format(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.zzud.concat(str);
    }

    public String getTag() {
        return this.mTag;
    }

    public void i(String str, Throwable th6, Object... objArr) {
        format(str, objArr);
    }

    public boolean isLoggable(int i16) {
        return this.zzve <= i16;
    }

    public boolean isPiiLoggable() {
        return this.zzvd.canLogPii();
    }

    public void v(String str, Throwable th6, Object... objArr) {
        if (isLoggable(2)) {
            format(str, objArr);
        }
    }

    public void w(String str, Throwable th6, Object... objArr) {
        format(str, objArr);
    }

    public void wtf(String str, Throwable th6, Object... objArr) {
        Log.wtf(this.mTag, format(str, objArr), th6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Logger(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append('[');
            for (String str2 : strArr) {
                if (sb6.length() > 1) {
                    sb6.append(",");
                }
                sb6.append(str2);
            }
            sb6.append(']');
            sb6.append(' ');
            string = sb6.toString();
        }
        this(str, string);
    }

    public void d(String str, Object... objArr) {
        if (isLoggable(3)) {
            format(str, objArr);
        }
    }

    public void e(String str, Object... objArr) {
        format(str, objArr);
    }

    public void i(String str, Object... objArr) {
        format(str, objArr);
    }

    public void v(String str, Object... objArr) {
        if (isLoggable(2)) {
            format(str, objArr);
        }
    }

    public void w(String str, Object... objArr) {
        format(str, objArr);
    }

    public void wtf(String str, Object... objArr) {
        Log.wtf(this.mTag, format(str, objArr));
    }

    public void w(Throwable th6) {
    }

    public void wtf(Throwable th6) {
        Log.wtf(this.mTag, th6);
    }
}
