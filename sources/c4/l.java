package c4;

import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Locale[] f19475a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }

    public static boolean b(Locale locale, Locale locale2) {
        boolean z16;
        boolean z17;
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = f19475a;
        int length = localeArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = false;
                break;
            }
            if (localeArr[i16].equals(locale)) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (!z16) {
            int length2 = localeArr.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length2) {
                    z17 = false;
                    break;
                }
                if (localeArr[i17].equals(locale2)) {
                    z17 = true;
                    break;
                }
                i17++;
            }
            if (!z17) {
                String strC = e4.c.c(e4.c.a(e4.c.b(locale)));
                if (!strC.isEmpty()) {
                    return strC.equals(e4.c.c(e4.c.a(e4.c.b(locale2))));
                }
                String country = locale.getCountry();
                return country.isEmpty() || country.equals(locale2.getCountry());
            }
        }
        return false;
    }
}
