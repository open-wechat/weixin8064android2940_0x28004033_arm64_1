package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.q2;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.tencent.mm.R;
import g4.a1;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.WeakHashMap;
import u3.j;
import v9.d0;
import v9.e0;

/* loaded from: classes12.dex */
public class TextInputLayout extends LinearLayout {
    public final float A;
    public final float B;
    public int C;
    public final int D;
    public final int E;
    public int F;
    public int G;
    public Drawable H;
    public final Rect I;

    /* renamed from: J */
    public final RectF f26192J;
    public Typeface K;
    public boolean L;
    public Drawable M;
    public CharSequence N;
    public CheckableImageButton P;
    public boolean Q;
    public Drawable R;
    public Drawable S;
    public ColorStateList T;
    public boolean U;
    public PorterDuff.Mode V;
    public boolean W;

    /* renamed from: d */
    public final FrameLayout f26193d;

    /* renamed from: e */
    public EditText f26194e;

    /* renamed from: f */
    public CharSequence f26195f;

    /* renamed from: g */
    public final c f26196g;

    /* renamed from: h */
    public boolean f26197h;

    /* renamed from: i */
    public int f26198i;

    /* renamed from: l1 */
    public final int f26199l1;

    /* renamed from: m */
    public boolean f26200m;

    /* renamed from: n */
    public TextView f26201n;

    /* renamed from: o */
    public final int f26202o;

    /* renamed from: p */
    public final int f26203p;

    /* renamed from: p0 */
    public ColorStateList f26204p0;

    /* renamed from: p1 */
    public int f26205p1;

    /* renamed from: q */
    public boolean f26206q;

    /* renamed from: q1 */
    public final int f26207q1;

    /* renamed from: r */
    public CharSequence f26208r;

    /* renamed from: r1 */
    public boolean f26209r1;

    /* renamed from: s */
    public boolean f26210s;

    /* renamed from: s1 */
    public final v9.f f26211s1;

    /* renamed from: t */
    public GradientDrawable f26212t;

    /* renamed from: t1 */
    public boolean f26213t1;

    /* renamed from: u */
    public final int f26214u;

    /* renamed from: u1 */
    public ValueAnimator f26215u1;

    /* renamed from: v */
    public final int f26216v;

    /* renamed from: v1 */
    public boolean f26217v1;

    /* renamed from: w */
    public int f26218w;

    /* renamed from: w1 */
    public boolean f26219w1;

    /* renamed from: x */
    public final int f26220x;

    /* renamed from: x0 */
    public ColorStateList f26221x0;

    /* renamed from: y */
    public final float f26222y;

    /* renamed from: y0 */
    public final int f26223y0;

    /* renamed from: z */
    public final float f26224z;

    /* loaded from: classes11.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* renamed from: f */
        public CharSequence f26225f;

        /* renamed from: g */
        public boolean f26226g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f26225f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f26226g = parcel.readInt() == 1;
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f26225f) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            TextUtils.writeToParcel(this.f26225f, parcel, i16);
            parcel.writeInt(this.f26226g ? 1 : 0);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ka);
    }

    private Drawable getBoxBackground() {
        int i16 = this.f26218w;
        if (i16 == 1 || i16 == 2) {
            return this.f26212t;
        }
        throw new IllegalStateException();
    }

    private float[] getCornerRadiiAsArray() {
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z16 = y0.d(this) == 1;
        float f16 = this.A;
        float f17 = this.B;
        float f18 = this.f26222y;
        float f19 = this.f26224z;
        return !z16 ? new float[]{f18, f18, f19, f19, f16, f16, f17, f17} : new float[]{f19, f19, f18, f18, f17, f17, f16, f16};
    }

    public static void i(ViewGroup viewGroup, boolean z16) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            childAt.setEnabled(z16);
            if (childAt instanceof ViewGroup) {
                i((ViewGroup) childAt, z16);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f26194e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        boolean z16 = editText instanceof TextInputEditText;
        this.f26194e = editText;
        f();
        setTextInputAccessibilityDelegate(new g(this));
        EditText editText2 = this.f26194e;
        boolean z17 = editText2 != null && (editText2.getTransformationMethod() instanceof PasswordTransformationMethod);
        v9.f fVar = this.f26211s1;
        if (!z17) {
            Typeface typeface = this.f26194e.getTypeface();
            fVar.f380299t = typeface;
            fVar.f380298s = typeface;
            fVar.i();
        }
        float textSize = this.f26194e.getTextSize();
        if (fVar.f380288i != textSize) {
            fVar.f380288i = textSize;
            fVar.i();
        }
        int gravity = this.f26194e.getGravity();
        int i16 = (gravity & (-113)) | 48;
        if (fVar.f380287h != i16) {
            fVar.f380287h = i16;
            fVar.i();
        }
        if (fVar.f380286g != gravity) {
            fVar.f380286g = gravity;
            fVar.i();
        }
        this.f26194e.addTextChangedListener(new d(this));
        if (this.f26204p0 == null) {
            this.f26204p0 = this.f26194e.getHintTextColors();
        }
        if (this.f26206q) {
            if (TextUtils.isEmpty(this.f26208r)) {
                CharSequence hint = this.f26194e.getHint();
                this.f26195f = hint;
                setHint(hint);
                this.f26194e.setHint((CharSequence) null);
            }
            this.f26210s = true;
        }
        if (this.f26201n != null) {
            k(this.f26194e.getText().length());
        }
        this.f26196g.b();
        o();
        n(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f26208r)) {
            return;
        }
        this.f26208r = charSequence;
        v9.f fVar = this.f26211s1;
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
        if (this.f26209r1) {
            return;
        }
        g();
    }

    public void a(float f16) {
        v9.f fVar = this.f26211s1;
        if (fVar.f380282c == f16) {
            return;
        }
        if (this.f26215u1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f26215u1 = valueAnimator;
            valueAnimator.setInterpolator(m9.a.f303589b);
            this.f26215u1.setDuration(167L);
            this.f26215u1.addUpdateListener(new f(this));
        }
        this.f26215u1.setFloatValues(fVar.f380282c, f16);
        this.f26215u1.start();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i16, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f26193d;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m();
        setEditText((EditText) view);
    }

    public final void b() {
        int i16;
        Drawable drawable;
        if (this.f26212t == null) {
            return;
        }
        int i17 = this.f26218w;
        if (i17 == 1) {
            this.C = 0;
        } else if (i17 == 2 && this.f26205p1 == 0) {
            this.f26205p1 = this.f26221x0.getColorForState(getDrawableState(), this.f26221x0.getDefaultColor());
        }
        EditText editText = this.f26194e;
        if (editText != null && this.f26218w == 2) {
            if (editText.getBackground() != null) {
                this.H = this.f26194e.getBackground();
            }
            EditText editText2 = this.f26194e;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.q(editText2, null);
        }
        EditText editText3 = this.f26194e;
        if (editText3 != null && this.f26218w == 1 && (drawable = this.H) != null) {
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.q(editText3, drawable);
        }
        int i18 = this.C;
        if (i18 > -1 && (i16 = this.F) != 0) {
            this.f26212t.setStroke(i18, i16);
        }
        this.f26212t.setCornerRadii(getCornerRadiiAsArray());
        this.f26212t.setColor(this.G);
        invalidate();
    }

    public final void c() {
        Drawable drawable = this.M;
        if (drawable != null) {
            if (this.U || this.W) {
                Drawable drawableMutate = drawable.mutate();
                this.M = drawableMutate;
                if (this.U) {
                    y3.b.h(drawableMutate, this.T);
                }
                if (this.W) {
                    y3.b.i(this.M, this.V);
                }
                CheckableImageButton checkableImageButton = this.P;
                if (checkableImageButton != null) {
                    Drawable drawable2 = checkableImageButton.getDrawable();
                    Drawable drawable3 = this.M;
                    if (drawable2 != drawable3) {
                        this.P.setImageDrawable(drawable3);
                    }
                }
            }
        }
    }

    public final int d() {
        float f16;
        if (!this.f26206q) {
            return 0;
        }
        int i16 = this.f26218w;
        v9.f fVar = this.f26211s1;
        if (i16 == 0 || i16 == 1) {
            TextPaint textPaint = fVar.E;
            textPaint.setTextSize(fVar.f380289j);
            textPaint.setTypeface(fVar.f380298s);
            f16 = -textPaint.ascent();
        } else {
            if (i16 != 2) {
                return 0;
            }
            TextPaint textPaint2 = fVar.E;
            textPaint2.setTextSize(fVar.f380289j);
            textPaint2.setTypeface(fVar.f380298s);
            f16 = (-textPaint2.ascent()) / 2.0f;
        }
        return (int) f16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i16) {
        EditText editText;
        if (this.f26195f == null || (editText = this.f26194e) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i16);
            return;
        }
        boolean z16 = this.f26210s;
        this.f26210s = false;
        CharSequence hint = editText.getHint();
        this.f26194e.setHint(this.f26195f);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i16);
        } finally {
            this.f26194e.setHint(hint);
            this.f26210s = z16;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f26219w1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f26219w1 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        GradientDrawable gradientDrawable = this.f26212t;
        if (gradientDrawable != null) {
            gradientDrawable.draw(canvas);
        }
        super.draw(canvas);
        if (this.f26206q) {
            this.f26211s1.d(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f26217v1) {
            return;
        }
        this.f26217v1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        WeakHashMap weakHashMap = o1.f235921a;
        n(a1.c(this) && isEnabled(), false);
        l();
        p();
        q();
        v9.f fVar = this.f26211s1;
        if (fVar != null ? fVar.o(drawableState) | false : false) {
            invalidate();
        }
        this.f26217v1 = false;
    }

    public final boolean e() {
        return this.f26206q && !TextUtils.isEmpty(this.f26208r) && (this.f26212t instanceof a);
    }

    public final void f() {
        int i16 = this.f26218w;
        if (i16 == 0) {
            this.f26212t = null;
        } else if (i16 == 2 && this.f26206q && !(this.f26212t instanceof a)) {
            this.f26212t = new a();
        } else if (!(this.f26212t instanceof GradientDrawable)) {
            this.f26212t = new GradientDrawable();
        }
        if (this.f26218w != 0) {
            m();
        }
        p();
    }

    public final void g() {
        float fMeasureText;
        float f16;
        float f17;
        if (e()) {
            RectF rectF = this.f26192J;
            v9.f fVar = this.f26211s1;
            boolean zB = fVar.b(fVar.f380301v);
            float fMeasureText2 = 0.0f;
            TextPaint textPaint = fVar.E;
            Rect rect = fVar.f380284e;
            if (zB) {
                float f18 = rect.right;
                if (fVar.f380301v == null) {
                    fMeasureText = 0.0f;
                } else {
                    textPaint.setTextSize(fVar.f380289j);
                    textPaint.setTypeface(fVar.f380298s);
                    CharSequence charSequence = fVar.f380301v;
                    fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
                }
                f16 = f18 - fMeasureText;
            } else {
                f16 = rect.left;
            }
            rectF.left = f16;
            rectF.top = rect.top;
            if (zB) {
                f17 = rect.right;
            } else {
                if (fVar.f380301v != null) {
                    textPaint.setTextSize(fVar.f380289j);
                    textPaint.setTypeface(fVar.f380298s);
                    CharSequence charSequence2 = fVar.f380301v;
                    fMeasureText2 = textPaint.measureText(charSequence2, 0, charSequence2.length());
                }
                f17 = f16 + fMeasureText2;
            }
            rectF.right = f17;
            float f19 = rect.top;
            textPaint.setTextSize(fVar.f380289j);
            textPaint.setTypeface(fVar.f380298s);
            float f26 = f19 + (-textPaint.ascent());
            float f27 = rectF.left;
            float f28 = this.f26216v;
            rectF.left = f27 - f28;
            rectF.top -= f28;
            rectF.right += f28;
            rectF.bottom = f26 + f28;
            a aVar = (a) this.f26212t;
            aVar.getClass();
            aVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public int getBoxBackgroundColor() {
        return this.G;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.A;
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.B;
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f26224z;
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f26222y;
    }

    public int getBoxStrokeColor() {
        return this.f26205p1;
    }

    public int getCounterMaxLength() {
        return this.f26198i;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f26197h && this.f26200m && (textView = this.f26201n) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f26204p0;
    }

    public EditText getEditText() {
        return this.f26194e;
    }

    public CharSequence getError() {
        c cVar = this.f26196g;
        if (cVar.f26246l) {
            return cVar.f26245k;
        }
        return null;
    }

    public int getErrorCurrentTextColors() {
        TextView textView = this.f26196g.f26247m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final int getErrorTextCurrentColor() {
        TextView textView = this.f26196g.f26247m;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHelperText() {
        c cVar = this.f26196g;
        if (cVar.f26250p) {
            return cVar.f26249o;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.f26196g.f26251q;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f26206q) {
            return this.f26208r;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        v9.f fVar = this.f26211s1;
        TextPaint textPaint = fVar.E;
        textPaint.setTextSize(fVar.f380289j);
        textPaint.setTypeface(fVar.f380298s);
        return -textPaint.ascent();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.f26211s1.e();
    }

    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.N;
    }

    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.M;
    }

    public Typeface getTypeface() {
        return this.K;
    }

    public void h(boolean z16) {
        if (this.L) {
            int selectionEnd = this.f26194e.getSelectionEnd();
            EditText editText = this.f26194e;
            if (editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                this.f26194e.setTransformationMethod(null);
                this.Q = true;
            } else {
                this.f26194e.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.Q = false;
            }
            this.P.setChecked(this.Q);
            if (z16) {
                this.P.jumpDrawablesToCurrentState();
            }
            this.f26194e.setSelection(selectionEnd);
        }
    }

    public void j(TextView textView, int i16) {
        boolean z16 = true;
        try {
            textView.setTextAppearance(i16);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z16 = false;
            }
        } catch (Exception unused) {
        }
        if (z16) {
            textView.setTextAppearance(R.style.qe);
            Context context = getContext();
            Object obj = j.f369215a;
            textView.setTextColor(u3.f.a(context, R.color.jl));
        }
    }

    public void k(int i16) {
        boolean z16 = this.f26200m;
        if (this.f26198i == -1) {
            this.f26201n.setText(String.valueOf(i16));
            this.f26201n.setContentDescription(null);
            this.f26200m = false;
        } else {
            TextView textView = this.f26201n;
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.a(textView) == 1) {
                a1.f(this.f26201n, 0);
            }
            boolean z17 = i16 > this.f26198i;
            this.f26200m = z17;
            if (z16 != z17) {
                j(this.f26201n, z17 ? this.f26202o : this.f26203p);
                if (this.f26200m) {
                    a1.f(this.f26201n, 1);
                }
            }
            this.f26201n.setText(getContext().getString(R.string.ax8, Integer.valueOf(i16), Integer.valueOf(this.f26198i)));
            this.f26201n.setContentDescription(getContext().getString(R.string.ax7, Integer.valueOf(i16), Integer.valueOf(this.f26198i)));
        }
        if (this.f26194e == null || z16 == this.f26200m) {
            return;
        }
        n(false, false);
        q();
        l();
    }

    public void l() {
        Drawable background;
        TextView textView;
        EditText editText = this.f26194e;
        if (editText == null || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.y0.a(background)) {
            background = background.mutate();
        }
        c cVar = this.f26196g;
        if (cVar.e()) {
            TextView textView2 = cVar.f26247m;
            background.setColorFilter(h0.j(textView2 != null ? textView2.getCurrentTextColor() : -1, PorterDuff.Mode.SRC_IN));
        } else if (this.f26200m && (textView = this.f26201n) != null) {
            background.setColorFilter(h0.j(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            background.clearColorFilter();
            this.f26194e.refreshDrawableState();
        }
    }

    public final void m() {
        FrameLayout frameLayout = this.f26193d;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
        int iD = d();
        if (iD != layoutParams.topMargin) {
            layoutParams.topMargin = iD;
            frameLayout.requestLayout();
        }
    }

    public final void n(boolean z16, boolean z17) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f26194e;
        boolean z18 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f26194e;
        boolean z19 = editText2 != null && editText2.hasFocus();
        c cVar = this.f26196g;
        boolean zE = cVar.e();
        ColorStateList colorStateList2 = this.f26204p0;
        v9.f fVar = this.f26211s1;
        if (colorStateList2 != null) {
            fVar.k(colorStateList2);
            ColorStateList colorStateList3 = this.f26204p0;
            if (fVar.f380290k != colorStateList3) {
                fVar.f380290k = colorStateList3;
                fVar.i();
            }
        }
        if (!zIsEnabled) {
            int i16 = this.f26207q1;
            fVar.k(ColorStateList.valueOf(i16));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i16);
            if (fVar.f380290k != colorStateListValueOf) {
                fVar.f380290k = colorStateListValueOf;
                fVar.i();
            }
        } else if (zE) {
            TextView textView2 = cVar.f26247m;
            fVar.k(textView2 != null ? textView2.getTextColors() : null);
        } else if (this.f26200m && (textView = this.f26201n) != null) {
            fVar.k(textView.getTextColors());
        } else if (z19 && (colorStateList = this.f26221x0) != null) {
            fVar.k(colorStateList);
        }
        if (z18 || (isEnabled() && (z19 || zE))) {
            if (z17 || this.f26209r1) {
                ValueAnimator valueAnimator = this.f26215u1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f26215u1.cancel();
                }
                if (z16 && this.f26213t1) {
                    a(1.0f);
                } else {
                    fVar.m(1.0f);
                }
                this.f26209r1 = false;
                if (e()) {
                    g();
                    return;
                }
                return;
            }
            return;
        }
        if (z17 || !this.f26209r1) {
            ValueAnimator valueAnimator2 = this.f26215u1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f26215u1.cancel();
            }
            if (z16 && this.f26213t1) {
                a(0.0f);
            } else {
                fVar.m(0.0f);
            }
            if (e() && (!((a) this.f26212t).f26228b.isEmpty()) && e()) {
                ((a) this.f26212t).a(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f26209r1 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.o():void");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        EditText editText;
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f26212t != null) {
            p();
        }
        if (!this.f26206q || (editText = this.f26194e) == null) {
            return;
        }
        Rect rect = this.I;
        v9.g.a(this, editText, rect);
        int compoundPaddingLeft = rect.left + this.f26194e.getCompoundPaddingLeft();
        int compoundPaddingRight = rect.right - this.f26194e.getCompoundPaddingRight();
        int i26 = this.f26218w;
        int paddingTop = i26 != 1 ? i26 != 2 ? getPaddingTop() : getBoxBackground().getBounds().top - d() : getBoxBackground().getBounds().top + this.f26220x;
        int compoundPaddingTop = rect.top + this.f26194e.getCompoundPaddingTop();
        int compoundPaddingBottom = rect.bottom - this.f26194e.getCompoundPaddingBottom();
        v9.f fVar = this.f26211s1;
        Rect rect2 = fVar.f380283d;
        boolean z17 = false;
        if (!(rect2.left == compoundPaddingLeft && rect2.top == compoundPaddingTop && rect2.right == compoundPaddingRight && rect2.bottom == compoundPaddingBottom)) {
            rect2.set(compoundPaddingLeft, compoundPaddingTop, compoundPaddingRight, compoundPaddingBottom);
            fVar.C = true;
            fVar.g();
        }
        int paddingBottom = (i19 - i17) - getPaddingBottom();
        Rect rect3 = fVar.f380284e;
        if (rect3.left == compoundPaddingLeft && rect3.top == paddingTop && rect3.right == compoundPaddingRight && rect3.bottom == paddingBottom) {
            z17 = true;
        }
        if (!z17) {
            rect3.set(compoundPaddingLeft, paddingTop, compoundPaddingRight, paddingBottom);
            fVar.C = true;
            fVar.g();
        }
        fVar.i();
        if (!e() || this.f26209r1) {
            return;
        }
        g();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        o();
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        setError(savedState.f26225f);
        if (savedState.f26226g) {
            h(true);
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f26196g.e()) {
            savedState.f26225f = getError();
        }
        savedState.f26226g = this.Q;
        return savedState;
    }

    public final void p() {
        Drawable background;
        if (this.f26218w == 0 || this.f26212t == null || this.f26194e == null || getRight() == 0) {
            return;
        }
        int left = this.f26194e.getLeft();
        EditText editText = this.f26194e;
        int top = 0;
        if (editText != null) {
            int i16 = this.f26218w;
            if (i16 == 1) {
                top = editText.getTop();
            } else if (i16 == 2) {
                top = d() + editText.getTop();
            }
        }
        int right = this.f26194e.getRight();
        int bottom = this.f26194e.getBottom() + this.f26214u;
        if (this.f26218w == 2) {
            int i17 = this.E;
            left += i17 / 2;
            top -= i17 / 2;
            right -= i17 / 2;
            bottom += i17 / 2;
        }
        this.f26212t.setBounds(left, top, right, bottom);
        b();
        EditText editText2 = this.f26194e;
        if (editText2 == null || (background = editText2.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.y0.a(background)) {
            background = background.mutate();
        }
        v9.g.a(this, this.f26194e, new Rect());
        Rect bounds = background.getBounds();
        if (bounds.left != bounds.right) {
            Rect rect = new Rect();
            background.getPadding(rect);
            background.setBounds(bounds.left - rect.left, bounds.top, bounds.right + (rect.right * 2), this.f26194e.getBottom());
        }
    }

    public void q() {
        TextView textView;
        if (this.f26212t == null || this.f26218w == 0) {
            return;
        }
        EditText editText = this.f26194e;
        boolean z16 = editText != null && editText.hasFocus();
        EditText editText2 = this.f26194e;
        boolean z17 = editText2 != null && editText2.isHovered();
        if (this.f26218w == 2) {
            if (isEnabled()) {
                c cVar = this.f26196g;
                if (cVar.e()) {
                    TextView textView2 = cVar.f26247m;
                    this.F = textView2 != null ? textView2.getCurrentTextColor() : -1;
                } else if (this.f26200m && (textView = this.f26201n) != null) {
                    this.F = textView.getCurrentTextColor();
                } else if (z16) {
                    this.F = this.f26205p1;
                } else if (z17) {
                    this.F = this.f26199l1;
                } else {
                    this.F = this.f26223y0;
                }
            } else {
                this.F = this.f26207q1;
            }
            if ((z17 || z16) && isEnabled()) {
                this.C = this.E;
            } else {
                this.C = this.D;
            }
            b();
        }
    }

    public void setBoxBackgroundColor(int i16) {
        if (this.G != i16) {
            this.G = i16;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i16) {
        Context context = getContext();
        Object obj = j.f369215a;
        setBoxBackgroundColor(u3.f.a(context, i16));
    }

    public void setBoxBackgroundMode(int i16) {
        if (i16 == this.f26218w) {
            return;
        }
        this.f26218w = i16;
        f();
    }

    public void setBoxStrokeColor(int i16) {
        if (this.f26205p1 != i16) {
            this.f26205p1 = i16;
            q();
        }
    }

    public void setCounterEnabled(boolean z16) {
        if (this.f26197h != z16) {
            c cVar = this.f26196g;
            if (z16) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.f26201n = appCompatTextView;
                appCompatTextView.setId(R.id.o5i);
                Typeface typeface = this.K;
                if (typeface != null) {
                    this.f26201n.setTypeface(typeface);
                }
                this.f26201n.setMaxLines(1);
                j(this.f26201n, this.f26203p);
                cVar.a(this.f26201n, 2);
                EditText editText = this.f26194e;
                if (editText == null) {
                    k(0);
                } else {
                    k(editText.getText().length());
                }
            } else {
                cVar.h(this.f26201n, 2);
                this.f26201n = null;
            }
            this.f26197h = z16;
        }
    }

    public void setCounterMaxLength(int i16) {
        if (this.f26198i != i16) {
            if (i16 > 0) {
                this.f26198i = i16;
            } else {
                this.f26198i = -1;
            }
            if (this.f26197h) {
                EditText editText = this.f26194e;
                k(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f26204p0 = colorStateList;
        this.f26221x0 = colorStateList;
        if (this.f26194e != null) {
            n(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        i(this, z16);
        super.setEnabled(z16);
    }

    public void setError(CharSequence charSequence) {
        c cVar = this.f26196g;
        if (!cVar.f26246l) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            cVar.g();
            return;
        }
        cVar.c();
        cVar.f26245k = charSequence;
        cVar.f26247m.setText(charSequence);
        int i16 = cVar.f26243i;
        if (i16 != 1) {
            cVar.f26244j = 1;
        }
        cVar.j(i16, cVar.f26244j, cVar.i(cVar.f26247m, charSequence));
    }

    public void setErrorEnabled(boolean z16) {
        c cVar = this.f26196g;
        if (cVar.f26246l == z16) {
            return;
        }
        cVar.c();
        TextInputLayout textInputLayout = cVar.f26236b;
        if (z16) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(cVar.f26235a, null);
            cVar.f26247m = appCompatTextView;
            appCompatTextView.setId(R.id.o5j);
            Typeface typeface = cVar.f26253s;
            if (typeface != null) {
                cVar.f26247m.setTypeface(typeface);
            }
            int i16 = cVar.f26248n;
            cVar.f26248n = i16;
            TextView textView = cVar.f26247m;
            if (textView != null) {
                textInputLayout.j(textView, i16);
            }
            cVar.f26247m.setVisibility(4);
            TextView textView2 = cVar.f26247m;
            WeakHashMap weakHashMap = o1.f235921a;
            a1.f(textView2, 1);
            cVar.a(cVar.f26247m, 0);
        } else {
            cVar.g();
            cVar.h(cVar.f26247m, 0);
            cVar.f26247m = null;
            textInputLayout.l();
            textInputLayout.q();
        }
        cVar.f26246l = z16;
    }

    public void setErrorTextAppearance(int i16) {
        c cVar = this.f26196g;
        cVar.f26248n = i16;
        TextView textView = cVar.f26247m;
        if (textView != null) {
            cVar.f26236b.j(textView, i16);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        TextView textView = this.f26196g.f26247m;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        c cVar = this.f26196g;
        if (zIsEmpty) {
            if (cVar.f26250p) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!cVar.f26250p) {
            setHelperTextEnabled(true);
        }
        cVar.c();
        cVar.f26249o = charSequence;
        cVar.f26251q.setText(charSequence);
        int i16 = cVar.f26243i;
        if (i16 != 2) {
            cVar.f26244j = 2;
        }
        cVar.j(i16, cVar.f26244j, cVar.i(cVar.f26251q, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        TextView textView = this.f26196g.f26251q;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z16) {
        c cVar = this.f26196g;
        if (cVar.f26250p == z16) {
            return;
        }
        cVar.c();
        if (z16) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(cVar.f26235a, null);
            cVar.f26251q = appCompatTextView;
            appCompatTextView.setId(R.id.o5k);
            Typeface typeface = cVar.f26253s;
            if (typeface != null) {
                cVar.f26251q.setTypeface(typeface);
            }
            cVar.f26251q.setVisibility(4);
            TextView textView = cVar.f26251q;
            WeakHashMap weakHashMap = o1.f235921a;
            a1.f(textView, 1);
            int i16 = cVar.f26252r;
            cVar.f26252r = i16;
            TextView textView2 = cVar.f26251q;
            if (textView2 != null) {
                textView2.setTextAppearance(i16);
            }
            cVar.a(cVar.f26251q, 1);
        } else {
            cVar.c();
            int i17 = cVar.f26243i;
            if (i17 == 2) {
                cVar.f26244j = 0;
            }
            cVar.j(i17, cVar.f26244j, cVar.i(cVar.f26251q, null));
            cVar.h(cVar.f26251q, 1);
            cVar.f26251q = null;
            TextInputLayout textInputLayout = cVar.f26236b;
            textInputLayout.l();
            textInputLayout.q();
        }
        cVar.f26250p = z16;
    }

    public void setHelperTextTextAppearance(int i16) {
        c cVar = this.f26196g;
        cVar.f26252r = i16;
        TextView textView = cVar.f26251q;
        if (textView != null) {
            textView.setTextAppearance(i16);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f26206q) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z16) {
        this.f26213t1 = z16;
    }

    public void setHintEnabled(boolean z16) {
        if (z16 != this.f26206q) {
            this.f26206q = z16;
            if (z16) {
                CharSequence hint = this.f26194e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f26208r)) {
                        setHint(hint);
                    }
                    this.f26194e.setHint((CharSequence) null);
                }
                this.f26210s = true;
            } else {
                this.f26210s = false;
                if (!TextUtils.isEmpty(this.f26208r) && TextUtils.isEmpty(this.f26194e.getHint())) {
                    this.f26194e.setHint(this.f26208r);
                }
                setHintInternal(null);
            }
            if (this.f26194e != null) {
                m();
            }
        }
    }

    public void setHintTextAppearance(int i16) {
        v9.f fVar = this.f26211s1;
        fVar.j(i16);
        this.f26221x0 = fVar.f380291l;
        if (this.f26194e != null) {
            n(false, false);
            m();
        }
    }

    public void setPasswordVisibilityToggleContentDescription(int i16) {
        setPasswordVisibilityToggleContentDescription(i16 != 0 ? getResources().getText(i16) : null);
    }

    public void setPasswordVisibilityToggleDrawable(int i16) {
        setPasswordVisibilityToggleDrawable(i16 != 0 ? h0.a.a(getContext(), i16) : null);
    }

    public void setPasswordVisibilityToggleEnabled(boolean z16) {
        EditText editText;
        if (this.L != z16) {
            this.L = z16;
            if (!z16 && this.Q && (editText = this.f26194e) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.Q = false;
            o();
        }
    }

    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.T = colorStateList;
        this.U = true;
        c();
    }

    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.V = mode;
        this.W = true;
        c();
    }

    public void setTextInputAccessibilityDelegate(g gVar) {
        EditText editText = this.f26194e;
        if (editText != null) {
            o1.l(editText, gVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.K) {
            this.K = typeface;
            v9.f fVar = this.f26211s1;
            fVar.f380299t = typeface;
            fVar.f380298s = typeface;
            fVar.i();
            c cVar = this.f26196g;
            if (typeface != cVar.f26253s) {
                cVar.f26253s = typeface;
                TextView textView = cVar.f26247m;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = cVar.f26251q;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.f26201n;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f26196g = new c(this);
        this.I = new Rect();
        this.f26192J = new RectF();
        v9.f fVar = new v9.f(this);
        this.f26211s1 = fVar;
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f26193d = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        TimeInterpolator timeInterpolator = m9.a.f303588a;
        fVar.G = timeInterpolator;
        fVar.i();
        fVar.F = timeInterpolator;
        fVar.i();
        if (fVar.f380287h != 8388659) {
            fVar.f380287h = 8388659;
            fVar.i();
        }
        int[] iArr = l9.a.f296773w;
        d0.a(context, attributeSet, i16, R.style.v9);
        d0.b(context, attributeSet, iArr, i16, R.style.v9, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i16, R.style.v9);
        q2 q2Var = new q2(context, typedArrayObtainStyledAttributes);
        this.f26206q = q2Var.a(21, true);
        setHint(q2Var.j(1));
        this.f26213t1 = q2Var.a(20, true);
        this.f26214u = context.getResources().getDimensionPixelOffset(R.dimen.a6p);
        this.f26216v = context.getResources().getDimensionPixelOffset(R.dimen.a6q);
        this.f26220x = q2Var.c(4, 0);
        this.f26222y = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        this.f26224z = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.A = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.B = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.G = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.f26205p1 = typedArrayObtainStyledAttributes.getColor(9, 0);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.a6r);
        this.D = dimensionPixelSize;
        this.E = context.getResources().getDimensionPixelSize(R.dimen.a6s);
        this.C = dimensionPixelSize;
        setBoxBackgroundMode(q2Var.h(3, 0));
        if (q2Var.k(0)) {
            ColorStateList colorStateListB = q2Var.b(0);
            this.f26221x0 = colorStateListB;
            this.f26204p0 = colorStateListB;
        }
        Object obj = j.f369215a;
        this.f26223y0 = u3.f.a(context, R.color.zb);
        this.f26207q1 = u3.f.a(context, R.color.zc);
        this.f26199l1 = u3.f.a(context, R.color.zd);
        if (q2Var.i(22, -1) != -1) {
            setHintTextAppearance(q2Var.i(22, 0));
        }
        int i17 = q2Var.i(16, 0);
        boolean zA = q2Var.a(15, false);
        int i18 = q2Var.i(19, 0);
        boolean zA2 = q2Var.a(18, false);
        CharSequence charSequenceJ = q2Var.j(17);
        boolean zA3 = q2Var.a(11, false);
        setCounterMaxLength(q2Var.h(12, -1));
        this.f26203p = q2Var.i(14, 0);
        this.f26202o = q2Var.i(13, 0);
        this.L = q2Var.a(25, false);
        this.M = q2Var.e(24);
        this.N = q2Var.j(23);
        if (q2Var.k(26)) {
            this.U = true;
            this.T = q2Var.b(26);
        }
        if (q2Var.k(27)) {
            this.W = true;
            this.V = e0.a(q2Var.h(27, -1), null);
        }
        q2Var.m();
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceJ);
        setHelperTextTextAppearance(i18);
        setErrorEnabled(zA);
        setErrorTextAppearance(i17);
        setCounterEnabled(zA3);
        c();
        WeakHashMap weakHashMap = o1.f235921a;
        x0.s(this, 2);
    }

    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.N = charSequence;
        CheckableImageButton checkableImageButton = this.P;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.M = drawable;
        CheckableImageButton checkableImageButton = this.P;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }
}
