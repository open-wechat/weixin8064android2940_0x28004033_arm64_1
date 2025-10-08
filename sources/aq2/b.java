package aq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import wk5.i0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f8722a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f8723b;

    static {
        String str = z.f182616a;
        f8723b = false;
    }

    public final String a() {
        String string = "";
        if (!f8723b) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("\nstack=>");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length >= 4) {
            StringBuilder sb7 = new StringBuilder();
            int length = stackTrace.length;
            for (int i16 = 3; i16 < length; i16++) {
                String className = stackTrace[i16].getClassName();
                o.f(className, "getClassName(...)");
                if (n0.y(className, "com.tencent.", false)) {
                    String className2 = stackTrace[i16].getClassName();
                    o.f(className2, "getClassName(...)");
                    if (!n0.y(className2, "sdk.platformtools.Log", false)) {
                        sb7.append("[");
                        String className3 = stackTrace[i16].getClassName();
                        o.f(className3, "getClassName(...)");
                        sb7.append(i0.r(className3, "com.tencent.mm", "", false));
                        sb7.append(":");
                        sb7.append(stackTrace[i16].getMethodName());
                        sb7.append("(" + stackTrace[i16].getLineNumber() + ")]");
                        if (i16 >= 6) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            string = sb7.toString();
            o.f(string, "toString(...)");
        }
        sb6.append(string);
        return sb6.toString();
    }

    public final void b(String str, String str2, int i16) {
        if (i16 == 2) {
            m2.j(str, str2, null);
        } else if (i16 == 3) {
            m2.s(str, str2, null);
        } else {
            if (i16 != 4) {
                return;
            }
            m2.e(str, str2, null);
        }
    }

    public final void c(String str, String str2, int i16) {
        String strSubstring;
        if (!f8723b) {
            b(str, str2, i16);
            return;
        }
        if (str2.length() < 4000) {
            b(str, str2, i16);
            return;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < str2.length()) {
            int i19 = i17 + 4000;
            if (str2.length() <= i19) {
                strSubstring = str2.substring(i17);
                o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = str2.substring(i17, i19);
                o.f(strSubstring, "substring(...)");
            }
            b(str, "=>id:" + i18 + ' ' + strSubstring, i16);
            i18++;
            i17 = i19;
        }
    }

    public final void d(String tag, String msg) {
        o.g(tag, "tag");
        o.g(msg, "msg");
        c("Finder.LiveTracker", tag + ':' + msg + ' ' + a(), 2);
    }
}
