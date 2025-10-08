package gp3;

import java.util.Map;

/* loaded from: classes4.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f255170a = new ThreadLocal();

    public static Map a(String str, String str2) {
        int iIndexOf;
        if (str == null) {
            iIndexOf = -1;
        } else {
            iIndexOf = str.indexOf("<" + str2);
        }
        if (iIndexOf < 0) {
            return null;
        }
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        try {
            return new o(str).a();
        } catch (Exception unused) {
            return null;
        }
    }
}
