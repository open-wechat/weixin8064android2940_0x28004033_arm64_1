package vs1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes9.dex */
public abstract class a {
    public static int a(int i16) {
        if (i16 == 2) {
            return 1002;
        }
        if (i16 != 4) {
            return i16 != 6 ? 0 : 1004;
        }
        return 1003;
    }

    public static void b(int i16, int i17, int i18, int i19, String str, String str2, String str3) {
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(w4.y(a3.f181960a) ? 0 : w4.q(a3.f181960a) ? 4 : w4.p(a3.f181960a) ? 3 : w4.o(a3.f181960a) ? 2 : 1);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(i18);
        objArr[4] = Integer.valueOf(i19);
        objArr[5] = str;
        objArr[6] = str2;
        objArr[7] = str3;
        g0Var.c(16099, objArr);
    }
}
