package com.tencent.mm.ui.base.preference;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes9.dex */
public class m0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMPreferenceFragment f186253d;

    public m0(MMPreferenceFragment mMPreferenceFragment) {
        this.f186253d = mMPreferenceFragment;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        MMPreferenceFragment mMPreferenceFragment = this.f186253d;
        if (i16 < mMPreferenceFragment.f186175e.getHeaderViewsCount()) {
            return false;
        }
        return mMPreferenceFragment.T(mMPreferenceFragment.f186174d, (Preference) mMPreferenceFragment.f186174d.getItem(i16 - mMPreferenceFragment.f186175e.getHeaderViewsCount()), mMPreferenceFragment.f186175e);
    }
}
