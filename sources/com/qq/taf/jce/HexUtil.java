package com.qq.taf.jce;

import com.tencent.wxmm.v2encoder;
import java.io.UnsupportedEncodingException;

/* loaded from: classes8.dex */
public class HexUtil {
    private static final char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final byte[] emptybytes = new byte[0];

    public static String byte2HexStr(byte b16) {
        char[] cArr = digits;
        return new String(new char[]{cArr[((byte) (b16 >>> 4)) & 15], cArr[b16 & 15]});
    }

    public static String bytes2HexStr(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            byte b16 = bArr[i16];
            int i17 = i16 * 2;
            char[] cArr2 = digits;
            cArr[i17 + 1] = cArr2[b16 & 15];
            cArr[i17 + 0] = cArr2[((byte) (b16 >>> 4)) & 15];
        }
        return new String(cArr);
    }

    public static byte char2Byte(char c16) {
        int i16;
        if (c16 < '0' || c16 > '9') {
            char c17 = 'a';
            if (c16 < 'a' || c16 > 'f') {
                c17 = 'A';
                if (c16 < 'A' || c16 > 'F') {
                    return (byte) 0;
                }
            }
            i16 = (c16 - c17) + 10;
        } else {
            i16 = c16 - '0';
        }
        return (byte) i16;
    }

    public static byte hexStr2Byte(String str) {
        if (str == null || str.length() != 1) {
            return (byte) 0;
        }
        return char2Byte(str.charAt(0));
    }

    public static byte[] hexStr2Bytes(String str) {
        if (str == null || str.equals("")) {
            return emptybytes;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            bArr[i16] = (byte) ((char2Byte(str.charAt(i17)) * v2encoder.enumCODEC_vcodec2) + char2Byte(str.charAt(i17 + 1)));
        }
        return bArr;
    }

    public static void main(String[] strArr) throws UnsupportedEncodingException {
        try {
            System.out.println(bytes2HexStr("Hello WebSocket World?".getBytes("gbk")));
        } catch (UnsupportedEncodingException unused) {
        }
    }
}
