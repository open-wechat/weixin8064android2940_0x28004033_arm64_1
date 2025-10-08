package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import java.util.ArrayList;
import ps0.l;
import uq0.m;
import uq0.n;
import uq0.o;

/* loaded from: classes12.dex */
public class MJSlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {
    public static final /* synthetic */ int N = 0;
    public float A;
    public float B;
    public int C;
    public boolean D;
    public float E;
    public int F;
    public int G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f65296J;
    public boolean K;
    public float L;
    public m M;

    /* renamed from: d, reason: collision with root package name */
    public final Context f65297d;

    /* renamed from: e, reason: collision with root package name */
    public ViewPager f65298e;

    /* renamed from: f, reason: collision with root package name */
    public final n f65299f;

    /* renamed from: g, reason: collision with root package name */
    public int f65300g;

    /* renamed from: h, reason: collision with root package name */
    public float f65301h;

    /* renamed from: i, reason: collision with root package name */
    public int f65302i;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f65303m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f65304n;

    /* renamed from: o, reason: collision with root package name */
    public final GradientDrawable f65305o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f65306p;

    /* renamed from: q, reason: collision with root package name */
    public float f65307q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f65308r;

    /* renamed from: s, reason: collision with root package name */
    public float f65309s;

    /* renamed from: t, reason: collision with root package name */
    public float f65310t;

    /* renamed from: u, reason: collision with root package name */
    public int f65311u;

    /* renamed from: v, reason: collision with root package name */
    public float f65312v;

    /* renamed from: w, reason: collision with root package name */
    public float f65313w;

    /* renamed from: x, reason: collision with root package name */
    public float f65314x;

    /* renamed from: y, reason: collision with root package name */
    public float f65315y;

    /* renamed from: z, reason: collision with root package name */
    public float f65316z;

    public MJSlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        View viewC = c(this.f65300g);
        float left = viewC.getLeft();
        float right = viewC.getRight();
        boolean z16 = this.D;
        Paint paint = this.f65306p;
        n nVar = this.f65299f;
        if (z16) {
            TextView textView = ((o) ((ArrayList) nVar.f374771d).get(this.f65300g)).f374773b;
            paint.setTextSize(this.E);
            this.L = ((right - left) - paint.measureText(textView.getText().toString())) / 2.0f;
        }
        int i16 = this.f65300g;
        if (i16 < this.f65302i - 1) {
            View viewC2 = c(i16 + 1);
            float left2 = viewC2.getLeft();
            float right2 = viewC2.getRight();
            float f16 = this.f65301h;
            left += (left2 - left) * f16;
            right += f16 * (right2 - right);
            if (this.D) {
                TextView textView2 = ((o) ((ArrayList) nVar.f374771d).get(this.f65300g + 1)).f374773b;
                paint.setTextSize(this.E);
                float fMeasureText = ((right2 - left2) - paint.measureText(textView2.getText().toString())) / 2.0f;
                float f17 = this.L;
                this.L = f17 + (this.f65301h * (fMeasureText - f17));
            }
        }
        int i17 = (int) left;
        Rect rect = this.f65303m;
        rect.left = i17;
        int i18 = (int) right;
        rect.right = i18;
        if (this.D) {
            float f18 = this.L;
            rect.left = (int) ((left + f18) - 1.0f);
            rect.right = (int) ((right - f18) - 1.0f);
        }
        Rect rect2 = this.f65304n;
        rect2.left = i17;
        rect2.right = i18;
        if (this.f65313w >= 0.0f) {
            float left3 = viewC.getLeft() + ((viewC.getWidth() - this.f65313w) / 2.0f);
            if (this.f65300g < this.f65302i - 1) {
                left3 += this.f65301h * ((viewC.getWidth() / 2.0f) + (c(r2 + 1).getWidth() / 2.0f));
            }
            int i19 = (int) left3;
            rect.left = i19;
            rect.right = (int) (i19 + this.f65313w);
        }
    }

    public int b(float f16) {
        return (int) ((f16 * this.f65297d.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final View c(int i16) {
        return ((o) ((ArrayList) this.f65299f.f374771d).get(i16)).f374772a;
    }

    public final void d() {
        if (this.f65302i <= 0) {
            return;
        }
        int width = (int) (this.f65301h * c(this.f65300g).getWidth());
        int left = c(this.f65300g).getLeft() + width;
        if (this.f65300g > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            a();
            Rect rect = this.f65304n;
            left = width2 + ((rect.right - rect.left) / 2);
        }
        if (left != this.f65296J) {
            this.f65296J = left;
            scrollTo(left, 0);
        }
    }

    public void e(int i16, boolean z16) throws Resources.NotFoundException {
        if (this.f65300g == -1 && i16 == 0) {
            onPageSelected(i16);
        }
        this.f65300g = i16;
        this.f65298e.setCurrentItem(i16, z16);
        m mVar = this.M;
        if (mVar != null) {
            mVar.a(i16);
        }
    }

    public final void f(int i16) {
        int i17 = 0;
        while (i17 < this.f65302i) {
            boolean z16 = i17 == i16;
            TextView textView = ((o) ((ArrayList) this.f65299f.f374771d).get(i17)).f374773b;
            if (textView != null) {
                textView.setTextColor(z16 ? this.F : this.G);
                if (this.H == 1) {
                    textView.getPaint().setFakeBoldText(z16);
                }
            }
            i17++;
        }
    }

    public final void g() {
        int i16 = 0;
        while (i16 < this.f65302i) {
            TextView textView = ((o) ((ArrayList) this.f65299f.f374771d).get(i16)).f374773b;
            if (textView != null) {
                textView.setTextColor(i16 == this.f65300g ? this.F : this.G);
                textView.setTextSize(0, this.E);
                int i17 = (int) this.f65307q;
                textView.setPadding(i17, 0, i17, 0);
                ((LinearLayout.LayoutParams) c(i16).getLayoutParams()).setMarginStart((int) this.f65310t);
                if (this.I) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i18 = this.H;
                if (i18 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i18 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i16++;
        }
    }

    public int getCurrentTab() {
        return this.f65300g;
    }

    public int getIndicatorColor() {
        return this.f65311u;
    }

    public float getIndicatorCornerRadius() {
        return this.f65314x;
    }

    public float getIndicatorHeight() {
        return this.f65312v;
    }

    public float getIndicatorMarginBottom() {
        return this.B;
    }

    public float getIndicatorMarginLeft() {
        return this.f65315y;
    }

    public float getIndicatorMarginRight() {
        return this.A;
    }

    public float getIndicatorMarginTop() {
        return this.f65316z;
    }

    public float getIndicatorWidth() {
        return this.f65313w;
    }

    public int getTabCount() {
        return this.f65302i;
    }

    public float getTabPadding() {
        return this.f65307q;
    }

    public float getTabWidth() {
        return this.f65309s;
    }

    public int getTextBold() {
        return this.H;
    }

    public int getTextSelectColor() {
        return this.F;
    }

    public float getTextSize() {
        return this.E;
    }

    public int getTextUnselectColor() {
        return this.G;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f65302i <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        a();
        if (this.f65312v > 0.0f) {
            GradientDrawable gradientDrawable = this.f65305o;
            gradientDrawable.setColor(this.f65311u);
            int i16 = this.C;
            Rect rect = this.f65303m;
            if (i16 == 80) {
                int i17 = ((int) this.f65315y) + paddingLeft + rect.left;
                int i18 = height - ((int) this.f65312v);
                float f16 = this.B;
                gradientDrawable.setBounds(i17, i18 - ((int) f16), (paddingLeft + rect.right) - ((int) this.A), height - ((int) f16));
            } else {
                int i19 = ((int) this.f65315y) + paddingLeft + rect.left;
                float f17 = this.f65316z;
                gradientDrawable.setBounds(i19, (int) f17, (paddingLeft + rect.right) - ((int) this.A), ((int) this.f65312v) + ((int) f17));
            }
            gradientDrawable.setCornerRadius(this.f65314x);
            gradientDrawable.draw(canvas);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        this.f65300g = i16;
        this.f65301h = f16;
        d();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        f(i16);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f65300g = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f65300g != 0 && ((ArrayList) this.f65299f.f374771d).size() > 0) {
                f(this.f65300g);
                d();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f65300g);
        return bundle;
    }

    public void setCurrentTab(int i16) throws Resources.NotFoundException {
        this.f65300g = i16;
        this.f65298e.setCurrentItem(i16);
        m mVar = this.M;
        if (mVar != null) {
            mVar.a(i16);
        }
    }

    public void setIndicatorColor(int i16) {
        this.f65311u = i16;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f16) {
        this.f65314x = b(f16);
        invalidate();
    }

    public void setIndicatorGravity(int i16) {
        this.C = i16;
        invalidate();
    }

    public void setIndicatorHeight(float f16) {
        this.f65312v = b(f16);
        invalidate();
    }

    public void setIndicatorWidth(float f16) {
        this.f65313w = b(f16);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z16) {
        this.D = z16;
        invalidate();
    }

    public void setOnTabSelectListener(m mVar) {
        this.M = mVar;
    }

    public void setSnapOnTabClick(boolean z16) {
        this.K = z16;
    }

    public void setTabPadding(float f16) {
        this.f65307q = b(f16);
        g();
    }

    public void setTabSpaceEqual(boolean z16) {
        this.f65308r = z16;
        g();
    }

    public void setTabWidth(float f16) {
        this.f65309s = b(f16);
        g();
    }

    public void setTextAllCaps(boolean z16) {
        this.I = z16;
        g();
    }

    public void setTextBold(int i16) {
        this.H = i16;
        g();
    }

    public void setTextSelectColor(int i16) {
        this.F = i16;
        g();
    }

    public void setTextSize(float f16) {
        this.E = (int) ((f16 * this.f65297d.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        g();
    }

    public void setTextUnselectColor(int i16) {
        this.G = i16;
        g();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f65298e = viewPager;
        viewPager.removeOnPageChangeListener(this);
        this.f65298e.addOnPageChangeListener(this);
        n nVar = this.f65299f;
        nVar.removeAllViews();
        this.f65302i = this.f65298e.getAdapter().getCount();
        for (int i16 = 0; i16 < this.f65302i; i16++) {
            o oVar = new o(this);
            String string = this.f65298e.getAdapter().getPageTitle(i16).toString();
            TextView textView = oVar.f374773b;
            if (textView != null && string != null) {
                textView.setText(string);
            }
            RelativeLayout relativeLayout = oVar.f374772a;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: uq0.l$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    int i17 = MJSlidingTabLayout.N;
                    MJSlidingTabLayout mJSlidingTabLayout = this.f374770d;
                    mJSlidingTabLayout.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJSlidingTabLayout", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", mJSlidingTabLayout, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJSlidingTabLayout", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", mJSlidingTabLayout, array2);
                    int iIndexOfChild = mJSlidingTabLayout.f65299f.indexOfChild(view);
                    if (iIndexOfChild != -1) {
                        if (mJSlidingTabLayout.f65298e.getCurrentItem() != iIndexOfChild) {
                            if (mJSlidingTabLayout.K) {
                                mJSlidingTabLayout.f65298e.setCurrentItem(iIndexOfChild, false);
                            } else {
                                mJSlidingTabLayout.f65298e.setCurrentItem(iIndexOfChild);
                            }
                            m mVar = mJSlidingTabLayout.M;
                            if (mVar != null) {
                                mVar.a(iIndexOfChild);
                            }
                        } else {
                            m mVar2 = mJSlidingTabLayout.M;
                            if (mVar2 != null) {
                                mVar2.b(iIndexOfChild);
                            }
                        }
                    }
                    ie0.a.h(mJSlidingTabLayout, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJSlidingTabLayout", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(mJSlidingTabLayout, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJSlidingTabLayout", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            LinearLayout.LayoutParams layoutParams = this.f65308r ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
            if (this.f65309s > 0.0f) {
                layoutParams = new LinearLayout.LayoutParams((int) this.f65309s, -1);
            }
            ((ArrayList) nVar.f374771d).add(oVar);
            nVar.addView(relativeLayout, i16, layoutParams);
        }
        g();
    }

    public MJSlidingTabLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f65300g = -1;
        this.f65303m = new Rect();
        this.f65304n = new Rect();
        this.f65305o = new GradientDrawable();
        this.f65306p = new Paint(1);
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f65297d = context;
        n nVar = new n(this, context);
        this.f65299f = nVar;
        addView(nVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f330462f);
        this.f65311u = typedArrayObtainStyledAttributes.getColor(3, Color.parseColor("#ffffff"));
        this.f65312v = typedArrayObtainStyledAttributes.getDimension(6, b(2.0f));
        this.f65313w = typedArrayObtainStyledAttributes.getDimension(11, b(-1.0f));
        this.f65314x = typedArrayObtainStyledAttributes.getDimension(4, b(0.0f));
        this.f65315y = typedArrayObtainStyledAttributes.getDimension(8, b(0.0f));
        this.f65316z = typedArrayObtainStyledAttributes.getDimension(10, b(0.0f));
        this.A = typedArrayObtainStyledAttributes.getDimension(9, b(0.0f));
        this.B = typedArrayObtainStyledAttributes.getDimension(7, b(0.0f));
        this.C = typedArrayObtainStyledAttributes.getInt(5, 80);
        this.D = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.E = typedArrayObtainStyledAttributes.getDimension(20, (int) ((14.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.F = typedArrayObtainStyledAttributes.getColor(19, Color.parseColor("#ffffff"));
        this.G = typedArrayObtainStyledAttributes.getColor(21, Color.parseColor("#AAffffff"));
        this.H = typedArrayObtainStyledAttributes.getInt(18, 0);
        this.I = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f65308r = typedArrayObtainStyledAttributes.getBoolean(15, false);
        float dimension = typedArrayObtainStyledAttributes.getDimension(16, b(-1.0f));
        this.f65309s = dimension;
        this.f65307q = typedArrayObtainStyledAttributes.getDimension(14, (this.f65308r || dimension > 0.0f) ? b(0.0f) : b(20.0f));
        this.f65310t = typedArrayObtainStyledAttributes.getDimension(13, b(0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
