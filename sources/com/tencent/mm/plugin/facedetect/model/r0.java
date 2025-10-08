package com.tencent.mm.plugin.facedetect.model;

/* loaded from: classes6.dex */
public abstract class r0 {
    public static byte[] a(byte[] bArr, String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr2 = new byte[256];
        for (int i16 = 0; i16 < 256; i16++) {
            bArr2[i16] = (byte) i16;
        }
        if (bytes == null || bytes.length == 0) {
            bArr2 = null;
        } else {
            int length = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < 256; i18++) {
                int i19 = bytes[length] & 255;
                byte b16 = bArr2[i18];
                i17 = (i19 + (b16 & 255) + i17) & 255;
                bArr2[i18] = bArr2[i17];
                bArr2[i17] = b16;
                length = (length + 1) % bytes.length;
            }
        }
        byte[] bArr3 = new byte[bArr.length];
        if (bArr2 != null) {
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < bArr.length; i28++) {
                i26 = (i26 + 1) & 255;
                byte b17 = bArr2[i26];
                i27 = ((b17 & 255) + i27) & 255;
                bArr2[i26] = bArr2[i27];
                bArr2[i27] = b17;
                bArr3[i28] = (byte) (bArr2[((bArr2[i26] & 255) + (b17 & 255)) & 255] ^ bArr[i28]);
            }
        }
        return bArr3;
    }
}
