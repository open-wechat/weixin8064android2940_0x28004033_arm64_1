package com.tencent.mm.plugin.appbrand.widget.actionbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.tencent.mm.R;
import rd1.o;
import rd1.q;
import rd1.v;
import u3.e;
import u3.f;
import u3.j;

/* loaded from: classes8.dex */
public class AppBrandOptionButton extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f85778i = 0;

    /* renamed from: d, reason: collision with root package name */
    public ImageButton f85779d;

    /* renamed from: e, reason: collision with root package name */
    public View f85780e;

    /* renamed from: f, reason: collision with root package name */
    public int f85781f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f85782g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f85783h;

    public AppBrandOptionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85781f = 0;
        this.f85782g = false;
        this.f85783h = false;
        a(context);
    }

    private int getActionBarHeight() {
        return getResources().getDimensionPixelSize(R.dimen.f36436aw);
    }

    public final void a(Context context) {
        ImageButton imageButton = new ImageButton(context);
        this.f85779d = imageButton;
        imageButton.setClickable(false);
        this.f85779d.setBackground(null);
        this.f85779d.setImportantForAccessibility(2);
        addView(this.f85779d, new FrameLayout.LayoutParams(getActionBarHeight(), -1, 17));
        setAccessibilityLabel(getDefaultAccessibilityLabel());
    }

    public void b() {
        View view = this.f85780e;
        if (view == null || !(view instanceof q)) {
            this.f85779d.setVisibility(0);
            if (!this.f85783h) {
                this.f85779d.setAlpha(1.0f);
            }
            this.f85779d.setImageDrawable(getDefaultImageDrawable());
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new o((q) view));
        valueAnimatorOfFloat.addListener(new v(this));
        valueAnimatorOfFloat.start();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ImageButton.class.getName();
    }

    public ImageView getButtonImage() {
        return this.f85779d;
    }

    public View getCustomOptionView() {
        return this.f85780e;
    }

    public String getDefaultAccessibilityLabel() {
        return getContext().getString(R.string.f45996iq);
    }

    public Drawable getDefaultImageDrawable() {
        Context context = getContext();
        Object obj = j.f369215a;
        return e.b(context, R.drawable.bv9);
    }

    public int getStyleColor() {
        return this.f85781f;
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        setPressed(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f85780e != null) {
            this.f85782g = true;
            b();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAccessibilityLabel(String str) {
        ImageButton imageButton = this.f85779d;
        if (imageButton == null || imageButton.getVisibility() != 0) {
            return;
        }
        this.f85779d.setContentDescription(str);
    }

    public void setColor(int i16) {
        this.f85779d.setImageDrawable(getDefaultImageDrawable());
        int i17 = i16 == -16777216 ? R.color.ah_ : R.color.aha;
        Context context = getContext();
        Object obj = j.f369215a;
        this.f85779d.setColorFilter(f.a(context, i17), PorterDuff.Mode.SRC_IN);
        this.f85779d.setBackground(getBackground());
        if (this.f85779d.getBackground() != null) {
            this.f85779d.getBackground().setColorFilter(i16, PorterDuff.Mode.SRC_ATOP);
        }
        View view = this.f85780e;
        if (view != null && (view instanceof q)) {
            ((q) view).setColor(i16);
        }
        this.f85781f = i16;
    }

    public void setIcon(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f85779d.setImageDrawable(new BitmapDrawable(getResources(), bitmap));
        this.f85779d.setVisibility(0);
    }

    public AppBrandOptionButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85781f = 0;
        this.f85782g = false;
        this.f85783h = false;
        a(context);
    }
}
