package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class hh extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f126561d;

    /* renamed from: e, reason: collision with root package name */
    public View f126562e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f126563f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f126564g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f126565h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f126566i;

    /* renamed from: m, reason: collision with root package name */
    public BaseFinderFeed f126567m;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f126568n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126563f = new fh(this);
        this.f126565h = true;
        this.f126568n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }

    public final void B3(boolean z16) {
        BaseFinderFeed baseFinderFeed;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FEED_GUIDE_BOOLEAN;
        boolean z17 = !r2VarD.o(y2Var, false);
        RecyclerView recyclerView = this.f126561d;
        boolean zC = recyclerView != null ? v52.i3.f378507a.c(recyclerView) : false;
        d05.u uVar = d05.u.f207372a;
        boolean z18 = ((to2.f0) uVar.e(dz0.w6.class).a(to2.f0.class)).A3(((jz) uVar.b(getContext()).a(jz.class)).J3()).f366199a != 0;
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FEED_GUIDE_COUNT_INT, 0);
        if (!this.f126564g) {
            this.f126564g = z16;
        }
        if (this.f126564g && (baseFinderFeed = this.f126567m) != null) {
            baseFinderFeed.C1(-1);
        }
        StringBuilder sb6 = new StringBuilder("[onCheckShowGuide] isUseNewGuide=");
        sb6.append(z18);
        sb6.append(" isShowGuideTips:");
        BaseFinderFeed baseFinderFeed2 = this.f126567m;
        sb6.append(baseFinderFeed2 != null ? Integer.valueOf(baseFinderFeed2.getIsShowGuideTips()) : null);
        sb6.append(" isFirst=");
        sb6.append(z17);
        sb6.append(", liveListIsVisible:");
        sb6.append(zC);
        sb6.append(",recyclerView is null:");
        sb6.append(this.f126561d == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FullFeedGuideUIC", sb6.toString(), null);
        if (!z17 || zC || z18 || this.f126564g || !this.f126565h) {
            return;
        }
        this.f126568n.postUIDelayed(this.f126563f, 2000L);
        if (iR >= 3) {
            rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        }
    }

    public final void C3(sf2.j5 j5Var) {
        d05.u uVar = d05.u.f207372a;
        if (((to2.f0) uVar.e(dz0.w6.class).a(to2.f0.class)).A3(((jz) uVar.b(getContext()).a(jz.class)).J3()).f366199a != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FullFeedGuideUIC", "isUseNewGuide", null);
            return;
        }
        if (this.f126564g) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FullFeedGuideUIC", "first video media type placeholder no show guide", null);
            return;
        }
        if (!this.f126565h) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FullFeedGuideUIC", "no show guide by share tips", null);
            return;
        }
        boolean z16 = !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FEED_GUIDE_BOOLEAN, false);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FEED_GUIDE_COUNT_INT;
        int iR = r2VarD.r(y2Var, 0);
        RecyclerView recyclerView = this.f126561d;
        boolean zC = recyclerView != null ? v52.i3.f378507a.c(recyclerView) : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FullFeedGuideUIC", "setShowGuideFeed isFirst:" + z16 + ",liveListIsVisible:" + zC, null);
        if (!z16 || zC || !(j5Var instanceof BaseFinderFeed) || iR >= 3) {
            return;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        baseFinderFeed.C1(1);
        this.f126567m = baseFinderFeed;
        RecyclerView recyclerView2 = this.f126561d;
        Object adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.Z(baseFinderFeed.getItemId());
        }
        rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        RecyclerView recyclerView;
        if (this.f126567m != null) {
            View view = this.f126562e;
            if ((view != null && view.getVisibility() == 0) && (recyclerView = this.f126561d) != null) {
                recyclerView.scrollBy(0, -((int) recyclerView.getContext().getResources().getDimension(R.dimen.f36480c0)));
            }
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126565h = !((v40) d05.z.f207384a.a(activity).a(v40.class)).C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        BaseFinderFeed baseFinderFeed = this.f126567m;
        if (baseFinderFeed != null) {
            baseFinderFeed.C1(-1);
        }
        this.f126568n.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126563f = new fh(this);
        this.f126565h = true;
        this.f126568n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }
}
