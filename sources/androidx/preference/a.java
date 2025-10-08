package androidx.preference;

import android.widget.CompoundButton;

/* loaded from: classes12.dex */
public class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ CheckBoxPreference f7467a;

    public a(CheckBoxPreference checkBoxPreference) {
        this.f7467a = checkBoxPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        CheckBoxPreference checkBoxPreference = this.f7467a;
        if (checkBoxPreference.c(boolValueOf)) {
            checkBoxPreference.J(z16);
        } else {
            compoundButton.setChecked(!z16);
        }
    }
}
