package com.tencent.mm.network;

import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class a2 extends j0 implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final g1 f67837d;

    /* renamed from: e, reason: collision with root package name */
    public final WakerLock f67838e;

    /* renamed from: f, reason: collision with root package name */
    public int f67839f = 0;

    public a2(g1 g1Var, WakerLock wakerLock) {
        this.f67837d = g1Var;
        this.f67838e = wakerLock;
    }

    @Override // com.tencent.mm.network.o0
    public void F3(int i16, int i17, int i18, String str, z0 z0Var, byte[] bArr, int i19, int i26) {
        g1 g1Var = this.f67837d;
        if (i19 == 252 || i19 == 701) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "summerauth IOnAutoAuth onGYNetEnd manual auth", null);
            if (i26 != 0 || i17 != 0) {
                ql3.f.INSTANCE.idkeyStat(148L, -102 == i18 ? 30L : 29L, 1L, false);
            } else if (z0Var.Hb() == 2) {
                ql3.f.INSTANCE.idkeyStat(148L, 28L, 1L, false);
                int i27 = this.f67839f + 1;
                this.f67839f = i27;
                if (i27 > 1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "summerauth manualLoginDecodeFailedTry beyond 1 no more try!", null);
                    boolean z16 = x8.f182599a;
                    g1Var.Q(i17, i18, "auth_decode_failed_".concat(str == null ? "" : str));
                } else {
                    z0Var.Ye(this, 0, 0);
                }
            } else {
                this.f67839f = 0;
                z0Var.q2(this, i17, i18, str);
                int uin = z0Var.getRespObj().getUin();
                if (uin != 0) {
                    ((com.tencent.mm.plugin.zero.t0) bv4.n0.c(com.tencent.mm.plugin.zero.t0.class)).a(uin);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "newUin invalid", null);
                }
            }
        }
        if (i26 == 0 && i17 == 0) {
            z0Var.q2(this, i17, i18, str);
            int uin2 = z0Var.getRespObj().getUin();
            if (uin2 != 0) {
                ((com.tencent.mm.plugin.zero.t0) bv4.n0.c(com.tencent.mm.plugin.zero.t0.class)).a(uin2);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "newUin invalid", null);
                return;
            }
        }
        if (-102 == i18) {
            g1Var.f67865r = i16;
            z0Var.xd(g1Var.f67861n, g1Var.f67863p, 0, 0);
            return;
        }
        if (-301 == i18 || -105 == i18 || -17 == i18) {
            z0Var.q2(this, i17, i18, str);
        }
        boolean z17 = x8.f182599a;
        g1Var.Q(i17, i18, "autoauth_errmsg_".concat(str != null ? str : ""));
    }

    @Override // com.tencent.mm.network.k0
    public void Jg(z0 z0Var, int i16, int i17, String str) {
        this.f67838e.lock(g1.M(), "MMAutoAuth.IOnAutoAuth.onAutoAuth");
        new z1(this, 1000L, null, z0Var, i16, i17, str).a(this.f67837d.f67867t);
    }
}
