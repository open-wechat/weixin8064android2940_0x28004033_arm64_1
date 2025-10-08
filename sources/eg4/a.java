package eg4;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class a {
    public static boolean a(String str, String str2) {
        String str3;
        if (x8.K0(str)) {
            return false;
        }
        String[] strArrSplit = str.split("&");
        int length = strArrSplit.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                str3 = null;
                break;
            }
            String[] strArrSplit2 = strArrSplit[i16].split("=");
            if (strArrSplit2.length > 1 && strArrSplit2[0].equals("prepay_id")) {
                str3 = strArrSplit2[1];
                break;
            }
            i16++;
        }
        if (x8.K0(str3)) {
            return false;
        }
        return str3.startsWith(str2);
    }
}
