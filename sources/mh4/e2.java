package mh4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class e2 {

    /* renamed from: a */
    public static final /* synthetic */ int f305124a = 0;

    static {
        new HashMap();
    }

    public static void a(int i16, String str, String str2, boolean z16, String str3, int i17, String str4, boolean z17, String str5) {
        if (i16 == 3 || i16 == 20 || i16 == 10000 || i16 == 103) {
            h(300, i16, str, str2, str5, 0, z16, "", true, str3, str4, i17, z17);
        } else {
            h(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, i16, str, str2, str5, 0, z16, "", true, str3, str4, i17, z17);
        }
    }

    public static int b(int i16) {
        if (i16 == 21) {
            return com.tencent.mm.plugin.websearch.o1.a(1);
        }
        if (i16 != 71 && i16 != 94) {
            if (i16 == 104) {
                return com.tencent.mm.plugin.websearch.o1.a(9);
            }
            if (i16 != 128) {
                return i16 != 201 ? com.tencent.mm.plugin.websearch.o1.a(0) : com.tencent.mm.plugin.websearch.o1.f171581a;
            }
        }
        return com.tencent.mm.plugin.websearch.o1.a(10);
    }

    public static String c() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (!w4.s(context)) {
            return "fail";
        }
        w4.i(context);
        if (w4.o(context)) {
            return "2g";
        }
        if (w4.p(context)) {
            return "3g";
        }
        if (w4.q(context)) {
            return "4g";
        }
        return w4.i(context) == 0 ? "wifi" : "fail";
    }

    public static void d(int i16, String str, String str2, String str3, int i17, boolean z16, String str4, boolean z17, String str5, int i18) {
        g(7, i16, str, str2, str3, i17, z16, str4, z17, str5, "", i18);
    }

    public static void e(int i16, String str, String str2, boolean z16, String str3, int i17, String str4, boolean z17, String str5) {
        if (i16 == 3 || i16 == 20 || i16 == 10000 || i16 == 103) {
            h(302, i16, str, str2, str5, 0, z16, "", true, str3, str4, i17, z17);
        }
    }

    public static void f(int i16, String str, String str2, boolean z16, String str3, int i17, String str4, boolean z17, String str5) {
        if (i16 == 3 || i16 == 20 || i16 == 10000 || i16 == 103) {
            h(301, i16, str, str2, str5, 0, z16, "", true, str3, str4, i17, z17);
        }
    }

    public static void g(int i16, int i17, String str, String str2, String str3, int i18, boolean z16, String str4, boolean z17, String str5, String str6, int i19) {
        h(i16, i17, str, str2, str3, i18, z16, str4, z17, str5, str6, i19, false);
    }

    public static void h(int i16, int i17, String str, String str2, String str3, int i18, boolean z16, String str4, boolean z17, String str5, String str6, int i19, boolean z18) {
        int i26 = z17 ? 1 : 2;
        if (i16 == 1 || i16 == 10 || i16 == 12) {
            i26 = 0;
        }
        Object[] objArr = new Object[1];
        Object[] objArr2 = new Object[16];
        objArr2[0] = Integer.valueOf(i16);
        objArr2[1] = Integer.valueOf(i17);
        boolean z19 = x8.f182599a;
        objArr2[2] = str == null ? "" : str;
        objArr2[3] = str2 == null ? "" : str2;
        objArr2[4] = TextUtils.isEmpty(str3) ? "" : str3;
        objArr2[5] = Integer.valueOf(i18);
        objArr2[6] = Integer.valueOf(z16 ? 1 : 0);
        objArr2[7] = str4 == null ? "" : str4;
        objArr2[8] = Long.valueOf(System.currentTimeMillis());
        objArr2[9] = c();
        objArr2[10] = Integer.valueOf(i26);
        objArr2[11] = str5 == null ? "" : str5;
        objArr2[12] = TextUtils.isEmpty(str6) ? "" : str6;
        objArr2[13] = Integer.valueOf(i19);
        objArr2[14] = Integer.valueOf(b(i17));
        objArr2[15] = Integer.valueOf(z18 ? 1 : 0);
        StringBuilder sb6 = new StringBuilder();
        for (int i27 = 0; i27 < 15; i27++) {
            sb6.append(String.valueOf(objArr2[i27]).replace(',', ' '));
            sb6.append(',');
        }
        sb6.append(String.valueOf(objArr2[15]));
        objArr[0] = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchActionTracer", "reporting 14904 %s ", objArr);
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr3 = new Object[16];
        objArr3[0] = Integer.valueOf(i16);
        objArr3[1] = Integer.valueOf(i17);
        objArr3[2] = str == null ? "" : str;
        objArr3[3] = str2 == null ? "" : str2;
        objArr3[4] = TextUtils.isEmpty(str3) ? "" : str3;
        objArr3[5] = Integer.valueOf(i18);
        objArr3[6] = Integer.valueOf(z16 ? 1 : 0);
        objArr3[7] = str4 == null ? "" : str4;
        objArr3[8] = Long.valueOf(System.currentTimeMillis());
        objArr3[9] = c();
        objArr3[10] = Integer.valueOf(i26);
        objArr3[11] = str5 == null ? "" : str5;
        objArr3[12] = TextUtils.isEmpty(str6) ? "" : str6;
        objArr3[13] = Integer.valueOf(i19);
        objArr3[14] = Integer.valueOf(b(i17));
        objArr3[15] = Integer.valueOf(z18 ? 1 : 0);
        fVar.c(14904, objArr3);
    }

    public static void i(int i16, String str, String str2, boolean z16, String str3, int i17) {
        g(10, i16, str, str2, "", 0, z16, "", true, str3, "", i17);
    }
}
