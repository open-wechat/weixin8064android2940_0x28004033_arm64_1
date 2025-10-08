package com.tencent.mm.ui.widget.picker;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.NumberPicker;

/* loaded from: classes14.dex */
public class u0 implements NumberPicker.OnValueChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f198930a;

    public u0(w0 w0Var) {
        this.f198930a = w0Var;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker numberPicker, int i16, int i17) {
        w0 w0Var = this.f198930a;
        InputMethodManager inputMethodManager = (InputMethodManager) w0Var.f198925a.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            EditText editText = w0Var.f198940j;
            if (inputMethodManager.isActive(editText)) {
                editText.clearFocus();
                inputMethodManager.hideSoftInputFromWindow(w0Var.f198925a.getWindowToken(), 0);
            } else {
                EditText editText2 = w0Var.f198939i;
                if (inputMethodManager.isActive(editText2)) {
                    editText2.clearFocus();
                    inputMethodManager.hideSoftInputFromWindow(w0Var.f198925a.getWindowToken(), 0);
                } else {
                    EditText editText3 = w0Var.f198938h;
                    if (inputMethodManager.isActive(editText3)) {
                        editText3.clearFocus();
                        inputMethodManager.hideSoftInputFromWindow(w0Var.f198925a.getWindowToken(), 0);
                    }
                }
            }
        }
        w0Var.f198945o.setTimeInMillis(w0Var.f198948r.getTimeInMillis());
        if (numberPicker == w0Var.f198934d) {
            int actualMaximum = w0Var.f198945o.getActualMaximum(5);
            if (i16 == actualMaximum && i17 == 1) {
                w0Var.f198945o.add(5, 1);
            } else if (i16 == 1 && i17 == actualMaximum) {
                w0Var.f198945o.add(5, -1);
            } else {
                w0Var.f198945o.add(5, i17 - i16);
            }
        } else if (numberPicker == w0Var.f198935e) {
            if (i16 == 11 && i17 == 0) {
                w0Var.f198945o.add(2, 1);
            } else if (i16 == 0 && i17 == 11) {
                w0Var.f198945o.add(2, -1);
            } else {
                w0Var.f198945o.add(2, i17 - i16);
            }
        } else {
            if (numberPicker != w0Var.f198936f) {
                throw new IllegalArgumentException();
            }
            w0Var.f198945o.set(1, i17);
        }
        w0Var.d(w0Var.f198945o.get(1), w0Var.f198945o.get(2), w0Var.f198945o.get(5));
        w0Var.i();
        w0Var.h();
        w0Var.f198925a.sendAccessibilityEvent(4);
    }
}
