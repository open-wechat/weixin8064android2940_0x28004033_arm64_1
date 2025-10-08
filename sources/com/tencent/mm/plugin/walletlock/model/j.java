package com.tencent.mm.plugin.walletlock.model;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import i14.g0;
import rg0.j1;

/* loaded from: classes10.dex */
public class j extends a {

    /* renamed from: a, reason: collision with root package name */
    public static tg4.g f171333a;

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void a(Activity activity, Intent intent, int i16) {
        tg4.g gVar = f171333a;
        if (gVar != null) {
            gVar.a(activity, intent, i16);
        } else {
            super.a(activity, intent, i16);
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean b() {
        tg4.g gVar = f171333a;
        if (gVar != null) {
            return gVar.b();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean c(Activity activity, tg4.f fVar) {
        m2.j("MicroMsg.WalletLockImpl", "protectMeOnCreate walletlock impl", null);
        if (f171333a == null) {
            m2.j("MicroMsg.WalletLockImpl", "protectMeOnCreate walletlock impl null, force init", null);
            init();
        }
        tg4.g gVar = f171333a;
        if (gVar != null) {
            return gVar.c(activity, fVar);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void d(Activity activity, int i16) {
        Intent intent = new Intent();
        intent.putExtra("action", "action.close_wallet_lock");
        oq4.l.n(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, i16);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void e(Activity activity, int i16, int i17) {
        super.e(activity, i16, i17);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean f() {
        return yg4.f.a() || l.instance.i();
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void g(Activity activity) {
        tg4.g gVar = f171333a;
        if (gVar != null) {
            gVar.g(activity);
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void h(Activity activity, tg4.f fVar, tg4.e eVar) {
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void i(Activity activity, int i16) {
        super.i(activity, i16);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void init() {
        Throwable th6 = new Throwable();
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletLockImpl", "WalletLock init start, call stack: %s", c4.c(th6));
        int iO1 = x8.o1(j1.u().d().l(40, null), 0);
        Integer numValueOf = Integer.valueOf(iO1);
        int i16 = iO1 & 8388608;
        m2.j("MicroMsg.WalletLockImpl", "pluginSwitch %d %d", numValueOf, Integer.valueOf(i16));
        l lVar = l.instance;
        if (i16 != 0) {
            m2.j("MicroMsg.WalletLockImpl", "fingerprint wallet lock is opened", null);
            wg4.b bVar = new wg4.b();
            f171333a = bVar;
            bVar.init();
            boolean z17 = g0.c() && dd5.a.n(a3.f181960a);
            boolean z18 = g0.c() && dd5.a.m(a3.f181960a, 2);
            m2.j("MicroMsg.WalletLockImpl", "init isSupportSoter: %b, isSupportFingerprintLock: %b, isSuppoerFaceIdLock: %b", Boolean.valueOf(g0.c()), Boolean.valueOf(z17), Boolean.valueOf(z18));
            if (yg4.f.a() && !z17 && !z18) {
                boolean zO = j1.u().d().o(y2.USERINFO_WALLETLOCK_IS_AUTO_JUMP_TO_GESTURE_WHEN_NOT_SUPPORT_FINGERPRINT_BOOLEAN_SYNC, false);
                m2.j("MicroMsg.WalletLockImpl", "has opened fingerprint lock, but device not support soter, and use gesture, isAutoJumpToGesture: %b", Boolean.valueOf(zO));
                if (zO) {
                    yg4.g gVar = new yg4.g();
                    f171333a = gVar;
                    gVar.init();
                    m2.j("MicroMsg.WalletLockImpl", "WalletLock init end, wallet lock type: %d", Integer.valueOf(lVar.h()));
                    return;
                }
            }
        } else if (yg4.f.a()) {
            m2.j("MicroMsg.WalletLockImpl", "gesture wallet lock is opened", null);
            yg4.g gVar2 = new yg4.g();
            f171333a = gVar2;
            gVar2.init();
            lVar.l(false);
        } else {
            m2.j("MicroMsg.WalletLockImpl", "wallet lock is not open", null);
            f171333a = new a();
            lVar.c(false);
            f171333a.init();
        }
        m2.j("MicroMsg.WalletLockImpl", "WalletLock init end, wallet lock type: %d", Integer.valueOf(lVar.h()));
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public tg4.f j() {
        tg4.g gVar = f171333a;
        if (gVar != null) {
            return gVar.j();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void k(int i16) {
        l lVar = l.instance;
        if (i16 == 1) {
            m2.j("MicroMsg.WalletLockImpl", "wallet lock switch to gesture", null);
            yg4.g gVar = new yg4.g();
            f171333a = gVar;
            gVar.init();
            lVar.l(false);
            wg4.a.b();
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.WalletLockImpl", "wallet lock switch to fingerprint lock", null);
            wg4.b bVar = new wg4.b();
            f171333a = bVar;
            bVar.init();
            yg4.f.b(false);
            return;
        }
        if (i16 == 3) {
            m2.j("MicroMsg.WalletLockImpl", "wallet lock switch to faceid lock", null);
            vg4.a aVar = new vg4.a();
            f171333a = aVar;
            aVar.init();
            return;
        }
        if (i16 != 0) {
            m2.e("MicroMsg.WalletLockImpl", "unknown wallet lock type, ignore switch", null);
            return;
        }
        m2.j("MicroMsg.WalletLockImpl", "wallet lock switch to none", null);
        a aVar2 = new a();
        f171333a = aVar2;
        aVar2.init();
        lVar.c(true);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void l(Activity activity, Intent intent) {
        tg4.g gVar = f171333a;
        if (gVar != null) {
            gVar.l(activity, intent);
        } else {
            super.l(activity, intent);
        }
    }
}
