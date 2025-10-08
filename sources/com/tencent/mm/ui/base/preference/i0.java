package com.tencent.mm.ui.base.preference;

/* loaded from: classes9.dex */
public class i0 implements q0 {

    /* renamed from: a */
    public final /* synthetic */ MMPreferenceFragment f186241a;

    public i0(MMPreferenceFragment mMPreferenceFragment) {
        this.f186241a = mMPreferenceFragment;
    }

    @Override // com.tencent.mm.ui.base.preference.q0
    public boolean a(Preference preference, Object obj) {
        boolean z16;
        MMPreferenceFragment mMPreferenceFragment = this.f186241a;
        if (!mMPreferenceFragment.f186177g && preference.D() && preference.f186193t) {
            mMPreferenceFragment.f186177g = true;
            if (preference instanceof CheckBoxPreference) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                checkBoxPreference.W(checkBoxPreference.V());
                if (checkBoxPreference.f186195v) {
                    mMPreferenceFragment.f186176f.edit().putBoolean(preference.f186190q, checkBoxPreference.V()).commit();
                }
                mMPreferenceFragment.getClass();
                z16 = true;
            } else {
                z16 = false;
            }
            if (preference.f186190q != null) {
                mMPreferenceFragment.S(mMPreferenceFragment.f186174d, preference, n0.OnChange);
            }
            if (z16) {
                mMPreferenceFragment.f186174d.notifyDataSetChanged();
            }
            mMPreferenceFragment.f186177g = false;
            if (z16) {
                return true;
            }
        }
        return false;
    }
}
