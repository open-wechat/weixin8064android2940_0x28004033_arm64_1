package com.tencent.mm.plugin.fav.ui;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class t6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f95783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f95785f;

    public t6(View view, int i16, View view2) {
        this.f95783d = view;
        this.f95784e = i16;
        this.f95785f = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f95783d;
        view.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f95784e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f95785f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
