package com.tencent.mm.pluginsdk.ui.tools.tips;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public class TipsPopupWindow extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f181448a;

    public TipsPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        return this.f181448a.getChildAt(0);
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f181448a;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    public TipsPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f181448a = frameLayout;
        super.setContentView(frameLayout);
    }
}
