package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;

/* loaded from: classes3.dex */
public class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f95907d;

    public x4(FavSearchUI favSearchUI) {
        this.f95907d = favSearchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavSearchUI favSearchUI = this.f95907d;
        FavTagPanel favTagPanel = favSearchUI.f94857q.f95866e;
        if (favTagPanel != null) {
            favTagPanel.q();
        }
        favSearchUI.showVKB();
    }
}
