package androidx.preference;

import android.widget.CompoundButton;

/* loaded from: classes12.dex */
public class k0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SwitchPreference f7509a;

    public k0(SwitchPreference switchPreference) {
        this.f7509a = switchPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        SwitchPreference switchPreference = this.f7509a;
        if (switchPreference.c(boolValueOf)) {
            switchPreference.J(z16);
        } else {
            compoundButton.setChecked(!z16);
        }
    }
}
