package com.tencent.mm.ui.base.preference;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MoreTabUI;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class l0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMPreferenceFragment f186250d;

    public l0(MMPreferenceFragment mMPreferenceFragment) {
        this.f186250d = mMPreferenceFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        MMPreferenceFragment mMPreferenceFragment = this.f186250d;
        if (i16 < mMPreferenceFragment.f186175e.getHeaderViewsCount()) {
            return;
        }
        int headerViewsCount = i16 - mMPreferenceFragment.f186175e.getHeaderViewsCount();
        if (!(mMPreferenceFragment.f186174d.f186219h.size() > headerViewsCount)) {
            m2.e(MMPreference.TAG, "checkSafeList false", null);
            return;
        }
        Preference preference = (Preference) mMPreferenceFragment.f186174d.getItem(headerViewsCount);
        if (preference.D() && preference.f186193t && !(preference instanceof CheckBoxPreference)) {
            if (preference instanceof DialogPreference) {
                DialogPreference dialogPreference = (DialogPreference) preference;
                dialogPreference.T();
                dialogPreference.M = new j0(this, dialogPreference, preference);
            }
            if (preference instanceof EditPreference) {
                EditPreference editPreference = (EditPreference) preference;
                editPreference.T();
                editPreference.L = new k0(this, editPreference, preference);
            }
            mMPreferenceFragment.getClass();
            if (mMPreferenceFragment instanceof MoreTabUI) {
                view.setSelected(true);
                MMPreferenceFragment.f186173i = new WeakReference(view);
            }
            if (preference.f186190q != null) {
                mMPreferenceFragment.S(mMPreferenceFragment.f186174d, preference, n0.OnClick);
            }
        }
    }
}
