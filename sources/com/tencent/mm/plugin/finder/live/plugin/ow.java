package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class ow implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f107757d;

    public ow(yw ywVar) {
        this.f107757d = ywVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        yw ywVar = this.f107757d;
        ywVar.G.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ywVar.G.scrollBy(0, 1);
    }
}
