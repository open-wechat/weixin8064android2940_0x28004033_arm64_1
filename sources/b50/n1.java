package b50;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes.dex */
public class n1 implements p53.a1 {
    @Override // p53.a1
    public String ua(Map map, String str, Bundle bundle) {
        StringBuilder sb6 = new StringBuilder();
        String str2 = (String) map.get(str + ".separator");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "\u3001";
        }
        int i16 = 0;
        while (true) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(".memberlist.member");
            sb7.append(i16 != 0 ? Integer.valueOf(i16) : "");
            String string = sb7.toString();
            if (map.get(string) == null) {
                return sb6.toString();
            }
            if (i16 != 0) {
                sb6.append(str2);
            }
            String str3 = (String) map.get(string + ".nickname");
            if (x8.K0(str3)) {
                m2.s("HandleProfileDigestListener", "hy: can not resolve username or nickname", null);
            } else {
                sb6.append(str3);
            }
            i16++;
        }
    }
}
