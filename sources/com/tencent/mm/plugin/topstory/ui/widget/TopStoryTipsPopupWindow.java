package com.tencent.mm.plugin.topstory.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* loaded from: classes9.dex */
public class TopStoryTipsPopupWindow extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f165293a;

    /* renamed from: b, reason: collision with root package name */
    public int f165294b;

    /* renamed from: c, reason: collision with root package name */
    public int f165295c;

    /* renamed from: d, reason: collision with root package name */
    public int f165296d;

    /* renamed from: e, reason: collision with root package name */
    public int f165297e;

    /* renamed from: f, reason: collision with root package name */
    public int f165298f;

    /* renamed from: g, reason: collision with root package name */
    public int f165299g;

    /* renamed from: h, reason: collision with root package name */
    public int f165300h;

    /* renamed from: i, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f165301i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f165302j;

    /* renamed from: k, reason: collision with root package name */
    public View f165303k;

    public TopStoryTipsPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        this.f165300h = 0;
        View view = this.f165303k;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f165301i);
        }
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        return this.f165293a.getChildAt(0);
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f165293a;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    @Override // android.widget.PopupWindow
    public void update() {
        super.update();
    }

    public TopStoryTipsPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165302j = new int[2];
        FrameLayout frameLayout = new FrameLayout(context);
        this.f165293a = frameLayout;
        super.setContentView(frameLayout);
    }

    public TopStoryTipsPopupWindow(View view) {
        this(view.getContext(), null);
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        this.f165293a = frameLayout;
        super.setContentView(frameLayout);
        setContentView(view);
    }
}
