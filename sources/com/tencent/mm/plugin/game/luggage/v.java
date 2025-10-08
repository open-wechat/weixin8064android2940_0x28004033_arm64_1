package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LuggageGameHalfWebViewUI f131602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(LuggageGameHalfWebViewUI luggageGameHalfWebViewUI) {
        super(0);
        this.f131602d = luggageGameHalfWebViewUI;
    }

    @Override // di5.a
    public Object invoke() {
        LuggageGameHalfWebViewUI luggageGameHalfWebViewUI = this.f131602d;
        if (luggageGameHalfWebViewUI.f131084e.b() instanceof com.tencent.mm.plugin.game.luggage.page.x0) {
            zc.k kVarB = luggageGameHalfWebViewUI.f131084e.b();
            kotlin.jvm.internal.o.e(kVarB, "null cannot be cast to non-null type com.tencent.mm.plugin.game.luggage.page.GameWebPage");
            Boolean boolValueOf = Boolean.valueOf(((com.tencent.mm.plugin.game.luggage.page.x0) kVarB).f172146p.getWebScrollY() == 0);
            kotlin.jvm.internal.o.d(boolValueOf);
            zBooleanValue = boolValueOf.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
