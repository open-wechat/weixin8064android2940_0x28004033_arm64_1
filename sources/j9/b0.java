package j9;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes10.dex */
public abstract class b0 {
    public static int[] a(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i16 = iIndexOf5 + 2;
        if (i16 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i16) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static String b(StringBuilder sb6, int i16, int i17) {
        int i18;
        int iLastIndexOf;
        if (i16 >= i17) {
            return sb6.toString();
        }
        if (sb6.charAt(i16) == '/') {
            i16++;
        }
        int i19 = i16;
        int i26 = i19;
        while (i19 <= i17) {
            if (i19 == i17) {
                i18 = i19;
            } else if (sb6.charAt(i19) == '/') {
                i18 = i19 + 1;
            } else {
                i19++;
            }
            int i27 = i26 + 1;
            if (i19 == i27 && sb6.charAt(i26) == '.') {
                sb6.delete(i26, i18);
                i17 -= i18 - i26;
            } else {
                if (i19 == i26 + 2 && sb6.charAt(i26) == '.' && sb6.charAt(i27) == '.') {
                    iLastIndexOf = sb6.lastIndexOf("/", i26 - 2) + 1;
                    int i28 = iLastIndexOf > i16 ? iLastIndexOf : i16;
                    sb6.delete(i28, i18);
                    i17 -= i18 - i28;
                } else {
                    iLastIndexOf = i19 + 1;
                }
                i26 = iLastIndexOf;
            }
            i19 = i26;
        }
        return sb6.toString();
    }

    public static Uri c(String str, String str2) {
        String strB;
        StringBuilder sb6 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrA = a(str2);
        if (iArrA[0] != -1) {
            sb6.append(str2);
            b(sb6, iArrA[1], iArrA[2]);
            strB = sb6.toString();
        } else {
            int[] iArrA2 = a(str);
            if (iArrA[3] == 0) {
                sb6.append((CharSequence) str, 0, iArrA2[3]);
                sb6.append(str2);
                strB = sb6.toString();
            } else if (iArrA[2] == 0) {
                sb6.append((CharSequence) str, 0, iArrA2[2]);
                sb6.append(str2);
                strB = sb6.toString();
            } else {
                int i16 = iArrA[1];
                if (i16 != 0) {
                    int i17 = iArrA2[0] + 1;
                    sb6.append((CharSequence) str, 0, i17);
                    sb6.append(str2);
                    strB = b(sb6, iArrA[1] + i17, i17 + iArrA[2]);
                } else if (str2.charAt(i16) == '/') {
                    sb6.append((CharSequence) str, 0, iArrA2[1]);
                    sb6.append(str2);
                    int i18 = iArrA2[1];
                    strB = b(sb6, i18, iArrA[2] + i18);
                } else {
                    int i19 = iArrA2[0] + 2;
                    int i26 = iArrA2[1];
                    if (i19 >= i26 || i26 != iArrA2[2]) {
                        int iLastIndexOf = str.lastIndexOf(47, iArrA2[2] - 1);
                        int i27 = iLastIndexOf == -1 ? iArrA2[1] : iLastIndexOf + 1;
                        sb6.append((CharSequence) str, 0, i27);
                        sb6.append(str2);
                        strB = b(sb6, iArrA2[1], i27 + iArrA[2]);
                    } else {
                        sb6.append((CharSequence) str, 0, i26);
                        sb6.append('/');
                        sb6.append(str2);
                        int i28 = iArrA2[1];
                        strB = b(sb6, i28, iArrA[2] + i28 + 1);
                    }
                }
            }
        }
        return Uri.parse(strB);
    }
}
