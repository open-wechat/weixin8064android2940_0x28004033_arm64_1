package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.sdk.platformtools.m2;
import hx.w1;

/* loaded from: classes6.dex */
public class p0 implements w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131449a;

    public p0(LuggageGameWebViewUI luggageGameWebViewUI) {
        this.f131449a = luggageGameWebViewUI;
    }

    @Override // hx.w1
    public void a(String str) {
        m2.e("MicroMsg.LuggageGameWebViewUI", str, null);
        int i16 = LuggageGameWebViewUI.f131083m;
        this.f131449a.L6();
    }

    @Override // hx.w1
    public void onDismiss() {
        int i16 = LuggageGameWebViewUI.f131083m;
        this.f131449a.L6();
    }
}
