package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Rect;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class im implements bo2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f126679e;

    public im(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC, FrameLayout frameLayout) {
        this.f126678d = finderHorizontalVideoDrawerUIC;
        this.f126679e = frameLayout;
    }

    @Override // bo2.b
    public Rect O1(bo2.q drawer) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        if (this.f126678d.f125552f) {
            this.f126679e.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
