package com.tencent.mm.plugin.game.luggage;

import android.content.Intent;

/* loaded from: classes.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131436d;

    public m0(LuggageGameWebViewUI luggageGameWebViewUI) {
        this.f131436d = luggageGameWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.putExtra("from_scene", 3);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(this.f131436d, intent, null);
    }
}
