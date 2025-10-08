package kp;

import android.util.Log;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static g f293372a = new f();

    public static void a(String str, String str2, Object... objArr) {
        if (f293372a != null) {
            if (objArr != null) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            f293372a.e(str, str2);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (f293372a != null) {
            if (objArr != null) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            f293372a.i(str, str2);
        }
    }

    public static void c(String str, Throwable th6, String str2, Object... objArr) {
        if (f293372a != null) {
            if (objArr != null) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            f293372a.e(str, str2 + "  " + Log.getStackTraceString(th6));
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (f293372a != null) {
            if (objArr != null) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            f293372a.w(str, str2);
        }
    }
}
