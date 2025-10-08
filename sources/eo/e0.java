package eo;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public abstract class e0 {

    /* renamed from: a */
    public static final String f222289a;

    /* renamed from: b */
    public static Boolean f222290b;

    /* renamed from: c */
    public static Boolean f222291c;

    /* renamed from: d */
    public static Boolean f222292d;

    /* renamed from: e */
    public static Boolean f222293e;

    /* renamed from: f */
    public static Boolean f222294f;

    /* renamed from: g */
    public static Boolean f222295g;

    /* renamed from: h */
    public static Boolean f222296h;

    /* renamed from: i */
    public static Boolean f222297i;

    /* renamed from: j */
    public static Boolean f222298j;

    /* renamed from: k */
    public static Boolean f222299k;

    /* renamed from: l */
    public static Boolean f222300l;

    /* renamed from: m */
    public static Boolean f222301m;

    /* renamed from: n */
    public static Boolean f222302n;

    /* renamed from: o */
    public static Boolean f222303o;

    /* renamed from: p */
    public static Boolean f222304p;

    /* renamed from: q */
    public static Boolean f222305q;

    static {
        String str = Build.MANUFACTURER;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        f222289a = str.toLowerCase();
    }

    public static String a() throws ClassNotFoundException {
        String str;
        if (h()) {
            try {
                Class<?> cls = Class.forName("android.os.FtBuild");
                str = (String) cls.getMethod("getProductVersion", new Class[0]).invoke(cls, new Object[0]);
            } catch (Exception unused) {
                str = "";
            }
        } else {
            str = null;
        }
        return TextUtils.isEmpty(str) ? "empty" : str;
    }

    public static boolean b() {
        if (f222300l == null) {
            f222300l = f222289a.contains("honor") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222300l.booleanValue();
    }

    public static boolean c() {
        if (f222299k == null) {
            f222299k = f222289a.contains("huawei") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222299k.booleanValue();
    }

    public static boolean d() {
        if (f222303o == null) {
            f222303o = f222289a.contains("oneplus") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222303o.booleanValue();
    }

    public static boolean e() {
        if (f222293e == null) {
            f222293e = f222289a.contains("oppo") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222293e.booleanValue();
    }

    public static boolean f() {
        if (f222294f == null) {
            f222294f = f222289a.contains("realme") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222294f.booleanValue();
    }

    public static boolean g() {
        if (f222291c == null) {
            f222291c = f222289a.contains("samsung") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222291c.booleanValue();
    }

    public static boolean h() {
        if (f222297i == null) {
            f222297i = f222289a.contains("vivo") ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222297i.booleanValue();
    }

    public static boolean i() {
        if (f222298j == null) {
            String str = f222289a;
            f222298j = (str.contains("xiaomi") || str.contains("redmi")) ? Boolean.TRUE : Boolean.FALSE;
        }
        return f222298j.booleanValue();
    }
}
