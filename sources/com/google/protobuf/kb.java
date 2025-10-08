package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public abstract class kb {
    public abstract String a(byte[] bArr, int i16, int i17);

    public final String b(ByteBuffer byteBuffer, int i16, int i17) throws y6 {
        if ((i16 | i17 | ((byteBuffer.limit() - i16) - i17)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        int i18 = i16 + i17;
        char[] cArr = new char[i17];
        int i19 = 0;
        while (i16 < i18) {
            byte b16 = byteBuffer.get(i16);
            if (!(b16 >= 0)) {
                break;
            }
            i16++;
            cArr[i19] = (char) b16;
            i19++;
        }
        int i26 = i19;
        while (i16 < i18) {
            int i27 = i16 + 1;
            byte b17 = byteBuffer.get(i16);
            if (b17 >= 0) {
                int i28 = i26 + 1;
                cArr[i26] = (char) b17;
                i16 = i27;
                while (true) {
                    i26 = i28;
                    if (i16 >= i18) {
                        break;
                    }
                    byte b18 = byteBuffer.get(i16);
                    if (!(b18 >= 0)) {
                        break;
                    }
                    i16++;
                    i28 = i26 + 1;
                    cArr[i26] = (char) b18;
                }
            } else {
                if (!(b17 < -32)) {
                    if (b17 < -16) {
                        if (i27 >= i18 - 1) {
                            throw y6.c();
                        }
                        int i29 = i27 + 1;
                        jb.c(b17, byteBuffer.get(i27), byteBuffer.get(i29), cArr, i26);
                        i16 = i29 + 1;
                        i26++;
                    } else {
                        if (i27 >= i18 - 2) {
                            throw y6.c();
                        }
                        int i36 = i27 + 1;
                        byte b19 = byteBuffer.get(i27);
                        int i37 = i36 + 1;
                        jb.a(b17, b19, byteBuffer.get(i36), byteBuffer.get(i37), cArr, i26);
                        i26 = i26 + 1 + 1;
                        i16 = i37 + 1;
                    }
                } else {
                    if (i27 >= i18) {
                        throw y6.c();
                    }
                    jb.b(b17, byteBuffer.get(i27), cArr, i26);
                    i16 = i27 + 1;
                    i26++;
                }
            }
        }
        return new String(cArr, 0, i26);
    }

    public abstract String c(ByteBuffer byteBuffer, int i16, int i17);

    public abstract int d(CharSequence charSequence, byte[] bArr, int i16, int i17);

    public abstract int e(int i16, byte[] bArr, int i17, int i18);
}
