package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public class MMPhoneNumberEditText extends EditText {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f179484m = 0;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f179485d;

    /* renamed from: e, reason: collision with root package name */
    public x1 f179486e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f179487f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f179488g;

    /* renamed from: h, reason: collision with root package name */
    public int f179489h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnFocusChangeListener f179490i;

    public MMPhoneNumberEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179488g = false;
        this.f179489h = 0;
        this.f179490i = null;
        a();
    }

    public final void a() {
        Drawable drawableD = lk.d(getContext(), R.attr.f_);
        this.f179485d = drawableD;
        drawableD.setBounds(0, 0, drawableD.getIntrinsicWidth(), this.f179485d.getIntrinsicHeight());
        this.f179485d.getIntrinsicWidth();
        this.f179485d.getIntrinsicHeight();
        b();
        setHeight(this.f179485d.getIntrinsicHeight() + (getResources().getDimensionPixelSize(R.dimen.f36709ib) * 5));
        clearFocus();
        setOnTouchListener(new u1(this));
        addTextChangedListener(new v1(this));
        super.setOnFocusChangeListener(new w1(this));
    }

    public final void b() {
        if (getText().toString().equals("") || !(this.f179487f || hasFocus())) {
            setCompoundDrawablesWithIntrinsicBounds(getCompoundDrawables()[0], getCompoundDrawables()[1], (Drawable) null, getCompoundDrawables()[3]);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(getCompoundDrawables()[0], getCompoundDrawables()[1], this.f179485d, getCompoundDrawables()[3]);
        }
    }

    public void c(String str) {
        int selectionStart = getSelectionStart();
        com.tencent.mm.smiley.w1 w1VarGa = com.tencent.mm.smiley.w1.ga();
        getContext();
        setText(w1VarGa.sa(str, true));
        int length = getText().length() - str.length();
        if (length <= 0) {
            setSelection(selectionStart);
            return;
        }
        int i16 = selectionStart + length;
        if (i16 <= getText().length()) {
            setSelection(i16);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof TextView.SavedState) {
            super.onRestoreInstanceState(View.BaseSavedState.EMPTY_STATE);
        } else {
            super.onRestoreInstanceState(parcelable);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i16);
        if (i16 == 16908322) {
            this.f179489h = 0;
            String string = getText().toString();
            try {
                c(string);
            } catch (IndexOutOfBoundsException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMClearEditText", "!!MMClearEditText Exception %d", Integer.valueOf(this.f179489h));
                if (this.f179489h < 3) {
                    this.f179489h++;
                    c(" " + string);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMClearEditText", "!!MMClearEditText, IndexOutOfBoundsException cannot fix", null);
                }
            }
        }
        return zOnTextContextMenuItem;
    }

    public void setCallback(x1 x1Var) {
        this.f179486e = x1Var;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f179490i = onFocusChangeListener;
    }

    public MMPhoneNumberEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179488g = false;
        this.f179489h = 0;
        this.f179490i = null;
        a();
    }
}
