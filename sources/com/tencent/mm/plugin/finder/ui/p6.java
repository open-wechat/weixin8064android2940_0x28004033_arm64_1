package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class p6 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ View f121911d;

    /* renamed from: e */
    public final /* synthetic */ FinderHomeAnimUI f121912e;

    public p6(View view, FinderHomeAnimUI finderHomeAnimUI) {
        this.f121911d = view;
        this.f121912e = finderHomeAnimUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f121911d.getViewTreeObserver().removeOnPreDrawListener(this);
        Bitmap bitmap = FinderHomeAnimUI.f120902f;
        FinderHomeAnimUI finderHomeAnimUI = this.f121912e;
        finderHomeAnimUI.getContentView().postDelayed(finderHomeAnimUI.f120903e, 300L);
        return true;
    }
}
