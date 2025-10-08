package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class mn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ on f138584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn f138585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f138586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f138587g;

    public mn(on onVar, rn rnVar, TextView textView, ImageView imageView) {
        this.f138584d = onVar;
        this.f138585e = rnVar;
        this.f138586f = textView;
        this.f138587g = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        on onVar = this.f138584d;
        if (onVar.getContext().isFinishing() || onVar.getContext().isDestroyed()) {
            return;
        }
        TextView actionOptionTv = this.f138586f;
        kotlin.jvm.internal.o.f(actionOptionTv, "$actionOptionTv");
        rn rnVar = this.f138585e;
        rnVar.getClass();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        rnVar.f138778l = actionOptionTv;
        if (rnVar.getBackground() == null) {
            rnVar.setBackgroundDrawable(new ColorDrawable(0));
        }
        View contentView = rnVar.getContentView();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = layoutParams.leftMargin;
        layoutParams2.rightMargin = layoutParams.rightMargin;
        layoutParams2.topMargin = layoutParams.topMargin;
        layoutParams2.bottomMargin = layoutParams.bottomMargin;
        contentView.setLayoutParams(layoutParams2);
        com.tencent.mm.ui.oj.t();
        int i16 = com.tencent.mm.ui.oj.t().heightPixels;
        int[] iArr = new int[2];
        actionOptionTv.getLocationInWindow(iArr);
        rnVar.setWidth(-2);
        rnVar.setHeight(-2);
        rnVar.f138771e = iArr[0] + actionOptionTv.getWidth();
        rnVar.f138772f = (i16 - iArr[1]) - actionOptionTv.getHeight();
        FrameLayout frameLayout = rnVar.f138768b;
        kotlin.jvm.internal.o.d(frameLayout);
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(rnVar.f138771e, View.MeasureSpec.getMode(Integer.MIN_VALUE)), View.MeasureSpec.makeMeasureSpec(rnVar.f138772f, View.MeasureSpec.getMode(Integer.MIN_VALUE)));
        rnVar.setWidth(Math.min(frameLayout.getMeasuredWidth(), rnVar.f138771e));
        rnVar.setHeight(Math.min(frameLayout.getMeasuredHeight(), rnVar.f138772f));
        frameLayout.getMeasuredWidth();
        frameLayout.getMeasuredHeight();
        actionOptionTv.getLocationInWindow(new int[2]);
        rnVar.f138769c = 0;
        rnVar.f138770d = 0;
        rnVar.f138769c = ((-(frameLayout.getMeasuredWidth() - actionOptionTv.getWidth())) / 2) + (actionOptionTv.getWidth() / 2);
        com.tencent.mm.sdk.platformtools.m2.j(rnVar.f138767a, "[computePosition] x: " + rnVar.f138769c + ",anchor.width: " + actionOptionTv.getWidth() + "\u3001anchor.height: " + actionOptionTv.getHeight() + ", contentWrapView!!.measuredWidth: " + frameLayout.getMeasuredWidth(), null);
        rnVar.f138770d = rnVar.f138770d - com.tencent.mm.ui.lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36464bn);
        rnVar.f138775i = 0;
        rnVar.f138776j = new qn(actionOptionTv, rnVar);
        actionOptionTv.getViewTreeObserver().addOnGlobalLayoutListener(rnVar.f138776j);
        if (rnVar.isShowing()) {
            rnVar.update(actionOptionTv, rnVar.f138769c, rnVar.f138770d, rnVar.getWidth(), rnVar.getHeight());
        } else {
            rnVar.showAsDropDown(actionOptionTv, rnVar.f138769c, rnVar.f138770d);
        }
        actionOptionTv.postDelayed(new ln(onVar, rnVar, actionOptionTv, this.f138587g), 50L);
    }
}
