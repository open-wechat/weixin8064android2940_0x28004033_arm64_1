package com.tencent.mm.ui.tools;

import android.view.Window;

/* loaded from: classes9.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Window f197441d;

    public u3(Window window) {
        this.f197441d = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.f197441d;
        window.setDecorFitsSystemWindows(true);
        window.getDecorView().setOnApplyWindowInsetsListener(null);
        window.getDecorView().requestApplyInsets();
        com.tencent.mm.sdk.platformtools.m2.j("KeyBoardHeightProviderUtil", "removeOnApplyWindowInsetsListener", null);
    }
}
