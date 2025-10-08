package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class AppBrandActionHeaderLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f81279d;

    /* renamed from: e, reason: collision with root package name */
    public HorizontalScrollView f81280e;

    /* renamed from: f, reason: collision with root package name */
    public AppBrandActionSingleHeaderView f81281f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandActionMultipleHeaderView f81282g;

    /* renamed from: h, reason: collision with root package name */
    public AppBrandActionMultipleHeaderView f81283h;

    /* renamed from: i, reason: collision with root package name */
    public AppBrandActionMultipleHeaderView f81284i;

    /* renamed from: m, reason: collision with root package name */
    public AppBrandActionMultipleHeaderView f81285m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f81286n;

    /* renamed from: o, reason: collision with root package name */
    public Context f81287o;

    /* renamed from: p, reason: collision with root package name */
    public int f81288p;

    public AppBrandActionHeaderLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81288p = -1;
        a(context);
    }

    public final void a(Context context) {
        this.f81287o = context;
        View.inflate(context, R.layout.f44227i1, this);
        this.f81279d = (LinearLayout) findViewById(R.id.a29);
        this.f81280e = (HorizontalScrollView) findViewById(R.id.a27);
        this.f81281f = (AppBrandActionSingleHeaderView) findViewById(R.id.a2i);
        this.f81282g = (AppBrandActionMultipleHeaderView) findViewById(R.id.a2c);
        this.f81283h = (AppBrandActionMultipleHeaderView) findViewById(R.id.a2d);
        this.f81284i = (AppBrandActionMultipleHeaderView) findViewById(R.id.a2e);
        this.f81285m = (AppBrandActionMultipleHeaderView) findViewById(R.id.a2f);
        this.f81286n = (TextView) findViewById(R.id.a2_);
        this.f81282g.setVisibility(8);
        this.f81283h.setVisibility(8);
        this.f81284i.setVisibility(8);
        this.f81285m.setVisibility(8);
        this.f81286n.setVisibility(8);
    }

    public TextView getStatusTextView() {
        return this.f81286n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i16 = this.f81288p;
        if (i16 > 0) {
            setForceHeight(i16);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f81288p;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
        if (this.f81288p <= 0 || getMeasuredHeight() <= this.f81288p) {
            return;
        }
        super.setMeasuredDimension(getMeasuredWidth(), this.f81288p);
    }

    public void setActionHeaderStyle(boolean z16) {
        if (z16) {
            this.f81281f.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            this.f81282g.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            this.f81283h.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            this.f81284i.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            this.f81285m.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            this.f81286n.setTextColor(this.f81287o.getResources().getColor(R.color.f36366ab0));
            return;
        }
        this.f81281f.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
        this.f81282g.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
        this.f81283h.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
        this.f81284i.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
        this.f81285m.setTextViewTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
        this.f81286n.setTextColor(this.f81287o.getResources().getColor(R.color.f35565fi));
    }

    @Deprecated
    public void setAppId(String str) {
    }

    public void setForceHeight(int i16) {
        this.f81288p = Math.max(i16, -1);
        if (getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int i17 = this.f81288p;
            if (i17 > 0) {
                viewGroup.setMinimumHeight(i17);
            }
            requestLayout();
        }
    }

    public void setStatusDescription(CharSequence charSequence) {
        this.f81286n.setText(charSequence);
        this.f81286n.setVisibility(0);
        this.f81279d.setVisibility(8);
        this.f81280e.setVisibility(8);
    }

    public AppBrandActionHeaderLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f81288p = -1;
        a(context);
    }
}
