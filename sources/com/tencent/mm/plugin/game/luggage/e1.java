package com.tencent.mm.plugin.game.luggage;

import android.content.Intent;

/* loaded from: classes6.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLuggageGameWebViewUI f131139d;

    public e1(MMLuggageGameWebViewUI mMLuggageGameWebViewUI) {
        this.f131139d = mMLuggageGameWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.putExtra("from_scene", 3);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(this.f131139d, intent, null);
    }
}
