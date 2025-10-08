package com.google.android.gms.common;

import com.google.android.gms.common.GoogleCertificates;
import java.util.Arrays;

/* loaded from: classes11.dex */
final class zzb extends GoogleCertificates.CertData {
    private final byte[] zzbd;

    public zzb(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.zzbd = bArr;
    }

    @Override // com.google.android.gms.common.GoogleCertificates.CertData
    public final byte[] getBytes() {
        return this.zzbd;
    }
}
