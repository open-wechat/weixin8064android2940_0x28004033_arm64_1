package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SwipeBackLayout f164982d;

    /* renamed from: e */
    public final /* synthetic */ g f164983e;

    public f(g gVar, SwipeBackLayout swipeBackLayout) {
        this.f164983e = gVar;
        this.f164982d = swipeBackLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        SwipeBackLayout swipeBackLayout = this.f164982d;
        swipeBackLayout.setNeedRequestActivityTranslucent(true);
        swipeBackLayout.d(false);
        tw4.f.b(this.f164983e.f164989a.getContext());
    }
}
