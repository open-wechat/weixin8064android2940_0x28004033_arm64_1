package pg0;

import android.util.Base64;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import rj.r;

/* loaded from: classes6.dex */
public abstract class f {
    public static void a(yf0.e eVar, String str, int i16, String str2, String str3) throws Throwable {
        if (Math.random() > x8.F(qy1.d.g().j("clicfg_android_kara_label_report", String.valueOf(1.0E-5d), true, true), 1.0E-5d) || x8.F(qy1.d.g().j("clicfg_android_kara_label_report", String.valueOf(1.0E-5d), true, true), 1.0E-5d) < 0.0d) {
            return;
        }
        m2.j("KaraReport", "report %s %d", str, Integer.valueOf(i16));
        String strH = eVar.h();
        byte[] bArrB = qg0.b.b(strH.getBytes());
        if (bArrB == null) {
            m2.e("KaraReport", "zip error:%s", strH);
            return;
        }
        String strEncodeToString = Base64.encodeToString(bArrB, 2);
        int length = strEncodeToString.length() / 6144;
        if (strEncodeToString.length() % 6144 != 0) {
            length++;
        }
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        while (i17 < length) {
            int i18 = i17 * 6144;
            i17++;
            int i19 = i17 * 6144;
            arrayList.add(i18 > strEncodeToString.length() ? null : i19 > strEncodeToString.length() ? strEncodeToString.substring(i18, strEncodeToString.length()) : strEncodeToString.substring(i18, i19));
        }
        int size = arrayList.size();
        long j16 = Long.parseLong(z.f182622g.replace("0x", ""), 16);
        try {
            String strB = r.b(strEncodeToString);
            for (int i26 = 0; i26 < size; i26++) {
                g0.INSTANCE.c(25582, str, str2, strB, Integer.valueOf(size), Integer.valueOf(i26), arrayList.get(i26), Integer.valueOf(i16), Long.valueOf(j16), str3);
            }
            m2.j("KaraReport", "fragments cnt %d, SHA1:", Integer.valueOf(size), strB);
        } catch (Exception unused) {
            m2.e("KaraReport", "SHA1 error:%s", strEncodeToString);
        }
    }
}
