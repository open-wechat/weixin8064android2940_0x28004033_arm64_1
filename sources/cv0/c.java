package cv0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TimeZone;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class c {
    public static String a(String str) {
        return (str.startsWith("+886") || str.startsWith("+86")) ? "zh-TW" : (str.startsWith("+852") || str.startsWith("+853")) ? "zh-HK" : str.startsWith("+81") ? "ja" : str.startsWith("+82") ? "ko" : str.startsWith("+66") ? "th" : str.startsWith("+84") ? "vi" : str.startsWith("+62") ? d4.COL_ID : str.startsWith("+55") ? "pt" : str.startsWith("+34") ? "es-419" : "en";
    }

    public static boolean b(String str) {
        return str != null && str.length() > 1 && str.startsWith("+") && !str.startsWith("+86");
    }

    public static boolean c() {
        if (i()) {
            String str = d9.f182035a;
            if (ga5.a.f236988a.a()) {
                return true;
            }
        }
        return false;
    }

    public static boolean d() {
        return (w1.g() == 0 && i()) ? false : true;
    }

    public static boolean e(String str) {
        return !x8.K0(str) && new HashSet(Arrays.asList("43,32,359,357,420,385,45,372,358,33,49,30,36,353,39,371,40,370,352,356,31,48,351,421,386,34,46,44,354,423,47,41,90".split(","))).contains(str);
    }

    public static boolean f(String str) {
        return !x8.K0(str) && new HashSet(Arrays.asList("AT,BE,BG,CY,CZ,HR,DK,EE,FI,FR,DE,GR,HU,IE,IT,LV,RO,LT,LU,MT,NL,PL,PT,SK,SI,ES,SE,GB,IS,LI,NO,CH,TR".split(","))).contains(str.toUpperCase());
    }

    public static boolean g() {
        return (k2.j() || k2.d().equals("en")) ? false : true;
    }

    public static boolean h() {
        if (k2.d().equals("zh_CN")) {
            return TimeZone.getDefault().getRawOffset() != TimeZone.getTimeZone("GMT+08:00").getRawOffset();
        }
        return true;
    }

    public static boolean i() {
        return x8.P0(a3.f181960a);
    }
}
