package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* loaded from: classes12.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: o */
    public static final int[] f5231o = {R.attr.spinnerMode};

    /* renamed from: d */
    public final d0 f5232d;

    /* renamed from: e */
    public final Context f5233e;

    /* renamed from: f */
    public final f1 f5234f;

    /* renamed from: g */
    public SpinnerAdapter f5235g;

    /* renamed from: h */
    public final boolean f5236h;

    /* renamed from: i */
    public final r0 f5237i;

    /* renamed from: m */
    public int f5238m;

    /* renamed from: n */
    public final Rect f5239n;

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.ix);
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i16 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f5239n;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            d0Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        r0 r0Var = this.f5237i;
        return r0Var != null ? r0Var.f5275i : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        r0 r0Var = this.f5237i;
        if (r0Var == null) {
            return super.getDropDownVerticalOffset();
        }
        if (r0Var.f5278o) {
            return r0Var.f5276m;
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f5237i != null ? this.f5238m : super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        r0 r0Var = this.f5237i;
        return r0Var != null ? r0Var.E.getBackground() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f5237i != null ? this.f5233e : super.getPopupContext();
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        r0 r0Var = this.f5237i;
        return r0Var != null ? r0Var.I : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            return d0Var.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r0 r0Var = this.f5237i;
        if (r0Var == null || !r0Var.isShowing()) {
            return;
        }
        r0Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f5237i == null || View.MeasureSpec.getMode(i16) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i16)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f1 f1Var = this.f5234f;
        if (f1Var == null || !f1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        r0 r0Var = this.f5237i;
        if (r0Var == null) {
            return super.performClick();
        }
        if (r0Var.isShowing()) {
            return true;
        }
        r0Var.show();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            d0Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            d0Var.f(i16);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i16) {
        r0 r0Var = this.f5237i;
        if (r0Var != null) {
            r0Var.f5275i = i16;
        } else {
            super.setDropDownHorizontalOffset(i16);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i16) {
        r0 r0Var = this.f5237i;
        if (r0Var == null) {
            super.setDropDownVerticalOffset(i16);
        } else {
            r0Var.f5276m = i16;
            r0Var.f5278o = true;
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i16) {
        if (this.f5237i != null) {
            this.f5238m = i16;
        } else {
            super.setDropDownWidth(i16);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        r0 r0Var = this.f5237i;
        if (r0Var != null) {
            r0Var.E.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i16) {
        setPopupBackgroundDrawable(h0.a.a(getPopupContext(), i16));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        r0 r0Var = this.f5237i;
        if (r0Var != null) {
            r0Var.I = charSequence;
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            d0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f5232d;
        if (d0Var != null) {
            d0Var.i(mode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r10, android.util.AttributeSet r11, int r12) throws java.lang.Throwable {
        /*
            r9 = this;
            r9.<init>(r10, r11, r12)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r9.f5239n = r0
            int[] r0 = g0.a.f234477w
            r1 = 0
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r11, r0, r12, r1)
            androidx.appcompat.widget.d0 r3 = new androidx.appcompat.widget.d0
            r3.<init>(r9)
            r9.f5232d = r3
            r3 = 4
            int r3 = r2.getResourceId(r3, r1)
            r4 = 0
            if (r3 == 0) goto L28
            k0.d r5 = new k0.d
            r5.<init>(r10, r3)
            r9.f5233e = r5
            goto L2a
        L28:
            r9.f5233e = r4
        L2a:
            android.content.Context r3 = r9.f5233e
            r5 = 1
            if (r3 == 0) goto L86
            r3 = -1
            int[] r6 = androidx.appcompat.widget.AppCompatSpinner.f5231o     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L4b
            android.content.res.TypedArray r6 = r10.obtainStyledAttributes(r11, r6, r12, r1)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L4b
            boolean r7 = r6.hasValue(r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L4c
            if (r7 == 0) goto L4e
            int r3 = r6.getInt(r1, r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L4c
            goto L4e
        L41:
            r10 = move-exception
            r4 = r6
            goto L45
        L44:
            r10 = move-exception
        L45:
            if (r4 == 0) goto L4a
            r4.recycle()
        L4a:
            throw r10
        L4b:
            r6 = r4
        L4c:
            if (r6 == 0) goto L51
        L4e:
            r6.recycle()
        L51:
            if (r3 != r5) goto L86
            androidx.appcompat.widget.r0 r3 = new androidx.appcompat.widget.r0
            android.content.Context r6 = r9.f5233e
            r3.<init>(r9, r6, r11, r12)
            android.content.Context r6 = r9.f5233e
            androidx.appcompat.widget.q2 r0 = androidx.appcompat.widget.q2.l(r6, r11, r0, r12, r1)
            android.content.res.TypedArray r6 = r0.f5552b
            r7 = 3
            r8 = -2
            int r6 = r6.getLayoutDimension(r7, r8)
            r9.f5238m = r6
            android.graphics.drawable.Drawable r6 = r0.e(r5)
            android.widget.PopupWindow r7 = r3.E
            r7.setBackgroundDrawable(r6)
            r6 = 2
            java.lang.String r6 = r2.getString(r6)
            r3.I = r6
            r0.m()
            r9.f5237i = r3
            androidx.appcompat.widget.m0 r0 = new androidx.appcompat.widget.m0
            r0.<init>(r9, r9, r3)
            r9.f5234f = r0
        L86:
            java.lang.CharSequence[] r0 = r2.getTextArray(r1)
            if (r0 == 0) goto L9d
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r10, r3, r0)
            r10 = 2131499597(0x7f0c1a4d, float:1.8622848E38)
            r1.setDropDownViewResource(r10)
            r9.setAdapter(r1)
        L9d:
            r2.recycle()
            r9.f5236h = r5
            android.widget.SpinnerAdapter r10 = r9.f5235g
            if (r10 == 0) goto Lab
            r9.setAdapter(r10)
            r9.f5235g = r4
        Lab:
            androidx.appcompat.widget.d0 r10 = r9.f5232d
            r10.d(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f5236h) {
            this.f5235g = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        r0 r0Var = this.f5237i;
        if (r0Var != null) {
            Context context = this.f5233e;
            if (context == null) {
                context = getContext();
            }
            r0Var.d(new n0(spinnerAdapter, context.getTheme()));
        }
    }
}
