package com.tencent.mm.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.n1;
import s65.o1;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u00a2\u0006\u0004\b.\u0010/B!\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u00100\u001a\u00020\u0007\u00a2\u0006\u0004\b.\u00101J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016R\"\u0010\u0019\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010)\u001a\u0004\u0018\u00010\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/view/MediaBannerIndicator;", "Landroid/widget/LinearLayout;", "Ls65/o1;", "", "isShow", "Loh5/f0;", "setShowOnlyOneIndicator", "", "value", "setCount", "getCount", "setCurrentIndex", "getCurrentIndex", "Landroid/view/View;", "getView", "Ls65/n1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSelectedPageListener", "getOnSelectedPageListener", "d", "I", "getIndicatorWidth", "()I", "setIndicatorWidth", "(I)V", "indicatorWidth", "e", "getIndicatorMargin", "setIndicatorMargin", "indicatorMargin", "Landroid/graphics/drawable/Drawable;", "f", "Landroid/graphics/drawable/Drawable;", "getSelectDrawable", "()Landroid/graphics/drawable/Drawable;", "setSelectDrawable", "(Landroid/graphics/drawable/Drawable;)V", "selectDrawable", "g", "getUnSelectDrawable", "setUnSelectDrawable", "unSelectDrawable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class MediaBannerIndicator extends LinearLayout implements o1 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int indicatorWidth;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int indicatorMargin;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Drawable selectDrawable;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Drawable unSelectDrawable;

    /* renamed from: h, reason: collision with root package name */
    public boolean f200048h;

    /* renamed from: i, reason: collision with root package name */
    public int f200049i;

    /* renamed from: m, reason: collision with root package name */
    public int f200050m;

    /* renamed from: n, reason: collision with root package name */
    public n1 f200051n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBannerIndicator(Context context) {
        super(context);
        o.g(context, "context");
        this.indicatorWidth = (int) getResources().getDimension(R.dimen.a2u);
        this.indicatorMargin = (int) getResources().getDimension(R.dimen.f36462bl);
        this.selectDrawable = getContext().getDrawable(R.drawable.ayt);
        this.unSelectDrawable = getContext().getDrawable(R.drawable.afl);
        setOrientation(0);
        setGravity(17);
    }

    private final void a(AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, hh0.a.f261593w, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setIndicatorMargin((int) typedArrayObtainStyledAttributes.getDimension(0, getResources().getDimension(R.dimen.f36462bl)));
        setIndicatorWidth((int) typedArrayObtainStyledAttributes.getDimension(3, getResources().getDimension(R.dimen.a2u)));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            setSelectDrawable(typedArrayObtainStyledAttributes.getDrawable(1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setUnSelectDrawable(typedArrayObtainStyledAttributes.getDrawable(2));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // s65.o1
    /* renamed from: getCount, reason: from getter */
    public int getF200049i() {
        return this.f200049i;
    }

    /* renamed from: getCurrentIndex, reason: from getter */
    public int getF200050m() {
        return this.f200050m;
    }

    public int getIndicatorMargin() {
        return this.indicatorMargin;
    }

    public int getIndicatorWidth() {
        return this.indicatorWidth;
    }

    /* renamed from: getOnSelectedPageListener, reason: from getter */
    public n1 getF200051n() {
        return this.f200051n;
    }

    public Drawable getSelectDrawable() {
        return this.selectDrawable;
    }

    public Drawable getUnSelectDrawable() {
        return this.unSelectDrawable;
    }

    @Override // s65.o1
    public View getView() {
        return this;
    }

    @Override // s65.o1
    public void setCount(int i16) {
        removeAllViews();
        this.f200049i = i16;
        if (i16 <= 1 && (i16 <= 0 || !this.f200048h)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f200050m = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (this.f200050m == i17) {
                imageView.setImageDrawable(getSelectDrawable());
            } else {
                imageView.setImageDrawable(getUnSelectDrawable());
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getIndicatorWidth(), getIndicatorWidth());
            layoutParams.leftMargin = getIndicatorMargin();
            layoutParams.rightMargin = getIndicatorMargin();
            layoutParams.gravity = 17;
            addView(imageView, layoutParams);
        }
    }

    @Override // s65.o1
    public void setCurrentIndex(int i16) {
        View childAt = getChildAt(this.f200050m);
        ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
        if (imageView != null) {
            imageView.setImageDrawable(getUnSelectDrawable());
            View childAt2 = getChildAt(i16);
            ImageView imageView2 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
            if (imageView2 != null) {
                imageView2.setImageDrawable(getSelectDrawable());
            }
        }
        this.f200050m = i16;
    }

    public void setIndicatorMargin(int i16) {
        this.indicatorMargin = i16;
    }

    public void setIndicatorWidth(int i16) {
        this.indicatorWidth = i16;
    }

    @Override // s65.o1
    public void setOnSelectedPageListener(n1 listener) {
        o.g(listener, "listener");
        this.f200051n = listener;
    }

    public void setSelectDrawable(Drawable drawable) {
        this.selectDrawable = drawable;
    }

    @Override // s65.o1
    public void setShowOnlyOneIndicator(boolean z16) {
        this.f200048h = z16;
    }

    public void setUnSelectDrawable(Drawable drawable) {
        this.unSelectDrawable = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBannerIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.indicatorWidth = (int) getResources().getDimension(R.dimen.a2u);
        this.indicatorMargin = (int) getResources().getDimension(R.dimen.f36462bl);
        this.selectDrawable = getContext().getDrawable(R.drawable.ayt);
        this.unSelectDrawable = getContext().getDrawable(R.drawable.afl);
        setOrientation(0);
        setGravity(17);
        a(attrs, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBannerIndicator(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.indicatorWidth = (int) getResources().getDimension(R.dimen.a2u);
        this.indicatorMargin = (int) getResources().getDimension(R.dimen.f36462bl);
        this.selectDrawable = getContext().getDrawable(R.drawable.ayt);
        this.unSelectDrawable = getContext().getDrawable(R.drawable.afl);
        setOrientation(0);
        setGravity(17);
        a(attrs, i16);
    }
}
