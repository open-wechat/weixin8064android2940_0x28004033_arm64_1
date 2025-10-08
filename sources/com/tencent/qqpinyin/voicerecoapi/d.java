package com.tencent.qqpinyin.voicerecoapi;

import com.google.android.gms.common.util.GmsVersion;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final TRVADNative f201880a = new TRVADNative();

    /* renamed from: b, reason: collision with root package name */
    public final int f201881b;

    public d(int i16, int i17) {
        this.f201881b = i16;
    }

    public synchronized void a(short[] sArr, int i16, c cVar) {
        if (sArr == null || i16 <= 0 || cVar == null) {
            return;
        }
        int iMfeSendData = this.f201880a.mfeSendData(sArr, i16);
        if (iMfeSendData == 1) {
            cVar.f201879a = 1;
        } else if (iMfeSendData == 2) {
            cVar.f201879a = 2;
        } else if (iMfeSendData != 3) {
            cVar.f201879a = 0;
        } else {
            cVar.f201879a = 3;
        }
        int iSqrt = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            double d16 = iSqrt;
            short s16 = sArr[i17];
            iSqrt = (int) (d16 + (Math.sqrt(s16 * s16) / i16));
        }
    }

    public int b() {
        TRVADNative tRVADNative = this.f201880a;
        int iMfeInit = tRVADNative.mfeInit(this.f201881b, GmsVersion.VERSION_LONGHORN);
        if (iMfeInit == 0 && (iMfeInit = tRVADNative.mfeOpen()) == 0 && (iMfeInit = tRVADNative.mfeEnableNoiseDetection(true)) == 0) {
            iMfeInit = tRVADNative.mfeStart();
        }
        return iMfeInit == 0 ? 0 : -1;
    }

    public int c() {
        TRVADNative tRVADNative = this.f201880a;
        int iMfeStop = tRVADNative.mfeStop();
        if (iMfeStop == 0 && (iMfeStop = tRVADNative.mfeClose()) == 0) {
            iMfeStop = tRVADNative.mfeExit();
        }
        return iMfeStop == 0 ? 0 : -1;
    }
}
