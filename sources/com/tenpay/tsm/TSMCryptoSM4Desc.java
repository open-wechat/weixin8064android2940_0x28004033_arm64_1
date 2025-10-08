package com.tenpay.tsm;

import com.tenpay.utils.SMUtilsV2;

/* loaded from: classes15.dex */
public class TSMCryptoSM4Desc {
    public static byte[] CBCDecrypt(String str, byte[] bArr, byte[] bArr2) throws TSMException {
        byte[][] bArr3 = new byte[1][];
        int iTSMCryptoDescSM4CBCDecrypt = SMUtilsV2.TSMCryptoDescSM4CBCDecrypt(str, bArr, bArr2, bArr3);
        if (iTSMCryptoDescSM4CBCDecrypt == 0) {
            return bArr3[0];
        }
        throw new TSMException(iTSMCryptoDescSM4CBCDecrypt);
    }

    public static byte[] CBCEncrypt(String str, byte[] bArr, byte[] bArr2) throws TSMException {
        byte[][] bArr3 = new byte[1][];
        int iTSMCryptoDescSM4CBCEncrypt = SMUtilsV2.TSMCryptoDescSM4CBCEncrypt(str, bArr, bArr2, bArr3);
        if (iTSMCryptoDescSM4CBCEncrypt == 0) {
            return bArr3[0];
        }
        throw new TSMException(iTSMCryptoDescSM4CBCEncrypt);
    }

    public static byte[] CTRDecrypt(String str, byte[] bArr, byte[] bArr2) throws TSMException {
        byte[][] bArr3 = new byte[1][];
        int iTSMCryptoDescSM4CTRDecrypt = SMUtilsV2.TSMCryptoDescSM4CTRDecrypt(str, bArr, bArr2, bArr3);
        if (iTSMCryptoDescSM4CTRDecrypt == 0) {
            return bArr3[0];
        }
        throw new TSMException(iTSMCryptoDescSM4CTRDecrypt);
    }

    public static byte[] CTREncrypt(String str, byte[] bArr, byte[] bArr2) throws TSMException {
        byte[][] bArr3 = new byte[1][];
        int iTSMCryptoDescSM4CTREncrypt = SMUtilsV2.TSMCryptoDescSM4CTREncrypt(str, bArr, bArr2, bArr3);
        if (iTSMCryptoDescSM4CTREncrypt == 0) {
            return bArr3[0];
        }
        throw new TSMException(iTSMCryptoDescSM4CTREncrypt);
    }

    public static byte[] ECBDecrypt(String str, byte[] bArr) throws TSMException {
        byte[][] bArr2 = new byte[1][];
        int iTSMCryptoDescSM4ECBDecrypt = SMUtilsV2.TSMCryptoDescSM4ECBDecrypt(str, bArr, bArr2);
        if (iTSMCryptoDescSM4ECBDecrypt == 0) {
            return bArr2[0];
        }
        throw new TSMException(iTSMCryptoDescSM4ECBDecrypt);
    }

    public static byte[] ECBEncrypt(String str, byte[] bArr) throws TSMException {
        byte[][] bArr2 = new byte[1][];
        int iTSMCryptoDescSM4ECBEncrypt = SMUtilsV2.TSMCryptoDescSM4ECBEncrypt(str, bArr, bArr2);
        if (iTSMCryptoDescSM4ECBEncrypt == 0) {
            return bArr2[0];
        }
        throw new TSMException(iTSMCryptoDescSM4ECBEncrypt);
    }

    public static byte[] GCMDecrypt(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws TSMException {
        byte[][] bArr5 = new byte[1][];
        int iTSMCryptoDescSM4GCMDecrypt = SMUtilsV2.TSMCryptoDescSM4GCMDecrypt(str, bArr, bArr2, bArr3, bArr4, bArr5);
        if (iTSMCryptoDescSM4GCMDecrypt == 0) {
            return bArr5[0];
        }
        throw new TSMException(iTSMCryptoDescSM4GCMDecrypt);
    }

    public static byte[][] GCMEncrypt(String str, byte[] bArr, byte[] bArr2, byte[] bArr3) throws TSMException {
        byte[][] bArr4 = new byte[1][];
        byte[][] bArr5 = new byte[1][];
        int iTSMCryptoDescSM4GCMEncrypt = SMUtilsV2.TSMCryptoDescSM4GCMEncrypt(str, bArr, bArr2, bArr3, bArr4, bArr5);
        if (iTSMCryptoDescSM4GCMEncrypt == 0) {
            return new byte[][]{bArr4[0], bArr5[0]};
        }
        throw new TSMException(iTSMCryptoDescSM4GCMEncrypt);
    }
}
