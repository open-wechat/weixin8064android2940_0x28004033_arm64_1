package com.tencent.midas.comm.log.util;

/* loaded from: classes8.dex */
public class APBytesUtil {
    public static byte[] int2bytes(int i16) {
        return new byte[]{(byte) (i16 >> 24), (byte) (i16 >> 16), (byte) (i16 >> 8), (byte) i16};
    }
}
