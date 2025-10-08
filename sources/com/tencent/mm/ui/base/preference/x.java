package com.tencent.mm.ui.base.preference;

/* loaded from: classes9.dex */
public class x implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMPreference f186266a;

    public x(MMPreference mMPreference) {
        this.f186266a = mMPreference;
    }

    @Override // com.tencent.mm.ui.base.preference.q0
    public boolean a(Preference preference, Object obj) {
        boolean z16;
        MMPreference mMPreference = this.f186266a;
        if (!mMPreference.isRefreshing && preference.D() && preference.f186193t) {
            mMPreference.isRefreshing = true;
            if (preference instanceof CheckBoxPreference) {
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
                checkBoxPreference.W(checkBoxPreference.V());
                if (checkBoxPreference.f186195v) {
                    mMPreference.f186172sp.edit().putBoolean(preference.f186190q, checkBoxPreference.V()).commit();
                }
                mMPreference.dirty = true;
                z16 = true;
            } else {
                z16 = false;
            }
            mMPreference.dispatchClick(mMPreference.adapter, preference);
            if (z16) {
                mMPreference.adapter.notifyDataSetChanged();
            }
            mMPreference.isRefreshing = false;
            if (z16) {
                return true;
            }
        }
        return false;
    }
}
