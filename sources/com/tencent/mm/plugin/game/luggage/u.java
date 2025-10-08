package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LuggageGameHalfWebViewUI f131549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LuggageGameHalfWebViewUI luggageGameHalfWebViewUI) {
        super(0);
        this.f131549d = luggageGameHalfWebViewUI;
    }

    @Override // di5.a
    public Object invoke() {
        LuggageGameHalfWebViewUI luggageGameHalfWebViewUI = this.f131549d;
        luggageGameHalfWebViewUI.finish();
        luggageGameHalfWebViewUI.overridePendingTransition(R.anim.bc, R.anim.cp);
        return oh5.f0.f319900a;
    }
}
