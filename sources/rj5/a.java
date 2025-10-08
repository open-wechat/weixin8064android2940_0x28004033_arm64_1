package rj5;

/* loaded from: classes11.dex */
public abstract class a {
    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        "true".equals(property);
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 1 || i16 == 3 || i16 == 6 || i16 == 8 || i16 == 10 || i16 == 12 || i16 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 3 || i16 == 6 || i16 == 8 || i16 == 10 || i16 == 12 || i16 == 14) ? 2 : 3];
        if (i16 == 1 || i16 == 3 || i16 == 6 || i16 == 8 || i16 == 10 || i16 == 12 || i16 == 14) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[0] = "data";
        }
        if (i16 == 1) {
            objArr[1] = "encodeBytes";
        } else if (i16 == 3) {
            objArr[1] = "encode8to7";
        } else if (i16 == 6) {
            objArr[1] = "splitBytesToStringArray";
        } else if (i16 == 8) {
            objArr[1] = "decodeBytes";
        } else if (i16 == 10) {
            objArr[1] = "dropMarker";
        } else if (i16 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i16 != 14) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
                break;
            case 2:
                objArr[2] = "encode8to7";
                break;
            case 4:
                objArr[2] = "addModuloByte";
                break;
            case 5:
                objArr[2] = "splitBytesToStringArray";
                break;
            case 7:
                objArr[2] = "decodeBytes";
                break;
            case 9:
                objArr[2] = "dropMarker";
                break;
            case 11:
                objArr[2] = "combineStringArrayIntoBytes";
                break;
            case 13:
                objArr[2] = "decode7to8";
                break;
            default:
                objArr[2] = "encodeBytes";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 3 && i16 != 6 && i16 != 8 && i16 != 10 && i16 != 12 && i16 != 14) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static byte[] b(String[] strArr) {
        if (strArr == null) {
            a(7);
            throw null;
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                strArr2[0] = strArr2[0].substring(1);
                int length = 0;
                for (String str : strArr2) {
                    length += str.length();
                }
                byte[] bArr = new byte[length];
                int i16 = 0;
                for (String str2 : strArr2) {
                    int length2 = str2.length();
                    int i17 = 0;
                    while (i17 < length2) {
                        bArr[i16] = (byte) str2.charAt(i17);
                        i17++;
                        i16++;
                    }
                }
                return bArr;
            }
            if (cCharAt == '\uffff') {
                strArr = (String[]) strArr.clone();
                strArr[0] = strArr[0].substring(1);
            }
        }
        int length3 = 0;
        for (String str3 : strArr) {
            length3 += str3.length();
        }
        byte[] bArr2 = new byte[length3];
        int i18 = 0;
        for (String str4 : strArr) {
            int length4 = str4.length();
            int i19 = 0;
            while (i19 < length4) {
                bArr2[i18] = (byte) str4.charAt(i19);
                i19++;
                i18++;
            }
        }
        for (int i26 = 0; i26 < length3; i26++) {
            bArr2[i26] = (byte) ((bArr2[i26] + 127) & 127);
        }
        int i27 = (length3 * 7) / 8;
        byte[] bArr3 = new byte[i27];
        int i28 = 0;
        int i29 = 0;
        for (int i36 = 0; i36 < i27; i36++) {
            int i37 = (bArr2[i28] & 255) >>> i29;
            i28++;
            int i38 = i29 + 1;
            bArr3[i36] = (byte) (i37 + ((bArr2[i28] & ((1 << i38) - 1)) << (7 - i29)));
            if (i29 == 6) {
                i28++;
                i29 = 0;
            } else {
                i29 = i38;
            }
        }
        return bArr3;
    }
}
