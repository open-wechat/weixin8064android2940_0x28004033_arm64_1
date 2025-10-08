package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes12.dex */
public class AppCompatTextView extends TextView implements androidx.core.widget.d {

    /* renamed from: d */
    public final d0 f5240d;

    /* renamed from: e */
    public final t0 f5241e;

    /* renamed from: f */
    public Future f5242f;

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            d0Var.a();
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            t0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeMaxTextSize();
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5580e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeMinTextSize();
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5579d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeStepGranularity();
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5578c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeTextAvailableSizes();
        }
        t0 t0Var = this.f5241e;
        return t0Var != null ? t0Var.f5568h.f5581f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            return t0Var.f5568h.f5576a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            return d0Var.c();
        }
        return null;
    }

    @Override // android.widget.TextView
    /* renamed from: getText */
    public CharSequence getF123717i() {
        Future future = this.f5242f;
        if (future != null) {
            try {
                this.f5242f = null;
                s.e.a(future.get());
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                androidx.core.widget.a0.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    public e4.d getTextMetricsParamsCompat() {
        return androidx.core.widget.a0.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        i0.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        t0 t0Var = this.f5241e;
        if (t0Var == null || androidx.core.widget.d.f6776d0) {
            return;
        }
        t0Var.f5568h.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        Future future = this.f5242f;
        if (future != null) {
            try {
                this.f5242f = null;
                s.e.a(future.get());
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                androidx.core.widget.a0.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        super.onTextChanged(charSequence, i16, i17, i18);
        t0 t0Var = this.f5241e;
        if (t0Var == null || androidx.core.widget.d.f6776d0) {
            return;
        }
        u0 u0Var = t0Var.f5568h;
        if (u0Var.h() && u0Var.f5576a != 0) {
            u0Var.a();
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeUniformWithConfiguration(int i16, int i17, int i18, int i19) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i16, i17, i18, i19);
            return;
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            t0Var.f(i16, i17, i18, i19);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i16) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i16);
            return;
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            t0Var.g(iArr, i16);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeWithDefaults(int i16) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeWithDefaults(i16);
            return;
        }
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            t0Var.h(i16);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            d0Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            d0Var.f(i16);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.a0.f(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i16) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i16);
        } else {
            androidx.core.widget.a0.d(this, i16);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i16) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i16);
        } else {
            androidx.core.widget.a0.e(this, i16);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        if (i16 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i16 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(e4.e eVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        androidx.core.widget.a0.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            d0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f5240d;
        if (d0Var != null) {
            d0Var.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i16) {
        super.setTextAppearance(context, i16);
        t0 t0Var = this.f5241e;
        if (t0Var != null) {
            t0Var.e(context, i16);
        }
    }

    public void setTextFuture(Future<e4.e> future) {
        this.f5242f = future;
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setTextMetricsParamsCompat(e4.d r3) {
        /*
            r2 = this;
            android.text.TextDirectionHeuristic r0 = r3.f218374b
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL
            if (r0 != r1) goto L7
            goto L30
        L7:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            if (r0 != r1) goto Lc
            goto L30
        Lc:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.ANYRTL_LTR
            if (r0 != r1) goto L12
            r0 = 2
            goto L31
        L12:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LTR
            if (r0 != r1) goto L18
            r0 = 3
            goto L31
        L18:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.RTL
            if (r0 != r1) goto L1e
            r0 = 4
            goto L31
        L1e:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LOCALE
            if (r0 != r1) goto L24
            r0 = 5
            goto L31
        L24:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            if (r0 != r1) goto L2a
            r0 = 6
            goto L31
        L2a:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL
            if (r0 != r1) goto L30
            r0 = 7
            goto L31
        L30:
            r0 = 1
        L31:
            androidx.core.widget.u.h(r2, r0)
            android.text.TextPaint r0 = r2.getPaint()
            android.text.TextPaint r1 = r3.f218373a
            r0.set(r1)
            int r0 = r3.f218375c
            androidx.core.widget.v.e(r2, r0)
            int r3 = r3.f218376d
            androidx.core.widget.v.h(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextView.setTextMetricsParamsCompat(e4.d):void");
    }

    @Override // android.widget.TextView
    public void setTextSize(int i16, float f16) {
        boolean z16 = androidx.core.widget.d.f6776d0;
        if (z16) {
            super.setTextSize(i16, f16);
            return;
        }
        t0 t0Var = this.f5241e;
        if (t0Var == null || z16) {
            return;
        }
        u0 u0Var = t0Var.f5568h;
        if (u0Var.h() && u0Var.f5576a != 0) {
            return;
        }
        u0Var.e(i16, f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        n2.a(context);
        d0 d0Var = new d0(this);
        this.f5240d = d0Var;
        d0Var.d(attributeSet, i16);
        t0 t0Var = new t0(this);
        this.f5241e = t0Var;
        t0Var.d(attributeSet, i16);
        t0Var.b();
    }
}
