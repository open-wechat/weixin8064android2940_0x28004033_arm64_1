package com.tencent.mm.plugin.finder.webview;

import android.view.View;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f128673d;

    public i(View view) {
        this.f128673d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f128673d;
        if (view != null) {
            view.requestLayout();
        }
    }
}
