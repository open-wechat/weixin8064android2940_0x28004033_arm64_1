package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f177466a;

    public static String a(String str, String str2) {
        return qy1.d.g().j(str, str2, false, true);
    }

    public static boolean b() {
        StringBuilder sb6 = new StringBuilder(8);
        try {
            sb6.append(ke3.b.a("\u00b2\u00be\u00ba\u00af\u00ab\u00a9\u0090\u00b9\u00a8\u00a3\u0094\u00ad\u00b6\u0099\u00a5\u00ac\u00ae\u00a1\u00a8"));
            String string = sb6.toString();
            sb6.delete(0, sb6.length());
            sb6.append(((x0.class.hashCode() >>> 31) | 1) ^ 1);
            return !sb6.toString().equals(a(string, sb6.toString()));
        } catch (Throwable unused) {
            String string2 = sb6.toString();
            sb6.delete(0, sb6.length());
            sb6.append(((x0.class.hashCode() >>> 31) | 1) ^ 1);
            return !sb6.toString().equals(a(string2, sb6.toString()));
        }
    }

    public static boolean c() {
        if (f177466a == null) {
            StringBuilder sb6 = new StringBuilder(8);
            try {
                sb6.append(ke3.b.a("\u00b4\u00bc\u00b8\u00b1\u00b5\u00ab\u0092\u00bf\u00ae\u00a1\u0096\u00a3\u00b8\u009b\u00a0\u00a8\u00a6\u00a2\u00ad\u00a7\u00a7"));
            } catch (Throwable unused) {
            }
            String string = sb6.toString();
            sb6.delete(0, sb6.length());
            sb6.append(((x0.class.hashCode() >>> 31) | 1) ^ 1);
            f177466a = Boolean.valueOf(!sb6.toString().equals(a(string, sb6.toString())));
        }
        return f177466a.booleanValue();
    }
}
