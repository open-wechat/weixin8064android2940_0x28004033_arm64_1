package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class k0 extends com.tencent.mm.plugin.wepkg.event.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f131493a;

    public k0(x0 x0Var) {
        this.f131493a = x0Var;
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void a(String str) {
        x0 x0Var = this.f131493a;
        x0Var.M1 = true;
        x0Var.M.postDelayed(new i0(this), 500L);
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void b(boolean z16) {
        m2.j("MicroMsg.GameWebPage", "onPkgReady", null);
        this.f131493a.M.post(new j0(this));
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void c() {
        b0 b0Var = (b0) this.f131493a.f443451i.h();
        if (x8.K0(b0Var.R)) {
            return;
        }
        b0Var.post(new x(b0Var));
    }
}
