package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import e4.b;
import g4.o1;
import g4.x0;
import g4.y0;
import h0.a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import m9.h;
import r9.c;
import r9.e;
import r9.f;
import v9.d0;
import w3.p;
import y3.k;
import y3.l;

/* loaded from: classes12.dex */
public class Chip extends AppCompatCheckBox implements e {

    /* renamed from: u */
    public static final Rect f26095u = new Rect();

    /* renamed from: v */
    public static final int[] f26096v = {R.attr.state_selected};

    /* renamed from: e */
    public f f26097e;

    /* renamed from: f */
    public RippleDrawable f26098f;

    /* renamed from: g */
    public View.OnClickListener f26099g;

    /* renamed from: h */
    public CompoundButton.OnCheckedChangeListener f26100h;

    /* renamed from: i */
    public boolean f26101i;

    /* renamed from: m */
    public int f26102m;

    /* renamed from: n */
    public boolean f26103n;

    /* renamed from: o */
    public boolean f26104o;

    /* renamed from: p */
    public boolean f26105p;

    /* renamed from: q */
    public final c f26106q;

    /* renamed from: r */
    public final Rect f26107r;

    /* renamed from: s */
    public final RectF f26108s;

    /* renamed from: t */
    public final p f26109t;

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.c9);
    }

    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f26108s;
        rectF.setEmpty();
        if (c()) {
            f fVar = this.f26097e;
            Rect bounds = fVar.getBounds();
            rectF.setEmpty();
            if (fVar.D()) {
                float f16 = fVar.L + fVar.K + fVar.f343436x + fVar.f343408J + fVar.I;
                if (y3.c.a(fVar) == 0) {
                    float f17 = bounds.right;
                    rectF.right = f17;
                    rectF.left = f17 - f16;
                } else {
                    float f18 = bounds.left;
                    rectF.left = f18;
                    rectF.right = f18 + f16;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i16 = (int) closeIconTouchBounds.left;
        int i17 = (int) closeIconTouchBounds.top;
        int i18 = (int) closeIconTouchBounds.right;
        int i19 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f26107r;
        rect.set(i16, i17, i18, i19);
        return rect;
    }

    private y9.c getTextAppearance() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343418o;
        }
        return null;
    }

    private void setCloseIconFocused(boolean z16) {
        if (this.f26105p != z16) {
            this.f26105p = z16;
            refreshDrawableState();
        }
    }

    private void setCloseIconHovered(boolean z16) {
        if (this.f26104o != z16) {
            this.f26104o = z16;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z16) {
        if (this.f26103n != z16) {
            this.f26103n = z16;
            refreshDrawableState();
        }
    }

    private void setFocusedVirtualView(int i16) {
        int i17 = this.f26102m;
        if (i17 != i16) {
            if (i17 == 0) {
                setCloseIconFocused(false);
            }
            this.f26102m = i16;
            if (i16 == 0) {
                setCloseIconFocused(true);
            }
        }
    }

    public final boolean c() {
        f fVar = this.f26097e;
        if (fVar != null) {
            Object obj = fVar.f343432v;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof k) {
                ((l) ((k) obj)).getClass();
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(boolean z16) {
        if (this.f26102m == Integer.MIN_VALUE) {
            setFocusedVirtualView(-1);
        }
        if (z16) {
            if (this.f26102m == -1) {
                setFocusedVirtualView(0);
                return true;
            }
        } else if (this.f26102m == 0) {
            setFocusedVirtualView(-1);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchHoverEvent(android.view.MotionEvent r9) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r8 = this;
            java.lang.Class<androidx.customview.widget.d> r0 = androidx.customview.widget.d.class
            int r1 = r9.getAction()
            r2 = 10
            r3 = 1
            r4 = 0
            r9.c r5 = r8.f26106q
            if (r1 != r2) goto L41
            java.lang.String r1 = "mHoveredVirtualViewId"
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch: java.lang.Throwable -> L41
            r1.setAccessible(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L41
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L41
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L41
            java.lang.String r1 = "d"
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L41
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L41
            r6[r4] = r7     // Catch: java.lang.Throwable -> L41
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r6)     // Catch: java.lang.Throwable -> L41
            r0.setAccessible(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L41
            r1[r4] = r2     // Catch: java.lang.Throwable -> L41
            r0.invoke(r5, r1)     // Catch: java.lang.Throwable -> L41
            r0 = r3
            goto L42
        L41:
            r0 = r4
        L42:
            if (r0 != 0) goto L52
            boolean r0 = r5.dispatchHoverEvent(r9)
            if (r0 != 0) goto L52
            boolean r9 = super.dispatchHoverEvent(r9)
            if (r9 == 0) goto L51
            goto L52
        L51:
            r3 = r4
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f26106q.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        int i16;
        super.drawableStateChanged();
        f fVar = this.f26097e;
        boolean zH = false;
        if (fVar != null && f.f(fVar.f343432v)) {
            f fVar2 = this.f26097e;
            ?? IsEnabled = isEnabled();
            int i17 = IsEnabled;
            if (this.f26105p) {
                i17 = IsEnabled + 1;
            }
            int i18 = i17;
            if (this.f26104o) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (this.f26103n) {
                i19 = i18 + 1;
            }
            int i26 = i19;
            if (isChecked()) {
                i26 = i19 + 1;
            }
            int[] iArr = new int[i26];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i16 = 1;
            } else {
                i16 = 0;
            }
            if (this.f26105p) {
                iArr[i16] = 16842908;
                i16++;
            }
            if (this.f26104o) {
                iArr[i16] = 16843623;
                i16++;
            }
            if (this.f26103n) {
                iArr[i16] = 16842919;
                i16++;
            }
            if (isChecked()) {
                iArr[i16] = 16842913;
            }
            if (!Arrays.equals(fVar2.f343421p1, iArr)) {
                fVar2.f343421p1 = iArr;
                if (fVar2.D()) {
                    zH = fVar2.h(fVar2.getState(), iArr);
                }
            }
        }
        if (zH) {
            invalidate();
        }
    }

    public boolean e() {
        boolean z16;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f26099g;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z16 = true;
        } else {
            z16 = false;
        }
        this.f26106q.sendEventForVirtualView(0, 1);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r5 = this;
            java.lang.CharSequence r0 = r5.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8c
            r9.f r0 = r5.f26097e
            if (r0 != 0) goto L10
            goto L8c
        L10:
            float r1 = r0.E
            float r2 = r0.L
            float r1 = r1 + r2
            float r2 = r0.H
            float r1 = r1 + r2
            float r2 = r0.I
            float r1 = r1 + r2
            boolean r2 = r0.f343422q
            r3 = 0
            if (r2 == 0) goto L35
            android.graphics.drawable.Drawable r2 = r0.f343424r
            if (r2 == 0) goto L32
            boolean r4 = r2 instanceof y3.k
            if (r4 == 0) goto L33
            y3.k r2 = (y3.k) r2
            y3.l r2 = (y3.l) r2
            r4 = 0
            r2.getClass()
            r2 = r4
            goto L33
        L32:
            r2 = r3
        L33:
            if (r2 != 0) goto L43
        L35:
            android.graphics.drawable.Drawable r2 = r0.B
            if (r2 == 0) goto L4e
            boolean r0 = r0.A
            if (r0 == 0) goto L4e
            boolean r0 = r5.isChecked()
            if (r0 == 0) goto L4e
        L43:
            r9.f r0 = r5.f26097e
            float r2 = r0.F
            float r4 = r0.G
            float r2 = r2 + r4
            float r0 = r0.f343428t
            float r2 = r2 + r0
            float r1 = r1 + r2
        L4e:
            r9.f r0 = r5.f26097e
            boolean r2 = r0.f343430u
            if (r2 == 0) goto L71
            android.graphics.drawable.Drawable r2 = r0.f343432v
            if (r2 == 0) goto L66
            boolean r3 = r2 instanceof y3.k
            if (r3 == 0) goto L65
            y3.k r2 = (y3.k) r2
            y3.l r2 = (y3.l) r2
            r3 = 0
            r2.getClass()
            goto L66
        L65:
            r3 = r2
        L66:
            if (r3 == 0) goto L71
            float r2 = r0.f343408J
            float r3 = r0.K
            float r2 = r2 + r3
            float r0 = r0.f343436x
            float r2 = r2 + r0
            float r1 = r1 + r2
        L71:
            java.util.WeakHashMap r0 = g4.o1.f235921a
            int r0 = g4.y0.e(r5)
            float r0 = (float) r0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L8c
            int r0 = g4.y0.f(r5)
            int r2 = r5.getPaddingTop()
            int r1 = (int) r1
            int r3 = r5.getPaddingBottom()
            g4.y0.k(r5, r0, r2, r1, r3)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.f():void");
    }

    public final void g(y9.c cVar) {
        TextPaint paint = getPaint();
        paint.drawableState = this.f26097e.getState();
        cVar.b(getContext(), paint, this.f26109t);
    }

    public Drawable getCheckedIcon() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.B;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343409d;
        }
        return null;
    }

    public float getChipCornerRadius() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343411f;
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f26097e;
    }

    public float getChipEndPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.L;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        f fVar = this.f26097e;
        if (fVar == null || (drawable = fVar.f343424r) == 0) {
            return null;
        }
        if (!(drawable instanceof k)) {
            return drawable;
        }
        ((l) ((k) drawable)).getClass();
        return null;
    }

    public float getChipIconSize() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343428t;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343426s;
        }
        return null;
    }

    public float getChipMinHeight() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343410e;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.E;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343412g;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343413h;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        f fVar = this.f26097e;
        if (fVar == null || (drawable = fVar.f343432v) == 0) {
            return null;
        }
        if (!(drawable instanceof k)) {
            return drawable;
        }
        ((l) ((k) drawable)).getClass();
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343439y;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.K;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343436x;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343408J;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343434w;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343433v1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f26102m == 0) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public h getHideMotionSpec() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.D;
        }
        return null;
    }

    public float getIconEndPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.G;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.F;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.f343414i;
        }
        return null;
    }

    public h getShowMotionSpec() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.C;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        f fVar = this.f26097e;
        return fVar != null ? fVar.f343416m : "";
    }

    public float getTextEndPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.I;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        f fVar = this.f26097e;
        if (fVar != null) {
            return fVar.H;
        }
        return 0.0f;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i16) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i16 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f26096v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        f fVar;
        if (TextUtils.isEmpty(getText()) || (fVar = this.f26097e) == null || fVar.f343435w1) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        float chipStartPadding = getChipStartPadding() + this.f26097e.c() + getTextStartPadding();
        WeakHashMap weakHashMap = o1.f235921a;
        if (y0.d(this) != 0) {
            chipStartPadding = -chipStartPadding;
        }
        canvas.translate(chipStartPadding, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        if (z16) {
            setFocusedVirtualView(-1);
        } else {
            setFocusedVirtualView(Integer.MIN_VALUE);
        }
        invalidate();
        super.onFocusChanged(z16, i16, rect);
        this.f26106q.onFocusChanged(z16, i16, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x003d  */
    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r7, android.view.KeyEvent r8) {
        /*
            r6 = this;
            int r0 = r8.getKeyCode()
            r1 = 61
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L4d
            r1 = 66
            if (r0 == r1) goto L3d
            switch(r0) {
                case 21: goto L29;
                case 22: goto L13;
                case 23: goto L3d;
                default: goto L11;
            }
        L11:
            goto L79
        L13:
            boolean r0 = r8.hasNoModifiers()
            if (r0 == 0) goto L79
            java.util.WeakHashMap r0 = g4.o1.f235921a
            int r0 = g4.y0.d(r6)
            if (r0 != r2) goto L22
            r3 = r2
        L22:
            r0 = r3 ^ 1
            boolean r3 = r6.d(r0)
            goto L79
        L29:
            boolean r0 = r8.hasNoModifiers()
            if (r0 == 0) goto L79
            java.util.WeakHashMap r0 = g4.o1.f235921a
            int r0 = g4.y0.d(r6)
            if (r0 != r2) goto L38
            r3 = r2
        L38:
            boolean r3 = r6.d(r3)
            goto L79
        L3d:
            int r0 = r6.f26102m
            r1 = -1
            if (r0 == r1) goto L49
            if (r0 == 0) goto L45
            goto L79
        L45:
            r6.e()
            return r2
        L49:
            r6.performClick()
            return r2
        L4d:
            boolean r0 = r8.hasNoModifiers()
            if (r0 == 0) goto L55
            r0 = 2
            goto L5e
        L55:
            boolean r0 = r8.hasModifiers(r2)
            if (r0 == 0) goto L5d
            r0 = r2
            goto L5e
        L5d:
            r0 = r3
        L5e:
            if (r0 == 0) goto L79
            android.view.ViewParent r1 = r6.getParent()
            r4 = r6
        L65:
            android.view.View r4 = r4.focusSearch(r0)
            if (r4 == 0) goto L73
            if (r4 == r6) goto L73
            android.view.ViewParent r5 = r4.getParent()
            if (r5 == r1) goto L65
        L73:
            if (r4 == 0) goto L79
            r4.requestFocus()
            return r2
        L79:
            if (r3 == 0) goto L7f
            r6.invalidate()
            return r2
        L7f:
            boolean r7 = super.onKeyDown(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i16) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x001e, code lost:
    
        if (r0 != 3) goto L53;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L39
            if (r0 == r2) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L34
            goto L40
        L21:
            boolean r0 = r5.f26103n
            if (r0 == 0) goto L40
            if (r1 != 0) goto L3e
            r5.setCloseIconPressed(r3)
            goto L3e
        L2b:
            boolean r0 = r5.f26103n
            if (r0 == 0) goto L34
            r5.e()
            r0 = r2
            goto L35
        L34:
            r0 = r3
        L35:
            r5.setCloseIconPressed(r3)
            goto L41
        L39:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
        L3e:
            r0 = r2
            goto L41
        L40:
            r0 = r3
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            r2 = r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != this.f26097e && drawable != this.f26098f) {
            throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        throw new UnsupportedOperationException("Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != this.f26097e && drawable != this.f26098f) {
            throw new UnsupportedOperationException("Do not set the background drawable; Chip manages its own background drawable.");
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        throw new UnsupportedOperationException("Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        throw new UnsupportedOperationException("Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        throw new UnsupportedOperationException("Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.i(z16);
        }
    }

    public void setCheckableResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.i(fVar.M.getResources().getBoolean(i16));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z16) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        f fVar = this.f26097e;
        if (fVar == null) {
            this.f26101i = z16;
            return;
        }
        if (fVar.f343441z) {
            boolean zIsChecked = isChecked();
            super.setChecked(z16);
            if (zIsChecked == z16 || (onCheckedChangeListener = this.f26100h) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z16);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.j(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z16) {
        setCheckedIconVisible(z16);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i16) {
        setCheckedIconVisible(i16);
    }

    public void setCheckedIconResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.j(a.a(fVar.M, i16));
        }
    }

    public void setCheckedIconVisible(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.k(fVar.M.getResources().getBoolean(i16));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.f343409d == colorStateList) {
            return;
        }
        fVar.f343409d = colorStateList;
        fVar.onStateChange(fVar.getState());
    }

    public void setChipBackgroundColorResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            Object obj = a.f257187a;
            ColorStateList colorStateList = fVar.M.getColorStateList(i16);
            if (fVar.f343409d != colorStateList) {
                fVar.f343409d = colorStateList;
                fVar.onStateChange(fVar.getState());
            }
        }
    }

    public void setChipCornerRadius(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.f343411f == f16) {
            return;
        }
        fVar.f343411f = f16;
        fVar.invalidateSelf();
    }

    public void setChipCornerRadiusResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.f343411f != dimension) {
                fVar.f343411f = dimension;
                fVar.invalidateSelf();
            }
        }
    }

    public void setChipDrawable(f fVar) {
        f fVar2 = this.f26097e;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.f343427s1 = new WeakReference(null);
            }
            this.f26097e = fVar;
            fVar.getClass();
            fVar.f343427s1 = new WeakReference(this);
            this.f26098f = new RippleDrawable(z9.a.a(this.f26097e.f343414i), this.f26097e, null);
            f fVar3 = this.f26097e;
            if (fVar3.f343423q1) {
                fVar3.f343423q1 = false;
                fVar3.f343425r1 = null;
                fVar3.onStateChange(fVar3.getState());
            }
            RippleDrawable rippleDrawable = this.f26098f;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.q(this, rippleDrawable);
        }
    }

    public void setChipEndPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.L == f16) {
            return;
        }
        fVar.L = f16;
        fVar.invalidateSelf();
        fVar.g();
    }

    public void setChipEndPaddingResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.L != dimension) {
                fVar.L = dimension;
                fVar.invalidateSelf();
                fVar.g();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.l(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z16) {
        setChipIconVisible(z16);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i16) {
        setChipIconVisible(i16);
    }

    public void setChipIconResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.l(a.a(fVar.M, i16));
        }
    }

    public void setChipIconSize(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.m(f16);
        }
    }

    public void setChipIconSizeResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.m(fVar.M.getResources().getDimension(i16));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.n(colorStateList);
        }
    }

    public void setChipIconTintResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.getClass();
            Object obj = a.f257187a;
            fVar.n(fVar.M.getColorStateList(i16));
        }
    }

    public void setChipIconVisible(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.o(fVar.M.getResources().getBoolean(i16));
        }
    }

    public void setChipMinHeight(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.f343410e == f16) {
            return;
        }
        fVar.f343410e = f16;
        fVar.invalidateSelf();
        fVar.g();
    }

    public void setChipMinHeightResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.f343410e != dimension) {
                fVar.f343410e = dimension;
                fVar.invalidateSelf();
                fVar.g();
            }
        }
    }

    public void setChipStartPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.E == f16) {
            return;
        }
        fVar.E = f16;
        fVar.invalidateSelf();
        fVar.g();
    }

    public void setChipStartPaddingResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.E != dimension) {
                fVar.E = dimension;
                fVar.invalidateSelf();
                fVar.g();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.f343412g == colorStateList) {
            return;
        }
        fVar.f343412g = colorStateList;
        fVar.onStateChange(fVar.getState());
    }

    public void setChipStrokeColorResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            Object obj = a.f257187a;
            ColorStateList colorStateList = fVar.M.getColorStateList(i16);
            if (fVar.f343412g != colorStateList) {
                fVar.f343412g = colorStateList;
                fVar.onStateChange(fVar.getState());
            }
        }
    }

    public void setChipStrokeWidth(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.p(f16);
        }
    }

    public void setChipStrokeWidthResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.p(fVar.M.getResources().getDimension(i16));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i16) {
        setText(getResources().getString(i16));
    }

    public void setCloseIcon(Drawable drawable) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.q(drawable);
        }
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.f343439y == charSequence) {
            return;
        }
        fVar.f343439y = b.c().d(charSequence);
        fVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z16) {
        setCloseIconVisible(z16);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i16) {
        setCloseIconVisible(i16);
    }

    public void setCloseIconEndPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.r(f16);
        }
    }

    public void setCloseIconEndPaddingResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.r(fVar.M.getResources().getDimension(i16));
        }
    }

    public void setCloseIconResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.q(a.a(fVar.M, i16));
        }
    }

    public void setCloseIconSize(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.s(f16);
        }
    }

    public void setCloseIconSizeResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.s(fVar.M.getResources().getDimension(i16));
        }
    }

    public void setCloseIconStartPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.t(f16);
        }
    }

    public void setCloseIconStartPaddingResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.t(fVar.M.getResources().getDimension(i16));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.u(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.getClass();
            Object obj = a.f257187a;
            fVar.u(fVar.M.getColorStateList(i16));
        }
    }

    public void setCloseIconVisible(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.v(fVar.M.getResources().getBoolean(i16));
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i16, int i17, int i18, int i19) {
        if (i16 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i18 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i16, i17, i18, i19);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i16, int i17, int i18, int i19) {
        if (i16 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i18 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i16, i17, i18, i19);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f26097e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.f343433v1 = truncateAt;
        }
    }

    @Override // android.widget.TextView
    public void setGravity(int i16) {
        if (i16 != 8388627) {
            return;
        }
        super.setGravity(i16);
    }

    public void setHideMotionSpec(h hVar) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.D = hVar;
        }
    }

    public void setHideMotionSpecResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.D = h.b(fVar.M, i16);
        }
    }

    public void setIconEndPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.w(f16);
        }
    }

    public void setIconEndPaddingResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.w(fVar.M.getResources().getDimension(i16));
        }
    }

    public void setIconStartPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.x(f16);
        }
    }

    public void setIconStartPaddingResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.x(fVar.M.getResources().getDimension(i16));
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i16) {
        if (i16 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i16);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i16) {
        if (i16 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i16);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i16) {
        super.setMaxWidth(i16);
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.f343438x1 = i16;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i16) {
        if (i16 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i16);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f26100h = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f26099g = onClickListener;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.getClass();
            Object obj = a.f257187a;
            fVar.y(fVar.M.getColorStateList(i16));
        }
    }

    public void setShowMotionSpec(h hVar) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.C = hVar;
        }
    }

    public void setShowMotionSpecResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.C = h.b(fVar.M, i16);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z16) {
        if (!z16) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z16);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f26097e == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        CharSequence charSequenceD = b.c().d(charSequence);
        if (this.f26097e.f343435w1) {
            charSequenceD = null;
        }
        super.setText(charSequenceD, bufferType);
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.z(charSequence);
        }
    }

    public void setTextAppearance(y9.c cVar) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.A(cVar);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().c(getContext(), getPaint(), this.f26109t);
            g(cVar);
        }
    }

    public void setTextAppearanceResource(int i16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.A(new y9.c(fVar.M, i16));
        }
        setTextAppearance(getContext(), i16);
    }

    public void setTextEndPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.I == f16) {
            return;
        }
        fVar.I = f16;
        fVar.invalidateSelf();
        fVar.g();
    }

    public void setTextEndPaddingResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.I != dimension) {
                fVar.I = dimension;
                fVar.invalidateSelf();
                fVar.g();
            }
        }
    }

    public void setTextStartPadding(float f16) {
        f fVar = this.f26097e;
        if (fVar == null || fVar.H == f16) {
            return;
        }
        fVar.H = f16;
        fVar.invalidateSelf();
        fVar.g();
    }

    public void setTextStartPaddingResource(int i16) throws Resources.NotFoundException {
        f fVar = this.f26097e;
        if (fVar != null) {
            float dimension = fVar.M.getResources().getDimension(i16);
            if (fVar.H != dimension) {
                fVar.H = dimension;
                fVar.invalidateSelf();
                fVar.g();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet, int i16) {
        int resourceId;
        super(context, attributeSet, i16);
        this.f26102m = Integer.MIN_VALUE;
        this.f26107r = new Rect();
        this.f26108s = new RectF();
        this.f26109t = new r9.a(this);
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        f fVar = new f(context);
        TypedArray typedArrayD = d0.d(fVar.M, attributeSet, l9.a.f296756f, i16, com.tencent.mm.R.style.vc, new int[0]);
        Context context2 = fVar.M;
        ColorStateList colorStateListA = y9.a.a(context2, typedArrayD, 8);
        if (fVar.f343409d != colorStateListA) {
            fVar.f343409d = colorStateListA;
            fVar.onStateChange(fVar.getState());
        }
        float dimension = typedArrayD.getDimension(16, 0.0f);
        if (fVar.f343410e != dimension) {
            fVar.f343410e = dimension;
            fVar.invalidateSelf();
            fVar.g();
        }
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        if (fVar.f343411f != dimension2) {
            fVar.f343411f = dimension2;
            fVar.invalidateSelf();
        }
        ColorStateList colorStateListA2 = y9.a.a(context2, typedArrayD, 18);
        if (fVar.f343412g != colorStateListA2) {
            fVar.f343412g = colorStateListA2;
            fVar.onStateChange(fVar.getState());
        }
        fVar.p(typedArrayD.getDimension(19, 0.0f));
        fVar.y(y9.a.a(context2, typedArrayD, 30));
        fVar.z(typedArrayD.getText(3));
        fVar.A((!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new y9.c(context2, resourceId));
        int i17 = typedArrayD.getInt(1, 0);
        if (i17 == 1) {
            fVar.f343433v1 = TextUtils.TruncateAt.START;
        } else if (i17 == 2) {
            fVar.f343433v1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i17 == 3) {
            fVar.f343433v1 = TextUtils.TruncateAt.END;
        }
        fVar.o(typedArrayD.getBoolean(15, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fVar.o(typedArrayD.getBoolean(12, false));
        }
        fVar.l(y9.a.b(context2, typedArrayD, 11));
        fVar.n(y9.a.a(context2, typedArrayD, 14));
        fVar.m(typedArrayD.getDimension(13, 0.0f));
        fVar.v(typedArrayD.getBoolean(26, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fVar.v(typedArrayD.getBoolean(21, false));
        }
        fVar.q(y9.a.b(context2, typedArrayD, 20));
        fVar.u(y9.a.a(context2, typedArrayD, 25));
        fVar.s(typedArrayD.getDimension(23, 0.0f));
        fVar.i(typedArrayD.getBoolean(4, false));
        fVar.k(typedArrayD.getBoolean(7, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fVar.k(typedArrayD.getBoolean(6, false));
        }
        fVar.j(y9.a.b(context2, typedArrayD, 5));
        fVar.C = h.a(context2, typedArrayD, 31);
        fVar.D = h.a(context2, typedArrayD, 27);
        float dimension3 = typedArrayD.getDimension(17, 0.0f);
        if (fVar.E != dimension3) {
            fVar.E = dimension3;
            fVar.invalidateSelf();
            fVar.g();
        }
        fVar.x(typedArrayD.getDimension(29, 0.0f));
        fVar.w(typedArrayD.getDimension(28, 0.0f));
        float dimension4 = typedArrayD.getDimension(33, 0.0f);
        if (fVar.H != dimension4) {
            fVar.H = dimension4;
            fVar.invalidateSelf();
            fVar.g();
        }
        float dimension5 = typedArrayD.getDimension(32, 0.0f);
        if (fVar.I != dimension5) {
            fVar.I = dimension5;
            fVar.invalidateSelf();
            fVar.g();
        }
        fVar.t(typedArrayD.getDimension(24, 0.0f));
        fVar.r(typedArrayD.getDimension(22, 0.0f));
        float dimension6 = typedArrayD.getDimension(10, 0.0f);
        if (fVar.L != dimension6) {
            fVar.L = dimension6;
            fVar.invalidateSelf();
            fVar.g();
        }
        fVar.f343438x1 = typedArrayD.getDimensionPixelSize(2, Integer.MAX_VALUE);
        typedArrayD.recycle();
        setChipDrawable(fVar);
        c cVar = new c(this, this);
        this.f26106q = cVar;
        o1.l(this, cVar);
        setOutlineProvider(new r9.b(this));
        setChecked(this.f26101i);
        fVar.f343435w1 = false;
        setText(fVar.f343416m);
        setEllipsize(fVar.f343433v1);
        setIncludeFontPadding(false);
        if (getTextAppearance() != null) {
            g(getTextAppearance());
        }
        setSingleLine();
        setGravity(8388627);
        f();
    }

    public void setCheckedIconVisible(boolean z16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.k(z16);
        }
    }

    public void setChipIconVisible(boolean z16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.o(z16);
        }
    }

    public void setCloseIconVisible(boolean z16) {
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.v(z16);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i16) {
        super.setTextAppearance(context, i16);
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.A(new y9.c(fVar.M, i16));
        }
        if (getTextAppearance() != null) {
            getTextAppearance().c(context, getPaint(), this.f26109t);
            g(getTextAppearance());
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i16) {
        super.setTextAppearance(i16);
        f fVar = this.f26097e;
        if (fVar != null) {
            fVar.A(new y9.c(fVar.M, i16));
        }
        if (getTextAppearance() != null) {
            getTextAppearance().c(getContext(), getPaint(), this.f26109t);
            g(getTextAppearance());
        }
    }
}
