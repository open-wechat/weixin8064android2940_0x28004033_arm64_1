package com.tencent.bankcardrecog;

/* loaded from: classes10.dex */
public class BankCardRecog {
    public static native String getBankCardSegmentNumber(String str, int i16, int[] iArr);

    public static native int recognizeBankCardGetVersion();

    public static native int recognizeBankCardInit(int i16, int i17, boolean z16);

    public static native int recognizeBankCardProcess(byte[] bArr, BankCardInfo bankCardInfo, boolean[] zArr);

    public static native int recognizeBankCardRelease();
}
