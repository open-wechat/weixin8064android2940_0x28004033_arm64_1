package com.google.android.gms.common;

import com.google.android.gms.common.GoogleCertificates;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;

/* loaded from: classes11.dex */
final class zzi extends zzg {
    private final String packageName;
    private final GoogleCertificates.CertData zzbn;
    private final boolean zzbo;
    private final boolean zzbp;

    private zzi(String str, GoogleCertificates.CertData certData, boolean z16, boolean z17) {
        super(false, null, null);
        this.packageName = str;
        this.zzbn = certData;
        this.zzbo = z16;
        this.zzbp = z17;
    }

    @Override // com.google.android.gms.common.zzg
    public final String getErrorMessage() {
        String str = this.zzbp ? "debug cert rejected" : "not whitelisted";
        String str2 = this.packageName;
        String strBytesToStringLowercase = Hex.bytesToStringLowercase(AndroidUtilsLight.getMessageDigest("SHA-1").digest(this.zzbn.getBytes()));
        boolean z16 = this.zzbo;
        StringBuilder sb6 = new StringBuilder(str.length() + 44 + String.valueOf(str2).length() + String.valueOf(strBytesToStringLowercase).length());
        sb6.append(str);
        sb6.append(": pkg=");
        sb6.append(str2);
        sb6.append(", sha1=");
        sb6.append(strBytesToStringLowercase);
        sb6.append(", atk=");
        sb6.append(z16);
        sb6.append(", ver=12451009.false");
        return sb6.toString();
    }
}
