package com.tencent.mapsdk.internal;

import com.tencent.wxmm.v2encoder;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f31306b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f31305a = new byte[0];

    private static byte a(char c16) {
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

    private static byte b(String str) {
        if (str == null || str.length() != 1) {
            return (byte) 0;
        }
        return a(str.charAt(0));
    }

    private static String a(byte b16) {
        char[] cArr = f31306b;
        return new String(new char[]{cArr[((byte) (b16 >>> 4)) & 15], cArr[b16 & 15]});
    }

    private static String a(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.flip();
        byte[] bArr = new byte[byteBufferDuplicate.limit()];
        byteBufferDuplicate.get(bArr);
        return a(bArr);
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            byte b16 = bArr[i16];
            int i17 = i16 * 2;
            char[] cArr2 = f31306b;
            cArr[i17 + 1] = cArr2[b16 & 15];
            cArr[i17 + 0] = cArr2[((byte) (b16 >>> 4)) & 15];
        }
        return new String(cArr);
    }

    public static byte[] a(String str) {
        if (str != null && !str.equals("")) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = i16 * 2;
                bArr[i16] = (byte) ((a(str.charAt(i17)) * v2encoder.enumCODEC_vcodec2) + a(str.charAt(i17 + 1)));
            }
            return bArr;
        }
        return f31305a;
    }
}
