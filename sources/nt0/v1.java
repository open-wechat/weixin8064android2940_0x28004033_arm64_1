package nt0;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class v1 {
    public static String a(String str, long j16) {
        String str2;
        String str3 = new SimpleDateFormat("ssHHmmMMddyy").format(new Date(j16));
        if (str == null || str.length() <= 1) {
            str2 = str3 + "fffffff";
        } else {
            str2 = str3 + rj.k.g(str.getBytes()).substring(0, 7);
        }
        return (str2 + String.format("%04x", Long.valueOf(j16 % 65535))) + ((j16 % 7) + 100);
    }
}
