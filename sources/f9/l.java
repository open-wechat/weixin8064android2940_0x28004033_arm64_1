package f9;

import j9.p;
import java.util.regex.Pattern;

/* loaded from: classes15.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f227442a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f227443b = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");

    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long b(String str) {
        String[] strArrSplit = str.split("\\.", 2);
        long j16 = 0;
        for (String str2 : strArrSplit[0].split(":")) {
            j16 = (j16 * 60) + Long.parseLong(str2);
        }
        return ((j16 * 1000) + Long.parseLong(strArrSplit[1])) * 1000;
    }

    public static void c(p pVar) throws y8.f {
        String strD = pVar.d();
        if (strD == null || !f227443b.matcher(strD).matches()) {
            throw new y8.f("Expected WEBVTT. Got " + strD);
        }
    }
}
