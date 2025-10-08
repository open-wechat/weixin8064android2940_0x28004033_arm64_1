package aw0;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public abstract class a3 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicLong f9687a = new AtomicLong(1);

    public static String a(String str) {
        int iLastIndexOf;
        StringBuilder sb6 = new StringBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        sb6.append(new SimpleDateFormat("yyMMddHHmmss", Locale.ENGLISH).format(new Date(jCurrentTimeMillis)));
        sb6.append(String.valueOf(jCurrentTimeMillis).substring(r1.length() - 3));
        sb6.append(f9687a.getAndIncrement());
        if (str != null && (iLastIndexOf = str.lastIndexOf("@")) >= 0) {
            sb6.append(str.substring(iLastIndexOf + 1));
        }
        return sb6.toString();
    }
}
