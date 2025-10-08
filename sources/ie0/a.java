package ie0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f269455a = new ConcurrentHashMap();

    public static void a(String str, String str2, String str3, String str4, Object obj) {
        he0.a.h().e(str, null, null, str2, str3, str4, obj, null);
    }

    public static void b(String str, String str2, String str3, String str4, Object obj, Object[] objArr) {
        he0.a.h().e(str, null, null, str2, str3, str4, obj, objArr);
    }

    public static void c(Object obj, String str, String str2, String str3, String str4, String str5, String str6) {
        he0.a.h().e(str, str2, str3, str4, str5, str6, obj, null);
    }

    public static void d(Object obj, Object[] objArr, String str, String str2, String str3, String str4, String str5, String str6) {
        he0.a.h().e(str, str2, str3, str4, str5, str6, obj, objArr);
    }

    public static void e(Object obj, Object obj2, String str, String str2, String str3, String str4, String str5, String str6) {
        he0.a.h().f(str, str2, str3, str4, str5, str6, obj, obj2);
    }

    public static void f(Object obj, String str, String str2, String str3, String str4, String str5, String str6) {
        he0.a.h().f(str, str2, str3, str4, str5, str6, obj, null);
    }

    public static boolean g(Object obj, boolean z16, String str, String str2, String str3, String str4, String str5, String str6) {
        he0.a.h().f(str, str2, str3, str4, str5, str6, obj, Boolean.valueOf(z16));
        return z16;
    }

    public static void h(Object obj, String str, String str2, String str3, String str4) {
        he0.a.h().f(str, null, null, str2, str3, str4, obj, null);
    }

    public static void i(boolean z16, Object obj, String str, String str2, String str3, String str4) {
        he0.a.h().f(str, null, null, str2, str3, str4, obj, Boolean.valueOf(z16));
    }

    public static Object j(Object obj, String str, String str2, String str3, String str4, String str5, String str6) {
        return he0.a.h().d(str, str2, str3, str4, str5, str6, obj, null);
    }

    public static Object k(Object obj, Object[] objArr, String str, String str2, String str3, String str4, String str5, String str6) {
        return he0.a.h().d(str, str2, str3, str4, str5, str6, obj, objArr);
    }
}
