package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class zg extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final FinderFollowListContract.FollowListPresent f128496d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f128497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128496d = new FinderFollowListContract.FollowListPresent();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aiz;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Intent intent = getIntent();
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("from_teen_mode_setting_page", false)) {
            z16 = true;
        }
        this.f128497e = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFollowListUIC", "initDataFromIntent, isFromTeenModeSettingPage:" + this.f128497e, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = getRootView();
        boolean z17 = this.f128497e;
        FinderFollowListContract.FollowListPresent followListPresent = this.f128496d;
        FinderFollowListContract.FollowListViewCallback followListViewCallback = new FinderFollowListContract.FollowListViewCallback((MMActivity) activity, rootView, followListPresent, z17);
        followListPresent.f115687e = followListViewCallback;
        rg0.j1.d().a(713, followListPresent);
        rg0.j1.d().a(3867, followListPresent);
        followListViewCallback.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f128496d.onDetach();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434585e, "12", yc2.w.f434644f, 0, 0L, 0, 112, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434585e, "12", yc2.w.f434643e, 0, 0L, 0, 112, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f128496d = new FinderFollowListContract.FollowListPresent();
    }
}
