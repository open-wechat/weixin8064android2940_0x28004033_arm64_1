package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageButton;
import tw4.q5;
import tw4.u5;

/* loaded from: classes15.dex */
public class MMRadioImageButton extends ImageButton implements Checkable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f185952d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f185953e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f185954f;

    /* renamed from: g, reason: collision with root package name */
    public u5 f185955g;

    /* renamed from: h, reason: collision with root package name */
    public u5 f185956h;

    public MMRadioImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f185954f;
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return false;
    }

    public void setCheckable(boolean z16) {
        this.f185953e = z16;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z16) {
        View viewFindViewById;
        View viewFindViewById2;
        if (this.f185954f != z16) {
            this.f185954f = z16;
            setSelected(z16);
            refreshDrawableState();
            if (this.f185952d) {
                return;
            }
            this.f185952d = true;
            u5 u5Var = this.f185955g;
            if (u5Var != null) {
                MMRadioGroupView mMRadioGroupView = ((q5) u5Var).f367764a;
                int i16 = mMRadioGroupView.f185948d;
                if (i16 != -1 && (viewFindViewById2 = mMRadioGroupView.findViewById(i16)) != null && (viewFindViewById2 instanceof MMRadioImageButton)) {
                    ((MMRadioImageButton) viewFindViewById2).setChecked(false);
                }
                int id6 = getId();
                mMRadioGroupView.setCheckedButton(this);
                mMRadioGroupView.setCheckedId(id6);
            }
            u5 u5Var2 = this.f185956h;
            if (u5Var2 != null) {
                MMRadioGroupView mMRadioGroupView2 = ((q5) u5Var2).f367764a;
                int i17 = mMRadioGroupView2.f185948d;
                if (i17 != -1 && (viewFindViewById = mMRadioGroupView2.findViewById(i17)) != null && (viewFindViewById instanceof MMRadioImageButton)) {
                    ((MMRadioImageButton) viewFindViewById).setChecked(false);
                }
                int id7 = getId();
                mMRadioGroupView2.setCheckedButton(this);
                mMRadioGroupView2.setCheckedId(id7);
            }
            this.f185952d = false;
        }
    }

    public void setOnMMRadioButtonCheckedChangeListener(u5 u5Var) {
        this.f185955g = u5Var;
    }

    public void setOnOtherMMRadioButtonCheckedChangeListener(u5 u5Var) {
        this.f185956h = u5Var;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (this.f185953e) {
            if (isChecked()) {
                return;
            }
            setChecked(!this.f185954f);
            return;
        }
        u5 u5Var = this.f185955g;
        if (u5Var != null) {
            ((q5) u5Var).f367764a.setClickedId(getId());
        }
        u5 u5Var2 = this.f185956h;
        if (u5Var2 != null) {
            ((q5) u5Var2).f367764a.setClickedId(getId());
        }
    }

    public MMRadioImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185953e = true;
    }
}
