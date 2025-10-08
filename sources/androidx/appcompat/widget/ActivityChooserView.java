package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final b0 f5200d;

    /* renamed from: e, reason: collision with root package name */
    public final c0 f5201e;

    /* renamed from: f, reason: collision with root package name */
    public final View f5202f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f5203g;

    /* renamed from: h, reason: collision with root package name */
    public final FrameLayout f5204h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f5205i;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f5206m;

    /* renamed from: n, reason: collision with root package name */
    public g4.f f5207n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f5208o;

    /* renamed from: p, reason: collision with root package name */
    public ListPopupWindow f5209p;

    /* renamed from: q, reason: collision with root package name */
    public PopupWindow.OnDismissListener f5210q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5211r;

    /* loaded from: classes9.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: d, reason: collision with root package name */
        public static final int[] f5212d = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            int resourceId;
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5212d);
            setBackgroundDrawable((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : h0.a.a(context, resourceId));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f5208o);
        return true;
    }

    public boolean b() {
        return getListPopupWindow().isShowing();
    }

    public v getDataModel() {
        this.f5200d.getClass();
        return null;
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.f5209p == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext(), null, com.tencent.mm.R.attr.f35158gj);
            this.f5209p = listPopupWindow;
            listPopupWindow.d(this.f5200d);
            ListPopupWindow listPopupWindow2 = this.f5209p;
            listPopupWindow2.f5284u = this;
            listPopupWindow2.D = true;
            listPopupWindow2.E.setFocusable(true);
            ListPopupWindow listPopupWindow3 = this.f5209p;
            c0 c0Var = this.f5201e;
            listPopupWindow3.f5285v = c0Var;
            listPopupWindow3.E.setOnDismissListener(c0Var);
        }
        return this.f5209p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5200d.getClass();
        this.f5211r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5200d.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f5208o);
        }
        if (b()) {
            a();
        }
        this.f5211r = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f5202f.layout(0, 0, i18 - i16, i19 - i17);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f5206m.getVisibility() != 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i17), 1073741824);
        }
        View view = this.f5202f;
        measureChild(view, i16, i17);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(v vVar) {
        b0 b0Var = this.f5200d;
        b0Var.f5378d.f5200d.getClass();
        b0Var.notifyDataSetChanged();
        if (b()) {
            a();
            if (b() || !this.f5211r) {
                return;
            }
            b0Var.getClass();
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    public void setDefaultActionButtonContentDescription(int i16) {
    }

    public void setExpandActivityOverflowButtonContentDescription(int i16) {
        this.f5205i.setContentDescription(getContext().getString(i16));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f5205i.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i16) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f5210q = onDismissListener;
    }

    public void setProvider(g4.f fVar) {
        this.f5207n = fVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        new w(this);
        this.f5208o = new x(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234459e, i16, 0);
        typedArrayObtainStyledAttributes.getInt(1, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.f43979ak, (ViewGroup) this, true);
        c0 c0Var = new c0(this);
        this.f5201e = c0Var;
        View viewFindViewById = findViewById(com.tencent.mm.R.id.f39293hl);
        this.f5202f = viewFindViewById;
        this.f5203g = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(com.tencent.mm.R.id.crk);
        this.f5206m = frameLayout;
        frameLayout.setOnClickListener(c0Var);
        frameLayout.setOnLongClickListener(c0Var);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(com.tencent.mm.R.id.f40852dk5);
        frameLayout2.setOnClickListener(c0Var);
        frameLayout2.setAccessibilityDelegate(new y(this));
        frameLayout2.setOnTouchListener(new z(this, frameLayout2));
        this.f5204h = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(com.tencent.mm.R.id.h88);
        this.f5205i = imageView;
        imageView.setImageDrawable(drawable);
        b0 b0Var = new b0(this);
        this.f5200d = b0Var;
        b0Var.registerDataSetObserver(new a0(this));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(com.tencent.mm.R.dimen.f36786kl));
    }
}
