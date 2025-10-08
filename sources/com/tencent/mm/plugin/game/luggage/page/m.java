package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;
import hx.w1;

/* loaded from: classes6.dex */
public class m implements w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f131505a;

    public m(u uVar) {
        this.f131505a = uVar;
    }

    @Override // hx.w1
    public void a(String str) {
        m2.e("MicroMsg.GameWebActionBar", str, null);
        this.f131505a.E.p(!(r3 instanceof a));
    }

    @Override // hx.w1
    public void onDismiss() {
        this.f131505a.E.p(!(r0 instanceof a));
    }
}
