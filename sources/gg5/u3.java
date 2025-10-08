package gg5;

import io.flutter.embedding.android.KeyboardMap;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/* loaded from: classes6.dex */
public abstract class u3 {

    /* renamed from: a */
    public static int f247074a = 0;

    /* renamed from: b */
    public static int f247075b = 0;

    /* renamed from: c */
    public static int f247076c = 0;

    /* renamed from: d */
    public static String f247077d = "";

    public static int a() {
        if (f247074a <= 0) {
            int i16 = x3.g().getInt("sNDeviceRd", -1);
            f247074a = i16;
            if (i16 <= 0) {
                f247074a = new Random().nextInt(10000000) + 1;
                x3.g().edit().putInt("sNDeviceRd", f247074a).commit();
            }
        }
        return (f247074a % 10000) + 1;
    }

    public static int b() {
        int i16;
        int i17 = f247075b;
        if (i17 != 0) {
            return i17;
        }
        try {
            i16 = x3.f().getInt("TEST_GRAY_VALUE", -1);
            f247075b = i16;
        } catch (Throwable th6) {
            w3.d("XWebGrayValueUtil", "getGrayValue error", th6);
            f247075b = 0;
        }
        if (i16 > 0) {
            w3.f("XWebGrayValueUtil", "getGrayValue, using test gray value:" + f247075b);
            return f247075b;
        }
        int i18 = x3.g().getInt("GRAY_VALUE", -1);
        f247075b = i18;
        if (i18 > 0) {
            w3.f("XWebGrayValueUtil", "getGrayValue, using uin gray value:" + f247075b);
            return f247075b;
        }
        int iA = a();
        f247075b = iA;
        if (iA > 0) {
            w3.f("XWebGrayValueUtil", "getGrayValue, using device gray value:" + f247075b);
            return f247075b;
        }
        return f247075b;
    }

    public static int c() {
        byte[] bArrDigest;
        String str = new SimpleDateFormat("yyyyMMdd").format(new Date());
        if (f247076c != 0 && str.equals(f247077d)) {
            return f247076c;
        }
        f247077d = str;
        int iB = x3.a("XWEB_USER_INFO", false).getInt("USER_ID", 0);
        if (iB == 0) {
            iB = b();
        }
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(((KeyboardMap.kValueMask & iB) + "@" + str).getBytes());
        } catch (Throwable th6) {
            w3.d("XWebGrayValueUtil", "getTodayGrayValue error", th6);
            f247076c = iB;
        }
        if (bArrDigest != null && bArrDigest.length > 3) {
            int i16 = ((bArrDigest[0] & 127) << 24) | (bArrDigest[3] & 255) | ((bArrDigest[2] & 255) << 8) | ((bArrDigest[1] & 255) << 16);
            if (i16 == 0) {
                f247076c = iB;
                return iB;
            }
            f247076c = (i16 % 10000) + 1;
            return f247076c;
        }
        f247076c = iB;
        return iB;
    }

    public static void d() {
        int i16 = f247075b;
        if (i16 != 0 && i16 != -1) {
            w3.f("XWebGrayValueUtil", "resetGrayValue, gray value not changed:" + f247075b);
        } else {
            f247075b = 0;
            f247075b = b();
            w3.f("XWebGrayValueUtil", "resetGrayValue, gray value:" + f247075b);
        }
    }

    public static void e(int i16) {
        if (i16 != 10001) {
            f247075b = i16 % 10000;
        }
        w3.f("XWebGrayValueUtil", "setGrayValueForTest, gray value:" + f247075b);
        x3.f().edit().putInt("TEST_GRAY_VALUE", f247075b).commit();
    }
}
