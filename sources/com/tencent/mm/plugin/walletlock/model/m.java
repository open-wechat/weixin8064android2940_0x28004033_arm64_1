package com.tencent.mm.plugin.walletlock.model;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static long f171340a = -1;

    public static void a(boolean z16) {
        m2.j("MicroMsg.WalletLockReportManager", "idkey fingerprint open result: %b", Boolean.valueOf(z16));
        g0.INSTANCE.idkeyStat(713L, z16 ? 0L : 1L, 1L, false);
    }

    public static void b(int i16, int i17, long j16) {
        int i18 = 6;
        if (i17 == 6) {
            i18 = 5;
        } else if (i17 != 1004) {
            i18 = (i17 == 1023 && i16 == 3) ? 4 : -1;
        }
        if (i18 != -1) {
            m2.j("MicroMsg.WalletLockReportManager", "wallet lock idkey report id: %d, key: %d, value: %d", 713, Integer.valueOf(i18), Long.valueOf(j16));
            g0.INSTANCE.idkeyStat(713L, i18, j16, false);
        }
    }

    public static void c(int i16, int i17, int i18) {
        long j16 = f171340a;
        if (j16 == -1) {
            m2.e("MicroMsg.WalletLockReportManager", "wallet lock report sessionId is -1, not create session, ignore", null);
        } else {
            if (i16 == -1) {
                return;
            }
            m2.j("MicroMsg.WalletLockReportManager", "reportVerifyWalletLock session: %d, protectScene: %d, walletLockType: %d, result: %d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            g0.INSTANCE.c(14839, Long.valueOf(f171340a), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        }
    }
}
