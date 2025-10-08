package com.tencent.qqmusic.mediaplayer.util;

import java.nio.ByteOrder;

/* loaded from: classes8.dex */
public class BytesTransUtil {
    private static BytesTransUtil instance;
    private String TAG = "BytesTransUtil";

    private BytesTransUtil() {
    }

    public static BytesTransUtil getInstance() {
        if (instance == null) {
            instance = new BytesTransUtil();
        }
        return instance;
    }

    public int[] Bytes2Ints(byte[] bArr) {
        int length = bArr.length / 4;
        int[] iArr = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            byte[] bArr2 = new byte[4];
            for (int i17 = 0; i17 < 4; i17++) {
                bArr2[i17] = bArr[(i16 * 4) + i17];
            }
            iArr[i16] = getInt(bArr2);
            System.out.println("2out->" + iArr[i16]);
        }
        return iArr;
    }

    public long[] Bytes2Longs(byte[] bArr) {
        int length = bArr.length / 8;
        long[] jArr = new long[length];
        for (int i16 = 0; i16 < length; i16++) {
            byte[] bArr2 = new byte[8];
            for (int i17 = 0; i17 < 8; i17++) {
                bArr2[i17] = bArr[(i16 * 8) + i17];
            }
            jArr[i16] = getLong(bArr2);
        }
        return jArr;
    }

    public short[] Bytes2Shorts(short[] sArr, byte[] bArr) {
        byte[] bArr2 = new byte[2];
        for (int i16 = 0; i16 < sArr.length; i16++) {
            System.arraycopy(bArr, i16 * 2, bArr2, 0, 2);
            sArr[i16] = getShort(bArr2);
        }
        return sArr;
    }

    public byte[] Ints2Bytes(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            byte[] bytes = getBytes(iArr[i16]);
            System.out.println("1out->" + iArr[i16]);
            for (int i17 = 0; i17 < 4; i17++) {
                bArr[(i16 * 4) + i17] = bytes[i17];
            }
        }
        return bArr;
    }

    public byte[] Longs2Bytes(long[] jArr) {
        byte[] bArr = new byte[jArr.length * 8];
        for (int i16 = 0; i16 < jArr.length; i16++) {
            byte[] bytes = getBytes(jArr[i16]);
            for (int i17 = 0; i17 < 8; i17++) {
                bArr[(i16 * 8) + i17] = bytes[i17];
            }
        }
        return bArr;
    }

    public byte[] Shorts2Bytes(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        Shorts2Bytes(sArr, bArr);
        return bArr;
    }

    public byte[] getBytes(short s16, boolean z16) {
        byte[] bArr = new byte[2];
        if (z16) {
            for (int i16 = 1; i16 >= 0; i16--) {
                bArr[i16] = (byte) (s16 & 255);
                s16 = (short) (s16 >> 8);
            }
        } else {
            for (int i17 = 0; i17 < 2; i17++) {
                bArr[i17] = (byte) (s16 & 255);
                s16 = (short) (s16 >> 8);
            }
        }
        return bArr;
    }

    public int getInt(byte[] bArr, boolean z16) {
        if (bArr == null) {
            throw new IllegalArgumentException("byte array is null!");
        }
        if (bArr.length > 4) {
            throw new IllegalArgumentException("byte array size > 4 !");
        }
        int i16 = 0;
        if (z16) {
            int i17 = 0;
            while (i16 < bArr.length) {
                i17 = (i17 << 8) | (bArr[i16] & 255);
                i16++;
            }
            return i17;
        }
        for (int length = bArr.length - 1; length >= 0; length--) {
            i16 = (i16 << 8) | (bArr[length] & 255);
        }
        return i16;
    }

    public long getLong(byte[] bArr, boolean z16) {
        if (bArr == null) {
            throw new IllegalArgumentException("byte array is null!");
        }
        if (bArr.length > 8) {
            throw new IllegalArgumentException("byte array size > 8 !");
        }
        long j16 = 0;
        if (z16) {
            for (byte b16 : bArr) {
                j16 = (j16 << 8) | (b16 & 255);
            }
        } else {
            for (int length = bArr.length - 1; length >= 0; length--) {
                j16 = (j16 << 8) | (bArr[length] & 255);
            }
        }
        return j16;
    }

    public short getShort(byte[] bArr, boolean z16) {
        if (bArr == null) {
            throw new IllegalArgumentException("byte array is null!");
        }
        if (bArr.length > 2) {
            throw new IllegalArgumentException("byte array size > 2 !");
        }
        int i16 = 0;
        if (z16) {
            short s16 = 0;
            while (i16 < bArr.length) {
                s16 = (short) (((short) (s16 << 8)) | (bArr[i16] & 255));
                i16++;
            }
            return s16;
        }
        for (int length = bArr.length - 1; length >= 0; length--) {
            i16 = (short) (((short) (i16 << 8)) | (bArr[length] & 255));
        }
        return i16 == true ? (short) 1 : (short) 0;
    }

    public boolean testCPU() {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public void Shorts2Bytes(short[] sArr, byte[] bArr) {
        for (int i16 = 0; i16 < sArr.length; i16++) {
            System.arraycopy(getBytes(sArr[i16]), 0, bArr, i16 * 2, 2);
        }
    }

    public byte[] getBytes(int i16, boolean z16) {
        byte[] bArr = new byte[4];
        if (z16) {
            for (int i17 = 3; i17 >= 0; i17--) {
                bArr[i17] = (byte) (i16 & 255);
                i16 >>= 8;
            }
        } else {
            System.out.println("1");
            for (int i18 = 0; i18 < 4; i18++) {
                bArr[i18] = (byte) (i16 & 255);
                i16 >>= 8;
            }
        }
        return bArr;
    }

    public byte[] getBytes(long j16, boolean z16) {
        byte[] bArr = new byte[8];
        if (z16) {
            for (int i16 = 7; i16 >= 0; i16--) {
                bArr[i16] = (byte) (j16 & 255);
                j16 >>= 8;
            }
        } else {
            for (int i17 = 0; i17 < 8; i17++) {
                bArr[i17] = (byte) (j16 & 255);
                j16 >>= 8;
            }
        }
        return bArr;
    }

    public byte[] getBytes(int i16) {
        return getBytes(i16, testCPU());
    }

    public int getInt(byte[] bArr) {
        return getInt(bArr, testCPU());
    }

    public long getLong(byte[] bArr) {
        return getLong(bArr, testCPU());
    }

    public short getShort(byte[] bArr) {
        return getShort(bArr, testCPU());
    }

    public byte[] getBytes(short s16) {
        return getBytes(s16, testCPU());
    }

    public byte[] getBytes(long j16) {
        return getBytes(j16, testCPU());
    }
}
