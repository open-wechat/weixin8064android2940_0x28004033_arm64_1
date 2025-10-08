package com.tencent.mars.comm;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class AndroidCertVerifyResult {
    private final List<X509Certificate> mCertificateChain;
    private final boolean mIsIssuedByHostMatched;
    private final boolean mIsIssuedByKnownRoot;
    private final int mStatus;

    public AndroidCertVerifyResult(int i16, boolean z16, List<X509Certificate> list) {
        this.mStatus = i16;
        this.mIsIssuedByKnownRoot = z16;
        this.mCertificateChain = new ArrayList(list);
        this.mIsIssuedByHostMatched = false;
    }

    public byte[][] getCertificateChainEncoded() {
        byte[][] bArr = new byte[this.mCertificateChain.size()][];
        for (int i16 = 0; i16 < this.mCertificateChain.size(); i16++) {
            try {
                bArr[i16] = this.mCertificateChain.get(i16).getEncoded();
            } catch (CertificateEncodingException unused) {
                return new byte[0][];
            }
        }
        return bArr;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public boolean isIssuedByHostMatched() {
        return this.mIsIssuedByHostMatched;
    }

    public boolean isIssuedByKnownRoot() {
        return this.mIsIssuedByKnownRoot;
    }

    public AndroidCertVerifyResult(int i16, boolean z16, List<X509Certificate> list, boolean z17) {
        this.mStatus = i16;
        this.mIsIssuedByKnownRoot = z16;
        this.mCertificateChain = new ArrayList(list);
        this.mIsIssuedByHostMatched = z17;
    }

    public AndroidCertVerifyResult(int i16) {
        this.mStatus = i16;
        this.mIsIssuedByKnownRoot = false;
        this.mCertificateChain = Collections.emptyList();
        this.mIsIssuedByHostMatched = false;
    }
}
