package com.tencent.liteapp.ui;

import android.view.Window;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Window f27668d;

    public e(Window window) {
        this.f27668d = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.f27668d;
        window.setDecorFitsSystemWindows(true);
        window.getDecorView().setOnApplyWindowInsetsListener(null);
        window.getDecorView().requestApplyInsets();
        rc.c.c("LiteApp.KeyBoardHeightProviderUtil", "removeOnApplyWindowInsetsListener", new Object[0]);
    }
}
