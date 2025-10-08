package c4;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a */
    public static final /* synthetic */ int f19470a = 0;

    static {
        int i16 = Build.VERSION.SDK_INT;
        a aVar = a.f19469a;
        if (i16 >= 30) {
            aVar.a(30);
        }
        if (i16 >= 30) {
            aVar.a(31);
        }
        if (i16 >= 30) {
            aVar.a(33);
        }
        if (i16 >= 30) {
            aVar.a(1000000);
        }
    }

    public static final boolean a(String codename, String buildCodename) {
        kotlin.jvm.internal.o.g(codename, "codename");
        kotlin.jvm.internal.o.g(buildCodename, "buildCodename");
        if (kotlin.jvm.internal.o.b("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        kotlin.jvm.internal.o.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        kotlin.jvm.internal.o.f(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 31) {
            if (i16 >= 30) {
                String CODENAME = Build.VERSION.CODENAME;
                kotlin.jvm.internal.o.f(CODENAME, "CODENAME");
                if (a(ExifInterface.LATITUDE_SOUTH, CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean c() {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 34) {
            if (i16 >= 33) {
                String CODENAME = Build.VERSION.CODENAME;
                kotlin.jvm.internal.o.f(CODENAME, "CODENAME");
                if (a("UpsideDownCake", CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }
}
