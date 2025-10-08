package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class pt implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f107890d;

    public pt(bu buVar) {
        this.f107890d = buVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        bu buVar = this.f107890d;
        buVar.M.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        buVar.M.scrollBy(0, 1);
    }
}
