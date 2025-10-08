package com.tencent.qqmusic.mediaplayer.util;

import com.tencent.qqmusic.mediaplayer.BufferInfo;
import com.tencent.qqmusic.mediaplayer.FloatBufferInfo;

/* loaded from: classes15.dex */
public class PcmConvertionUtil {
    private static void checkArrayLength(int[] iArr, int i16) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("int Array must not be null or zero length");
        }
        if (i16 <= iArr.length) {
            return;
        }
        throw new IllegalArgumentException("the length param can not larger than int Array length. param:" + i16 + ", int array length:" + iArr.length);
    }

    private static void checkBufferLength(BufferInfo bufferInfo) {
        if (bufferInfo == null || bufferInfo.byteBuffer == null || bufferInfo.bufferSize <= 0) {
            throw new IllegalArgumentException("bufferInfo must not be null or zero length");
        }
    }

    private static void convertBitDepth24To16(BufferInfo bufferInfo, BufferInfo bufferInfo2, int i16) {
        checkBufferLength(bufferInfo);
        if (bufferInfo2 == null) {
            throw new IllegalArgumentException("BufferInfo dest must not be null");
        }
        if (i16 != 3) {
            throw new IllegalArgumentException("origin bit depth must be 3");
        }
        int i17 = bufferInfo.bufferSize;
        bufferInfo2.setTempByteBufferCapacity(i17);
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19++) {
            if (i19 % 3 != 0) {
                bufferInfo2.tempByteBuffer[i18] = bufferInfo.byteBuffer[i19];
                i18++;
            }
        }
        bufferInfo2.fillByte(bufferInfo2.tempByteBuffer, i18);
        bufferInfo2.bufferSize = i18;
    }

    private static void convertBitDepth32To16(BufferInfo bufferInfo, BufferInfo bufferInfo2, int i16) {
        checkBufferLength(bufferInfo);
        if (bufferInfo2 == null) {
            throw new IllegalArgumentException("BufferInfo dest must not be null");
        }
        if (i16 != 4) {
            throw new IllegalArgumentException("origin bit depth must be 4");
        }
        int i17 = bufferInfo.bufferSize;
        bufferInfo2.setTempByteBufferCapacity(i17);
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19 += 4) {
            DataConversionUtil.floatTo2Bytes(DataConversionUtil.bytesToFloat32bitInLittleEndian(bufferInfo.byteBuffer, i19), bufferInfo2.tempByteBuffer, i18);
            i18 += 2;
        }
        bufferInfo2.fillByte(bufferInfo2.tempByteBuffer, i18);
        bufferInfo2.bufferSize = i18;
    }

    public static void convertBitDepthTo16(BufferInfo bufferInfo, BufferInfo bufferInfo2, int i16) {
        if (i16 == 2) {
            checkBufferLength(bufferInfo);
            bufferInfo.fillInto(bufferInfo2);
        } else if (i16 == 3) {
            convertBitDepth24To16(bufferInfo, bufferInfo2, i16);
        } else if (i16 == 4) {
            convertBitDepth32To16(bufferInfo, bufferInfo2, i16);
        } else {
            throw new IllegalArgumentException("not support originBitDepth, originBitDepth=" + i16);
        }
    }

    public static void convertByteBufferToFloatBuffer(BufferInfo bufferInfo, FloatBufferInfo floatBufferInfo, int i16) {
        checkBufferLength(bufferInfo);
        if (floatBufferInfo == null) {
            throw new IllegalArgumentException("BufferInfo dest must not be null");
        }
        if (i16 <= 0) {
            throw new IllegalArgumentException("bit depth must not be zero");
        }
        floatBufferInfo.setTempFloatBufferCapacity(bufferInfo.bufferSize / i16);
        int i17 = bufferInfo.bufferSize;
        floatBufferInfo.bufferSize = i17 / i16;
        DataConversionUtil.byteArrayToFloatArray(bufferInfo.byteBuffer, i17, i16, floatBufferInfo.tempFloatBuffer);
        floatBufferInfo.fillFloat(floatBufferInfo.tempFloatBuffer, floatBufferInfo.bufferSize);
    }

    private static void interpolateIn16Bit(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16, long j17) {
        int i16 = bufferInfo.bufferSize / 2;
        float f16 = i16;
        int iRound = Math.round(((1.0f * f16) / j16) * j17);
        short[] sArr = new short[i16];
        short[] sArr2 = new short[iRound];
        DataConversionUtil.byteArray16BitToShortArray(bufferInfo.byteBuffer, bufferInfo.bufferSize, sArr);
        linearInterpolate(sArr, i16, sArr2, iRound, iRound / f16);
        int i17 = iRound * 2;
        byte[] bArr = new byte[i17];
        DataConversionUtil.shortArrayToByteArray16Bit(sArr2, iRound, bArr);
        bufferInfo2.fillByte(bArr, i17);
    }

    private static void interpolateIn24Bit(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16, long j17) {
        int i16 = bufferInfo.bufferSize / 3;
        float f16 = i16;
        int iRound = Math.round(((1.0f * f16) / j16) * j17);
        int[] iArr = new int[i16];
        int[] iArr2 = new int[iRound];
        DataConversionUtil.byteArray24BitToIntArray(bufferInfo.byteBuffer, bufferInfo.bufferSize, iArr);
        linearInterpolate(iArr, i16, iArr2, iRound, iRound / f16);
        int i17 = iRound * 3;
        byte[] bArr = new byte[i17];
        DataConversionUtil.intArrayToByteArray24Bit(iArr2, iRound, bArr);
        bufferInfo2.fillByte(bArr, i17);
    }

    private static void interpolateIn32Bit(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16, long j17) {
        int i16 = bufferInfo.bufferSize / 4;
        float f16 = i16;
        int iRound = Math.round(((1.0f * f16) / j16) * j17);
        int[] iArr = new int[i16];
        int[] iArr2 = new int[iRound];
        DataConversionUtil.byteArray32BitToIntArray(bufferInfo.byteBuffer, bufferInfo.bufferSize, iArr);
        linearInterpolate(iArr, i16, iArr2, iRound, iRound / f16);
        int i17 = iRound * 4;
        byte[] bArr = new byte[i17];
        DataConversionUtil.intArrayToByteArray32Bit(iArr2, iRound, bArr);
        bufferInfo2.fillByte(bArr, i17);
    }

    private static void linearInterpolate(int[] iArr, int i16, int[] iArr2, int i17, float f16) {
        checkArrayLength(iArr, i16);
        checkArrayLength(iArr2, i17);
        for (int i18 = 0; i18 < i17; i18++) {
            float f17 = i18 / f16;
            int i19 = (int) f17;
            int i26 = i19 + 1;
            if (i26 >= i16) {
                i26 = i16 - 1;
            }
            int i27 = iArr[i26];
            iArr2[i18] = (int) (((i27 - r4) * (f17 - i19)) + iArr[i19]);
        }
    }

    public static void reSample(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16, long j17, int i16) {
        checkBufferLength(bufferInfo);
        if (bufferInfo2 == null) {
            throw new IllegalArgumentException("BufferInfo dest must not be null");
        }
        if (j16 == j17 || j17 <= 0 || j16 <= 0) {
            bufferInfo.fillInto(bufferInfo2);
            return;
        }
        if (i16 == 2) {
            interpolateIn16Bit(bufferInfo, bufferInfo2, j16, j17);
            return;
        }
        if (i16 == 3) {
            interpolateIn24Bit(bufferInfo, bufferInfo2, j16, j17);
        } else if (i16 != 4) {
            bufferInfo.fillInto(bufferInfo2);
        } else {
            interpolateIn32Bit(bufferInfo, bufferInfo2, j16, j17);
        }
    }

    private static void checkArrayLength(short[] sArr, int i16) {
        if (sArr != null && sArr.length != 0) {
            if (i16 <= sArr.length) {
                return;
            }
            throw new IllegalArgumentException("the length param can not larger than short Array length. param:" + i16 + ", short array length:" + sArr.length);
        }
        throw new IllegalArgumentException("short Array must not be null or zero length");
    }

    private static void linearInterpolate(short[] sArr, int i16, short[] sArr2, int i17, float f16) {
        checkArrayLength(sArr, i16);
        checkArrayLength(sArr2, i17);
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = (int) (i18 / f16);
            int i26 = i19 + 1;
            if (i26 >= i16) {
                i26 = i16 - 1;
            }
            short s16 = sArr[i26];
            short s17 = sArr[i19];
            sArr2[i18] = (short) (((s16 - s17) * (r1 - i19)) + s17);
        }
    }
}
