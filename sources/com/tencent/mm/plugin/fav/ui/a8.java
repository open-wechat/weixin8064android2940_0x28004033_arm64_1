package com.tencent.mm.plugin.fav.ui;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class a8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f94899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f94900e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f94901f;

    public a8(View view, int i16, View view2) {
        this.f94899d = view;
        this.f94900e = i16;
        this.f94901f = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f94899d;
        view.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f94900e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f94901f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
