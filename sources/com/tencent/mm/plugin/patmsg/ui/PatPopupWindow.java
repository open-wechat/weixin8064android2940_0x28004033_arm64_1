package com.tencent.mm.plugin.patmsg.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import ge3.l;
import is4.a;

/* loaded from: classes7.dex */
public class PatPopupWindow extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f144094a;

    /* renamed from: b, reason: collision with root package name */
    public int f144095b;

    /* renamed from: c, reason: collision with root package name */
    public int f144096c;

    /* renamed from: d, reason: collision with root package name */
    public int f144097d;

    /* renamed from: e, reason: collision with root package name */
    public int f144098e;

    /* renamed from: f, reason: collision with root package name */
    public int f144099f;

    /* renamed from: g, reason: collision with root package name */
    public int f144100g;

    /* renamed from: h, reason: collision with root package name */
    public int f144101h;

    /* renamed from: i, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f144102i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f144103j;

    /* renamed from: k, reason: collision with root package name */
    public View f144104k;

    public PatPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void a(View view, int i16, int i17, FrameLayout.LayoutParams layoutParams, boolean z16, boolean z17, boolean z18) {
        this.f144104k = view;
        if (z18) {
            setAnimationStyle(R.style.f49973yq);
        } else if (i17 == 2) {
            if (z16) {
                setAnimationStyle(R.style.f49972oo);
            } else {
                setAnimationStyle(R.style.f49970nc);
            }
        } else if (z16) {
            setAnimationStyle(R.style.f49971om);
        }
        if (getBackground() == null) {
            setBackgroundDrawable(new ColorDrawable(0));
        }
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = layoutParams.leftMargin;
        layoutParams2.rightMargin = layoutParams.rightMargin;
        layoutParams2.topMargin = layoutParams.topMargin;
        layoutParams2.bottomMargin = layoutParams.bottomMargin;
        contentView.setLayoutParams(layoutParams2);
        int i18 = oj.t().widthPixels;
        int i19 = oj.t().heightPixels;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        setWidth(-2);
        setHeight(-2);
        if (i16 == 0) {
            this.f144097d = a.f(a3.f181960a, R.dimen.f36516cx);
        } else if (i16 == 1) {
            this.f144097d = iArr[0];
        } else if (i16 == 2) {
            this.f144097d = (i18 - iArr[0]) - view.getWidth();
        } else if (i16 == 3) {
            this.f144097d = i18 - iArr[0];
        } else if (i16 == 4) {
            this.f144097d = iArr[0] + view.getWidth();
        }
        if (i17 == 0) {
            this.f144098e = i19;
        } else if (i17 == 1) {
            this.f144098e = iArr[1];
        } else if (i17 == 2) {
            this.f144098e = (i19 - iArr[1]) - view.getHeight();
        } else if (i17 == 3) {
            this.f144098e = (i19 - iArr[1]) + view.getHeight();
        } else if (i17 == 4) {
            this.f144098e = iArr[1] + view.getHeight();
        }
        FrameLayout frameLayout = this.f144094a;
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(this.f144097d, View.MeasureSpec.getMode(Integer.MIN_VALUE)), View.MeasureSpec.makeMeasureSpec(this.f144098e, View.MeasureSpec.getMode(Integer.MIN_VALUE)));
        setWidth(Math.min(frameLayout.getMeasuredWidth(), this.f144097d));
        setHeight(Math.min(frameLayout.getMeasuredHeight(), this.f144098e));
        frameLayout.getMeasuredWidth();
        frameLayout.getMeasuredHeight();
        view.getLocationInWindow(new int[2]);
        this.f144095b = 0;
        this.f144096c = 0;
        if (i16 == 0) {
            this.f144095b = (-(frameLayout.getMeasuredWidth() - view.getWidth())) / 2;
        } else if (i16 == 1) {
            this.f144095b = -frameLayout.getMeasuredWidth();
        } else if (i16 == 2) {
            this.f144095b = view.getWidth();
        } else if (i16 == 4) {
            this.f144095b = view.getWidth() - frameLayout.getMeasuredWidth();
        }
        if (i17 == 0) {
            this.f144096c = (-view.getHeight()) - ((frameLayout.getMeasuredHeight() - view.getHeight()) / 2);
        } else if (i17 == 1) {
            this.f144096c = ((-frameLayout.getMeasuredHeight()) - view.getHeight()) + lk.e(a3.f181960a, R.dimen.f36550dv);
        } else if (i17 == 2) {
            this.f144096c -= lk.e(a3.f181960a, R.dimen.f36550dv);
        } else if (i17 == 3) {
            this.f144096c = -view.getHeight();
        } else if (i17 == 4) {
            this.f144096c = -frameLayout.getMeasuredHeight();
        }
        if (z17) {
            this.f144101h = 0;
            this.f144102i = new l(this, view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f144102i);
        }
        if (isShowing()) {
            update(view, this.f144095b, this.f144096c, getWidth(), getHeight());
        } else {
            showAsDropDown(view, this.f144095b, this.f144096c);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        this.f144101h = 0;
        View view = this.f144104k;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f144102i);
        }
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        return this.f144094a.getChildAt(0);
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f144094a;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    @Override // android.widget.PopupWindow
    public void update() {
        super.update();
    }

    public PatPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f144103j = new int[2];
        FrameLayout frameLayout = new FrameLayout(context);
        this.f144094a = frameLayout;
        super.setContentView(frameLayout);
    }

    public PatPopupWindow(View view) {
        this(view.getContext(), null);
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        this.f144094a = frameLayout;
        super.setContentView(frameLayout);
        setContentView(view);
    }
}
