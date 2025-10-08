package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* loaded from: classes12.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: d, reason: collision with root package name */
    public int f26154d;

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(int i16, boolean z16) {
        super.setVisibility(i16);
        if (z16) {
            this.f26154d = i16;
        }
    }

    public final int getUserSetVisibility() {
        return this.f26154d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i16) {
        a(i16, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26154d = getVisibility();
    }
}
