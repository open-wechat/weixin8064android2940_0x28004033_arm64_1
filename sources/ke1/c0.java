package ke1;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class c0 {
    public static int[] a(String str) throws NumberFormatException {
        String[] strArrSplit;
        int i16;
        if (!x8.K0(str) && (strArrSplit = str.split(":")) != null && strArrSplit.length == 2) {
            boolean z16 = false;
            int i17 = -1;
            try {
                i16 = Integer.parseInt(strArrSplit[0], 10);
            } catch (Exception unused) {
                i16 = -1;
            }
            try {
                i17 = Integer.parseInt(strArrSplit[1], 10);
            } catch (Exception unused2) {
            }
            if (i16 >= 0 && i16 <= 23) {
                if (i17 >= 0 && i17 <= 59) {
                    z16 = true;
                }
                if (z16) {
                    return new int[]{i16, i17};
                }
            }
        }
        return null;
    }
}
