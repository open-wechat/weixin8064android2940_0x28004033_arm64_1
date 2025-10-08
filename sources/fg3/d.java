package fg3;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes7.dex */
public abstract class d {
    public static String a(int i16, int i17) {
        if (i16 < 0) {
            return "";
        }
        if (i17 < 0) {
            return i16 + "";
        }
        return i16 + "-" + i17;
    }

    public static void b(String str, String str2, String str3, String str4, int i16, int i17, int i18, String str5, String str6, String str7) {
        g0.INSTANCE.c(10809, str, str2, str3, str4, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str5, str6, str7);
    }
}
