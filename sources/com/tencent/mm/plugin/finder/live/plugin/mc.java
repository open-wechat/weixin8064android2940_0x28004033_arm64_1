package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class mc implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ wc f107426d;

    public mc(wc wcVar) {
        this.f107426d = wcVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        wc wcVar = this.f107426d;
        View view = wcVar.f108858x;
        if (view != null && view.getMeasuredWidth() == 0) {
            return;
        }
        View view2 = wcVar.f108858x;
        if (view2 != null && view2.getMeasuredHeight() == 0) {
            return;
        }
        View view3 = wcVar.f108858x;
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        wc.s1(wcVar);
    }
}
