package com.tencent.matrix.lifecycle.owners;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f34167d;

    public k(l lVar, Object obj) {
        this.f34167d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        View view;
        Object obj = this.f34167d;
        View view2 = null;
        try {
            vi.a0 field_ViewRootImpl_mView = OverlayWindowLifecycleOwner.INSTANCE.getField_ViewRootImpl_mView();
            view = field_ViewRootImpl_mView != null ? (View) field_ViewRootImpl_mView.a(obj) : null;
        } catch (Throwable th6) {
            vi.j.d("Matrix.OverlayWindowLifecycleOwner", th6, "", new Object[0]);
        }
        if (view == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        view2 = view;
        if (view2 == null || (layoutParams = view2.getLayoutParams()) == null) {
            return;
        }
        OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
        if (overlayWindowLifecycleOwner.isOverlayType(layoutParams)) {
            if (OverlayWindowLifecycleOwner.overlayViews.isEmpty()) {
                overlayWindowLifecycleOwner.turnOn();
            }
            OverlayWindowLifecycleOwner.overlayViews.add(obj);
        }
    }
}
