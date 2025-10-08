package com.tencent.mm.plugin.walletlock.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f171334a;

    public static int a() {
        String strD;
        int iO;
        if (!f171334a && j1.a()) {
            try {
                strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("PatternLockTimeInterval");
            } catch (Exception e16) {
                m2.n("MicroMsg.WalletLockInitTask", e16, "", new Object[0]);
                strD = null;
            }
            if (x8.K0(strD) || (iO = x8.O(strD, 0)) < 0) {
                yg4.c.f436631a = 300;
            } else {
                String.format("Dynamic config for PatternLockInterval override default config, newval=%d", Integer.valueOf(iO));
                yg4.c.f436631a = iO;
            }
            f171334a = true;
        }
        return yg4.c.f436631a;
    }
}
