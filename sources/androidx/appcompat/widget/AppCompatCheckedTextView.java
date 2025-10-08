package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* loaded from: classes12.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f5219e = {R.attr.checkMark};

    /* renamed from: d, reason: collision with root package name */
    public final t0 f5220d;

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        t0 t0Var = this.f5220d;
        if (t0Var != null) {
            t0Var.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        i0.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i16) {
        setCheckMarkDrawable(h0.a.a(getContext(), i16));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.a0.f(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i16) {
        super.setTextAppearance(context, i16);
        t0 t0Var = this.f5220d;
        if (t0Var != null) {
            t0Var.e(context, i16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        n2.a(context);
        t0 t0Var = new t0(this);
        this.f5220d = t0Var;
        t0Var.d(attributeSet, i16);
        t0Var.b();
        q2 q2VarL = q2.l(getContext(), attributeSet, f5219e, i16, 0);
        setCheckMarkDrawable(q2VarL.e(0));
        q2VarL.m();
    }
}
