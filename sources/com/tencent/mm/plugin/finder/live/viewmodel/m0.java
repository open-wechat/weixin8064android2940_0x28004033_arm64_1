package com.tencent.mm.plugin.finder.live.viewmodel;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f110787d;

    public m0(View view) {
        this.f110787d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f110787d;
        view.getHitRect(rect);
        rect.inset(rect.width() * (-2), -rect.width());
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
