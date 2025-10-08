package com.tenpay.ndk;

import com.tenpay.ndk.FitNativeEvent;

/* loaded from: classes10.dex */
public class WxSmCryptoUtil {
    public static final byte[] SM2_DEFAULT_ID = "1234567812345678".getBytes();
    private static volatile WxSmCryptoUtil instance = null;
    private FitScUtil fitScUtil;

    /* loaded from: classes14.dex */
    public enum SM2CipherMode {
        SM2CipherMode_C1C3C2_ASN1,
        SM2CipherMode_C1C3C2,
        SM2CipherMode_C1C2C3_ASN1,
        SM2CipherMode_C1C2C3,
        SM2CipherMode_04C1C3C2,
        SM2CipherMode_04C1C2C3
    }

    public enum SM2SignMode {
        SM2SignMode_RS_ASN1,
        SM2SignMode_RS
    }

    private WxSmCryptoUtil() {
        this.fitScUtil = null;
        FitScUtil fitScUtil = new FitScUtil();
        this.fitScUtil = fitScUtil;
        boolean zInitTsm = fitScUtil.initTsm();
        FitNativeEvent.Logger listener = FitNativeEvent.getListener();
        if (listener != null) {
            listener.onLog(this.fitScUtil.getLastError(), "WxSmCryptoUtil, fitScUtil.initTsm ok = " + zInitTsm);
        }
    }

    public static WxSmCryptoUtil getInstance() {
        if (instance == null) {
            synchronized (WxSmCryptoUtil.class) {
                if (instance == null) {
                    instance = new WxSmCryptoUtil();
                }
            }
        }
        return instance;
    }

    public String encryptDataWithSm4(byte[] bArr, int i16) {
        return this.fitScUtil.encryptDataWithSm4(bArr, i16);
    }

    public String encryptGenericDataWithCert(String str, String str2, String str3) {
        String strEncryptGenericDataWithCert;
        synchronized (FitScUtil.sm2Lock) {
            strEncryptGenericDataWithCert = this.fitScUtil.encryptGenericDataWithCert(str, str2, str3, false);
        }
        return strEncryptGenericDataWithCert;
    }

    public String encryptPassword(String str, long j16, String str2, int i16) {
        String strEncryptPassword;
        byte[] bytes = str == null ? null : str.getBytes();
        synchronized (FitScUtil.sm2Lock) {
            strEncryptPassword = this.fitScUtil.encryptPassword(bytes, "prod-wxpay-pbkdf2".getBytes(), j16, str2, i16);
        }
        return strEncryptPassword;
    }

    public String getGenericDataHash(String str, String str2) {
        String genericDataHash;
        synchronized (FitScUtil.sm2Lock) {
            genericDataHash = this.fitScUtil.getGenericDataHash(str, str2);
        }
        return genericDataHash;
    }

    public int getLastError() {
        return this.fitScUtil.getLastError();
    }

    public String getVersion() {
        return this.fitScUtil.getVersion();
    }

    public byte[] randomBytes(int i16) {
        return this.fitScUtil.randomBytes(i16);
    }

    public byte[] sm2Decrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArrSm2Decrypt;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2Decrypt = this.fitScUtil.sm2Decrypt(bArr, bArr2);
        }
        return bArrSm2Decrypt;
    }

    public byte[] sm2DecryptWithMode(byte[] bArr, byte[] bArr2, SM2CipherMode sM2CipherMode) {
        byte[] bArrSm2DecryptWithMode;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2DecryptWithMode = this.fitScUtil.sm2DecryptWithMode(bArr, bArr2, sM2CipherMode.ordinal());
        }
        return bArrSm2DecryptWithMode;
    }

    public byte[] sm2Encrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArrSm2Encrypt;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2Encrypt = this.fitScUtil.sm2Encrypt(bArr, bArr2);
        }
        return bArrSm2Encrypt;
    }

    public byte[] sm2EncryptWithMode(byte[] bArr, byte[] bArr2, SM2CipherMode sM2CipherMode) {
        byte[] bArrSm2EncryptWithMode;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2EncryptWithMode = this.fitScUtil.sm2EncryptWithMode(bArr, bArr2, sM2CipherMode.ordinal());
        }
        return bArrSm2EncryptWithMode;
    }

    public byte[][] sm2GenKeyPair() {
        byte[][] bArr;
        synchronized (FitScUtil.sm2Lock) {
            bArr = (byte[][]) this.fitScUtil.sm2GenKeyPair();
        }
        return bArr;
    }

    public byte[] sm2GenPublicKey(byte[] bArr) {
        byte[] bArrSm2GenPublicKey;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2GenPublicKey = this.fitScUtil.sm2GenPublicKey(bArr);
        }
        return bArrSm2GenPublicKey;
    }

    public byte[] sm2Sign(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArrSm2Sign;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2Sign = this.fitScUtil.sm2Sign(bArr, bArr2, bArr3, bArr4);
        }
        return bArrSm2Sign;
    }

    public byte[] sm2SignWithMode(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, SM2SignMode sM2SignMode) {
        byte[] bArrSm2SignWithMode;
        synchronized (FitScUtil.sm2Lock) {
            bArrSm2SignWithMode = this.fitScUtil.sm2SignWithMode(bArr, bArr2, bArr3, bArr4, sM2SignMode.ordinal());
        }
        return bArrSm2SignWithMode;
    }

    public boolean sm2Verify(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        boolean zSm2Verify;
        synchronized (FitScUtil.sm2Lock) {
            zSm2Verify = this.fitScUtil.sm2Verify(bArr, bArr2, bArr3, bArr4);
        }
        return zSm2Verify;
    }

    public boolean sm2VerifyWithMode(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, SM2SignMode sM2SignMode) {
        boolean zSm2VerifyWithMode;
        synchronized (FitScUtil.sm2Lock) {
            zSm2VerifyWithMode = this.fitScUtil.sm2VerifyWithMode(bArr, bArr2, bArr3, bArr4, sM2SignMode.ordinal());
        }
        return zSm2VerifyWithMode;
    }

    public byte[] sm3(byte[] bArr) {
        return this.fitScUtil.sm3(bArr);
    }

    public byte[] sm3Hmac(byte[] bArr, byte[] bArr2) {
        return this.fitScUtil.sm3Hmac(bArr, bArr2);
    }

    public byte[] sm4CbcDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, boolean z16) {
        return this.fitScUtil.sm4CbcDecrypt(bArr, bArr2, bArr3, z16);
    }

    public byte[] sm4CbcEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, boolean z16) {
        return this.fitScUtil.sm4CbcEncrypt(bArr, bArr2, bArr3, z16);
    }

    public byte[] sm4CtrDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.fitScUtil.sm4CtrDecrypt(bArr, bArr2, bArr3);
    }

    public byte[] sm4CtrEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.fitScUtil.sm4CtrEncrypt(bArr, bArr2, bArr3);
    }

    public byte[] sm4GcmDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return this.fitScUtil.sm4GcmDecrypt(bArr, bArr2, bArr3, bArr4, bArr5);
    }

    public byte[][] sm4GcmEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return (byte[][]) this.fitScUtil.sm4GcmEncrypt(bArr, bArr2, bArr3, bArr4);
    }
}
