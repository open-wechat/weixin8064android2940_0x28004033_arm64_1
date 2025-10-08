package com.tencent.matrix.resource;

import android.view.View;

/* loaded from: classes9.dex */
public class a implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        try {
            view.getBackground().setCallback(null);
            view.setBackgroundDrawable(null);
        } catch (Throwable unused) {
        }
        try {
            view.destroyDrawingCache();
        } catch (Throwable unused2) {
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
