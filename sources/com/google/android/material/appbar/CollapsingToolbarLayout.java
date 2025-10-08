package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.tencent.mm.R;
import g4.a1;
import g4.b1;
import g4.d1;
import g4.o1;
import g4.v2;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import v9.d0;

/* loaded from: classes12.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public g A;
    public int B;
    public v2 C;

    /* renamed from: d, reason: collision with root package name */
    public boolean f25931d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25932e;

    /* renamed from: f, reason: collision with root package name */
    public Toolbar f25933f;

    /* renamed from: g, reason: collision with root package name */
    public View f25934g;

    /* renamed from: h, reason: collision with root package name */
    public View f25935h;

    /* renamed from: i, reason: collision with root package name */
    public int f25936i;

    /* renamed from: m, reason: collision with root package name */
    public int f25937m;

    /* renamed from: n, reason: collision with root package name */
    public int f25938n;

    /* renamed from: o, reason: collision with root package name */
    public int f25939o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f25940p;

    /* renamed from: q, reason: collision with root package name */
    public final v9.f f25941q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f25942r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f25943s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f25944t;

    /* renamed from: u, reason: collision with root package name */
    public Drawable f25945u;

    /* renamed from: v, reason: collision with root package name */
    public int f25946v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f25947w;

    /* renamed from: x, reason: collision with root package name */
    public ValueAnimator f25948x;

    /* renamed from: y, reason: collision with root package name */
    public long f25949y;

    /* renamed from: z, reason: collision with root package name */
    public int f25950z;

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static l b(View view) {
        l lVar = (l) view.getTag(R.id.p1n);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(view);
        view.setTag(R.id.p1n, lVar2);
        return lVar2;
    }

    public final void a() {
        if (this.f25931d) {
            Toolbar toolbar = null;
            this.f25933f = null;
            this.f25934g = null;
            int i16 = this.f25932e;
            if (i16 != -1) {
                Toolbar toolbar2 = (Toolbar) findViewById(i16);
                this.f25933f = toolbar2;
                if (toolbar2 != null) {
                    ViewParent parent = toolbar2.getParent();
                    View view = toolbar2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f25934g = view;
                }
            }
            if (this.f25933f == null) {
                int childCount = getChildCount();
                int i17 = 0;
                while (true) {
                    if (i17 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i17);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                    i17++;
                }
                this.f25933f = toolbar;
            }
            c();
            this.f25931d = false;
        }
    }

    public final void c() {
        View view;
        if (!this.f25942r && (view = this.f25935h) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25935h);
            }
        }
        if (!this.f25942r || this.f25933f == null) {
            return;
        }
        if (this.f25935h == null) {
            this.f25935h = new View(getContext());
        }
        if (this.f25935h.getParent() == null) {
            this.f25933f.addView(this.f25935h, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d() {
        if (this.f25944t == null && this.f25945u == null) {
            return;
        }
        setScrimsShown(getHeight() + this.B < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f25933f == null && (drawable = this.f25944t) != null && this.f25946v > 0) {
            drawable.mutate().setAlpha(this.f25946v);
            this.f25944t.draw(canvas);
        }
        if (this.f25942r && this.f25943s) {
            this.f25941q.d(canvas);
        }
        if (this.f25945u == null || this.f25946v <= 0) {
            return;
        }
        v2 v2Var = this.C;
        int iE = v2Var != null ? v2Var.e() : 0;
        if (iE > 0) {
            this.f25945u.setBounds(0, -this.B, getWidth(), iE - this.B);
            this.f25945u.mutate().setAlpha(this.f25946v);
            this.f25945u.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0018, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        /*
            r4 = this;
            android.graphics.drawable.Drawable r0 = r4.f25944t
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2d
            int r3 = r4.f25946v
            if (r3 <= 0) goto L2d
            android.view.View r3 = r4.f25934g
            if (r3 == 0) goto L14
            if (r3 != r4) goto L11
            goto L14
        L11:
            if (r6 != r3) goto L1a
            goto L18
        L14:
            androidx.appcompat.widget.Toolbar r3 = r4.f25933f
            if (r6 != r3) goto L1a
        L18:
            r3 = r1
            goto L1b
        L1a:
            r3 = r2
        L1b:
            if (r3 == 0) goto L2d
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r3 = r4.f25946v
            r0.setAlpha(r3)
            android.graphics.drawable.Drawable r0 = r4.f25944t
            r0.draw(r5)
            r0 = r1
            goto L2e
        L2d:
            r0 = r2
        L2e:
            boolean r5 = super.drawChild(r5, r6, r7)
            if (r5 != 0) goto L38
            if (r0 == 0) goto L37
            goto L38
        L37:
            r1 = r2
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f25945u;
        boolean zO = false;
        if (drawable != null && drawable.isStateful()) {
            zO = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f25944t;
        if (drawable2 != null && drawable2.isStateful()) {
            zO |= drawable2.setState(drawableState);
        }
        v9.f fVar = this.f25941q;
        if (fVar != null) {
            zO |= fVar.o(drawableState);
        }
        if (zO) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public int getCollapsedTitleGravity() {
        return this.f25941q.f380287h;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f25941q.f380298s;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f25944t;
    }

    public int getExpandedTitleGravity() {
        return this.f25941q.f380286g;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f25939o;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f25938n;
    }

    public int getExpandedTitleMarginStart() {
        return this.f25936i;
    }

    public int getExpandedTitleMarginTop() {
        return this.f25937m;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f25941q.f380299t;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getScrimAlpha() {
        return this.f25946v;
    }

    public long getScrimAnimationDuration() {
        return this.f25949y;
    }

    public int getScrimVisibleHeightTrigger() {
        int i16 = this.f25950z;
        if (i16 >= 0) {
            return i16;
        }
        v2 v2Var = this.C;
        int iE = v2Var != null ? v2Var.e() : 0;
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = x0.d(this);
        return iD > 0 ? Math.min((iD * 2) + iE, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f25945u;
    }

    public CharSequence getTitle() {
        if (this.f25942r) {
            return this.f25941q.f380301v;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (parent instanceof AppBarLayout) {
            WeakHashMap weakHashMap = o1.f235921a;
            setFitsSystemWindows(x0.b((View) parent));
            if (this.A == null) {
                this.A = new j(this);
            }
            ((AppBarLayout) parent).a(this.A);
            b1.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        List list;
        ViewParent parent = getParent();
        g gVar = this.A;
        if (gVar != null && (parent instanceof AppBarLayout) && (list = ((AppBarLayout) parent).f25913m) != null) {
            ((ArrayList) list).remove(gVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int height;
        int height2;
        View view;
        super.onLayout(z16, i16, i17, i18, i19);
        v2 v2Var = this.C;
        if (v2Var != null) {
            int iE = v2Var.e();
            int childCount = getChildCount();
            for (int i26 = 0; i26 < childCount; i26++) {
                View childAt = getChildAt(i26);
                WeakHashMap weakHashMap = o1.f235921a;
                if (!x0.b(childAt) && childAt.getTop() < iE) {
                    childAt.offsetTopAndBottom(iE);
                }
            }
        }
        boolean z17 = this.f25942r;
        v9.f fVar = this.f25941q;
        if (z17 && (view = this.f25935h) != null) {
            WeakHashMap weakHashMap2 = o1.f235921a;
            boolean z18 = a1.b(view) && this.f25935h.getVisibility() == 0;
            this.f25943s = z18;
            if (z18) {
                boolean z19 = y0.d(this) == 1;
                View view2 = this.f25934g;
                if (view2 == null) {
                    view2 = this.f25933f;
                }
                int height3 = ((getHeight() - b(view2).f25977b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view2.getLayoutParams())).bottomMargin;
                View view3 = this.f25935h;
                Rect rect = this.f25940p;
                v9.g.a(this, view3, rect);
                int titleMarginEnd = rect.left + (z19 ? this.f25933f.getTitleMarginEnd() : this.f25933f.getTitleMarginStart());
                int titleMarginTop = rect.top + height3 + this.f25933f.getTitleMarginTop();
                int titleMarginStart = rect.right + (z19 ? this.f25933f.getTitleMarginStart() : this.f25933f.getTitleMarginEnd());
                int titleMarginBottom = (rect.bottom + height3) - this.f25933f.getTitleMarginBottom();
                Rect rect2 = fVar.f380284e;
                if (!(rect2.left == titleMarginEnd && rect2.top == titleMarginTop && rect2.right == titleMarginStart && rect2.bottom == titleMarginBottom)) {
                    rect2.set(titleMarginEnd, titleMarginTop, titleMarginStart, titleMarginBottom);
                    fVar.C = true;
                    fVar.g();
                }
                int i27 = z19 ? this.f25938n : this.f25936i;
                int i28 = rect.top + this.f25937m;
                int i29 = (i18 - i16) - (z19 ? this.f25936i : this.f25938n);
                int i36 = (i19 - i17) - this.f25939o;
                Rect rect3 = fVar.f380283d;
                if (!(rect3.left == i27 && rect3.top == i28 && rect3.right == i29 && rect3.bottom == i36)) {
                    rect3.set(i27, i28, i29, i36);
                    fVar.C = true;
                    fVar.g();
                }
                fVar.i();
            }
        }
        int childCount2 = getChildCount();
        for (int i37 = 0; i37 < childCount2; i37++) {
            l lVarB = b(getChildAt(i37));
            View view4 = lVarB.f25976a;
            lVarB.f25977b = view4.getTop();
            lVarB.f25978c = view4.getLeft();
            lVarB.b();
        }
        if (this.f25933f != null) {
            if (this.f25942r && TextUtils.isEmpty(fVar.f380301v)) {
                setTitle(this.f25933f.getTitle());
            }
            View view5 = this.f25934g;
            if (view5 == null || view5 == this) {
                Toolbar toolbar = this.f25933f;
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    height = toolbar.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    height = toolbar.getHeight();
                }
                setMinimumHeight(height);
            } else {
                ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    height2 = view5.getHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                } else {
                    height2 = view5.getHeight();
                }
                setMinimumHeight(height2);
            }
        }
        d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        a();
        super.onMeasure(i16, i17);
        int mode = View.MeasureSpec.getMode(i17);
        v2 v2Var = this.C;
        int iE = v2Var != null ? v2Var.e() : 0;
        if (mode != 0 || iE <= 0) {
            return;
        }
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iE, 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Drawable drawable = this.f25944t;
        if (drawable != null) {
            drawable.setBounds(0, 0, i16, i17);
        }
    }

    public void setCollapsedTitleGravity(int i16) {
        v9.f fVar = this.f25941q;
        if (fVar.f380287h != i16) {
            fVar.f380287h = i16;
            fVar.i();
        }
    }

    public void setCollapsedTitleTextAppearance(int i16) {
        this.f25941q.j(i16);
    }

    public void setCollapsedTitleTextColor(int i16) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i16));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        v9.f fVar = this.f25941q;
        if (fVar.f380298s != typeface) {
            fVar.f380298s = typeface;
            fVar.i();
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f25944t;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f25944t = drawableMutate;
            if (drawableMutate != null) {
                drawableMutate.setBounds(0, 0, getWidth(), getHeight());
                this.f25944t.setCallback(this);
                this.f25944t.setAlpha(this.f25946v);
            }
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    public void setContentScrimColor(int i16) {
        setContentScrim(new ColorDrawable(i16));
    }

    public void setContentScrimResource(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setContentScrim(u3.e.b(context, i16));
    }

    public void setExpandedTitleColor(int i16) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i16));
    }

    public void setExpandedTitleGravity(int i16) {
        v9.f fVar = this.f25941q;
        if (fVar.f380286g != i16) {
            fVar.f380286g = i16;
            fVar.i();
        }
    }

    public void setExpandedTitleMarginBottom(int i16) {
        this.f25939o = i16;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i16) {
        this.f25938n = i16;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i16) {
        this.f25936i = i16;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i16) {
        this.f25937m = i16;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i16) throws Resources.NotFoundException {
        this.f25941q.l(i16);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        v9.f fVar = this.f25941q;
        if (fVar.f380290k != colorStateList) {
            fVar.f380290k = colorStateList;
            fVar.i();
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        v9.f fVar = this.f25941q;
        if (fVar.f380299t != typeface) {
            fVar.f380299t = typeface;
            fVar.i();
        }
    }

    public void setScrimAlpha(int i16) {
        Toolbar toolbar;
        if (i16 != this.f25946v) {
            if (this.f25944t != null && (toolbar = this.f25933f) != null) {
                WeakHashMap weakHashMap = o1.f235921a;
                x0.k(toolbar);
            }
            this.f25946v = i16;
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.k(this);
        }
    }

    public void setScrimAnimationDuration(long j16) {
        this.f25949y = j16;
    }

    public void setScrimVisibleHeightTrigger(int i16) {
        if (this.f25950z != i16) {
            this.f25950z = i16;
            d();
        }
    }

    public void setScrimsShown(boolean z16) {
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z17 = a1.c(this) && !isInEditMode();
        if (this.f25947w != z16) {
            if (z17) {
                int i16 = z16 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.f25948x;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f25948x = valueAnimator2;
                    valueAnimator2.setDuration(this.f25949y);
                    this.f25948x.setInterpolator(i16 > this.f25946v ? m9.a.f303590c : m9.a.f303591d);
                    this.f25948x.addUpdateListener(new i(this));
                } else if (valueAnimator.isRunning()) {
                    this.f25948x.cancel();
                }
                this.f25948x.setIntValues(this.f25946v, i16);
                this.f25948x.start();
            } else {
                setScrimAlpha(z16 ? 255 : 0);
            }
            this.f25947w = z16;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f25945u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f25945u = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f25945u.setState(getDrawableState());
                }
                Drawable drawable3 = this.f25945u;
                WeakHashMap weakHashMap = o1.f235921a;
                y3.c.b(drawable3, y0.d(this));
                this.f25945u.setVisible(getVisibility() == 0, false);
                this.f25945u.setCallback(this);
                this.f25945u.setAlpha(this.f25946v);
            }
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.k(this);
        }
    }

    public void setStatusBarScrimColor(int i16) {
        setStatusBarScrim(new ColorDrawable(i16));
    }

    public void setStatusBarScrimResource(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setStatusBarScrim(u3.e.b(context, i16));
    }

    public void setTitle(CharSequence charSequence) {
        v9.f fVar = this.f25941q;
        if (charSequence == null || !charSequence.equals(fVar.f380301v)) {
            fVar.f380301v = charSequence;
            fVar.f380302w = null;
            Bitmap bitmap = fVar.f380304y;
            if (bitmap != null) {
                bitmap.recycle();
                fVar.f380304y = null;
            }
            fVar.i();
        }
        setContentDescription(getTitle());
    }

    public void setTitleEnabled(boolean z16) {
        if (z16 != this.f25942r) {
            this.f25942r = z16;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        boolean z16 = i16 == 0;
        Drawable drawable = this.f25945u;
        if (drawable != null && drawable.isVisible() != z16) {
            this.f25945u.setVisible(z16, false);
        }
        Drawable drawable2 = this.f25944t;
        if (drawable2 == null || drawable2.isVisible() == z16) {
            return;
        }
        this.f25944t.setVisible(z16, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f25944t || drawable == this.f25945u;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f25931d = true;
        this.f25940p = new Rect();
        this.f25950z = -1;
        v9.f fVar = new v9.f(this);
        this.f25941q = fVar;
        fVar.G = m9.a.f303592e;
        fVar.i();
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296758h, i16, R.style.f50270v4, new int[0]);
        int i17 = typedArrayD.getInt(3, 8388691);
        if (fVar.f380286g != i17) {
            fVar.f380286g = i17;
            fVar.i();
        }
        int i18 = typedArrayD.getInt(0, 8388627);
        if (fVar.f380287h != i18) {
            fVar.f380287h = i18;
            fVar.i();
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(4, 0);
        this.f25939o = dimensionPixelSize;
        this.f25938n = dimensionPixelSize;
        this.f25937m = dimensionPixelSize;
        this.f25936i = dimensionPixelSize;
        if (typedArrayD.hasValue(7)) {
            this.f25936i = typedArrayD.getDimensionPixelSize(7, 0);
        }
        if (typedArrayD.hasValue(6)) {
            this.f25938n = typedArrayD.getDimensionPixelSize(6, 0);
        }
        if (typedArrayD.hasValue(8)) {
            this.f25937m = typedArrayD.getDimensionPixelSize(8, 0);
        }
        if (typedArrayD.hasValue(5)) {
            this.f25939o = typedArrayD.getDimensionPixelSize(5, 0);
        }
        this.f25942r = typedArrayD.getBoolean(14, true);
        setTitle(typedArrayD.getText(13));
        fVar.l(R.style.f50110qy);
        fVar.j(R.style.f50102qq);
        if (typedArrayD.hasValue(9)) {
            fVar.l(typedArrayD.getResourceId(9, 0));
        }
        if (typedArrayD.hasValue(1)) {
            fVar.j(typedArrayD.getResourceId(1, 0));
        }
        this.f25950z = typedArrayD.getDimensionPixelSize(11, -1);
        this.f25949y = typedArrayD.getInt(10, 600);
        setContentScrim(typedArrayD.getDrawable(2));
        setStatusBarScrim(typedArrayD.getDrawable(12));
        this.f25932e = typedArrayD.getResourceId(15, -1);
        typedArrayD.recycle();
        setWillNotDraw(false);
        h hVar = new h(this);
        WeakHashMap weakHashMap = o1.f235921a;
        d1.u(this, hVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f25941q.k(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public final int f25951a;

        /* renamed from: b, reason: collision with root package name */
        public float f25952b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25951a = 0;
            this.f25952b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296759i);
            this.f25951a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f25952b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f25951a = 0;
            this.f25952b = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25951a = 0;
            this.f25952b = 0.5f;
        }
    }
}
