package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131391e;

    public l0(LuggageGameWebViewUI luggageGameWebViewUI, String str) {
        this.f131391e = luggageGameWebViewUI;
        this.f131390d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuggageGameWebViewUI luggageGameWebViewUI = this.f131391e;
        if (luggageGameWebViewUI.isFinishing() || luggageGameWebViewUI.activityHasDestroyed()) {
            return;
        }
        luggageGameWebViewUI.f131084e.i(this.f131390d, luggageGameWebViewUI.getIntent().getExtras());
    }
}
