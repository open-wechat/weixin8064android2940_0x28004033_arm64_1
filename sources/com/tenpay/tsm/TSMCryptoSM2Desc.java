package com.tenpay.tsm;

import com.tenpay.tsm.TSMTypes;
import com.tenpay.utils.SMUtilsV2;

/* loaded from: classes15.dex */
public class TSMCryptoSM2Desc {
    public static byte[] decrypt(String str, byte[] bArr, TSMTypes.SM2CipherFormat sM2CipherFormat) throws TSMException {
        byte[][] bArr2 = new byte[1][];
        int iTSMCryptoDescSM2Decrypt = SMUtilsV2.TSMCryptoDescSM2Decrypt(str, bArr, sM2CipherFormat.ordinal(), bArr2);
        if (iTSMCryptoDescSM2Decrypt == 0) {
            return bArr2[0];
        }
        throw new TSMException(iTSMCryptoDescSM2Decrypt);
    }

    public static byte[] encrypt(String str, byte[] bArr, TSMTypes.SM2CipherFormat sM2CipherFormat) throws TSMException {
        byte[][] bArr2 = new byte[1][];
        int iTSMCryptoDescSM2Encrypt = SMUtilsV2.TSMCryptoDescSM2Encrypt(str, bArr, sM2CipherFormat.ordinal(), bArr2);
        if (iTSMCryptoDescSM2Encrypt == 0) {
            return bArr2[0];
        }
        throw new TSMException(iTSMCryptoDescSM2Encrypt);
    }

    public static byte[] sign(String str, byte[] bArr, String str2, TSMTypes.SM2SignFormat sM2SignFormat) throws TSMException {
        byte[][] bArr2 = new byte[1][];
        int iTSMCryptoDescSM2Sign = SMUtilsV2.TSMCryptoDescSM2Sign(str, bArr, str2, sM2SignFormat.ordinal(), bArr2);
        if (iTSMCryptoDescSM2Sign == 0) {
            return bArr2[0];
        }
        throw new TSMException(iTSMCryptoDescSM2Sign);
    }

    public static boolean verify(String str, byte[] bArr, String str2, byte[] bArr2, TSMTypes.SM2SignFormat sM2SignFormat) throws TSMException {
        int iTSMCryptoDescSM2Verify = SMUtilsV2.TSMCryptoDescSM2Verify(str, bArr, str2, bArr2, sM2SignFormat.ordinal());
        if (-51003 == iTSMCryptoDescSM2Verify) {
            return false;
        }
        if (iTSMCryptoDescSM2Verify == 0) {
            return true;
        }
        throw new TSMException(iTSMCryptoDescSM2Verify);
    }
}
