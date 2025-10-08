package com.tencent.mm.plugin.finder.nearby.video;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import b32.i1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import dz0.w6;
import fk2.p1;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class t extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public NearbyVideoPresenter f115281d;

    /* renamed from: e, reason: collision with root package name */
    public d0 f115282e;

    /* renamed from: f, reason: collision with root package name */
    public final to2.c0 f115283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MMFragmentActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.u.f207372a.e(w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f115283f = (to2.c0) c1VarA;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c7e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        NearbyVideoPresenter nearbyVideoPresenter;
        d0 d0Var;
        int i18;
        NearbyVideoFeedLoader feedLoader;
        DataBuffer<T> dataListJustForAdapter;
        if (i16 == 501) {
            if (i17 != -1 || intent == null || (nearbyVideoPresenter = this.f115281d) == null) {
                return;
            }
            nearbyVideoPresenter.refreshRV(intent);
            return;
        }
        if (i16 == 510 && i17 == -1 && (d0Var = this.f115282e) != null && (i18 = d0Var.f115243i) != -1) {
            NearbyVideoPresenter nearbyVideoPresenter2 = this.f115281d;
            if (nearbyVideoPresenter2 != null && (feedLoader = nearbyVideoPresenter2.getFeedLoader()) != null && (dataListJustForAdapter = feedLoader.getDataListJustForAdapter()) != 0) {
            }
            c2 adapter = d0Var.getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRemoved(i18);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        d0 d0Var;
        RecyclerView recyclerView;
        c2 adapter;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!oj.Q() || (d0Var = this.f115282e) == null || (recyclerView = d0Var.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        NearbyVideoPresenter nearbyVideoPresenter = new NearbyVideoPresenter((MMActivity) activity);
        this.f115281d = nearbyVideoPresenter;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment");
        d0 d0Var = new d0((MMActivity) activity2, (AbsNearByFragment) fragment, nearbyVideoPresenter, getRootView());
        nearbyVideoPresenter.onAttach((b) d0Var);
        this.f115282e = d0Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onDetach();
        }
        p1.f230543a.x(2, null);
        d0 d0Var = this.f115282e;
        if (d0Var != null) {
            d0Var.f115246o.f();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onFinishing();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        m2.j("Finder.TimelineLbsUIC", "onPause", null);
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onPause();
        }
        this.f115283f.A3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        m2.j("Finder.TimelineLbsUIC", "onResume", null);
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onResume();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        m2.j("Finder.TimelineLbsUIC", "onUserVisibleFocused", null);
        super.onUserVisibleFocused();
        ((FinderVideoRecycler) d05.u.f207372a.e(w6.class).a(FinderVideoRecycler.class)).N3(s.f115280d);
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onUserVisibleFocused();
        }
        i1.Y2(this.f115283f, false, null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        m2.j("Finder.TimelineLbsUIC", "onUserVisibleUnFocused", null);
        super.onUserVisibleUnFocused();
        NearbyVideoPresenter nearbyVideoPresenter = this.f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onUserVisibleUnFocused();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        c1 c1VarA = d05.u.f207372a.e(w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f115283f = (to2.c0) c1VarA;
    }
}
