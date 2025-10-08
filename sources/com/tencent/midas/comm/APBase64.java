package com.tencent.midas.comm;

import com.tencent.wxmm.v2encoder;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public class APBase64 {
    private static final char[] base64EncodeChars = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    private static byte[] base64DecodeChars = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, v2encoder.enumCODEC_vcodec2, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    public static byte[] decode(String str) {
        int i16;
        byte b16;
        int i17;
        byte b17;
        int i18;
        byte b18;
        int i19;
        byte b19;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i26 = 0;
        while (i26 < length) {
            while (true) {
                i16 = i26 + 1;
                b16 = base64DecodeChars[bytes[i26]];
                if (i16 >= length || b16 != -1) {
                    break;
                }
                i26 = i16;
            }
            if (b16 == -1) {
                break;
            }
            while (true) {
                i17 = i16 + 1;
                b17 = base64DecodeChars[bytes[i16]];
                if (i17 >= length || b17 != -1) {
                    break;
                }
                i16 = i17;
            }
            if (b17 == -1) {
                break;
            }
            byteArrayOutputStream.write((b16 << 2) | ((b17 & 48) >>> 4));
            while (true) {
                i18 = i17 + 1;
                byte b26 = bytes[i17];
                if (b26 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b18 = base64DecodeChars[b26];
                if (i18 >= length || b18 != -1) {
                    break;
                }
                i17 = i18;
            }
            if (b18 == -1) {
                break;
            }
            byteArrayOutputStream.write(((b17 & 15) << 4) | ((b18 & 60) >>> 2));
            while (true) {
                i19 = i18 + 1;
                byte b27 = bytes[i18];
                if (b27 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b19 = base64DecodeChars[b27];
                if (i19 >= length || b19 != -1) {
                    break;
                }
                i18 = i19;
            }
            if (b19 == -1) {
                break;
            }
            byteArrayOutputStream.write(b19 | ((b18 & 3) << 6));
            i26 = i19;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String encode(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            int i17 = i16 + 1;
            int i18 = bArr[i16] & 255;
            if (i17 == length) {
                char[] cArr = base64EncodeChars;
                stringBuffer.append(cArr[i18 >>> 2]);
                stringBuffer.append(cArr[(i18 & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i19 = i17 + 1;
            int i26 = bArr[i17] & 255;
            if (i19 == length) {
                char[] cArr2 = base64EncodeChars;
                stringBuffer.append(cArr2[i18 >>> 2]);
                stringBuffer.append(cArr2[((i18 & 3) << 4) | ((i26 & 240) >>> 4)]);
                stringBuffer.append(cArr2[(i26 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            int i27 = i19 + 1;
            int i28 = bArr[i19] & 255;
            char[] cArr3 = base64EncodeChars;
            stringBuffer.append(cArr3[i18 >>> 2]);
            stringBuffer.append(cArr3[((i18 & 3) << 4) | ((i26 & 240) >>> 4)]);
            stringBuffer.append(cArr3[((i26 & 15) << 2) | ((i28 & 192) >>> 6)]);
            stringBuffer.append(cArr3[i28 & 63]);
            i16 = i27;
        }
        return stringBuffer.toString();
    }
}
