package com.tencent.mm.plugin.game.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class s2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDetailUI2 f133299d;

    public s2(GameDetailUI2 gameDetailUI2) {
        this.f133299d = gameDetailUI2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        GameDetailUI2 gameDetailUI2 = this.f133299d;
        if (gameDetailUI2.f132320m.getLineCount() > 3) {
            gameDetailUI2.f132321n.setVisibility(0);
        } else {
            gameDetailUI2.f132321n.setVisibility(8);
        }
    }
}
