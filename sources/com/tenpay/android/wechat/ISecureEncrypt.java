package com.tenpay.android.wechat;

/* loaded from: classes10.dex */
public interface ISecureEncrypt {
    String desedeEncode(String str, String str2);

    String desedeVerifyCode(String str, String str2);

    String encryptPasswd(boolean z16, String str, String str2);

    String encryptPasswdWithRSA2048(boolean z16, String str, String str2);
}
