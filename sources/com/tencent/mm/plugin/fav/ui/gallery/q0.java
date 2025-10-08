package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class q0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f95428d;

    public q0(f1 f1Var, e1 e1Var) {
        this.f95428d = e1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e1 e1Var = this.f95428d;
        e1Var.f95347d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        e1Var.f95350g.setLayoutParams(new RelativeLayout.LayoutParams(e1Var.f95347d.getWidth(), e1Var.f95347d.getHeight()));
    }
}
