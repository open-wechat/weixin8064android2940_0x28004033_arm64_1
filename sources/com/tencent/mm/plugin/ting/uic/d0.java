package com.tencent.mm.plugin.ting.uic;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class d0 extends androidx.activity.g {

    /* renamed from: a */
    public final /* synthetic */ e0 f164787a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var) {
        super(true);
        this.f164787a = e0Var;
    }

    @Override // androidx.activity.g
    public void handleOnBackPressed() {
        m2.j("MicroMsg.TingFloatBallAnimationUICWrapper", "handleOnBackPressed", null);
        kotlinx.coroutines.l.d(y0.b(), null, null, new c0(this.f164787a, null), 3, null);
    }
}
