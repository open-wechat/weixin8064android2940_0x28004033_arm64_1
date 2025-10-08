package com.tencent.mm.plugin.luckymoney.ui;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public final class rn extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final String f138767a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f138768b;

    /* renamed from: c, reason: collision with root package name */
    public int f138769c;

    /* renamed from: d, reason: collision with root package name */
    public int f138770d;

    /* renamed from: e, reason: collision with root package name */
    public int f138771e;

    /* renamed from: f, reason: collision with root package name */
    public int f138772f;

    /* renamed from: g, reason: collision with root package name */
    public int f138773g;

    /* renamed from: h, reason: collision with root package name */
    public int f138774h;

    /* renamed from: i, reason: collision with root package name */
    public int f138775i;

    /* renamed from: j, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f138776j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f138777k;

    /* renamed from: l, reason: collision with root package name */
    public View f138778l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn(View contentView) {
        super(contentView.getContext(), (AttributeSet) null, -1);
        kotlin.jvm.internal.o.g(contentView, "contentView");
        this.f138767a = "MicroMsg.LuckyMoneyPopupWindow";
        this.f138777k = new int[2];
        FrameLayout frameLayout = new FrameLayout(contentView.getContext());
        this.f138768b = frameLayout;
        super.setContentView(frameLayout);
        setContentView(contentView);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        this.f138775i = 0;
        View view = this.f138778l;
        if (view != null) {
            kotlin.jvm.internal.o.d(view);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f138776j);
        }
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        FrameLayout frameLayout = this.f138768b;
        kotlin.jvm.internal.o.d(frameLayout);
        View childAt = frameLayout.getChildAt(0);
        kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
        return childAt;
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f138768b;
        kotlin.jvm.internal.o.d(frameLayout);
        frameLayout.removeAllViews();
        kotlin.jvm.internal.o.d(frameLayout);
        frameLayout.addView(view);
    }
}
