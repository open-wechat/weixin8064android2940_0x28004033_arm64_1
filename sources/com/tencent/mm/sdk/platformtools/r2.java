package com.tencent.mm.sdk.platformtools;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class r2 implements o2 {

    /* renamed from: b, reason: collision with root package name */
    public volatile o2 f182460b;

    /* renamed from: a, reason: collision with root package name */
    public volatile ArrayList f182459a = new ArrayList(200);

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f182461c = new byte[0];

    public r2(n2 n2Var) {
    }

    public final void a(int i16, long j16, String str, String str2, String str3, int i17, int i18, long j17, long j18, String str4) {
        q2 q2Var = new q2();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f182461c) {
            if (this.f182459a != null) {
                ArrayList arrayList = this.f182459a;
                q2Var.f182441a = i16;
                q2Var.f182442b = str;
                q2Var.f182443c = jCurrentTimeMillis;
                q2Var.f182444d = j17;
                q2Var.f182445e = str4;
                arrayList.add(q2Var);
                return;
            }
            if (this.f182460b != null) {
                if (i16 == 2) {
                    this.f182460b.logI(j16, str, str2, str3, i17, i18, j17, j18, str4);
                    return;
                }
                if (i16 == 3) {
                    this.f182460b.logW(j16, str, str2, str3, i17, i18, j17, j18, str4);
                } else if (i16 == 4) {
                    this.f182460b.logE(j16, str, str2, str3, i17, i18, j17, j18, str4);
                } else {
                    if (i16 != 5) {
                        return;
                    }
                    this.f182460b.logF(j16, str, str2, str3, i17, i18, j17, j18, str4);
                }
            }
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void appenderClose() {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void appenderFlush(long j16, boolean z16) {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void appenderOpen(int i16, int i17, String str, String str2, String str3, int i18) {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public int getLogLevel(long j16) {
        return m2.f182328a;
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public long getNativeWriteLogFunc() {
        return 0L;
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logD(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        int i18 = m2.f182328a;
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logE(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (m2.f182328a <= 4) {
            a(4, j16, str, str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logF(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (m2.f182328a > 5) {
            return;
        }
        a(4, j16, str, str2, str3, i16, i17, j17, j18, str4);
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logI(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (m2.f182328a <= 2) {
            a(2, j16, str, str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logV(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        int i18 = m2.f182328a;
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logW(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (m2.f182328a <= 3) {
            a(3, j16, str, str2, str3, i16, i17, j17, j18, str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void moveLogsFromCacheDirToLogDir() {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public long openLogInstance(int i16, int i17, String str, String str2, String str3, int i18) {
        return 0L;
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void releaseXlogInstance(String str) {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void setConsoleLogOpen(long j16, boolean z16) {
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void setMaxAliveTime(long j16, long j17) {
    }
}
