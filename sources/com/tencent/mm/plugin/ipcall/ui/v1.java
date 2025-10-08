package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public class v1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f134564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f134565e;

    public v1(f2 f2Var, View view) {
        this.f134565e = f2Var;
        this.f134564d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        View view = this.f134564d;
        view.getWindowVisibleDisplayFrame(rect);
        if (view.getRootView().getHeight() - (rect.bottom - rect.top) > 100) {
            f2 f2Var = this.f134565e;
            f2Var.f134335i.postDelayed(new w1(f2Var), 100L);
        }
    }
}
