package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* loaded from: classes12.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView {

    /* renamed from: f */
    public static final int[] f5213f = {R.attr.popupBackground};

    /* renamed from: d */
    public final d0 f5214d;

    /* renamed from: e */
    public final t0 f5215e;

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.ap);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            d0Var.a();
        }
        t0 t0Var = this.f5215e;
        if (t0Var != null) {
            t0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            return d0Var.c();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        i0.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            d0Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            d0Var.f(i16);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.a0.f(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i16) {
        setDropDownBackgroundDrawable(h0.a.a(getContext(), i16));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            d0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f5214d;
        if (d0Var != null) {
            d0Var.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i16) {
        super.setTextAppearance(context, i16);
        t0 t0Var = this.f5215e;
        if (t0Var != null) {
            t0Var.e(context, i16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        n2.a(context);
        q2 q2VarL = q2.l(getContext(), attributeSet, f5213f, i16, 0);
        if (q2VarL.k(0)) {
            setDropDownBackgroundDrawable(q2VarL.e(0));
        }
        q2VarL.m();
        d0 d0Var = new d0(this);
        this.f5214d = d0Var;
        d0Var.d(attributeSet, i16);
        t0 t0Var = new t0(this);
        this.f5215e = t0Var;
        t0Var.d(attributeSet, i16);
        t0Var.b();
    }
}
