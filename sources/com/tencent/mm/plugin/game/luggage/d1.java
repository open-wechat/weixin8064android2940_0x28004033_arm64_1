package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMLuggageGameWebViewUI f131138e;

    public d1(MMLuggageGameWebViewUI mMLuggageGameWebViewUI, String str) {
        this.f131138e = mMLuggageGameWebViewUI;
        this.f131137d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMLuggageGameWebViewUI mMLuggageGameWebViewUI = this.f131138e;
        if (mMLuggageGameWebViewUI.isFinishing() || mMLuggageGameWebViewUI.activityHasDestroyed()) {
            return;
        }
        mMLuggageGameWebViewUI.f131094e.i(this.f131137d, mMLuggageGameWebViewUI.getIntent().getExtras());
    }
}
