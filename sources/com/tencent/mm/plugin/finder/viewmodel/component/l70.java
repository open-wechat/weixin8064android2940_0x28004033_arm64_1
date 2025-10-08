package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.wcdb.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class l70 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.lt f126989d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.js f126990e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.tt f126991f;

    /* renamed from: g, reason: collision with root package name */
    public final to2.c0 f126992g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f126993h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f126994i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l70(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f126992g = (to2.c0) c1VarA;
        this.f126993h = true;
        this.f126994i = true;
    }

    public final void B3() {
        if (this.f126994i) {
            this.f126994i = false;
            com.tencent.mm.plugin.finder.feed.lt ltVar = this.f126989d;
            if (ltVar != null) {
                ltVar.c(100L, false);
            }
            com.tencent.mm.plugin.finder.feed.js jsVar = this.f126990e;
            if (jsVar != null) {
                jsVar.c(100L, false);
            }
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(getActivity(), 5);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_c;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.finder.feed.lt ltVar;
        RecyclerView recyclerView;
        com.tencent.mm.protobuf.g gVar;
        if (i16 != 501 || i17 != -1 || intent == null || (ltVar = this.f126989d) == null || (recyclerView = ltVar.f().getRecyclerView()) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.s9 s9VarT = j42.a1.t(recyclerView, intent, ltVar.f101456i, false, com.tencent.mm.plugin.finder.feed.jt.f101269d);
        rg0.j1.u().d().x(j42.y.c(2), com.tencent.mm.sdk.platformtools.x8.l((s9VarT == null || (gVar = s9VarT.f102467b) == null) ? null : gVar.g()));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118940a0).getValue()).p()).intValue();
        d05.u uVar = d05.u.f207372a;
        if (iIntValue == 1) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            com.tencent.mm.plugin.finder.feed.lt ltVar = new com.tencent.mm.plugin.finder.feed.lt((MMActivity) activity, (FinderHomeTabFragment) getFragment());
            this.f126989d = ltVar;
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            com.tencent.mm.plugin.finder.feed.tt ttVar = new com.tencent.mm.plugin.finder.feed.tt((MMActivity) activity2, ltVar, getRootView());
            ltVar.f101452e = ttVar;
            com.tencent.mm.plugin.finder.feed.rr rrVarF = ltVar.f();
            FinderTimelineFeedLoader finderTimelineFeedLoader = ltVar.f101456i;
            rrVarF.n(finderTimelineFeedLoader.getDataListJustForAdapter());
            Dispatcher.register$default(finderTimelineFeedLoader, ltVar.f101457m, false, 2, null);
            if (((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).A3()) {
                ltVar.f101453f.A3(2).f366220c.size();
                BaseFeedLoader.requestInit$default(finderTimelineFeedLoader, false, 1, null);
                RecyclerView recyclerView = ltVar.f().getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.f(new com.tencent.mm.plugin.finder.feed.xs(ltVar));
                }
            } else {
                s65.q3 q3Var = new s65.q3(0);
                q3Var.f352589b = -2;
                ah0.v.V(new com.tencent.mm.plugin.finder.feed.ss(q3Var, ltVar));
            }
            this.f126991f = ttVar;
            return;
        }
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.feed.js jsVar = new com.tencent.mm.plugin.finder.feed.js((MMActivity) activity3, (FinderHomeTabFragment) getFragment());
        this.f126990e = jsVar;
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.feed.qs qsVar = new com.tencent.mm.plugin.finder.feed.qs((MMActivity) activity4, jsVar, getRootView());
        jsVar.f101264m = nt0.kc.c();
        jsVar.f101260f = qsVar;
        MMActivity activity5 = jsVar.f101258d;
        kotlin.jvm.internal.o.g(activity5, "activity");
        FinderLbsLoader finderLbsLoader = new FinderLbsLoader(((jz) d05.z.f207384a.a(activity5).a(jz.class)).J3());
        finderLbsLoader.setInitDone(new com.tencent.mm.plugin.finder.feed.vr(finderLbsLoader, jsVar));
        finderLbsLoader.f101609d = new com.tencent.mm.plugin.finder.feed.wr(jsVar);
        jsVar.f101259e = finderLbsLoader;
        jsVar.i().n(jsVar.f().getDataListJustForAdapter());
        Dispatcher.register$default(jsVar.f(), jsVar.f101268q, false, 2, null);
        if (((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).A3()) {
            jsVar.f101261g.A3(1000).f366221d.size();
            jsVar.f().requestInit(false);
            RecyclerView recyclerView2 = jsVar.i().getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.f(new com.tencent.mm.plugin.finder.feed.xr(jsVar));
            }
        } else {
            s65.q3 q3Var2 = new s65.q3(0);
            q3Var2.f352589b = -2;
            ah0.v.V(new com.tencent.mm.plugin.finder.feed.tr(q3Var2, jsVar));
        }
        RecyclerView recyclerView3 = jsVar.i().getRecyclerView();
        if (recyclerView3 != null) {
            c75.o.b(recyclerView3, new com.tencent.mm.plugin.finder.feed.yr(jsVar), com.tencent.mm.plugin.finder.feed.zr.f105464d);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.K3(qaVar, null, u1Var, "temp_10", yc2.w.f434647i, 0, 0L, 0, 112, null);
        com.tencent.mm.plugin.finder.feed.lt ltVar = this.f126989d;
        if (ltVar != null) {
            ltVar.onDetach();
        }
        com.tencent.mm.plugin.finder.feed.js jsVar = this.f126990e;
        if (jsVar != null) {
            jsVar.onDetach();
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p1Var.x(2, jzVar != null ? jzVar.J3() : null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        super.onFinished();
        com.tencent.mm.plugin.finder.feed.lt ltVar = this.f126989d;
        if (ltVar != null && (recyclerView2 = ltVar.f().getRecyclerView()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineLbsPresenter", "[onFinishing] position=" + ltVar.e(recyclerView2) + " totalDy=" + ltVar.f101455h, null);
            FinderTimelineFeedLoader finderTimelineFeedLoader = ltVar.f101456i;
            Iterator it = finderTimelineFeedLoader.getDataListJustForAdapter().iterator();
            while (it.hasNext()) {
                sf2.j5 j5Var = (sf2.j5) it.next();
                if (j5Var instanceof BaseFinderFeed) {
                    ((BaseFinderFeed) j5Var).I0();
                }
            }
            to2.l0.J3(ltVar.f101453f, "Finder.TimelineLbsPresenter", 2, 0, ltVar.f101455h, finderTimelineFeedLoader.getDataListJustForAdapter(), null, null, false, false, 480, null);
        }
        com.tencent.mm.plugin.finder.feed.js jsVar = this.f126990e;
        if (jsVar == null || (recyclerView = jsVar.i().getRecyclerView()) == null) {
            return;
        }
        int iE = jsVar.e(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTimelineLbsMixPresenter", "[onFinishing] position=" + iE + " totalDy=" + jsVar.f101263i, null);
        to2.l0.J3(jsVar.f101261g, "Finder.FinderTimelineLbsMixPresenter", 1000, iE, jsVar.f101263i, new ArrayList(0), jsVar.f().getDataListJustForAdapter(), null, false, false, FileUtils.S_IRWXU, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f126993h = this.f126992g.A3();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.tt ttVar = this.f126991f;
        RecyclerView recyclerView = ttVar != null ? ttVar.getRecyclerView() : null;
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.K3(qaVar, recyclerView, u1Var, "temp_10", yc2.w.f434644f, 0, 0L, 0, 112, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (i16 == 79) {
            if (grantResults[0] == 0) {
                B3();
            } else {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(getActivity(), 3);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!this.f126993h && this.f126992g.A3()) {
            B3();
        }
        fk2.p1.f230543a.s(2);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.tt ttVar = this.f126991f;
        RecyclerView recyclerView = ttVar != null ? ttVar.getRecyclerView() : null;
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.K3(qaVar, recyclerView, u1Var, "temp_10", yc2.w.f434643e, 0, 0L, 0, 112, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        d05.u uVar = d05.u.f207372a;
        ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).getClass();
        com.tencent.mm.plugin.finder.feed.lt ltVar = this.f126989d;
        if (ltVar != null) {
            ah0.v.J(null, new com.tencent.mm.plugin.finder.feed.ht(ltVar));
            if (ltVar.f101459o) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(ltVar.f101451d, 1);
            }
        }
        com.tencent.mm.plugin.finder.feed.js jsVar = this.f126990e;
        if (jsVar != null) {
            if (jsVar.f101266o) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ta(jsVar.f101258d, 1);
            }
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("finder_tl_nearby_tab");
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o0("finder_tl_nearby_tab", "onRefreshEnd");
        }
        ((FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class)).N3(k70.f126881d);
        b32.i1.Y2(this.f126992g, false, null, 2, null);
        if (((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().h0(2)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineLbsUIC", "[onUserVisibleFocused] tabType=2 autoFlingToRefresh", null);
            com.tencent.mm.plugin.finder.feed.lt ltVar2 = this.f126989d;
            if (ltVar2 != null) {
                ltVar2.c(0L, false);
            }
            com.tencent.mm.plugin.finder.feed.js jsVar2 = this.f126990e;
            if (jsVar2 != null) {
                jsVar2.c(0L, false);
            }
            if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z().p()).intValue() == 1) {
                AppCompatActivity context = getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                if (jzVar != null) {
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((fk2.f3) mVarC).Ba(jzVar.J3(), 6, 0);
                }
            }
        }
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("finder_tl_nearby_tab");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).G3(2);
    }
}
