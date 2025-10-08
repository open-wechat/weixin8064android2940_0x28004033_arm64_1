package androidx.preference;

import android.widget.CompoundButton;

/* loaded from: classes12.dex */
public class l0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SwitchPreferenceCompat f7511a;

    public l0(SwitchPreferenceCompat switchPreferenceCompat) {
        this.f7511a = switchPreferenceCompat;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        SwitchPreferenceCompat switchPreferenceCompat = this.f7511a;
        if (switchPreferenceCompat.c(boolValueOf)) {
            switchPreferenceCompat.J(z16);
        } else {
            compoundButton.setChecked(!z16);
        }
    }
}
