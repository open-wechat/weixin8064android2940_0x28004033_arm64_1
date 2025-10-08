package com.tencent.mm.ui.contact.address;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.AbstractTabChildActivity;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.t3;
import h05.h;

/* loaded from: classes9.dex */
public abstract class BaseAddressUIFragment extends AbstractTabChildActivity.AbStractTabFragment {

    /* renamed from: n */
    public static final /* synthetic */ int f193664n = 0;

    public void H() {
    }

    public void K() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void O(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void P() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void S() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void T() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void U() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void V() {
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void W() {
    }

    public abstract String X();

    public final int Y() throws Resources.NotFoundException, ClassNotFoundException {
        int i16;
        int iA = nk.a(getContext());
        int i17 = nk.i(getContext(), -1);
        View viewFindViewById = getView().getRootView().findViewById(R.id.ei);
        if (!oj.X()) {
            int i18 = Build.VERSION.SDK_INT;
            boolean zIsInMultiWindowMode = LauncherUI.getInstance() != null ? LauncherUI.getInstance().isInMultiWindowMode() : false;
            if (!zIsInMultiWindowMode) {
                SharedPreferences sharedPreferencesD = a3.d();
                if (((sharedPreferencesD != null ? sharedPreferencesD.getBoolean("Main_need_read_top_margin", false) : false) || i18 >= 31) && (i16 = sharedPreferencesD.getInt("Main_top_marign", -1)) >= 0) {
                    return iA + i16;
                }
            }
            if (zIsInMultiWindowMode) {
                i17 = viewFindViewById != null ? viewFindViewById.getTop() : 0;
            }
            m2.j(X(), "getTopHeight statusHeight:%s, isInMultiWindowMode:%s", Integer.valueOf(i17), Boolean.valueOf(zIsInMultiWindowMode));
        } else {
            if (viewFindViewById == null) {
                return iA + i17;
            }
            i17 = viewFindViewById.getTop();
        }
        return iA + i17;
    }

    public abstract void Z();

    public abstract void b0(boolean z16);

    public void c0() {
        View viewFindViewById = getView().getRootView().findViewById(R.id.huj);
        int iA = nk.a(getContext());
        int i16 = nk.i(getContext(), -1);
        h hVar = new h(this, viewFindViewById);
        if (i16 <= 0) {
            getView().post(hVar);
            return;
        }
        int iY = Y();
        if (t3.f196665a.a(thisActivity())) {
            getView().setPadding(0, iY, 0, 0);
        } else {
            getView().setPadding(0, iY, 0, viewFindViewById.getHeight());
        }
        m2.j(X(), "[trySetParentViewPadding] actionBarHeight:%s actionBarHeight:%s", Integer.valueOf(i16), Integer.valueOf(iA));
        getView().postDelayed(hVar, 100L);
    }

    public void m() {
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c0();
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }

    public void t() {
    }
}
