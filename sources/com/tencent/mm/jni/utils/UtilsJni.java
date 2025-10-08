package com.tencent.mm.jni.utils;

/* loaded from: classes8.dex */
public class UtilsJni {
    public static native byte[] AesGcmDecrypt(byte[] bArr, byte[] bArr2);

    public static native byte[] AesGcmDecryptWithNonce(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    public static native byte[] AesGcmDecryptWithUncompress(byte[] bArr, byte[] bArr2);

    public static native byte[] AesGcmEncrypt(byte[] bArr, byte[] bArr2);

    public static native byte[] AesGcmEncryptWithCompress(byte[] bArr, byte[] bArr2);

    public static native byte[][] AesGcmEncryptWithNonce(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native byte[] AxEcdhDecrypt(long j16, byte[] bArr);

    public static native byte[] AxEcdhEncrypt(long j16, byte[] bArr);

    public static native long CreateAxEcdhCryptoEngine(int i16, byte[] bArr, byte[] bArr2);

    public static native long CreateHybridEcdhCryptoEngine(int i16, byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native byte[] DecryptAvatar(byte[] bArr);

    public static native byte[] Ecdh(byte[] bArr, byte[] bArr2);

    public static native byte[] EcdsaSign(byte[] bArr, byte[] bArr2);

    public static native int EcdsaVerify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native byte[][] GenEcdhKeyPair();

    public static native byte[][] GenEcdsaKeyPair();

    public static native byte[] HKDF(byte[] bArr, byte[] bArr2, String str, int i16);

    public static native byte[] HybridEcdhDecrypt(long j16, byte[] bArr);

    public static native byte[] HybridEcdhEncrypt(long j16, byte[] bArr);

    public static native void ReleaseAxEcdhCryptoEngine(long j16);

    public static native void ReleaseHybridEcdhCryptoEngine(long j16);

    public static native void ResetAxEcdhCryptoEngine(long j16);

    public static native void ResetHybridEcdhCryptoEngine(long j16);

    public static native byte[] cryptGenRandom(int i16);

    public static native int doEcdsaSHAVerify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native int doEcdsaVerify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native byte[][] ecdsaGeneralOctKeyPair();

    public static native byte[] ecdsaSignWithOctKey(byte[] bArr, byte[] bArr2);

    public static native int ecdsaVerifyWithOctKey(byte[] bArr, byte[] bArr2, byte[] bArr3);
}
