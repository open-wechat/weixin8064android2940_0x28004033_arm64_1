package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LuggageGameHalfWebViewUI f131605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LuggageGameHalfWebViewUI luggageGameHalfWebViewUI) {
        super(0);
        this.f131605d = luggageGameHalfWebViewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (GameRoundContainerView) this.f131605d.findViewById(R.id.pr2);
    }
}
