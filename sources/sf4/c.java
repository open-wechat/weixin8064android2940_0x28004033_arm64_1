package sf4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes3.dex */
public abstract class c {
    public static boolean a(String str) {
        String[] strArrSplit;
        if (x8.K0(str)) {
            return true;
        }
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_MALL_THIRD_PARTY_DISCLAIMER_STRING, null);
        if (x8.K0(str2) || (strArrSplit = str2.split(",")) == null || strArrSplit.length == 0) {
            return false;
        }
        for (String str3 : strArrSplit) {
            if (str3.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static void b(String str) {
        String[] strArrSplit;
        if (x8.K0(str)) {
            return;
        }
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_MALL_THIRD_PARTY_DISCLAIMER_STRING, null);
        if (!x8.K0(str2) && (strArrSplit = str2.split(",")) != null && strArrSplit.length != 0) {
            boolean z16 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= strArrSplit.length) {
                    break;
                }
                if (strArrSplit[i16].equals(str)) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (z16) {
                str = str2;
            } else {
                str = str2 + "," + str;
            }
        }
        j1.i();
        j1.u().d().x(y2.USERINFO_MALL_THIRD_PARTY_DISCLAIMER_STRING, str);
    }
}
