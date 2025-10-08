package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes3.dex */
public final class g6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n6 f106712d;

    public g6(n6 n6Var) {
        this.f106712d = n6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        n6 n6Var = this.f106712d;
        n6Var.f107527y.getHitRect(rect);
        rect.inset(rect.width() * (-2), -rect.width());
        Object parent = n6Var.f107527y.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, n6Var.f107527y));
    }
}
