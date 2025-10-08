package vn;

import android.os.Build;

/* loaded from: classes8.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static String f384892a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f384893b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f384894c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f384895d;

    /* renamed from: e, reason: collision with root package name */
    public static String f384896e;

    /* renamed from: f, reason: collision with root package name */
    public static String f384897f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f384898g;

    static {
        StringBuilder sb6 = new StringBuilder("android-");
        int i16 = Build.VERSION.SDK_INT;
        sb6.append(i16);
        f384892a = sb6.toString();
        f384893b = Build.BRAND;
        f384894c = w0.m() + Build.CPU_ABI;
        StringBuilder sb7 = new StringBuilder();
        String str = Build.MANUFACTURER;
        sb7.append(str);
        sb7.append("-");
        sb7.append(w0.m());
        f384895d = sb7.toString();
        f384896e = "android-" + i16;
        f384897f = "" + i16;
        f384898g = "android-" + str;
    }
}
