package g;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a */
    public static int f234453a;

    static {
        int i16;
        int i17 = 7;
        int i18 = 6;
        while (true) {
            int i19 = i18;
            i16 = i17;
            i17 = i19;
            if (i17 < 2 || !Log.isLoggable("HTTPDNS", i17)) {
                break;
            } else {
                i18 = i17 - 1;
            }
        }
        f234453a = i16;
    }

    public static void a(int i16, Throwable th6, String str, Object... objArr) {
        try {
            if (i16 >= f234453a) {
                String str2 = String.format(Locale.US, str, objArr);
                Iterator it = ((ArrayList) c.f234454a).iterator();
                while (it.hasNext()) {
                    ((a) ((jb5.a) it.next())).a(i16, "HTTPDNS", str2, th6);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void b(String str, Object... objArr) {
        a(3, null, str, objArr);
    }

    public static void c(String str, Object... objArr) {
        a(6, null, str, objArr);
    }

    public static void d(String str, Object... objArr) {
        a(2, null, str, objArr);
    }

    public static void e(String str, Object... objArr) {
        a(5, null, str, objArr);
    }
}
