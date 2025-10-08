package g;

import android.util.Log;

/* loaded from: classes10.dex */
public final class a implements jb5.a {
    public void a(int i16, String str, String str2, Throwable th6) {
        int iMin;
        if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6) {
            if (str == null) {
                str = "";
            }
            str.length();
            if (str2 == null) {
                str2 = "";
            }
            if (th6 != null) {
                str2 = str2 + "\n" + Log.getStackTraceString(th6);
            }
            if (4000 >= str2.length()) {
                Log.println(i16, str, str2);
                return;
            }
            int length = str2.length();
            int i17 = 0;
            while (i17 < length) {
                int iIndexOf = str2.indexOf(10, i17);
                if (-1 == iIndexOf) {
                    iIndexOf = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf, i17 + 4000);
                    Log.println(i16, str, str2.substring(i17, iMin));
                    if (iMin >= iIndexOf) {
                        break;
                    } else {
                        i17 = iMin;
                    }
                }
                i17 = iMin + 1;
            }
        }
    }
}
