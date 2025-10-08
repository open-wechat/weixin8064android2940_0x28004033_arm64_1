package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes3.dex */
public final class ht implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f112004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112005e;

    public ht(View view, int i16) {
        this.f112004d = view;
        this.f112005e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f112004d;
        view.getLayoutParams().height = this.f112005e;
        view.setLayoutParams(view.getLayoutParams());
    }
}
