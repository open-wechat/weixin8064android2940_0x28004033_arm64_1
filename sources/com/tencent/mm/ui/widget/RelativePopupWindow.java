package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public class RelativePopupWindow extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f198005a;

    public RelativePopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        return this.f198005a.getChildAt(0);
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f198005a;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    public RelativePopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f198005a = frameLayout;
        super.setContentView(frameLayout);
    }
}
