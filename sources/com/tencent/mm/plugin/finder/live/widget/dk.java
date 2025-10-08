package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RotateDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;

/* loaded from: classes3.dex */
public final class dk extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final View f111595a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f111596b;

    /* renamed from: c, reason: collision with root package name */
    public long f111597c;

    /* renamed from: d, reason: collision with root package name */
    public View f111598d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f111599e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f111600f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f111601g;

    /* renamed from: h, reason: collision with root package name */
    public int f111602h;

    /* renamed from: i, reason: collision with root package name */
    public int f111603i;

    /* renamed from: j, reason: collision with root package name */
    public xj f111604j;

    /* renamed from: k, reason: collision with root package name */
    public int f111605k;

    /* renamed from: l, reason: collision with root package name */
    public int f111606l;

    /* renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.q2 f111607m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111597c = Database.DictDefaultMatchValue;
        this.f111599e = ak.f111266d;
        this.f111600f = zj.f113802d;
        this.f111601g = yj.f113707d;
        this.f111602h = context.getColor(R.color.f36366ab0);
        this.f111603i = context.getColor(R.color.UN_BW_0_Alpha_0_9);
        this.f111604j = xj.f113636e;
        Object systemService = context.getSystemService("layout_inflater");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.do9, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.r9g);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111595a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.r1i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f111596b = (TextView) viewFindViewById2;
        setBackgroundDrawable(null);
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        update();
    }

    public final oh5.l a(View view, int[] location) {
        int measuredHeight;
        int height;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(location, "location");
        int i16 = this.f111605k + 4;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iA = com.tencent.mm.plugin.appbrand.ui.t5.a(context, i16);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int width = location[0];
        int height2 = location[1];
        int iOrdinal = this.f111604j.ordinal();
        TextView textView = this.f111596b;
        View view2 = this.f111595a;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    Context context2 = view.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(context2, this.f111605k);
                    layoutParams2.f6580p = R.id.r1i;
                    layoutParams2.f6568h = R.id.r1i;
                    view2.setLayoutParams(layoutParams2);
                    view2.setRotation(270.0f);
                    ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams4.f6568h = 0;
                    layoutParams4.f6581q = 0;
                    textView.setLayoutParams(layoutParams4);
                    getContentView().measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    width -= getContentView().getMeasuredWidth();
                    height = view.getHeight() / 2;
                } else if (iOrdinal == 3) {
                    ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
                    if (layoutParams5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                    Context context3 = view.getContext();
                    kotlin.jvm.internal.o.f(context3, "getContext(...)");
                    ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(context3, this.f111605k);
                    layoutParams6.f6581q = 0;
                    layoutParams6.f6568h = R.id.r1i;
                    view2.setLayoutParams(layoutParams6);
                    view2.setRotation(90.0f);
                    ViewGroup.LayoutParams layoutParams7 = textView.getLayoutParams();
                    if (layoutParams7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
                    layoutParams8.f6568h = 0;
                    layoutParams8.f6580p = R.id.r9g;
                    textView.setLayoutParams(layoutParams8);
                    width += view.getWidth();
                    height = view.getHeight() / 2;
                }
                measuredHeight = iA - height;
            } else {
                ViewGroup.LayoutParams layoutParams9 = view2.getLayoutParams();
                if (layoutParams9 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
                Context context4 = view.getContext();
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                layoutParams10.setMarginStart(com.tencent.mm.plugin.appbrand.ui.t5.a(context4, this.f111605k + this.f111606l));
                layoutParams10.f6568h = 0;
                layoutParams10.f6581q = R.id.r1i;
                view2.setLayoutParams(layoutParams10);
                view2.setRotation(180.0f);
                ViewGroup.LayoutParams layoutParams11 = textView.getLayoutParams();
                if (layoutParams11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams11;
                Context context5 = view.getContext();
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                this.f111606l = com.tencent.mm.plugin.appbrand.ui.t5.a(context5, this.f111606l);
                layoutParams12.f6570i = R.id.r9g;
                layoutParams12.f6581q = 0;
                textView.setLayoutParams(layoutParams12);
                width -= (this.f111606l + iA) - (view.getWidth() / 2);
                height2 += view.getHeight();
            }
            return new oh5.l(Integer.valueOf(width), Integer.valueOf(height2));
        }
        ViewGroup.LayoutParams layoutParams13 = view2.getLayoutParams();
        if (layoutParams13 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams14 = (ConstraintLayout.LayoutParams) layoutParams13;
        Context context6 = view.getContext();
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        layoutParams14.setMarginStart(com.tencent.mm.plugin.appbrand.ui.t5.a(context6, this.f111605k + this.f111606l));
        layoutParams14.f6570i = R.id.r1i;
        layoutParams14.f6581q = R.id.r1i;
        view2.setLayoutParams(layoutParams14);
        view2.setRotation(0.0f);
        ViewGroup.LayoutParams layoutParams15 = textView.getLayoutParams();
        if (layoutParams15 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams16 = (ConstraintLayout.LayoutParams) layoutParams15;
        Context context7 = view.getContext();
        kotlin.jvm.internal.o.f(context7, "getContext(...)");
        this.f111606l = com.tencent.mm.plugin.appbrand.ui.t5.a(context7, this.f111606l);
        layoutParams16.f6568h = 0;
        layoutParams16.f6581q = 0;
        textView.setLayoutParams(layoutParams16);
        getContentView().measure(iMakeMeasureSpec, iMakeMeasureSpec);
        width -= (this.f111606l + iA) - (view.getWidth() / 2);
        measuredHeight = getContentView().getMeasuredHeight();
        height2 -= measuredHeight;
        return new oh5.l(Integer.valueOf(width), Integer.valueOf(height2));
    }

    public final dk b() {
        int i16 = this.f111602h;
        TextView textView = this.f111596b;
        Drawable drawable = textView.getResources().getDrawable(R.drawable.f38495v2);
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i16);
        }
        textView.setBackground(gradientDrawable);
        View view = this.f111595a;
        Drawable drawable2 = view.getResources().getDrawable(R.drawable.f38494v1);
        RotateDrawable rotateDrawable = drawable2 instanceof RotateDrawable ? (RotateDrawable) drawable2 : null;
        if (rotateDrawable != null) {
            Drawable drawable3 = rotateDrawable.getDrawable();
            GradientDrawable gradientDrawable2 = drawable3 instanceof GradientDrawable ? (GradientDrawable) drawable3 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(i16);
            }
            view.setBackground(rotateDrawable);
        }
        textView.setTextColor(this.f111603i);
        return this;
    }

    public final dk c(kotlinx.coroutines.x0 scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        View view = this.f111598d;
        if (view == null) {
            return this;
        }
        kotlinx.coroutines.q2 q2Var = this.f111607m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f111607m = kotlinx.coroutines.l.d(scope, null, null, new ck(view, this, null), 3, null);
        return this;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        kotlinx.coroutines.q2 q2Var = this.f111607m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        super.dismiss();
    }
}
