package com.tencent.mm.plugin.walletlock.model;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dl.m10;
import gd5.s;
import java.io.IOException;
import java.lang.ref.WeakReference;
import rg0.j1;

/* loaded from: classes10.dex */
public enum l {
    instance;


    /* renamed from: d */
    public String f171337d;

    /* renamed from: e */
    public s f171338e;

    /* renamed from: f */
    public int f171339f = -1;

    l() {
    }

    public void c(boolean z16) {
        m2.j("MicroMsg.WalletLockManager", "closeAllWalletLock", null);
        l(false);
        if (z16) {
            wg4.a.b();
        }
        yg4.f.b(false);
        k(false);
        if (z16) {
            wg4.a.b();
        }
    }

    public int h() {
        if (this.f171339f == -1) {
            this.f171339f = ((Integer) j1.u().d().m(y2.USERINFO_WALLETLOCK_CURRENT_USED_TYPE_INT_SYNC, 0)).intValue();
        }
        return this.f171339f;
    }

    public boolean i() {
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_WALLETLOCK_FINGERPRINT_IS_OPENED_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        m2.j("MicroMsg.WalletLockManager", "isUserSetFingerprintLock: %b", Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public boolean j(WalletLockProtectEvent walletLockProtectEvent) throws IOException {
        boolean z16;
        long j16;
        boolean zE;
        if (walletLockProtectEvent == null) {
            return false;
        }
        n nVar = n.INSTANCE;
        synchronized (nVar.f171345f) {
            z16 = nVar.f171343d;
        }
        m10 m10Var = walletLockProtectEvent.f52301g;
        if (z16) {
            nVar.a(new WeakReference(m10Var.f213568b));
            nVar.j(false);
            return false;
        }
        m2.j("MicroMsg.WalletLockManager", "current wallet lock type: %d", Integer.valueOf(this.f171339f));
        int i16 = this.f171339f;
        if (i16 == 2) {
            j16 = wg4.a.f391910a;
        } else {
            if (i16 != 1) {
                return false;
            }
            j16 = yg4.i.f436637a;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - j16) / 1000;
        m2.j("MicroMsg.WalletLockManager", "lastVerifyOkTime: %d, elapsedRealTime: %d, pastTime: %d, PREVENT_INPUT_PWD_SECONDS: %d", Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(jElapsedRealtime), Integer.valueOf(k.a()));
        if (j16 != -1 && jElapsedRealtime < k.a()) {
            int i17 = instance.f171339f;
            if (i17 == 1) {
                zE = yg4.j.f();
            } else if (i17 == 2) {
                m2.j("MicroMsg.WalletLockManager", "isUserBlockedInFingerprint: %b", Boolean.valueOf(wg4.a.e()));
                zE = wg4.a.e();
            } else {
                zE = false;
            }
            if (!zE) {
                nVar.a(new WeakReference(m10Var.f213568b));
                return false;
            }
        }
        return true;
    }

    public void k(boolean z16) {
        m2.j("MicroMsg.FingerprintInfoStorage", "set user face id lock: %s", Boolean.valueOf(z16));
        j1.u().d().x(y2.USERINFO_WALLETLOCK_FACEID_IS_OPENED_BOOLEAN_SYNC, Boolean.valueOf(z16));
        j1.u().d().i(true);
    }

    public void l(boolean z16) {
        m2.j("MicroMsg.FingerprintInfoStorage", "set fingerprint lock status isOpened: %b", Boolean.valueOf(z16));
        j1.u().d().x(y2.USERINFO_WALLETLOCK_FINGERPRINT_IS_OPENED_BOOLEAN_SYNC, Boolean.valueOf(z16));
        int iO1 = x8.o1(j1.u().d().l(40, null), 0);
        j1.u().d().w(40, Integer.valueOf(z16 ? 8388608 | iO1 : (-8388609) & iO1));
        j1.u().d().i(true);
    }

    public void m(int i16) {
        m2.j("MicroMsg.WalletLockManager", "old wallet lock type: %d, new type: %d", Integer.valueOf(this.f171339f), Integer.valueOf(i16));
        this.f171339f = i16;
        j1.u().d().x(y2.USERINFO_WALLETLOCK_CURRENT_USED_TYPE_INT_SYNC, Integer.valueOf(i16));
        j1.u().d().i(true);
    }
}
