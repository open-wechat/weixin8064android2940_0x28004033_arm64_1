package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.EditText;
import com.tencent.mm.R;
import tw4.r8;

/* loaded from: classes10.dex */
public class MMVisiblePasswordEditText extends EditText {

    /* renamed from: d */
    public final Drawable f186040d;

    /* renamed from: e */
    public final Drawable f186041e;

    /* renamed from: f */
    public boolean f186042f;

    public MMVisiblePasswordEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186040d = getResources().getDrawable(R.raw.login_showpassword_icon);
        this.f186041e = getResources().getDrawable(R.raw.login_showpassword_icon_activa);
        this.f186042f = false;
        a(context);
    }

    public final void a(Context context) {
        Drawable drawable = this.f186040d;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Drawable drawable2 = this.f186041e;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        drawable.getIntrinsicWidth();
        drawable.getIntrinsicHeight();
        b();
        setHeight(drawable.getIntrinsicHeight() + (getResources().getDimensionPixelSize(R.dimen.ib) * 5));
        setOnTouchListener(new r8(this));
    }

    public final void b() {
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (this.f186042f) {
            setInputType(1);
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.f186041e, getCompoundDrawables()[3]);
        } else {
            setInputType(129);
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.f186040d, getCompoundDrawables()[3]);
        }
        setSelection(selectionStart, selectionEnd);
    }

    public MMVisiblePasswordEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186040d = getResources().getDrawable(R.raw.login_showpassword_icon);
        this.f186041e = getResources().getDrawable(R.raw.login_showpassword_icon_activa);
        this.f186042f = false;
        a(context);
    }
}
