package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class ph implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107851d;

    public ph(View view) {
        this.f107851d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f107851d;
        view.getHitRect(rect);
        rect.inset(-rect.width(), -rect.width());
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return;
        }
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
