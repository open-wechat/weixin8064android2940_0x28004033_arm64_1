package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import g4.o1;
import v9.a;

/* loaded from: classes12.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f26140g = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public boolean f26141f;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.f35136fy);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f26141f;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i16) {
        return this.f26141f ? View.mergeDrawableStates(super.onCreateDrawableState(i16 + 1), f26140g) : super.onCreateDrawableState(i16);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z16) {
        if (this.f26141f != z16) {
            this.f26141f = z16;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f26141f);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o1.l(this, new a(this));
    }
}
