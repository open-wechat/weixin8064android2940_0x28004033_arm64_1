package com.tencent.tav.decoder;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class ADTSUtils {
    public static ByteBuffer getADTSCodecSpecificData(int i16, int i17, int i18) {
        int freqIndex = getFreqIndex(i17);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(0, (byte) ((i16 << 3) | (freqIndex >> 1)));
        byteBufferAllocate.put(1, (byte) (((freqIndex << 7) & 128) | (i18 << 3)));
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static int getFreqIndex(int i16) {
        switch (i16) {
            case 7350:
                return 12;
            case 8000:
                return 11;
            case 11025:
                return 10;
            case 12000:
                return 9;
            case 16000:
            default:
                return 8;
            case 22050:
                return 7;
            case 24000:
                return 6;
            case 32000:
                return 5;
            case 44100:
                return 4;
            case 48000:
                return 3;
            case 64000:
                return 2;
            case 88200:
                return 1;
            case 96000:
                return 0;
        }
    }
}
