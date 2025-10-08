package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class x8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197510e;

    public x8(ShowImageUI showImageUI, View view) {
        this.f197510e = showImageUI;
        this.f197509d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        this.f197509d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ShowImageUI.K6(this.f197510e);
    }
}
