package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.kk;
import tw4.i2;
import tw4.r1;
import tw4.s1;
import tw4.t1;
import tw4.u1;
import tw4.v1;
import z05.d;

/* loaded from: classes12.dex */
public class MMClearEditText extends EditText {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f185722i = 0;

    /* renamed from: d, reason: collision with root package name */
    public u1 f185723d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f185724e;

    /* renamed from: f, reason: collision with root package name */
    public int f185725f;

    /* renamed from: g, reason: collision with root package name */
    public View.OnFocusChangeListener f185726g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnTouchListener f185727h;

    public MMClearEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185724e = gk.e(getContext(), R.drawable.c6x, getResources().getColor(R.color.BW_0_Alpha_0_5));
        this.f185725f = 0;
        this.f185726g = null;
        this.f185727h = new t1(this);
        a(context);
    }

    public final void a(Context context) {
        if (this.f185724e == null) {
            this.f185724e = gk.e(getContext(), R.drawable.c6x, getResources().getColor(R.color.BW_0_Alpha_0_5));
        }
        Drawable drawable = this.f185724e;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f185724e.getIntrinsicHeight());
        kk.a("MicroMsg.MMClearEditText", "imgX width %d height %d", Integer.valueOf(this.f185724e.getIntrinsicWidth()), Integer.valueOf(this.f185724e.getIntrinsicHeight()));
        b();
        setHeight(this.f185724e.getIntrinsicHeight() + (getResources().getDimensionPixelSize(R.dimen.f36709ib) * 5));
        setOnTouchListener(this.f185727h);
        addTextChangedListener(new r1(this));
        super.setOnFocusChangeListener(new s1(this));
    }

    public final void b() {
        if (getText().toString().equals("") || !isFocused()) {
            d();
            return;
        }
        u1 u1Var = this.f185723d;
        if (u1Var != null) {
            ((i2) u1Var).a(true);
        }
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.f185724e, getCompoundDrawables()[3]);
    }

    public void c(String str) {
        int selectionStart = getSelectionStart();
        setText(d.a(getContext(), str));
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

    public final void d() {
        u1 u1Var = this.f185723d;
        if (u1Var != null) {
            ((i2) u1Var).a(false);
        }
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], null, getCompoundDrawables()[3]);
    }

    public View.OnTouchListener getDefaultOnTouchListener() {
        return this.f185727h;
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
            this.f185725f = 0;
            String string = getText().toString();
            try {
                c(string);
            } catch (IndexOutOfBoundsException unused) {
                kk.b("MicroMsg.MMClearEditText", "!!MMClearEditText Exception %d", Integer.valueOf(this.f185725f));
                if (this.f185725f < 3) {
                    this.f185725f++;
                    c(" " + string);
                } else {
                    kk.b("MicroMsg.MMClearEditText", "!!MMClearEditText, IndexOutOfBoundsException cannot fix", new Object[0]);
                }
            }
        }
        return zOnTextContextMenuItem;
    }

    public void setClearBtnCallBcakListener(u1 u1Var) {
        this.f185723d = u1Var;
    }

    public void setClearBtnListener(v1 v1Var) {
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f185726g = onFocusChangeListener;
    }

    public MMClearEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185724e = gk.e(getContext(), R.drawable.c6x, getResources().getColor(R.color.BW_0_Alpha_0_5));
        this.f185725f = 0;
        this.f185726g = null;
        this.f185727h = new t1(this);
        a(context);
    }
}
