package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class t0 {

    /* renamed from: a */
    public final TextView f5561a;

    /* renamed from: b */
    public o2 f5562b;

    /* renamed from: c */
    public o2 f5563c;

    /* renamed from: d */
    public o2 f5564d;

    /* renamed from: e */
    public o2 f5565e;

    /* renamed from: f */
    public o2 f5566f;

    /* renamed from: g */
    public o2 f5567g;

    /* renamed from: h */
    public final u0 f5568h;

    /* renamed from: i */
    public int f5569i = 0;

    /* renamed from: j */
    public Typeface f5570j;

    /* renamed from: k */
    public boolean f5571k;

    public t0(TextView textView) {
        this.f5561a = textView;
        this.f5568h = new u0(textView);
    }

    public static o2 c(Context context, h0 h0Var, int i16) {
        ColorStateList colorStateListK = h0Var.k(context, i16);
        if (colorStateListK == null) {
            return null;
        }
        o2 o2Var = new o2();
        o2Var.f5528d = true;
        o2Var.f5525a = colorStateListK;
        return o2Var;
    }

    public final void a(Drawable drawable, o2 o2Var) {
        if (drawable == null || o2Var == null) {
            return;
        }
        h0.m(drawable, o2Var, this.f5561a.getDrawableState());
    }

    public void b() {
        o2 o2Var = this.f5562b;
        TextView textView = this.f5561a;
        if (o2Var != null || this.f5563c != null || this.f5564d != null || this.f5565e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f5562b);
            a(compoundDrawables[1], this.f5563c);
            a(compoundDrawables[2], this.f5564d);
            a(compoundDrawables[3], this.f5565e);
        }
        if (this.f5566f == null && this.f5567g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f5566f);
        a(compoundDrawablesRelative[2], this.f5567g);
    }

    public void d(AttributeSet attributeSet, int i16) {
        boolean zA;
        boolean z16;
        int i17;
        int resourceId;
        TextView textView = this.f5561a;
        Context context = textView.getContext();
        h0 h0VarF = h0.f();
        q2 q2VarL = q2.l(context, attributeSet, g0.a.f234463i, i16, 0);
        int i18 = q2VarL.i(0, -1);
        if (q2VarL.k(3)) {
            this.f5562b = c(context, h0VarF, q2VarL.i(3, 0));
        }
        if (q2VarL.k(1)) {
            this.f5563c = c(context, h0VarF, q2VarL.i(1, 0));
        }
        if (q2VarL.k(4)) {
            this.f5564d = c(context, h0VarF, q2VarL.i(4, 0));
        }
        if (q2VarL.k(2)) {
            this.f5565e = c(context, h0VarF, q2VarL.i(2, 0));
        }
        int i19 = Build.VERSION.SDK_INT;
        if (q2VarL.k(5)) {
            this.f5566f = c(context, h0VarF, q2VarL.i(5, 0));
        }
        if (q2VarL.k(6)) {
            this.f5567g = c(context, h0VarF, q2VarL.i(6, 0));
        }
        q2VarL.m();
        boolean z17 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr = g0.a.f234479y;
        if (i18 != -1) {
            q2 q2Var = new q2(context, context.obtainStyledAttributes(i18, iArr));
            if (z17 || !q2Var.k(12)) {
                zA = false;
                z16 = false;
            } else {
                zA = q2Var.a(12, false);
                z16 = true;
            }
            i(context, q2Var);
            q2Var.m();
        } else {
            zA = false;
            z16 = false;
        }
        q2 q2Var2 = new q2(context, context.obtainStyledAttributes(attributeSet, iArr, i16, 0));
        if (!z17 && q2Var2.k(12)) {
            zA = q2Var2.a(12, false);
            z16 = true;
        }
        if (i19 >= 28 && q2Var2.k(0) && q2Var2.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        i(context, q2Var2);
        q2Var2.m();
        if (!z17 && z16) {
            textView.setAllCaps(zA);
        }
        Typeface typeface = this.f5570j;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f5569i);
        }
        int[] iArr2 = g0.a.f234464j;
        u0 u0Var = this.f5568h;
        Context context2 = u0Var.f5585j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr2, i16, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            u0Var.f5576a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                for (int i26 = 0; i26 < length; i26++) {
                    iArr3[i26] = typedArrayObtainTypedArray.getDimensionPixelSize(i26, -1);
                }
                u0Var.f5581f = u0Var.b(iArr3);
                u0Var.g();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!u0Var.h()) {
            u0Var.f5576a = 0;
        } else if (u0Var.f5576a == 1) {
            if (!u0Var.f5582g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i17 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i17 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i17, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                u0Var.i(dimension2, dimension3, dimension);
            }
            u0Var.f();
        }
        if (androidx.core.widget.d.f6776d0 && u0Var.f5576a != 0) {
            int[] iArr4 = u0Var.f5581f;
            if (iArr4.length > 0) {
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(u0Var.f5579d), Math.round(u0Var.f5580e), Math.round(u0Var.f5578c), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr4, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, -1);
        typedArrayObtainStyledAttributes2.recycle();
        if (dimensionPixelSize != -1) {
            androidx.core.widget.a0.d(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            androidx.core.widget.a0.e(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 < 0) {
                throw new IllegalArgumentException();
            }
            if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(dimensionPixelSize3 - r1, 1.0f);
            }
        }
    }

    public void e(Context context, int i16) {
        q2 q2Var = new q2(context, context.obtainStyledAttributes(i16, g0.a.f234479y));
        boolean zK = q2Var.k(12);
        TextView textView = this.f5561a;
        if (zK) {
            textView.setAllCaps(q2Var.a(12, false));
        }
        if (q2Var.k(0) && q2Var.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        i(context, q2Var);
        q2Var.m();
        Typeface typeface = this.f5570j;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f5569i);
        }
    }

    public void f(int i16, int i17, int i18, int i19) {
        u0 u0Var = this.f5568h;
        if (u0Var.h()) {
            DisplayMetrics displayMetrics = u0Var.f5585j.getResources().getDisplayMetrics();
            u0Var.i(TypedValue.applyDimension(i19, i16, displayMetrics), TypedValue.applyDimension(i19, i17, displayMetrics), TypedValue.applyDimension(i19, i18, displayMetrics));
            if (u0Var.f()) {
                u0Var.a();
            }
        }
    }

    public void g(int[] iArr, int i16) {
        u0 u0Var = this.f5568h;
        if (u0Var.h()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i16 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = u0Var.f5585j.getResources().getDisplayMetrics();
                    for (int i17 = 0; i17 < length; i17++) {
                        iArrCopyOf[i17] = Math.round(TypedValue.applyDimension(i16, iArr[i17], displayMetrics));
                    }
                }
                u0Var.f5581f = u0Var.b(iArrCopyOf);
                if (!u0Var.g()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                u0Var.f5582g = false;
            }
            if (u0Var.f()) {
                u0Var.a();
            }
        }
    }

    public void h(int i16) {
        u0 u0Var = this.f5568h;
        if (u0Var.h()) {
            if (i16 == 0) {
                u0Var.f5576a = 0;
                u0Var.f5579d = -1.0f;
                u0Var.f5580e = -1.0f;
                u0Var.f5578c = -1.0f;
                u0Var.f5581f = new int[0];
                u0Var.f5577b = false;
                return;
            }
            if (i16 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i16);
            }
            DisplayMetrics displayMetrics = u0Var.f5585j.getResources().getDisplayMetrics();
            u0Var.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u0Var.f()) {
                u0Var.a();
            }
        }
    }

    public final void i(Context context, q2 q2Var) {
        String string;
        this.f5569i = q2Var.h(2, this.f5569i);
        if (q2Var.k(10) || q2Var.k(11)) {
            this.f5570j = null;
            int i16 = q2Var.k(11) ? 11 : 10;
            if (!context.isRestricted()) {
                try {
                    Typeface typefaceG = q2Var.g(i16, this.f5569i, new s0(this, new WeakReference(this.f5561a)));
                    this.f5570j = typefaceG;
                    this.f5571k = typefaceG == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f5570j != null || (string = q2Var.f5552b.getString(i16)) == null) {
                return;
            }
            this.f5570j = Typeface.create(string, this.f5569i);
            return;
        }
        if (q2Var.k(1)) {
            this.f5571k = false;
            int iH = q2Var.h(1, 1);
            if (iH == 1) {
                this.f5570j = Typeface.SANS_SERIF;
            } else if (iH == 2) {
                this.f5570j = Typeface.SERIF;
            } else {
                if (iH != 3) {
                    return;
                }
                this.f5570j = Typeface.MONOSPACE;
            }
        }
    }
}
