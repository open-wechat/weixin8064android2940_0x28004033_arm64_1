package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class SwitchCompat extends CompoundButton {
    public static final Property T = new l2(Float.class, "thumbPos");
    public static final int[] U = {R.attr.state_checked};
    public float A;
    public final VelocityTracker B;
    public final int C;
    public float D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f5315J;
    public int K;
    public final TextPaint L;
    public ColorStateList M;
    public Layout N;
    public Layout P;
    public TransformationMethod Q;
    public ObjectAnimator R;
    public final Rect S;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f5316d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f5317e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f5318f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5319g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5320h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f5321i;

    /* renamed from: m, reason: collision with root package name */
    public ColorStateList f5322m;

    /* renamed from: n, reason: collision with root package name */
    public PorterDuff.Mode f5323n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5324o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5325p;

    /* renamed from: q, reason: collision with root package name */
    public int f5326q;

    /* renamed from: r, reason: collision with root package name */
    public int f5327r;

    /* renamed from: s, reason: collision with root package name */
    public int f5328s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5329t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f5330u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f5331v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5332w;

    /* renamed from: x, reason: collision with root package name */
    public int f5333x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5334y;

    /* renamed from: z, reason: collision with root package name */
    public float f5335z;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.f35259jb);
    }

    private boolean getTargetCheckedState() {
        return this.D > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((h3.a(this) ? 1.0f - this.D : this.D) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f5321i;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.S;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f5316d;
        Rect rectB = drawable2 != null ? y0.b(drawable2) : y0.f5597a;
        return ((((this.E - this.G) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    public final void a() {
        Drawable drawable = this.f5316d;
        if (drawable != null) {
            if (this.f5319g || this.f5320h) {
                Drawable drawableMutate = drawable.mutate();
                this.f5316d = drawableMutate;
                if (this.f5319g) {
                    y3.b.h(drawableMutate, this.f5317e);
                }
                if (this.f5320h) {
                    y3.b.i(this.f5316d, this.f5318f);
                }
                if (this.f5316d.isStateful()) {
                    this.f5316d.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f5321i;
        if (drawable != null) {
            if (this.f5324o || this.f5325p) {
                Drawable drawableMutate = drawable.mutate();
                this.f5321i = drawableMutate;
                if (this.f5324o) {
                    y3.b.h(drawableMutate, this.f5322m);
                }
                if (this.f5325p) {
                    y3.b.i(this.f5321i, this.f5323n);
                }
                if (this.f5321i.isStateful()) {
                    this.f5321i.setState(getDrawableState());
                }
            }
        }
    }

    public final Layout c(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.Q;
        if (transformationMethod != null) {
            charSequence = ((j0.a) transformationMethod).getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        return new StaticLayout(charSequence2, this.L, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i16;
        int i17;
        int i18 = this.H;
        int i19 = this.I;
        int i26 = this.f5315J;
        int i27 = this.K;
        int thumbOffset = getThumbOffset() + i18;
        Drawable drawable = this.f5316d;
        Rect rectB = drawable != null ? y0.b(drawable) : y0.f5597a;
        Drawable drawable2 = this.f5321i;
        Rect rect = this.S;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i28 = rect.left;
            thumbOffset += i28;
            if (rectB != null) {
                int i29 = rectB.left;
                if (i29 > i28) {
                    i18 += i29 - i28;
                }
                int i36 = rectB.top;
                int i37 = rect.top;
                i16 = i36 > i37 ? (i36 - i37) + i19 : i19;
                int i38 = rectB.right;
                int i39 = rect.right;
                if (i38 > i39) {
                    i26 -= i38 - i39;
                }
                int i46 = rectB.bottom;
                int i47 = rect.bottom;
                if (i46 > i47) {
                    i17 = i27 - (i46 - i47);
                }
                this.f5321i.setBounds(i18, i16, i26, i17);
            } else {
                i16 = i19;
            }
            i17 = i27;
            this.f5321i.setBounds(i18, i16, i26, i17);
        }
        Drawable drawable3 = this.f5316d;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i48 = thumbOffset - rect.left;
            int i49 = thumbOffset + this.G + rect.right;
            this.f5316d.setBounds(i48, i19, i49, i27);
            Drawable background = getBackground();
            if (background != null) {
                y3.b.f(background, i48, i19, i49, i27);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f16, float f17) {
        super.drawableHotspotChanged(f16, f17);
        Drawable drawable = this.f5316d;
        if (drawable != null) {
            y3.b.e(drawable, f16, f17);
        }
        Drawable drawable2 = this.f5321i;
        if (drawable2 != null) {
            y3.b.e(drawable2, f16, f17);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5316d;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f5321i;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!h3.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.E;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f5328s : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (h3.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.E;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f5328s : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f5332w;
    }

    public boolean getSplitTrack() {
        return this.f5329t;
    }

    public int getSwitchMinWidth() {
        return this.f5327r;
    }

    public int getSwitchPadding() {
        return this.f5328s;
    }

    public CharSequence getTextOff() {
        return this.f5331v;
    }

    public CharSequence getTextOn() {
        return this.f5330u;
    }

    public Drawable getThumbDrawable() {
        return this.f5316d;
    }

    public int getThumbTextPadding() {
        return this.f5326q;
    }

    public ColorStateList getThumbTintList() {
        return this.f5317e;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5318f;
    }

    public Drawable getTrackDrawable() {
        return this.f5321i;
    }

    public ColorStateList getTrackTintList() {
        return this.f5322m;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5323n;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5316d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5321i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.R;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.R.end();
        this.R = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i16) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i16 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5321i;
        Rect rect = this.S;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i16 = this.I;
        int i17 = this.K;
        int i18 = i16 + rect.top;
        int i19 = i17 - rect.bottom;
        Drawable drawable2 = this.f5316d;
        if (drawable != null) {
            if (!this.f5329t || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = y0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.N : this.P;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.M;
            TextPaint textPaint = this.L;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i18 + i19) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.f5330u : this.f5331v;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(text);
        sb6.append(' ');
        sb6.append(charSequence);
        accessibilityNodeInfo.setText(sb6);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iMax;
        int width;
        int paddingLeft;
        int i26;
        int paddingTop;
        int height;
        super.onLayout(z16, i16, i17, i18, i19);
        int iMax2 = 0;
        if (this.f5316d != null) {
            Drawable drawable = this.f5321i;
            Rect rect = this.S;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = y0.b(this.f5316d);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (h3.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.E + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.E) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i26 = this.F;
            paddingTop = paddingTop2 - (i26 / 2);
        } else {
            if (gravity == 80) {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.F;
                this.H = paddingLeft;
                this.I = paddingTop;
                this.K = height;
                this.f5315J = width;
            }
            paddingTop = getPaddingTop();
            i26 = this.F;
        }
        height = i26 + paddingTop;
        this.H = paddingLeft;
        this.I = paddingTop;
        this.K = height;
        this.f5315J = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f5332w) {
            if (this.N == null) {
                this.N = c(this.f5330u);
            }
            if (this.P == null) {
                this.P = c(this.f5331v);
            }
        }
        Drawable drawable = this.f5316d;
        int intrinsicHeight2 = 0;
        Rect rect = this.S;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f5316d.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f5316d.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.G = Math.max(this.f5332w ? Math.max(this.N.getWidth(), this.P.getWidth()) + (this.f5326q * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f5321i;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f5321i.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f5316d;
        if (drawable3 != null) {
            Rect rectB = y0.b(drawable3);
            iMax = Math.max(iMax, rectB.left);
            iMax2 = Math.max(iMax2, rectB.right);
        }
        int iMax3 = Math.max(this.f5327r, (this.G * 2) + iMax + iMax2);
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.E = iMax3;
        this.F = iMax4;
        super.onMeasure(i16, i17);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f5330u : this.f5331v;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z16) {
        super.setChecked(z16);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.c(this)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) T, zIsChecked ? 1.0f : 0.0f);
                this.R = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.R.setAutoCancel(true);
                this.R.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.R;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.a0.f(this, callback));
    }

    public void setShowText(boolean z16) {
        if (this.f5332w != z16) {
            this.f5332w = z16;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z16) {
        this.f5329t = z16;
        invalidate();
    }

    public void setSwitchMinWidth(int i16) {
        this.f5327r = i16;
        requestLayout();
    }

    public void setSwitchPadding(int i16) {
        this.f5328s = i16;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.L;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f5331v = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f5330u = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5316d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5316d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f16) {
        this.D = f16;
        invalidate();
    }

    public void setThumbResource(int i16) {
        setThumbDrawable(h0.a.a(getContext(), i16));
    }

    public void setThumbTextPadding(int i16) {
        this.f5326q = i16;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5317e = colorStateList;
        this.f5319g = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5318f = mode;
        this.f5320h = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5321i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5321i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i16) {
        setTrackDrawable(h0.a.a(getContext(), i16));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5322m = colorStateList;
        this.f5324o = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5323n = mode;
        this.f5325p = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5316d || drawable == this.f5321i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SwitchCompat(android.content.Context r11, android.util.AttributeSet r12, int r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
