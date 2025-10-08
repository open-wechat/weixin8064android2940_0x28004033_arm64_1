package com.tencent.mm.ui.base.preference;

import android.widget.RadioGroup;

/* loaded from: classes9.dex */
public class f implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ ChoicePreference f186209a;

    public f(ChoicePreference choicePreference) {
        this.f186209a = choicePreference;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i16) {
        ChoicePreference choicePreference = this.f186209a;
        if (choicePreference.R != null) {
            if (i16 != -1) {
                choicePreference.M = "" + ((Object) choicePreference.Q[i16 - 1048576]);
            } else {
                choicePreference.M = null;
            }
            choicePreference.N = i16;
            choicePreference.R.a(choicePreference, choicePreference.M);
        }
    }
}
