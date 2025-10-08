package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import androidx.viewpager.widget.j;
import com.tencent.mm.R;
import ea.b;
import ea.c;
import ea.h;
import ea.i;
import ea.k;
import ea.l;
import f4.e;
import f4.f;
import f4.g;
import g4.a1;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import v9.d0;
import v9.e0;

@j
/* loaded from: classes12.dex */
public class TabLayout extends HorizontalScrollView {
    public static final e V = new g(16);
    public final int A;
    public final int B;
    public int C;
    public final int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public c f26171J;
    public final ArrayList K;
    public c L;
    public ValueAnimator M;
    public ViewPager N;
    public a P;
    public DataSetObserver Q;
    public ea.j R;
    public b S;
    public boolean T;
    public final e U;

    /* renamed from: d */
    public final ArrayList f26172d;

    /* renamed from: e */
    public i f26173e;

    /* renamed from: f */
    public final RectF f26174f;

    /* renamed from: g */
    public final h f26175g;

    /* renamed from: h */
    public final int f26176h;

    /* renamed from: i */
    public final int f26177i;

    /* renamed from: m */
    public final int f26178m;

    /* renamed from: n */
    public final int f26179n;

    /* renamed from: o */
    public final int f26180o;

    /* renamed from: p */
    public ColorStateList f26181p;

    /* renamed from: q */
    public ColorStateList f26182q;

    /* renamed from: r */
    public ColorStateList f26183r;

    /* renamed from: s */
    public Drawable f26184s;

    /* renamed from: t */
    public final PorterDuff.Mode f26185t;

    /* renamed from: u */
    public final float f26186u;

    /* renamed from: v */
    public final float f26187v;

    /* renamed from: w */
    public final int f26188w;

    /* renamed from: x */
    public int f26189x;

    /* renamed from: y */
    public final int f26190y;

    /* renamed from: z */
    public final int f26191z;

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.jr);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f26172d;
        int size = arrayList.size();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (i16 < size) {
                i iVar = (i) arrayList.get(i16);
                if (iVar != null && iVar.f219936b != null && !TextUtils.isEmpty(iVar.f219937c)) {
                    z16 = true;
                    break;
                }
                i16++;
            } else {
                break;
            }
        }
        return (!z16 || this.G) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i16 = this.f26190y;
        if (i16 != -1) {
            return i16;
        }
        if (this.F == 0) {
            return this.A;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f26175g.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i16) {
        h hVar = this.f26175g;
        int childCount = hVar.getChildCount();
        if (i16 < childCount) {
            int i17 = 0;
            while (i17 < childCount) {
                View childAt = hVar.getChildAt(i17);
                boolean z16 = true;
                childAt.setSelected(i17 == i16);
                if (i17 != i16) {
                    z16 = false;
                }
                childAt.setActivated(z16);
                i17++;
            }
        }
    }

    public void a(c cVar) {
        ArrayList arrayList = this.K;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        e(view);
    }

    public void b(i iVar) {
        d(iVar, this.f26172d.isEmpty());
    }

    public void c(i iVar, int i16, boolean z16) {
        if (iVar.f219941g != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        iVar.f219939e = i16;
        ArrayList arrayList = this.f26172d;
        arrayList.add(i16, iVar);
        int size = arrayList.size();
        while (true) {
            i16++;
            if (i16 >= size) {
                break;
            } else {
                ((i) arrayList.get(i16)).f219939e = i16;
            }
        }
        k kVar = iVar.f219942h;
        int i17 = iVar.f219939e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.F == 1 && this.C == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f26175g.addView(kVar, i17, layoutParams);
        if (z16) {
            iVar.b();
        }
    }

    public void d(i iVar, boolean z16) {
        c(iVar, this.f26172d.size(), z16);
    }

    public final void e(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        i iVarL = l();
        CharSequence charSequence = tabItem.f26168d;
        if (charSequence != null) {
            iVarL.f(charSequence);
        }
        Drawable drawable = tabItem.f26169e;
        if (drawable != null) {
            iVarL.f219936b = drawable;
            iVarL.g();
        }
        int i16 = tabItem.f26170f;
        if (i16 != 0) {
            iVarL.d(i16);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            iVarL.c(tabItem.getContentDescription());
        }
        b(iVarL);
    }

    public final void f(int i16) {
        if (i16 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.c(this)) {
                h hVar = this.f26175g;
                int childCount = hVar.getChildCount();
                boolean z16 = false;
                int i17 = 0;
                while (true) {
                    if (i17 >= childCount) {
                        break;
                    }
                    if (hVar.getChildAt(i17).getWidth() <= 0) {
                        z16 = true;
                        break;
                    }
                    i17++;
                }
                if (!z16) {
                    int scrollX = getScrollX();
                    int iH = h(i16, 0.0f);
                    if (scrollX != iH) {
                        j();
                        this.M.setIntValues(scrollX, iH);
                        this.M.start();
                    }
                    hVar.a(i16, this.D);
                    return;
                }
            }
        }
        s(i16, 0.0f, true, true);
    }

    public final void g() {
        int iMax = this.F == 0 ? Math.max(0, this.B - this.f26176h) : 0;
        WeakHashMap weakHashMap = o1.f235921a;
        h hVar = this.f26175g;
        y0.k(hVar, iMax, 0, 0, 0);
        int i16 = this.F;
        if (i16 == 0) {
            hVar.setGravity(8388611);
        } else if (i16 == 1) {
            hVar.setGravity(1);
        }
        v(true);
    }

    public int getSelectedTabPosition() {
        i iVar = this.f26173e;
        if (iVar != null) {
            return iVar.f219939e;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f26172d.size();
    }

    public int getTabGravity() {
        return this.C;
    }

    public ColorStateList getTabIconTint() {
        return this.f26182q;
    }

    public int getTabIndicatorGravity() {
        return this.E;
    }

    public int getTabMaxWidth() {
        return this.f26189x;
    }

    public int getTabMode() {
        return this.F;
    }

    public ColorStateList getTabRippleColor() {
        return this.f26183r;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f26184s;
    }

    public ColorStateList getTabTextColors() {
        return this.f26181p;
    }

    public final int h(int i16, float f16) {
        if (this.F != 0) {
            return 0;
        }
        h hVar = this.f26175g;
        View childAt = hVar.getChildAt(i16);
        int i17 = i16 + 1;
        View childAt2 = i17 < hVar.getChildCount() ? hVar.getChildAt(i17) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i18 = (int) ((width + width2) * 0.5f * f16);
        WeakHashMap weakHashMap = o1.f235921a;
        return y0.d(this) == 0 ? left + i18 : left - i18;
    }

    public int i(int i16) {
        return Math.round(getResources().getDisplayMetrics().density * i16);
    }

    public final void j() {
        if (this.M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.M = valueAnimator;
            valueAnimator.setInterpolator(m9.a.f303589b);
            this.M.setDuration(this.D);
            this.M.addUpdateListener(new ea.a(this));
        }
    }

    public i k(int i16) {
        if (i16 < 0 || i16 >= getTabCount()) {
            return null;
        }
        return (i) this.f26172d.get(i16);
    }

    public i l() {
        i iVar = (i) ((g) V).a();
        if (iVar == null) {
            iVar = new i();
        }
        iVar.f219941g = this;
        e eVar = this.U;
        k kVar = eVar != null ? (k) ((f) eVar).a() : null;
        if (kVar == null) {
            kVar = new k(this, getContext());
        }
        if (iVar != kVar.f219947d) {
            kVar.f219947d = iVar;
            kVar.a();
        }
        kVar.setFocusable(true);
        kVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(iVar.f219938d)) {
            kVar.setContentDescription(iVar.f219937c);
        } else {
            kVar.setContentDescription(iVar.f219938d);
        }
        iVar.f219942h = kVar;
        return iVar;
    }

    public void m() {
        int currentItem;
        n();
        a aVar = this.P;
        if (aVar != null) {
            int count = aVar.getCount();
            for (int i16 = 0; i16 < count; i16++) {
                i iVarL = l();
                iVarL.f(this.P.getPageTitle(i16));
                d(iVarL, false);
            }
            ViewPager viewPager = this.N;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            q(k(currentItem), true);
        }
    }

    public void n() {
        for (int childCount = this.f26175g.getChildCount() - 1; childCount >= 0; childCount--) {
            p(childCount);
        }
        Iterator it = this.f26172d.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            it.remove();
            iVar.f219941g = null;
            iVar.f219942h = null;
            iVar.f219935a = null;
            iVar.f219936b = null;
            iVar.f219937c = null;
            iVar.f219938d = null;
            iVar.f219939e = -1;
            iVar.f219940f = null;
            ((g) V).b(iVar);
        }
        this.f26173e = null;
    }

    public void o(int i16) {
        i iVar = this.f26173e;
        int i17 = iVar != null ? iVar.f219939e : 0;
        p(i16);
        ArrayList arrayList = this.f26172d;
        i iVar2 = (i) arrayList.remove(i16);
        if (iVar2 != null) {
            iVar2.f219941g = null;
            iVar2.f219942h = null;
            iVar2.f219935a = null;
            iVar2.f219936b = null;
            iVar2.f219937c = null;
            iVar2.f219938d = null;
            iVar2.f219939e = -1;
            iVar2.f219940f = null;
            ((g) V).b(iVar2);
        }
        int size = arrayList.size();
        for (int i18 = i16; i18 < size; i18++) {
            ((i) arrayList.get(i18)).f219939e = i18;
        }
        if (i17 == i16) {
            q(arrayList.isEmpty() ? null : (i) arrayList.get(Math.max(0, i16 - 1)), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.N == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                u((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.T) {
            setupWithViewPager(null);
            this.T = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        k kVar;
        Drawable drawable;
        int i16 = 0;
        while (true) {
            h hVar = this.f26175g;
            if (i16 >= hVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = hVar.getChildAt(i16);
            if ((childAt instanceof k) && (drawable = (kVar = (k) childAt).f219953m) != null) {
                drawable.setBounds(kVar.getLeft(), kVar.getTop(), kVar.getRight(), kVar.getBottom());
                kVar.f219953m.draw(canvas);
            }
            i16++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0075  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.getDefaultHeight()
            int r0 = r5.i(r0)
            int r1 = r5.getPaddingTop()
            int r0 = r0 + r1
            int r1 = r5.getPaddingBottom()
            int r0 = r0 + r1
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 == r2) goto L24
            if (r1 == 0) goto L1f
            goto L30
        L1f:
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L30
        L24:
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            int r7 = java.lang.Math.min(r0, r7)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r3)
        L30:
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            if (r1 == 0) goto L49
            int r1 = r5.f26191z
            if (r1 <= 0) goto L3f
            goto L47
        L3f:
            r1 = 56
            int r1 = r5.i(r1)
            int r1 = r0 - r1
        L47:
            r5.f26189x = r1
        L49:
            super.onMeasure(r6, r7)
            int r6 = r5.getChildCount()
            r0 = 1
            if (r6 != r0) goto L97
            r6 = 0
            android.view.View r1 = r5.getChildAt(r6)
            int r2 = r5.F
            if (r2 == 0) goto L6a
            if (r2 == r0) goto L5f
            goto L77
        L5f:
            int r2 = r1.getMeasuredWidth()
            int r4 = r5.getMeasuredWidth()
            if (r2 == r4) goto L75
            goto L76
        L6a:
            int r2 = r1.getMeasuredWidth()
            int r4 = r5.getMeasuredWidth()
            if (r2 >= r4) goto L75
            goto L76
        L75:
            r0 = r6
        L76:
            r6 = r0
        L77:
            if (r6 == 0) goto L97
            int r6 = r5.getPaddingTop()
            int r0 = r5.getPaddingBottom()
            int r6 = r6 + r0
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            int r0 = r0.height
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r7, r6, r0)
            int r7 = r5.getMeasuredWidth()
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r3)
            r1.measure(r7, r6)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    public final void p(int i16) {
        h hVar = this.f26175g;
        k kVar = (k) hVar.getChildAt(i16);
        hVar.removeViewAt(i16);
        if (kVar != null) {
            if (kVar.f219947d != null) {
                kVar.f219947d = null;
                kVar.a();
            }
            kVar.setSelected(false);
            ((f) this.U).b(kVar);
        }
        requestLayout();
    }

    public void q(i iVar, boolean z16) {
        i iVar2 = this.f26173e;
        ArrayList arrayList = this.K;
        if (iVar2 == iVar) {
            if (iVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((c) arrayList.get(size)).W1(iVar);
                }
                f(iVar.f219939e);
                return;
            }
            return;
        }
        int i16 = iVar != null ? iVar.f219939e : -1;
        if (z16) {
            if ((iVar2 == null || iVar2.f219939e == -1) && i16 != -1) {
                s(i16, 0.0f, true, true);
            } else {
                f(i16);
            }
            if (i16 != -1) {
                setSelectedTabView(i16);
            }
        }
        this.f26173e = iVar;
        if (iVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((c) arrayList.get(size2)).m2(iVar2);
            }
        }
        if (iVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((c) arrayList.get(size3)).j1(iVar);
            }
        }
    }

    public void r(a aVar, boolean z16) {
        DataSetObserver dataSetObserver;
        a aVar2 = this.P;
        if (aVar2 != null && (dataSetObserver = this.Q) != null) {
            aVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.P = aVar;
        if (z16 && aVar != null) {
            if (this.Q == null) {
                this.Q = new ea.e(this);
            }
            aVar.registerDataSetObserver(this.Q);
        }
        m();
    }

    public void s(int i16, float f16, boolean z16, boolean z17) {
        int iRound = Math.round(i16 + f16);
        if (iRound >= 0) {
            h hVar = this.f26175g;
            if (iRound >= hVar.getChildCount()) {
                return;
            }
            if (z17) {
                ValueAnimator valueAnimator = hVar.f219933n;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    hVar.f219933n.cancel();
                }
                hVar.f219929g = i16;
                hVar.f219930h = f16;
                hVar.c();
            }
            ValueAnimator valueAnimator2 = this.M;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.M.cancel();
            }
            scrollTo(h(i16, f16), 0);
            if (z16) {
                setSelectedTabView(iRound);
            }
        }
    }

    public void setInlineLabel(boolean z16) {
        if (this.G == z16) {
            return;
        }
        this.G = z16;
        int i16 = 0;
        while (true) {
            h hVar = this.f26175g;
            if (i16 >= hVar.getChildCount()) {
                g();
                return;
            }
            View childAt = hVar.getChildAt(i16);
            if (childAt instanceof k) {
                k kVar = (k) childAt;
                kVar.setOrientation(!kVar.f219955o.G ? 1 : 0);
                TextView textView = kVar.f219951h;
                if (textView == null && kVar.f219952i == null) {
                    kVar.c(kVar.f219948e, kVar.f219949f);
                } else {
                    kVar.c(textView, kVar.f219952i);
                }
            }
            i16++;
        }
    }

    public void setInlineLabelResource(int i16) {
        setInlineLabel(getResources().getBoolean(i16));
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.f26171J;
        if (cVar2 != null) {
            this.K.remove(cVar2);
        }
        this.f26171J = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        j();
        this.M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f26184s != drawable) {
            this.f26184s = drawable;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this.f26175g);
        }
    }

    public void setSelectedTabIndicatorColor(int i16) {
        h hVar = this.f26175g;
        Paint paint = hVar.f219927e;
        if (paint.getColor() != i16) {
            paint.setColor(i16);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(hVar);
        }
    }

    public void setSelectedTabIndicatorGravity(int i16) {
        if (this.E != i16) {
            this.E = i16;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this.f26175g);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i16) {
        h hVar = this.f26175g;
        if (hVar.f219926d != i16) {
            hVar.f219926d = i16;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(hVar);
        }
    }

    public void setTabGravity(int i16) {
        if (this.C != i16) {
            this.C = i16;
            g();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f26182q != colorStateList) {
            this.f26182q = colorStateList;
            ArrayList arrayList = this.f26172d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((i) arrayList.get(i16)).g();
            }
        }
    }

    public void setTabIconTintResource(int i16) {
        Context context = getContext();
        Object obj = h0.a.f257187a;
        setTabIconTint(context.getColorStateList(i16));
    }

    public void setTabIndicatorFullWidth(boolean z16) {
        this.H = z16;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this.f26175g);
    }

    public void setTabMode(int i16) {
        if (i16 != this.F) {
            this.F = i16;
            g();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f26183r == colorStateList) {
            return;
        }
        this.f26183r = colorStateList;
        int i16 = 0;
        while (true) {
            h hVar = this.f26175g;
            if (i16 >= hVar.getChildCount()) {
                return;
            }
            View childAt = hVar.getChildAt(i16);
            if (childAt instanceof k) {
                Context context = getContext();
                int i17 = k.f219946p;
                ((k) childAt).b(context);
            }
            i16++;
        }
    }

    public void setTabRippleColorResource(int i16) {
        Context context = getContext();
        Object obj = h0.a.f257187a;
        setTabRippleColor(context.getColorStateList(i16));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f26181p != colorStateList) {
            this.f26181p = colorStateList;
            ArrayList arrayList = this.f26172d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((i) arrayList.get(i16)).g();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a aVar) {
        r(aVar, false);
    }

    public void setUnboundedRipple(boolean z16) {
        if (this.I == z16) {
            return;
        }
        this.I = z16;
        int i16 = 0;
        while (true) {
            h hVar = this.f26175g;
            if (i16 >= hVar.getChildCount()) {
                return;
            }
            View childAt = hVar.getChildAt(i16);
            if (childAt instanceof k) {
                Context context = getContext();
                int i17 = k.f219946p;
                ((k) childAt).b(context);
            }
            i16++;
        }
    }

    public void setUnboundedRippleResource(int i16) {
        setUnboundedRipple(getResources().getBoolean(i16));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        u(viewPager, true, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public void t(int i16, int i17) {
        setTabTextColors(new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i17, i16}));
    }

    public final void u(ViewPager viewPager, boolean z16, boolean z17) {
        ViewPager viewPager2 = this.N;
        if (viewPager2 != null) {
            ea.j jVar = this.R;
            if (jVar != null) {
                viewPager2.removeOnPageChangeListener(jVar);
            }
            b bVar = this.S;
            if (bVar != null) {
                this.N.removeOnAdapterChangeListener(bVar);
            }
        }
        c cVar = this.L;
        if (cVar != null) {
            this.K.remove(cVar);
            this.L = null;
        }
        if (viewPager != null) {
            this.N = viewPager;
            if (this.R == null) {
                this.R = new ea.j(this);
            }
            ea.j jVar2 = this.R;
            jVar2.f219945f = 0;
            jVar2.f219944e = 0;
            viewPager.addOnPageChangeListener(jVar2);
            l lVar = new l(viewPager);
            this.L = lVar;
            a(lVar);
            a adapter = viewPager.getAdapter();
            if (adapter != null) {
                r(adapter, z16);
            }
            if (this.S == null) {
                this.S = new b(this);
            }
            b bVar2 = this.S;
            bVar2.f219916d = z16;
            viewPager.addOnAdapterChangeListener(bVar2);
            s(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.N = null;
            r(null, false);
        }
        this.T = z17;
    }

    public void v(boolean z16) {
        int i16 = 0;
        while (true) {
            h hVar = this.f26175g;
            if (i16 >= hVar.getChildCount()) {
                return;
            }
            View childAt = hVar.getChildAt(i16);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.F == 1 && this.C == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z16) {
                childAt.requestLayout();
            }
            i16++;
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f26172d = new ArrayList();
        this.f26174f = new RectF();
        this.f26189x = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.U = new f(12);
        setHorizontalScrollBarEnabled(false);
        h hVar = new h(this, context);
        this.f26175g = hVar;
        super.addView(hVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296771u, i16, R.style.v8, 22);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(10, -1);
        if (hVar.f219926d != dimensionPixelSize) {
            hVar.f219926d = dimensionPixelSize;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(hVar);
        }
        int color = typedArrayD.getColor(7, 0);
        Paint paint = hVar.f219927e;
        if (paint.getColor() != color) {
            paint.setColor(color);
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.k(hVar);
        }
        setSelectedTabIndicator(y9.a.b(context, typedArrayD, 5));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(9, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(8, true));
        int dimensionPixelSize2 = typedArrayD.getDimensionPixelSize(15, 0);
        this.f26179n = dimensionPixelSize2;
        this.f26178m = dimensionPixelSize2;
        this.f26177i = dimensionPixelSize2;
        this.f26176h = dimensionPixelSize2;
        this.f26176h = typedArrayD.getDimensionPixelSize(18, dimensionPixelSize2);
        this.f26177i = typedArrayD.getDimensionPixelSize(19, dimensionPixelSize2);
        this.f26178m = typedArrayD.getDimensionPixelSize(17, dimensionPixelSize2);
        this.f26179n = typedArrayD.getDimensionPixelSize(16, dimensionPixelSize2);
        int resourceId = typedArrayD.getResourceId(22, R.style.r4);
        this.f26180o = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId, g0.a.f234479y);
        try {
            this.f26186u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f26181p = y9.a.a(context, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(23)) {
                this.f26181p = y9.a.a(context, typedArrayD, 23);
            }
            if (typedArrayD.hasValue(21)) {
                this.f26181p = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayD.getColor(21, 0), this.f26181p.getDefaultColor()});
            }
            this.f26182q = y9.a.a(context, typedArrayD, 3);
            this.f26185t = e0.a(typedArrayD.getInt(4, -1), null);
            this.f26183r = y9.a.a(context, typedArrayD, 20);
            this.D = typedArrayD.getInt(6, 300);
            this.f26190y = typedArrayD.getDimensionPixelSize(13, -1);
            this.f26191z = typedArrayD.getDimensionPixelSize(12, -1);
            this.f26188w = typedArrayD.getResourceId(0, 0);
            this.B = typedArrayD.getDimensionPixelSize(1, 0);
            this.F = typedArrayD.getInt(14, 1);
            this.C = typedArrayD.getInt(2, 0);
            this.G = typedArrayD.getBoolean(11, false);
            this.I = typedArrayD.getBoolean(24, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.f26187v = resources.getDimensionPixelSize(R.dimen.tv);
            this.A = resources.getDimensionPixelSize(R.dimen.tt);
            g();
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i16) {
        e(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    public void setSelectedTabIndicator(int i16) {
        if (i16 != 0) {
            setSelectedTabIndicator(h0.a.a(getContext(), i16));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
