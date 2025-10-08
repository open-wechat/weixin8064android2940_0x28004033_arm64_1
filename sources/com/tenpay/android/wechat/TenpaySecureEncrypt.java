package com.tenpay.android.wechat;

import com.tenpay.ndk.Encrypt;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class TenpaySecureEncrypt implements ISecureEncrypt {
    @Override // com.tenpay.android.wechat.ISecureEncrypt
    public String desedeEncode(String str, String str2) {
        return new Encrypt().desedeEncode(str);
    }

    @Override // com.tenpay.android.wechat.ISecureEncrypt
    public String desedeVerifyCode(String str, String str2) {
        return new Encrypt().desedeVerifyCode(str);
    }

    @Override // com.tenpay.android.wechat.ISecureEncrypt
    public String encryptPasswd(boolean z16, String str, String str2) throws NoSuchAlgorithmException {
        if (z16) {
            str = TenpayUtil.md5HexDigest(str);
        }
        Encrypt encrypt = new Encrypt();
        if (str2 != null) {
            encrypt.setTimeStamp(str2);
        }
        return encrypt.encryptPasswd(str);
    }

    @Override // com.tenpay.android.wechat.ISecureEncrypt
    public String encryptPasswdWithRSA2048(boolean z16, String str, String str2) throws NoSuchAlgorithmException {
        if (z16) {
            str = TenpayUtil.md5HexDigest(str);
        }
        Encrypt encrypt = new Encrypt();
        if (str2 != null) {
            encrypt.setTimeStamp(str2);
        }
        return encrypt.encryptPasswdWithRSA2048(str);
    }
}
