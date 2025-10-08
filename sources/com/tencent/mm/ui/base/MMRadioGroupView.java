package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import r75.a0;
import tw4.q5;
import tw4.r5;
import tw4.s5;
import tw4.t5;
import tw4.u5;

/* loaded from: classes15.dex */
public class MMRadioGroupView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public int f185948d;

    /* renamed from: e, reason: collision with root package name */
    public int f185949e;

    /* renamed from: f, reason: collision with root package name */
    public u5 f185950f;

    /* renamed from: g, reason: collision with root package name */
    public MMRadioImageButton f185951g;

    public MMRadioGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185948d = -1;
        this.f185949e = -1;
        this.f185950f = new q5(this);
        super.setOnHierarchyChangeListener(new s5(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedButton(MMRadioImageButton mMRadioImageButton) {
        this.f185951g = mMRadioImageButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i16) {
        this.f185948d = i16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClickedId(int i16) {
        this.f185949e = i16;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        View viewFindViewById;
        if (view instanceof MMRadioImageButton) {
            MMRadioImageButton mMRadioImageButton = (MMRadioImageButton) view;
            if (mMRadioImageButton.isChecked()) {
                int i17 = this.f185948d;
                if (i17 != -1 && (viewFindViewById = findViewById(i17)) != null && (viewFindViewById instanceof MMRadioImageButton)) {
                    ((MMRadioImageButton) viewFindViewById).setChecked(false);
                }
                setCheckedId(mMRadioImageButton.getId());
                setCheckedButton(mMRadioImageButton);
            }
        }
        super.addView(view, i16, layoutParams);
    }

    public MMRadioImageButton getCheckedRadioButton() {
        return this.f185951g;
    }

    public int getCheckedRadioButtonId() {
        return this.f185948d;
    }

    public int getClickedRadioButtonId() {
        return this.f185949e;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        int i16 = this.f185948d;
        if (i16 != -1) {
            View viewFindViewById = findViewById(i16);
            if (viewFindViewById != null && (viewFindViewById instanceof MMRadioImageButton)) {
                ((MMRadioImageButton) viewFindViewById).setChecked(true);
            }
            setCheckedId(this.f185948d);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
    }

    public void setOnMMRadioGroupCheckedChangeListener(r5 r5Var) {
    }

    public void setOnSizeChangeObserver(t5 t5Var) {
    }
}
