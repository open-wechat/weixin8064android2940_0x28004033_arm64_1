package com.tencent.mm.plugin.walletlock.model;

import android.os.SystemClock;
import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.m10;
import dl.n10;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
class WalletLockInitTask$1 extends IListener<WalletLockProtectEvent> {
    public WalletLockInitTask$1(k kVar, y yVar) {
        super(yVar);
        this.__eventId = 1842411039;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        boolean z16;
        boolean z17;
        boolean z18;
        WalletLockProtectEvent walletLockProtectEvent = (WalletLockProtectEvent) iEvent;
        int i16 = walletLockProtectEvent.f52301g.f213567a;
        n nVar = n.INSTANCE;
        synchronized (nVar.f171345f) {
        }
        synchronized (nVar.f171345f) {
        }
        m10 m10Var = walletLockProtectEvent.f52301g;
        int i17 = m10Var.f213567a;
        n10 n10Var = walletLockProtectEvent.f52302h;
        if (i17 != 0) {
            if (i17 != 1) {
                if (i17 == 2) {
                    n10Var.f213642a = Boolean.valueOf(yg4.j.g());
                } else if (i17 == 3) {
                    n10Var.f213642a = Boolean.valueOf(yg4.j.f());
                } else if (i17 == 4) {
                    nVar.i();
                }
            } else if (m10Var.f213568b instanceof GestureGuardLogicUI) {
                n10Var.f213642a = 16;
            } else {
                synchronized (nVar.f171345f) {
                    z17 = nVar.f171343d;
                }
                if (z17) {
                    nVar.j(false);
                    nVar.k(false);
                    n10Var.f213642a = 16;
                } else {
                    synchronized (nVar.f171345f) {
                        z18 = nVar.f171344e;
                    }
                    if (z18) {
                        nVar.j(false);
                        nVar.k(false);
                        n10Var.f213642a = 18;
                    } else {
                        long j16 = yg4.i.f436637a;
                        long jElapsedRealtime = (SystemClock.elapsedRealtime() - j16) / 1000;
                        if ((j16 == -1 || jElapsedRealtime >= yg4.c.f436631a || yg4.j.f()) && yg4.f.a()) {
                            n10Var.f213642a = 17;
                        } else {
                            n10Var.f213642a = 16;
                        }
                        nVar.a(new WeakReference(m10Var.f213568b));
                    }
                }
            }
        } else if (m10Var.f213568b instanceof GestureGuardLogicUI) {
            n10Var.f213642a = 16;
        } else {
            synchronized (nVar.f171345f) {
                z16 = nVar.f171343d;
            }
            if (z16) {
                n10Var.f213642a = 16;
                nVar.a(new WeakReference(m10Var.f213568b));
                nVar.j(false);
            } else {
                long j17 = yg4.i.f436637a;
                long jElapsedRealtime2 = (SystemClock.elapsedRealtime() - j17) / 1000;
                if (j17 == -1 || jElapsedRealtime2 >= yg4.c.f436631a || (yg4.j.f() && yg4.f.a())) {
                    n10Var.f213642a = 17;
                } else {
                    n10Var.f213642a = 16;
                    nVar.a(new WeakReference(m10Var.f213568b));
                }
            }
        }
        m10Var.f213568b = null;
        return false;
    }
}
