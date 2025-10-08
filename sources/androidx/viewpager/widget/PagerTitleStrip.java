package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.lang.ref.WeakReference;

@j
/* loaded from: classes12.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: u */
    public static final int[] f8089u = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* renamed from: v */
    public static final int[] f8090v = {R.attr.textAllCaps};

    /* renamed from: d */
    public ViewPager f8091d;

    /* renamed from: e */
    public final TextView f8092e;

    /* renamed from: f */
    public final TextView f8093f;

    /* renamed from: g */
    public final TextView f8094g;

    /* renamed from: h */
    public int f8095h;

    /* renamed from: i */
    public float f8096i;

    /* renamed from: m */
    public int f8097m;

    /* renamed from: n */
    public int f8098n;

    /* renamed from: o */
    public boolean f8099o;

    /* renamed from: p */
    public boolean f8100p;

    /* renamed from: q */
    public final d f8101q;

    /* renamed from: r */
    public WeakReference f8102r;

    /* renamed from: s */
    public int f8103s;

    /* renamed from: t */
    public int f8104t;

    public PagerTitleStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f8095h = -1;
        this.f8096i = -1.0f;
        this.f8101q = new d(this);
        TextView textView = new TextView(context);
        this.f8092e = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f8093f = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f8094g = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8089u);
        boolean z16 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f16 = dimensionPixelSize;
            textView.setTextSize(0, f16);
            textView2.setTextSize(0, f16);
            textView3.setTextSize(0, f16);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f8098n = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f8104t = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f8090v);
            z16 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z16) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f8097m = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new e(textView.getContext()));
    }

    public void a(a aVar, a aVar2) {
        d dVar = this.f8101q;
        if (aVar != null) {
            aVar.unregisterDataSetObserver(dVar);
            this.f8102r = null;
        }
        if (aVar2 != null) {
            aVar2.registerDataSetObserver(dVar);
            this.f8102r = new WeakReference(aVar2);
        }
        ViewPager viewPager = this.f8091d;
        if (viewPager != null) {
            this.f8095h = -1;
            this.f8096i = -1.0f;
            b(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    public void b(int i16, a aVar) {
        int count = aVar != null ? aVar.getCount() : 0;
        this.f8099o = true;
        CharSequence pageTitle = null;
        CharSequence pageTitle2 = (i16 < 1 || aVar == null) ? null : aVar.getPageTitle(i16 - 1);
        TextView textView = this.f8092e;
        textView.setText(pageTitle2);
        TextView textView2 = this.f8093f;
        textView2.setText((aVar == null || i16 >= count) ? null : aVar.getPageTitle(i16));
        int i17 = i16 + 1;
        if (i17 < count && aVar != null) {
            pageTitle = aVar.getPageTitle(i17);
        }
        TextView textView3 = this.f8094g;
        textView3.setText(pageTitle);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f8095h = i16;
        if (!this.f8100p) {
            c(i16, this.f8096i, false);
        }
        this.f8099o = false;
    }

    public void c(int i16, float f16, boolean z16) {
        int i17;
        int i18;
        int i19;
        int i26;
        if (i16 != this.f8095h) {
            b(i16, this.f8091d.getAdapter());
        } else if (!z16 && f16 == this.f8096i) {
            return;
        }
        this.f8100p = true;
        TextView textView = this.f8092e;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.f8093f;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.f8094g;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i27 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i28 = paddingRight + i27;
        int i29 = (width - (paddingLeft + i27)) - i28;
        float f17 = f16 + 0.5f;
        if (f17 > 1.0f) {
            f17 -= 1.0f;
        }
        int i36 = ((width - i28) - ((int) (i29 * f17))) - i27;
        int i37 = measuredWidth2 + i36;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i38 = iMax - baseline;
        int i39 = iMax - baseline2;
        int i46 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i38, i39 + textView2.getMeasuredHeight()), i46 + textView3.getMeasuredHeight());
        int i47 = this.f8098n & 112;
        if (i47 == 16) {
            i17 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else {
            if (i47 != 80) {
                i18 = i38 + paddingTop;
                i19 = i39 + paddingTop;
                i26 = paddingTop + i46;
                textView2.layout(i36, i19, i37, textView2.getMeasuredHeight() + i19);
                int iMin = Math.min(paddingLeft, (i36 - this.f8097m) - measuredWidth);
                textView.layout(iMin, i18, measuredWidth + iMin, textView.getMeasuredHeight() + i18);
                int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i37 + this.f8097m);
                textView3.layout(iMax3, i26, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i26);
                this.f8096i = f16;
                this.f8100p = false;
            }
            i17 = (height - paddingBottom) - iMax2;
        }
        i18 = i38 + i17;
        i19 = i39 + i17;
        i26 = i17 + i46;
        textView2.layout(i36, i19, i37, textView2.getMeasuredHeight() + i19);
        int iMin2 = Math.min(paddingLeft, (i36 - this.f8097m) - measuredWidth);
        textView.layout(iMin2, i18, measuredWidth + iMin2, textView.getMeasuredHeight() + i18);
        int iMax32 = Math.max((width - paddingRight) - measuredWidth3, i37 + this.f8097m);
        textView3.layout(iMax32, i26, iMax32 + measuredWidth3, textView3.getMeasuredHeight() + i26);
        this.f8096i = f16;
        this.f8100p = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f8097m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        a adapter = viewPager.getAdapter();
        d dVar = this.f8101q;
        viewPager.setInternalPageChangeListener(dVar);
        viewPager.addOnAdapterChangeListener(dVar);
        this.f8091d = viewPager;
        WeakReference weakReference = this.f8102r;
        a(weakReference != null ? (a) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f8091d;
        if (viewPager != null) {
            a(viewPager.getAdapter(), null);
            this.f8091d.setInternalPageChangeListener(null);
            this.f8091d.removeOnAdapterChangeListener(this.f8101q);
            this.f8091d = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (this.f8091d != null) {
            float f16 = this.f8096i;
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            c(this.f8095h, f16, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iMax;
        if (View.MeasureSpec.getMode(i16) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i17, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i16);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i16, (int) (size * 0.2f), -2);
        this.f8092e.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.f8093f;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.f8094g.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i17) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i17);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i17, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f8099o) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i16) {
        this.f8098n = i16;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f16) {
        int i16 = ((int) (f16 * 255.0f)) & 255;
        this.f8103s = i16;
        int i17 = (i16 << 24) | (this.f8104t & 16777215);
        this.f8092e.setTextColor(i17);
        this.f8094g.setTextColor(i17);
    }

    public void setTextColor(int i16) {
        this.f8104t = i16;
        this.f8093f.setTextColor(i16);
        int i17 = (this.f8103s << 24) | (this.f8104t & 16777215);
        this.f8092e.setTextColor(i17);
        this.f8094g.setTextColor(i17);
    }

    public void setTextSpacing(int i16) {
        this.f8097m = i16;
        requestLayout();
    }
}
