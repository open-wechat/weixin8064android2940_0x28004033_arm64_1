package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes.dex */
public final class pa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNewSettingPrivacyPreference f121918d;

    public pa(FinderNewSettingPrivacyPreference finderNewSettingPrivacyPreference) {
        this.f121918d = finderNewSettingPrivacyPreference;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FragmentActivity activity = this.f121918d.getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}
