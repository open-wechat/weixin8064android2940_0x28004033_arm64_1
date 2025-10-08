package com.tencent.liteapp.ui;

import android.app.Activity;
import android.view.Window;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Window f27663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f27664e;

    public d(Window window, Activity activity) {
        this.f27663d = window;
        this.f27664e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.f27663d;
        window.setDecorFitsSystemWindows(true);
        window.getDecorView().setOnApplyWindowInsetsListener(new c(this.f27664e));
        window.getDecorView().requestApplyInsets();
    }
}
