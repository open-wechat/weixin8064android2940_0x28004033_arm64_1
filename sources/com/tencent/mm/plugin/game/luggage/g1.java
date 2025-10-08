package com.tencent.mm.plugin.game.luggage;

import android.content.Context;

@cv4.b
/* loaded from: classes6.dex */
public class g1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.network.s0 f131146d = new f1(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        rg0.j1.n().a(this.f131146d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        rg0.j1.n().d(this.f131146d);
    }
}
