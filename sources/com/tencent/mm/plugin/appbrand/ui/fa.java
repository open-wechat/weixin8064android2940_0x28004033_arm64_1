package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class fa extends LinearLayout implements s35.k {

    /* renamed from: d, reason: collision with root package name */
    public final ge.n f84483d;

    /* renamed from: e, reason: collision with root package name */
    public final da[] f84484e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f84485f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f84486g;

    /* renamed from: h, reason: collision with root package name */
    public int f84487h;

    public fa(Context context, ge.n nVar) {
        super(context);
        this.f84483d = nVar;
        this.f84485f = new HashMap();
        this.f84486g = new SparseArray();
        this.f84484e = new da[4];
        setClickable(false);
        int i16 = getContext().getResources().getDisplayMetrics().widthPixels;
        int iB = is4.a.b(getContext(), 10);
        int iB2 = is4.a.b(getContext(), 4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((i16 * 3) / 5, -2);
        layoutParams.gravity = 53;
        setLayoutParams(layoutParams);
        a();
        setPadding(iB, iB, iB, iB);
        setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iB2);
        gradientDrawable.setColor(-652403418);
        setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 2);
        TextView textView = new TextView(getContext());
        View view = new View(getContext());
        textView.setTextColor(-1);
        textView.setLayoutParams(layoutParams2);
        textView.setTextSize(1, 14.0f);
        textView.setText(getContext().getString(R.string.f46210ow));
        addView(textView);
        layoutParams3.setMargins(0, is4.a.b(getContext(), 10), 0, 0);
        view.setLayoutParams(layoutParams3);
        view.setBackgroundColor(1728053247);
        addView(view);
        for (int i17 = 0; i17 < 4; i17++) {
            da daVar = new da(this, getContext());
            daVar.setText(getContext().getString(com.tencent.mm.plugin.appbrand.performance.n.f82270a[i17]));
            this.f84484e[i17] = daVar;
            addView(daVar);
        }
        s35.m.b((Activity) getContext()).d(this);
    }

    public final void a() {
        if (getLayoutParams() == null || !(getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = com.tencent.mm.plugin.appbrand.widget.b.a(getContext()) + this.f84487h;
        requestLayout();
    }

    @Override // s35.k
    public void h6(int i16) {
        this.f84487h = i16;
        a();
    }
}
