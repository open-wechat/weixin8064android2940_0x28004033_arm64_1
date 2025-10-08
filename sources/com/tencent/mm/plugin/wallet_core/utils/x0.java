package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import r53.i3;
import wq4.pw2;

/* loaded from: classes.dex */
public final class x0 implements l3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f170966a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f170967b;

    /* renamed from: c */
    public final /* synthetic */ o3 f170968c;

    public x0(boolean z16, di5.l lVar, o3 o3Var) {
        this.f170966a = z16;
        this.f170967b = lVar;
        this.f170968c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        boolean z16 = this.f170966a;
        boolean z17 = !z16;
        long j16 = nt0.w1.j();
        long j17 = z17 ? j16 & (-2199023255553L) : j16 | 2199023255552L;
        m2.j("MicroMsg.WalletHelper", "setExtStatus2FlagFromUserInfo enable:" + z17, null);
        rg0.j1.u().d().x(y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 101;
        pw2Var.f407715e = z17 ? 2 : 1;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        this.f170967b.invoke(Boolean.valueOf(!z16));
        this.f170968c.z();
    }
}
