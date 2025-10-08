package f9;

import android.text.TextUtils;
import j9.p;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes15.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f227434b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f227435c = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f227436a = new StringBuilder();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r18, f9.h r19, android.text.SpannableStringBuilder r20, java.util.List r21, java.util.List r22) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.j.a(java.lang.String, f9.h, android.text.SpannableStringBuilder, java.util.List, java.util.List):void");
    }

    public static boolean b(String str, Matcher matcher, p pVar, f fVar, StringBuilder sb6, List list) throws NumberFormatException {
        try {
            fVar.f227415a = l.b(matcher.group(1));
            fVar.f227416b = l.b(matcher.group(2));
            c(matcher.group(3), fVar);
            sb6.setLength(0);
            while (true) {
                String strD = pVar.d();
                if (TextUtils.isEmpty(strD)) {
                    d(str, sb6.toString(), fVar, list);
                    return true;
                }
                if (sb6.length() > 0) {
                    sb6.append("\n");
                }
                sb6.append(strD.trim());
            }
        } catch (NumberFormatException unused) {
            matcher.group();
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r9, f9.f r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.j.c(java.lang.String, f9.f):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(java.lang.String r17, java.lang.String r18, f9.f r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.j.d(java.lang.String, java.lang.String, f9.f, java.util.List):void");
    }

    public static int e(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                return Integer.MIN_VALUE;
        }
    }
}
