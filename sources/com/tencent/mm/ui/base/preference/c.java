package com.tencent.mm.ui.base.preference;

import y45.u1;

/* loaded from: classes7.dex */
public class c implements u1 {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f186203a;

    public c(CheckBoxPreference checkBoxPreference) {
        this.f186203a = checkBoxPreference;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        CheckBoxPreference checkBoxPreference = this.f186203a;
        q0 q0Var = checkBoxPreference.f186181e;
        if (q0Var == null) {
            return;
        }
        q0Var.a(checkBoxPreference, boolValueOf);
    }
}
