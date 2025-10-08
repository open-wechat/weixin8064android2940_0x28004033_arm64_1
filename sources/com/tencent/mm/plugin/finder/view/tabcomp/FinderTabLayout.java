package com.tencent.mm.plugin.finder.view.tabcomp;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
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
import com.google.android.material.tabs.TabItem;
import com.tencent.mm.R;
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
import po2.m;
import po2.n;
import po2.o;
import po2.p;
import po2.t;
import po2.u;
import po2.v;
import po2.w;
import po2.x;
import r4.b;
import v9.d0;
import v9.e0;

@j
/* loaded from: classes12.dex */
public class FinderTabLayout extends HorizontalScrollView {
    public static final e W = new g(16);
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
    public o f125055J;
    public final ArrayList K;
    public o L;
    public ValueAnimator M;
    public ViewPager N;
    public a P;
    public DataSetObserver Q;
    public v R;
    public n S;
    public boolean T;
    public final e U;
    public final TimeInterpolator V;

    /* renamed from: d */
    public final ArrayList f125056d;

    /* renamed from: e */
    public u f125057e;

    /* renamed from: f */
    public final RectF f125058f;

    /* renamed from: g */
    public final t f125059g;

    /* renamed from: h */
    public int f125060h;

    /* renamed from: i */
    public int f125061i;

    /* renamed from: m */
    public int f125062m;

    /* renamed from: n */
    public int f125063n;

    /* renamed from: o */
    public final int f125064o;

    /* renamed from: p */
    public ColorStateList f125065p;

    /* renamed from: q */
    public ColorStateList f125066q;

    /* renamed from: r */
    public ColorStateList f125067r;

    /* renamed from: s */
    public Drawable f125068s;

    /* renamed from: t */
    public final PorterDuff.Mode f125069t;

    /* renamed from: u */
    public final float f125070u;

    /* renamed from: v */
    public final float f125071v;

    /* renamed from: w */
    public final int f125072w;

    /* renamed from: x */
    public int f125073x;

    /* renamed from: y */
    public final int f125074y;

    /* renamed from: z */
    public final int f125075z;

    public FinderTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.jr);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f125056d;
        int size = arrayList.size();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (i16 < size) {
                u uVar = (u) arrayList.get(i16);
                if (uVar != null && uVar.f329245b != null && !TextUtils.isEmpty(uVar.f329246c)) {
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
        int i16 = this.f125074y;
        if (i16 != -1) {
            return i16;
        }
        if (this.F == 0) {
            return this.A;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f125059g.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i16) {
        t tVar = this.f125059g;
        int childCount = tVar.getChildCount();
        if (i16 < childCount) {
            int i17 = 0;
            while (i17 < childCount) {
                View childAt = tVar.getChildAt(i17);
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

    public void a(u uVar, int i16, boolean z16) {
        if (uVar.f329250g != this) {
            throw new IllegalArgumentException("Tab belongs to a different CustomTabLayout.");
        }
        uVar.f329248e = i16;
        ArrayList arrayList = this.f125056d;
        arrayList.add(i16, uVar);
        int size = arrayList.size();
        while (true) {
            i16++;
            if (i16 >= size) {
                break;
            } else {
                ((u) arrayList.get(i16)).f329248e = i16;
            }
        }
        w wVar = uVar.f329251h;
        int i17 = uVar.f329248e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.F == 1 && this.C == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f125059g.addView(wVar, i17, layoutParams);
        if (z16) {
            uVar.a();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        b(view);
    }

    public final void b(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to CustomTabLayout");
        }
        TabItem tabItem = (TabItem) view;
        u uVarI = i();
        CharSequence charSequence = tabItem.f26168d;
        if (charSequence != null) {
            if (TextUtils.isEmpty(uVarI.f329247d) && !TextUtils.isEmpty(charSequence)) {
                uVarI.f329251h.setContentDescription(charSequence);
            }
            uVarI.f329246c = charSequence;
            w wVar = uVarI.f329251h;
            if (wVar != null) {
                wVar.b();
            }
        }
        Drawable drawable = tabItem.f26169e;
        if (drawable != null) {
            uVarI.f329245b = drawable;
            w wVar2 = uVarI.f329251h;
            if (wVar2 != null) {
                wVar2.b();
            }
        }
        int i16 = tabItem.f26170f;
        if (i16 != 0) {
            uVarI.f329249f = LayoutInflater.from(uVarI.f329251h.getContext()).inflate(i16, (ViewGroup) uVarI.f329251h, false);
            w wVar3 = uVarI.f329251h;
            if (wVar3 != null) {
                wVar3.b();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            uVarI.f329247d = tabItem.getContentDescription();
            w wVar4 = uVarI.f329251h;
            if (wVar4 != null) {
                wVar4.b();
            }
        }
        ArrayList arrayList = this.f125056d;
        a(uVarI, arrayList.size(), arrayList.isEmpty());
    }

    public final void c(int i16) {
        if (i16 != -1) {
            if (getWindowToken() != null) {
                WeakHashMap weakHashMap = o1.f235921a;
                if (a1.c(this)) {
                    t tVar = this.f125059g;
                    int childCount = tVar.getChildCount();
                    boolean z16 = false;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= childCount) {
                            break;
                        }
                        if (tVar.getChildAt(i17).getWidth() <= 0) {
                            z16 = true;
                            break;
                        }
                        i17++;
                    }
                    if (!z16) {
                        int scrollX = getScrollX();
                        int iE = e(i16, 0.0f);
                        if (scrollX != iE) {
                            g();
                            this.M.setIntValues(scrollX, iE);
                            this.M.start();
                        }
                        tVar.a(i16, this.D);
                        return;
                    }
                }
            }
            n(i16, 0.0f, true, true);
        }
    }

    public final void d() {
        int iMax = this.F == 0 ? Math.max(0, this.B - this.f125060h) : 0;
        WeakHashMap weakHashMap = o1.f235921a;
        t tVar = this.f125059g;
        y0.k(tVar, iMax, 0, 0, 0);
        int i16 = this.F;
        if (i16 == 0) {
            tVar.setGravity(8388611);
        } else if (i16 == 1) {
            tVar.setGravity(1);
        }
        p(true);
    }

    public final int e(int i16, float f16) {
        if (this.F != 0) {
            return 0;
        }
        t tVar = this.f125059g;
        View childAt = tVar.getChildAt(i16);
        int i17 = i16 + 1;
        View childAt2 = i17 < tVar.getChildCount() ? tVar.getChildAt(i17) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i18 = (int) ((width + width2) * 0.5f * f16);
        WeakHashMap weakHashMap = o1.f235921a;
        return y0.d(this) == 0 ? left + i18 : left - i18;
    }

    public int f(int i16) {
        return Math.round(getResources().getDisplayMetrics().density * i16);
    }

    public final void g() {
        if (this.M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.M = valueAnimator;
            valueAnimator.setInterpolator(this.V);
            this.M.setDuration(this.D);
            this.M.addUpdateListener(new m(this));
        }
    }

    public int getSelectedTabPosition() {
        u uVar = this.f125057e;
        if (uVar != null) {
            return uVar.f329248e;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f125056d.size();
    }

    public int getTabGravity() {
        return this.C;
    }

    public ColorStateList getTabIconTint() {
        return this.f125066q;
    }

    public int getTabIndicatorGravity() {
        return this.E;
    }

    public int getTabMaxWidth() {
        return this.f125073x;
    }

    public int getTabMode() {
        return this.F;
    }

    public ColorStateList getTabRippleColor() {
        return this.f125067r;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f125068s;
    }

    public ColorStateList getTabTextColors() {
        return this.f125065p;
    }

    public u h(int i16) {
        if (i16 < 0 || i16 >= getTabCount()) {
            return null;
        }
        return (u) this.f125056d.get(i16);
    }

    public u i() {
        u uVar = (u) ((g) W).a();
        if (uVar == null) {
            uVar = new u();
        }
        uVar.f329250g = this;
        e eVar = this.U;
        w wVar = eVar != null ? (w) ((f) eVar).a() : null;
        if (wVar == null) {
            wVar = new w(this, getContext());
        }
        wVar.setTab(uVar);
        wVar.setFocusable(true);
        wVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(uVar.f329247d)) {
            wVar.setContentDescription(uVar.f329246c);
        } else {
            wVar.setContentDescription(uVar.f329247d);
        }
        uVar.f329251h = wVar;
        return uVar;
    }

    public void j() {
        int currentItem;
        int childCount = this.f125059g.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            } else {
                k(childCount);
            }
        }
        ArrayList arrayList = this.f125056d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            it.remove();
            uVar.f329250g = null;
            uVar.f329251h = null;
            uVar.f329244a = null;
            uVar.f329245b = null;
            uVar.f329246c = null;
            uVar.f329247d = null;
            uVar.f329248e = -1;
            uVar.f329249f = null;
            ((g) W).b(uVar);
        }
        this.f125057e = null;
        a aVar = this.P;
        if (aVar != null) {
            int count = aVar.getCount();
            for (int i16 = 0; i16 < count; i16++) {
                u uVarI = i();
                CharSequence pageTitle = this.P.getPageTitle(i16);
                if (TextUtils.isEmpty(uVarI.f329247d) && !TextUtils.isEmpty(pageTitle)) {
                    uVarI.f329251h.setContentDescription(pageTitle);
                }
                uVarI.f329246c = pageTitle;
                w wVar = uVarI.f329251h;
                if (wVar != null) {
                    wVar.b();
                }
                a(uVarI, arrayList.size(), false);
            }
            ViewPager viewPager = this.N;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            l(h(currentItem), true);
        }
    }

    public final void k(int i16) {
        t tVar = this.f125059g;
        w wVar = (w) tVar.getChildAt(i16);
        tVar.removeViewAt(i16);
        if (wVar != null) {
            wVar.setTab(null);
            wVar.setSelected(false);
            ((f) this.U).b(wVar);
        }
        requestLayout();
    }

    public void l(u uVar, boolean z16) {
        u uVar2 = this.f125057e;
        ArrayList arrayList = this.K;
        if (uVar2 == uVar) {
            if (uVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((o) arrayList.get(size)).b(uVar);
                }
                c(uVar.f329248e);
                return;
            }
            return;
        }
        int i16 = uVar != null ? uVar.f329248e : -1;
        if (z16) {
            if ((uVar2 == null || uVar2.f329248e == -1) && i16 != -1) {
                n(i16, 0.0f, true, true);
            } else {
                c(i16);
            }
            if (i16 != -1) {
                setSelectedTabView(i16);
            }
        }
        this.f125057e = uVar;
        if (uVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((o) arrayList.get(size2)).c(uVar2);
            }
        }
        if (uVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((o) arrayList.get(size3)).a(uVar);
            }
        }
    }

    public void m(a aVar, boolean z16) {
        DataSetObserver dataSetObserver;
        a aVar2 = this.P;
        if (aVar2 != null && (dataSetObserver = this.Q) != null) {
            aVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.P = aVar;
        if (z16 && aVar != null) {
            if (this.Q == null) {
                this.Q = new p(this);
            }
            aVar.registerDataSetObserver(this.Q);
        }
        j();
    }

    public void n(int i16, float f16, boolean z16, boolean z17) {
        int iRound = Math.round(i16 + f16);
        if (iRound >= 0) {
            t tVar = this.f125059g;
            if (iRound < tVar.getChildCount()) {
                if (z17) {
                    ValueAnimator valueAnimator = tVar.f329241n;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        tVar.f329241n.cancel();
                    }
                    tVar.f329237g = i16;
                    tVar.f329238h = f16;
                    tVar.d();
                }
                ValueAnimator valueAnimator2 = this.M;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.M.cancel();
                }
                scrollTo(e(i16, f16), 0);
                if (z16) {
                    setSelectedTabView(iRound);
                }
            }
        }
    }

    public final void o(ViewPager viewPager, boolean z16, boolean z17) {
        ViewPager viewPager2 = this.N;
        if (viewPager2 != null) {
            v vVar = this.R;
            if (vVar != null) {
                viewPager2.removeOnPageChangeListener(vVar);
            }
            n nVar = this.S;
            if (nVar != null) {
                this.N.removeOnAdapterChangeListener(nVar);
            }
        }
        o oVar = this.L;
        ArrayList arrayList = this.K;
        if (oVar != null) {
            arrayList.remove(oVar);
            this.L = null;
        }
        if (viewPager != null) {
            this.N = viewPager;
            if (this.R == null) {
                this.R = new v(this);
            }
            v vVar2 = this.R;
            vVar2.f329254f = 0;
            vVar2.f329253e = 0;
            viewPager.addOnPageChangeListener(vVar2);
            x xVar = new x(viewPager);
            this.L = xVar;
            if (!arrayList.contains(xVar)) {
                arrayList.add(xVar);
            }
            a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m(adapter, z16);
            }
            if (this.S == null) {
                this.S = new n(this);
            }
            n nVar2 = this.S;
            nVar2.f329223d = z16;
            viewPager.addOnAdapterChangeListener(nVar2);
            n(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.N = null;
            m(null, false);
        }
        this.T = z17;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.N == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                o((ViewPager) parent, true, true);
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
        w wVar;
        Drawable drawable;
        int i16 = 0;
        while (true) {
            t tVar = this.f125059g;
            if (i16 >= tVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = tVar.getChildAt(i16);
            if ((childAt instanceof w) && (drawable = (wVar = (w) childAt).f329262m) != null) {
                drawable.setBounds(wVar.getLeft(), wVar.getTop(), wVar.getRight(), wVar.getBottom());
                wVar.f329262m.draw(canvas);
            }
            i16++;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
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
            int r0 = r5.f(r0)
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
            int r1 = r5.f125075z
            if (r1 <= 0) goto L3f
            goto L47
        L3f:
            r1 = 56
            int r1 = r5.f(r1)
            int r1 = r0 - r1
        L47:
            r5.f125073x = r1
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout.onMeasure(int, int):void");
    }

    public void p(boolean z16) {
        int i16 = 0;
        while (true) {
            t tVar = this.f125059g;
            if (i16 >= tVar.getChildCount()) {
                return;
            }
            View childAt = tVar.getChildAt(i16);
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

    public void setInlineLabel(boolean z16) {
        if (this.G == z16) {
            return;
        }
        this.G = z16;
        int i16 = 0;
        while (true) {
            t tVar = this.f125059g;
            if (i16 >= tVar.getChildCount()) {
                d();
                return;
            }
            View childAt = tVar.getChildAt(i16);
            if (childAt instanceof w) {
                w wVar = (w) childAt;
                wVar.setOrientation(!wVar.f329264o.G ? 1 : 0);
                TextView textView = wVar.f329260h;
                if (textView == null && wVar.f329261i == null) {
                    wVar.d(wVar.f329257e, wVar.f329258f);
                } else {
                    wVar.d(textView, wVar.f329261i);
                }
            }
            i16++;
        }
    }

    public void setInlineLabelResource(int i16) {
        setInlineLabel(getResources().getBoolean(i16));
    }

    @Deprecated
    public void setOnTabSelectedListener(o oVar) {
        o oVar2 = this.f125055J;
        ArrayList arrayList = this.K;
        if (oVar2 != null) {
            arrayList.remove(oVar2);
        }
        this.f125055J = oVar;
        if (oVar == null || arrayList.contains(oVar)) {
            return;
        }
        arrayList.add(oVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f125068s != drawable) {
            this.f125068s = drawable;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this.f125059g);
        }
    }

    public void setSelectedTabIndicatorColor(int i16) {
        this.f125059g.setSelectedIndicatorColor(i16);
    }

    public void setSelectedTabIndicatorGravity(int i16) {
        if (this.E != i16) {
            this.E = i16;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this.f125059g);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i16) {
        this.f125059g.setSelectedIndicatorHeight(i16);
    }

    public void setTabGravity(int i16) {
        if (this.C != i16) {
            this.C = i16;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f125066q != colorStateList) {
            this.f125066q = colorStateList;
            ArrayList arrayList = this.f125056d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                w wVar = ((u) arrayList.get(i16)).f329251h;
                if (wVar != null) {
                    wVar.b();
                }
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
        x0.k(this.f125059g);
    }

    public void setTabMode(int i16) {
        if (i16 != this.F) {
            this.F = i16;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f125067r == colorStateList) {
            return;
        }
        this.f125067r = colorStateList;
        int i16 = 0;
        while (true) {
            t tVar = this.f125059g;
            if (i16 >= tVar.getChildCount()) {
                return;
            }
            View childAt = tVar.getChildAt(i16);
            if (childAt instanceof w) {
                Context context = getContext();
                int i17 = w.f329255p;
                ((w) childAt).c(context);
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
        if (this.f125065p != colorStateList) {
            this.f125065p = colorStateList;
            ArrayList arrayList = this.f125056d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                w wVar = ((u) arrayList.get(i16)).f329251h;
                if (wVar != null) {
                    wVar.b();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a aVar) {
        m(aVar, false);
    }

    public void setUnboundedRipple(boolean z16) {
        if (this.I == z16) {
            return;
        }
        this.I = z16;
        int i16 = 0;
        while (true) {
            t tVar = this.f125059g;
            if (i16 >= tVar.getChildCount()) {
                return;
            }
            View childAt = tVar.getChildAt(i16);
            if (childAt instanceof w) {
                Context context = getContext();
                int i17 = w.f329255p;
                ((w) childAt).c(context);
            }
            i16++;
        }
    }

    public void setUnboundedRippleResource(int i16) {
        setUnboundedRipple(getResources().getBoolean(i16));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        o(viewPager, true, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public FinderTabLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.V = new b();
        this.f125056d = new ArrayList();
        this.f125058f = new RectF();
        this.f125073x = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.U = new f(12);
        setHorizontalScrollBarEnabled(false);
        t tVar = new t(this, context);
        this.f125059g = tVar;
        super.addView(tVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296771u, i16, R.style.v8, 22);
        tVar.setSelectedIndicatorHeight(typedArrayD.getDimensionPixelSize(10, -1));
        tVar.setSelectedIndicatorColor(typedArrayD.getColor(7, 0));
        setSelectedTabIndicator(y9.a.b(context, typedArrayD, 5));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(9, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(8, true));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(15, 0);
        this.f125063n = dimensionPixelSize;
        this.f125062m = dimensionPixelSize;
        this.f125061i = dimensionPixelSize;
        this.f125060h = dimensionPixelSize;
        this.f125060h = typedArrayD.getDimensionPixelSize(18, dimensionPixelSize);
        this.f125061i = typedArrayD.getDimensionPixelSize(19, this.f125061i);
        this.f125062m = typedArrayD.getDimensionPixelSize(17, this.f125062m);
        this.f125063n = typedArrayD.getDimensionPixelSize(16, this.f125063n);
        int resourceId = typedArrayD.getResourceId(22, R.style.r4);
        this.f125064o = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId, g0.a.f234479y);
        try {
            this.f125070u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f125065p = y9.a.a(context, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(23)) {
                this.f125065p = y9.a.a(context, typedArrayD, 23);
            }
            if (typedArrayD.hasValue(21)) {
                this.f125065p = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayD.getColor(21, 0), this.f125065p.getDefaultColor()});
            }
            this.f125066q = y9.a.a(context, typedArrayD, 3);
            this.f125069t = e0.a(typedArrayD.getInt(4, -1), null);
            this.f125067r = y9.a.a(context, typedArrayD, 20);
            this.D = typedArrayD.getInt(6, 300);
            this.f125074y = typedArrayD.getDimensionPixelSize(13, -1);
            this.f125075z = typedArrayD.getDimensionPixelSize(12, -1);
            this.f125072w = typedArrayD.getResourceId(0, 0);
            this.B = typedArrayD.getDimensionPixelSize(1, 0);
            this.F = typedArrayD.getInt(14, 1);
            this.C = typedArrayD.getInt(2, 0);
            this.G = typedArrayD.getBoolean(11, false);
            this.I = typedArrayD.getBoolean(24, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.f125071v = resources.getDimensionPixelSize(R.dimen.tv);
            this.A = resources.getDimensionPixelSize(R.dimen.tt);
            d();
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i16) {
        b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public void setSelectedTabIndicator(int i16) {
        if (i16 != 0) {
            setSelectedTabIndicator(h0.a.a(getContext(), i16));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
