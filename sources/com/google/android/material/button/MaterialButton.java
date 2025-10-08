package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.widget.u;
import com.tencent.mm.R;
import g4.o1;
import g4.y0;
import h0.a;
import java.util.WeakHashMap;
import p9.b;
import v9.d0;
import v9.e0;

/* loaded from: classes12.dex */
public class MaterialButton extends AppCompatButton {

    /* renamed from: f, reason: collision with root package name */
    public final b f26086f;

    /* renamed from: g, reason: collision with root package name */
    public int f26087g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f26088h;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f26089i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f26090m;

    /* renamed from: n, reason: collision with root package name */
    public int f26091n;

    /* renamed from: o, reason: collision with root package name */
    public int f26092o;

    /* renamed from: p, reason: collision with root package name */
    public int f26093p;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35185hb);
    }

    public final boolean a() {
        b bVar = this.f26086f;
        return (bVar == null || bVar.f325814p) ? false : true;
    }

    public final void b() {
        Drawable drawable = this.f26090m;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f26090m = drawableMutate;
            y3.b.h(drawableMutate, this.f26089i);
            PorterDuff.Mode mode = this.f26088h;
            if (mode != null) {
                y3.b.i(this.f26090m, mode);
            }
            int intrinsicWidth = this.f26091n;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f26090m.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f26091n;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f26090m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f26090m;
            int i16 = this.f26092o;
            drawable2.setBounds(i16, 0, intrinsicWidth + i16, intrinsicHeight);
        }
        u.e(this, this.f26090m, null, null, null);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f26086f.f325804f;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f26090m;
    }

    public int getIconGravity() {
        return this.f26093p;
    }

    public int getIconPadding() {
        return this.f26087g;
    }

    public int getIconSize() {
        return this.f26091n;
    }

    public ColorStateList getIconTint() {
        return this.f26089i;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f26088h;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f26086f.f325809k;
        }
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f26086f.f325808j;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f26086f.f325805g;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f26086f.f325807i : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f26086f.f325806h : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f26090m == null || this.f26093p != 2) {
            return;
        }
        int iMeasureText = (int) getPaint().measureText(getText().toString());
        int intrinsicWidth = this.f26091n;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f26090m.getIntrinsicWidth();
        }
        int measuredWidth = getMeasuredWidth() - iMeasureText;
        WeakHashMap weakHashMap = o1.f235921a;
        int iE = ((((measuredWidth - y0.e(this)) - intrinsicWidth) - this.f26087g) - y0.f(this)) / 2;
        if (y0.d(this) == 1) {
            iE = -iE;
        }
        if (this.f26092o != iE) {
            this.f26092o = iE;
            b();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        if (!a()) {
            super.setBackgroundColor(i16);
            return;
        }
        GradientDrawable gradientDrawable = this.f26086f.f325811m;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i16);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        b bVar = this.f26086f;
        bVar.f325814p = true;
        ColorStateList colorStateList = bVar.f325807i;
        MaterialButton materialButton = bVar.f325799a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(bVar.f325806h);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i16) {
        setBackgroundDrawable(i16 != 0 ? a.a(getContext(), i16) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCornerRadius(int i16) {
        if (a()) {
            b bVar = this.f26086f;
            if (bVar.f325804f != i16) {
                bVar.f325804f = i16;
                GradientDrawable gradientDrawable = bVar.f325811m;
                if (gradientDrawable == null || bVar.f325812n == null || bVar.f325813o == null) {
                    return;
                }
                float f16 = i16 + 1.0E-5f;
                gradientDrawable.setCornerRadius(f16);
                bVar.f325812n.setCornerRadius(f16);
                bVar.f325813o.setCornerRadius(f16);
            }
        }
    }

    public void setCornerRadiusResource(int i16) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i16));
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f26090m != drawable) {
            this.f26090m = drawable;
            b();
        }
    }

    public void setIconGravity(int i16) {
        this.f26093p = i16;
    }

    public void setIconPadding(int i16) {
        if (this.f26087g != i16) {
            this.f26087g = i16;
            setCompoundDrawablePadding(i16);
        }
    }

    public void setIconResource(int i16) {
        setIcon(i16 != 0 ? a.a(getContext(), i16) : null);
    }

    public void setIconSize(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f26091n != i16) {
            this.f26091n = i16;
            b();
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f26089i != colorStateList) {
            this.f26089i = colorStateList;
            b();
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f26088h != mode) {
            this.f26088h = mode;
            b();
        }
    }

    public void setIconTintResource(int i16) {
        Context context = getContext();
        Object obj = a.f257187a;
        setIconTint(context.getColorStateList(i16));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            b bVar = this.f26086f;
            if (bVar.f325809k != colorStateList) {
                bVar.f325809k = colorStateList;
                MaterialButton materialButton = bVar.f325799a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i16) {
        if (a()) {
            Context context = getContext();
            Object obj = a.f257187a;
            setRippleColor(context.getColorStateList(i16));
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            b bVar = this.f26086f;
            if (bVar.f325808j != colorStateList) {
                bVar.f325808j = colorStateList;
                Paint paint = bVar.f325810l;
                MaterialButton materialButton = bVar.f325799a;
                paint.setColor(colorStateList != null ? colorStateList.getColorForState(materialButton.getDrawableState(), 0) : 0);
                if (bVar.f325812n != null) {
                    materialButton.setInternalBackground(bVar.a());
                }
            }
        }
    }

    public void setStrokeColorResource(int i16) {
        if (a()) {
            Context context = getContext();
            Object obj = a.f257187a;
            setStrokeColor(context.getColorStateList(i16));
        }
    }

    public void setStrokeWidth(int i16) {
        if (a()) {
            b bVar = this.f26086f;
            if (bVar.f325805g != i16) {
                bVar.f325805g = i16;
                bVar.f325810l.setStrokeWidth(i16);
                if (bVar.f325812n != null) {
                    bVar.f325799a.setInternalBackground(bVar.a());
                }
            }
        }
    }

    public void setStrokeWidthResource(int i16) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i16));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        boolean zA = a();
        b bVar = this.f26086f;
        if (!zA) {
            if (bVar != null) {
                super.setSupportBackgroundTintList(colorStateList);
            }
        } else if (bVar.f325807i != colorStateList) {
            bVar.f325807i = colorStateList;
            bVar.b();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        boolean zA = a();
        b bVar = this.f26086f;
        if (!zA) {
            if (bVar != null) {
                super.setSupportBackgroundTintMode(mode);
            }
        } else if (bVar.f325806h != mode) {
            bVar.f325806h = mode;
            bVar.b();
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296764n, i16, R.style.f50276va, new int[0]);
        this.f26087g = typedArrayD.getDimensionPixelSize(9, 0);
        this.f26088h = e0.a(typedArrayD.getInt(12, -1), PorterDuff.Mode.SRC_IN);
        this.f26089i = y9.a.a(getContext(), typedArrayD, 11);
        this.f26090m = y9.a.b(getContext(), typedArrayD, 7);
        this.f26093p = typedArrayD.getInteger(8, 1);
        this.f26091n = typedArrayD.getDimensionPixelSize(10, 0);
        b bVar = new b(this);
        this.f26086f = bVar;
        bVar.f325800b = typedArrayD.getDimensionPixelOffset(0, 0);
        bVar.f325801c = typedArrayD.getDimensionPixelOffset(1, 0);
        bVar.f325802d = typedArrayD.getDimensionPixelOffset(2, 0);
        bVar.f325803e = typedArrayD.getDimensionPixelOffset(3, 0);
        bVar.f325804f = typedArrayD.getDimensionPixelSize(6, 0);
        bVar.f325805g = typedArrayD.getDimensionPixelSize(15, 0);
        bVar.f325806h = e0.a(typedArrayD.getInt(5, -1), PorterDuff.Mode.SRC_IN);
        MaterialButton materialButton = bVar.f325799a;
        bVar.f325807i = y9.a.a(materialButton.getContext(), typedArrayD, 4);
        bVar.f325808j = y9.a.a(materialButton.getContext(), typedArrayD, 14);
        bVar.f325809k = y9.a.a(materialButton.getContext(), typedArrayD, 13);
        Paint paint = bVar.f325810l;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bVar.f325805g);
        ColorStateList colorStateList = bVar.f325808j;
        paint.setColor(colorStateList != null ? colorStateList.getColorForState(materialButton.getDrawableState(), 0) : 0);
        WeakHashMap weakHashMap = o1.f235921a;
        int iF = y0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = y0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        materialButton.setInternalBackground(bVar.a());
        y0.k(materialButton, iF + bVar.f325800b, paddingTop + bVar.f325802d, iE + bVar.f325801c, paddingBottom + bVar.f325803e);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f26087g);
        b();
    }
}
