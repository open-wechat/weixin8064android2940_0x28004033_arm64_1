package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.view.Window;

/* loaded from: classes12.dex */
public final class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Window f197417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f197418e;

    public t3(Window window, Activity activity) {
        this.f197417d = window;
        this.f197418e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.f197417d;
        window.setDecorFitsSystemWindows(true);
        window.getDecorView().setOnApplyWindowInsetsListener(new s3(this.f197418e));
        window.getDecorView().requestApplyInsets();
    }
}
