package com.tencent.qqmusic.mediaplayer.util;

import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class DataConversionUtil {
    private static final float BASE_16BIT = 32768.0f;
    private static final float BASE_32BIT = 2.1474836E9f;
    private static final boolean IS_LITTLE_ENDIAN;

    static {
        IS_LITTLE_ENDIAN = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
    }

    public static int byteArray16BitToShortArray(byte[] bArr, int i16, short[] sArr) {
        checkByteArrayLength(bArr, i16);
        checkShortArrayLength(sArr, i16 / 2);
        if (i16 % 2 != 0) {
            throw new IllegalArgumentException("length of byteArray must be multiple of 2");
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16 && i18 < sArr.length) {
            sArr[i18] = IS_LITTLE_ENDIAN ? bytesToShort16bitInLittleEndian(bArr, i17) : bytesToShort16bitInBigEndian(bArr, i17);
            i17 += 2;
            i18++;
        }
        return i18;
    }

    public static int byteArray24BitToIntArray(byte[] bArr, int i16, int[] iArr) {
        checkByteArrayLength(bArr, i16);
        checkIntArrayLength(iArr, i16 / 3);
        if (i16 % 3 != 0) {
            throw new IllegalArgumentException("length of byteArray must be multiple of 3");
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16 && i18 < iArr.length) {
            iArr[i18] = IS_LITTLE_ENDIAN ? bytesToInt24bitInLittleEndian(bArr, i17) : bytesToInt24bitInBigEndian(bArr, i17);
            i17 += 3;
            i18++;
        }
        return i18;
    }

    public static int byteArray32BitToIntArray(byte[] bArr, int i16, int[] iArr) {
        checkByteArrayLength(bArr, i16);
        checkIntArrayLength(iArr, i16 / 4);
        if (i16 % 4 != 0) {
            throw new IllegalArgumentException("length of byteArray must be multiple of 4");
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16 && i18 < iArr.length) {
            iArr[i18] = IS_LITTLE_ENDIAN ? bytesToInt32bitInLittleEndian(bArr, i17) : bytesToInt32bitInBigEndian(bArr, i17);
            i17 += 4;
            i18++;
        }
        return i18;
    }

    public static int byteArrayToFloatArray(byte[] bArr, int i16, int i17, float[] fArr) {
        checkByteArrayLength(bArr, i16);
        checkFloatArrayLength(fArr, i16 / i17);
        checkByteArrayProperty(i16, i17);
        int i18 = 0;
        int i19 = 0;
        while (i18 < i16) {
            fArr[i18 / i17] = i17 == 3 ? bytesToFloat24bit(bArr, i18) : bytesToFloat32bit(bArr, i18);
            i18 += i17;
            i19++;
        }
        return i19;
    }

    public static float bytesToFloat24bit(byte[] bArr, int i16) {
        return IS_LITTLE_ENDIAN ? bytesToFloat24bitInLittleEndian(bArr, i16) : bytesToFloat24bitInBigEndian(bArr, i16);
    }

    public static float bytesToFloat24bitInBigEndian(byte[] bArr, int i16) {
        return bytesToInt24bitInBigEndian(bArr, i16) / BASE_32BIT;
    }

    public static float bytesToFloat24bitInLittleEndian(byte[] bArr, int i16) {
        return bytesToInt24bitInLittleEndian(bArr, i16) / BASE_32BIT;
    }

    public static float bytesToFloat32bit(byte[] bArr, int i16) {
        return IS_LITTLE_ENDIAN ? bytesToFloat32bitInLittleEndian(bArr, i16) : bytesToFloat32bitInBigEndian(bArr, i16);
    }

    public static float bytesToFloat32bitInBigEndian(byte[] bArr, int i16) {
        return bytesToInt32bitInBigEndian(bArr, i16) / BASE_32BIT;
    }

    public static float bytesToFloat32bitInLittleEndian(byte[] bArr, int i16) {
        return bytesToInt32bitInLittleEndian(bArr, i16) / BASE_32BIT;
    }

    public static int bytesToInt24bitInBigEndian(byte[] bArr, int i16) {
        return ((bArr[i16] & 255) << 24) | ((bArr[i16 + 2] << 8) & 255) | ((bArr[i16 + 1] & 255) << 16);
    }

    public static int bytesToInt24bitInLittleEndian(byte[] bArr, int i16) {
        return ((bArr[i16 + 2] & 255) << 24) | ((bArr[i16] << 8) & 255) | ((bArr[i16 + 1] & 255) << 16);
    }

    public static int bytesToInt32bitInBigEndian(byte[] bArr, int i16) {
        return ((bArr[i16] & 255) << 24) | (bArr[i16 + 3] & 255) | ((bArr[i16 + 2] & 255) << 8) | ((bArr[i16 + 1] & 255) << 16);
    }

    public static int bytesToInt32bitInLittleEndian(byte[] bArr, int i16) {
        return ((bArr[i16 + 3] & 255) << 24) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16);
    }

    public static short bytesToShort16bitInBigEndian(byte[] bArr, int i16) {
        return (short) (((bArr[i16] & 255) << 8) | (bArr[i16 + 1] & 255));
    }

    public static short bytesToShort16bitInLittleEndian(byte[] bArr, int i16) {
        return (short) (((bArr[i16 + 1] & 255) << 8) | (bArr[i16] & 255));
    }

    private static void checkByteArrayLength(byte[] bArr, int i16) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("byte Array must not be null or zero length");
        }
        if (i16 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("the length param can not larger than byte Array length. param:" + i16 + ", byte array length:" + bArr.length);
    }

    private static void checkByteArrayProperty(int i16, int i17) {
        if (i17 <= 4 && i17 >= 3) {
            if (i16 % i17 != 0) {
                throw new IllegalArgumentException("length of byteArray must be multiple of bytesPerSample");
            }
        } else {
            throw new IllegalArgumentException("bytesPerSample of " + i17 + " is not supported");
        }
    }

    private static void checkFloatArrayLength(float[] fArr, int i16) {
        if (fArr == null || fArr.length == 0) {
            throw new IllegalArgumentException("float Array must not be null or zero length");
        }
        if (i16 <= fArr.length) {
            return;
        }
        throw new IllegalArgumentException("the length param can not larger than float Array length. param:" + i16 + ", float array length:" + fArr.length);
    }

    private static void checkIntArrayLength(int[] iArr, int i16) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("int Array must not be null or zero length");
        }
        if (i16 <= iArr.length) {
            return;
        }
        throw new IllegalArgumentException("the length param can not larger than int Array length. param:" + i16 + ", int array length:" + iArr.length);
    }

    private static void checkShortArrayLength(short[] sArr, int i16) {
        if (sArr == null || sArr.length == 0) {
            throw new IllegalArgumentException("short Array must not be null or zero length");
        }
        if (i16 <= sArr.length) {
            return;
        }
        throw new IllegalArgumentException("the length param can not larger than short Array length. param:" + i16 + ", short array length:" + sArr.length);
    }

    public static void floatTo2Bytes(float f16, byte[] bArr, int i16) {
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f16 < -1.0f) {
            f16 = -1.0f;
        }
        shortTo2Bytes((short) (f16 * BASE_16BIT), bArr, i16);
    }

    public static int intArrayToByteArray24Bit(int[] iArr, int i16, byte[] bArr) {
        checkIntArrayLength(iArr, i16);
        checkByteArrayLength(bArr, i16 * 3);
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16) {
            intTo3Bytes(iArr[i17], bArr, i18);
            i17++;
            i18 += 3;
        }
        return i18;
    }

    public static int intArrayToByteArray32Bit(int[] iArr, int i16, byte[] bArr) {
        checkIntArrayLength(iArr, i16);
        checkByteArrayLength(bArr, i16 * 4);
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16) {
            intTo4Bytes(iArr[i17], bArr, i18);
            i17++;
            i18 += 4;
        }
        return i18;
    }

    public static void intTo3Bytes(int i16, byte[] bArr, int i17) {
        if (IS_LITTLE_ENDIAN) {
            bArr[i17] = (byte) ((i16 >> 8) & 255);
            bArr[i17 + 1] = (byte) ((i16 >> 16) & 255);
            bArr[i17 + 2] = (byte) ((i16 >> 24) & 255);
        } else {
            bArr[i17 + 2] = (byte) ((i16 >> 8) & 255);
            bArr[i17 + 1] = (byte) ((i16 >> 16) & 255);
            bArr[i17] = (byte) ((i16 >> 24) & 255);
        }
    }

    public static void intTo4Bytes(int i16, byte[] bArr, int i17) {
        if (IS_LITTLE_ENDIAN) {
            bArr[i17] = (byte) (i16 & 255);
            bArr[i17 + 1] = (byte) ((i16 >> 8) & 255);
            bArr[i17 + 2] = (byte) ((i16 >> 16) & 255);
            bArr[i17 + 3] = (byte) ((i16 >> 24) & 255);
            return;
        }
        bArr[i17 + 3] = (byte) (i16 & 255);
        bArr[i17 + 2] = (byte) ((i16 >> 8) & 255);
        bArr[i17 + 1] = (byte) ((i16 >> 16) & 255);
        bArr[i17] = (byte) ((i16 >> 24) & 255);
    }

    public static int shortArrayToByteArray16Bit(short[] sArr, int i16, byte[] bArr) {
        checkShortArrayLength(sArr, i16);
        checkByteArrayLength(bArr, i16 * 2);
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16) {
            shortTo2Bytes(sArr[i17], bArr, i18);
            i17++;
            i18 += 2;
        }
        return i18;
    }

    public static void shortTo2Bytes(short s16, byte[] bArr, int i16) {
        if (IS_LITTLE_ENDIAN) {
            bArr[i16] = (byte) (s16 & 255);
            bArr[i16 + 1] = (byte) ((s16 >> 8) & 255);
        } else {
            bArr[i16 + 1] = (byte) (s16 & 255);
            bArr[i16] = (byte) ((s16 >> 8) & 255);
        }
    }
}
