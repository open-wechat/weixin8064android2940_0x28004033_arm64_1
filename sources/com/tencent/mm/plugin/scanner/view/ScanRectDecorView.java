package com.tencent.mm.plugin.scanner.view;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class ScanRectDecorView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public ValueAnimator f150542d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f150543e;

    /* renamed from: f, reason: collision with root package name */
    public RectView f150544f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f150545g;

    /* renamed from: h, reason: collision with root package name */
    public int f150546h;

    /* renamed from: i, reason: collision with root package name */
    public int f150547i;

    /* renamed from: m, reason: collision with root package name */
    public float f150548m;

    public ScanRectDecorView(Context context) {
        super(context);
        this.f150548m = 0.0f;
        a();
    }

    public final void a() {
        this.f150546h = getContext().getResources().getDimensionPixelSize(R.dimen.a99);
        this.f150547i = getContext().getResources().getDimensionPixelSize(R.dimen.a98);
        RectView rectView = new RectView(getContext());
        this.f150544f = rectView;
        addView(rectView, new FrameLayout.LayoutParams(-1, -1));
        b();
        setWillNotDraw(false);
        ImageView imageView = new ImageView(getContext());
        this.f150543e = imageView;
        addView(imageView, new FrameLayout.LayoutParams(this.f150546h, -2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f150543e.getLayoutParams();
        layoutParams.gravity = 1;
        this.f150543e.setLayoutParams(layoutParams);
        this.f150543e.setBackgroundResource(R.drawable.cdk);
        this.f150543e.setVisibility(8);
        this.f150548m = 0.15384616f;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1300L);
        this.f150542d = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f150542d.addListener(new u0(this));
        this.f150542d.addUpdateListener(new v0(this));
        this.f150542d.setRepeatMode(1);
        this.f150542d.setRepeatCount(-1);
    }

    public final void b() {
        Point point = new Point();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getSize(point);
        int i16 = (point.x / 2) - (this.f150546h / 2);
        int i17 = (point.y / 2) - (this.f150547i / 2);
        Rect rect = new Rect(i16, i17, this.f150546h + i16, this.f150547i + i17);
        this.f150545g = rect;
        this.f150544f.setRect(rect);
    }

    public void c(int i16, int i17) {
        this.f150546h = i16;
        this.f150547i = i17;
        b();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f150543e.getLayoutParams();
        layoutParams.width = i16;
        this.f150543e.setLayoutParams(layoutParams);
    }

    public Rect getDecorRect() {
        return this.f150545g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f150542d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setDecorRect(Rect rect) {
        if (rect != null) {
            this.f150546h = rect.width();
            this.f150547i = rect.height();
            this.f150545g = new Rect(rect);
        }
        this.f150544f.setRect(this.f150545g);
        this.f150544f.postInvalidate();
    }

    public ScanRectDecorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150548m = 0.0f;
        a();
    }

    public ScanRectDecorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150548m = 0.0f;
        a();
    }
}
