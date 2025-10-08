package c.t.m.sapp.c;

import com.tencent.map.geolocation.sapp.internal.LocationLogCallback;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static String f18892a = "TencentLocTag";

    /* renamed from: b, reason: collision with root package name */
    public static LocationLogCallback f18893b;

    public static void a(LocationLogCallback locationLogCallback) {
        f18893b = locationLogCallback;
    }

    public static void a(int i16, String str, Throwable th6) {
        LocationLogCallback locationLogCallback = f18893b;
        if (locationLogCallback != null) {
            locationLogCallback.onLog(i16, "TencentLocationComp_sapp", str, th6);
        }
    }

    public static void a(String str) {
        a(4, str, null);
    }

    public static void a(String str, Throwable th6) {
        a(6, str, th6);
    }
}
