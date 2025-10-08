package com.tencent.mm.ui.base.preference;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class b0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPreference f186202d;

    public b0(MMPreference mMPreference) {
        this.f186202d = mMPreference;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        MMPreference mMPreference = this.f186202d;
        if (i16 < mMPreference.list.getHeaderViewsCount()) {
            return false;
        }
        int headerViewsCount = i16 - mMPreference.list.getHeaderViewsCount();
        if (headerViewsCount >= mMPreference.adapter.getCount()) {
            m2.e(MMPreference.TAG, "itemlongclick, outofindex, %d, %d", Integer.valueOf(headerViewsCount), Integer.valueOf(mMPreference.adapter.getCount()));
            return false;
        }
        return mMPreference.onPreferenceTreeLongClick(mMPreference.adapter, (Preference) mMPreference.adapter.getItem(headerViewsCount), mMPreference.list);
    }
}
