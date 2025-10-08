package pa3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import iv0.r;
import y93.h;

/* loaded from: classes9.dex */
public abstract class c {
    public static String a(r rVar) {
        int i16 = rVar.f272607d;
        String str = rVar.f272608e;
        String strB = "";
        if (i16 == 6) {
            StringBuilder sb6 = new StringBuilder("6_");
            if (!TextUtils.isEmpty(str)) {
                char[] cArr = z2.f182641a;
                strB = z2.b(str.getBytes());
            }
            sb6.append(strB);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder("0_");
        if (!TextUtils.isEmpty(str)) {
            char[] cArr2 = z2.f182641a;
            strB = z2.b(str.getBytes());
        }
        sb7.append(strB);
        return sb7.toString();
    }

    public static String b(String str) {
        return "piece" + z2.a("" + str.hashCode());
    }

    public static String c(String str, boolean z16) {
        String strA;
        r6 r6Var = new r6(h.a(), "music");
        if (!r6Var.m()) {
            m2.j("MicroMsg.Music.MusicFileUtil", "create file folder:%b for path:%s", Boolean.valueOf(r6Var.H()), r6Var.o());
        }
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(z2.a(str + "temp"));
            sb6.append("-wifi");
            strA = sb6.toString();
        } else {
            strA = z2.a(str + "temp");
        }
        r6 r6Var2 = new r6(r6Var, strA);
        r6Var2.n();
        return r6Var2.o();
    }

    public static String d(String str) {
        r6 r6Var = new r6(h.a(), "music");
        if (!r6Var.m()) {
            r6Var.H();
        }
        r6 r6Var2 = new r6(r6Var, b(str));
        r6Var2.n();
        return r6Var2.o();
    }

    public static String e(String str, boolean z16) {
        return c(str, false) + "-thumb-" + z16;
    }
}
