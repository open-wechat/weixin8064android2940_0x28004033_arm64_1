package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNextTabPreloadEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import wq4.ms0;

/* loaded from: classes2.dex */
public final class k80 extends UIComponent implements b32.o1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f126883d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.la f126884e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.ua f126885f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k80(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126883d = oh5.h.a(new j80(this));
    }

    public final int B3() {
        return ((Number) this.f126883d.getValue()).intValue();
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        cmdItem.getInteger(0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_a;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        RecyclerView recyclerView;
        if (i16 == 10001 && i17 == -1 && intent != null) {
            com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
            if (laVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            com.tencent.mm.plugin.finder.feed.j1 j1Var = laVar.f103192f;
            if (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) {
                return;
            }
            j42.a1.t(recyclerView, intent, laVar.f103191e, true, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (isBelongFragment()) {
            if (this.f126884e != null) {
                return false;
            }
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        if (this.f126884e != null) {
            getActivity().finish();
            return true;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        View view;
        com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
        if (laVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.j1 j1Var = laVar.f103192f;
        if (j1Var != null) {
            RecyclerView.LayoutManager layoutManager = j1Var.getRecyclerView().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            int[] iArrU = ((StaggeredGridLayoutManager) layoutManager).u(null);
            int top = 0;
            int iX = iArrU[0] - j1Var.j().X();
            androidx.recyclerview.widget.h3 h3VarP0 = j1Var.getRecyclerView().p0(iArrU[0], false);
            if (h3VarP0 != null && (view = h3VarP0.itemView) != null) {
                top = view.getTop();
            }
            int i16 = top;
            BaseFeedLoader baseFeedLoader = laVar.f103191e;
            Iterator it = baseFeedLoader.getDataListJustForAdapter().iterator();
            while (it.hasNext()) {
                sf2.j5 j5Var = (sf2.j5) it.next();
                if (j5Var instanceof BaseFinderFeed) {
                    ((BaseFinderFeed) j5Var).I0();
                }
            }
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            to2.l0.J3((to2.l0) c1VarA, "FinderFollowFeedUIContract.Presenter", laVar.f101410m, iX, i16, baseFeedLoader.getDataListJustForAdapter(), null, null, false, false, 224, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int a16;
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_NEW_CGI_INT_SYNC, 0);
        if (iR == 1) {
            g32.j4.f235526a = "/cgi-bin/mmfinder-bin";
        } else if (iR != 2) {
            g32.j4.f235526a = "/cgi-bin/micromsg-bin";
        } else {
            g32.j4.f235526a = "/cgi-bin/micromsg-bin";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCgiConstants", "config " + iR + ' ' + g32.j4.f235526a, null);
        im2.l lVar = im2.l.f270995d;
        im2.l.f270995d.e();
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        if (finderHomeTabFragment != null) {
            a16 = finderHomeTabFragment.getF114601s();
        } else {
            AppCompatActivity activity = getActivity();
            MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
            a16 = mMFinderUI != null ? mMFinderUI.getA() : 0;
        }
        int i16 = a16;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        int iB3 = B3();
        Fragment fragment2 = getFragment();
        this.f126884e = new com.tencent.mm.plugin.finder.feed.la(mMActivity, i16, iB3, fragment2 instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment2 : null);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.feed.ua uaVar = new com.tencent.mm.plugin.finder.feed.ua((MMActivity) activity3, i16, B3(), getRootView(), getFragment());
        View viewFindViewById = getRootView().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        uaVar.f101166n = (RefreshLoadMoreLayout) viewFindViewById;
        this.f126885f = uaVar;
        com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
        if (laVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        uaVar.N(laVar);
        com.tencent.mm.plugin.finder.feed.la laVar2 = this.f126884e;
        if (laVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.ua uaVar2 = this.f126885f;
        if (uaVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        laVar2.n(uaVar2);
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) a20Var.w().p()).intValue() >= 1) {
            com.tencent.mm.plugin.finder.feed.ua uaVar3 = this.f126885f;
            if (uaVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            o35.x.d(uaVar3.getRecyclerView(), 6, 12, false, null, null, 28, null).f316421c = ((Number) a20Var.w().p()).intValue() == 2;
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.c();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.b(104, this);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.b(108, this);
        int iH = com.tencent.mm.ui.nk.h(getActivity());
        int iA = com.tencent.mm.ui.nk.a(getActivity());
        ViewGroup.LayoutParams layoutParams = getRootView().findViewById(R.id.f39169ec).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = iA + iH;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        if (!isBelongFragment()) {
            qo4.l1.c((MMActivity) getActivity());
        }
        final AppCompatActivity activity = getActivity();
        new IListener<FinderNextTabPreloadEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderTwoFlowTimelineUIC$onCreateAfter$1
            {
                this.__eventId = 1338237085;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderNextTabPreloadEvent event = (FinderNextTabPreloadEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i16 = event.f51659g.f214083a;
                k80 k80Var = this.f125662d;
                if (i16 != k80Var.B3()) {
                    return false;
                }
                ah0.v.V(new g80(k80Var));
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        if (isBelongFragment()) {
            return;
        }
        qo4.l1.e(getActivity());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderTwoFlowTimelineUIC", "onDestroy", null);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(104, this);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(108, this);
        com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
        if (laVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        laVar.onDetach();
        rj.l lVar = sf2.f0.f355334a;
        sf2.f0.f355334a.clear();
        ah0.v.J(null, h80.f126532d);
        com.tencent.mm.plugin.finder.feed.ua uaVar = this.f126885f;
        if (uaVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        uaVar.getRecyclerView().setAdapter(null);
        fk2.p1 p1Var = fk2.p1.f230543a;
        int iB3 = B3();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p1Var.x(iB3, jzVar != null ? jzVar.J3() : null);
        p1Var.v(-1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
        if (laVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        laVar.r();
        fk2.p1.f230543a.v(-1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
        if (laVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        laVar.s();
        if (u70.f127985m && B3() == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderTwoFlowTimelineUIC", "[onResume] shouldScrollToPostingItem", null);
            com.tencent.mm.plugin.finder.feed.ua uaVar = this.f126885f;
            if (uaVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = uaVar.getRecyclerView().getLayoutManager();
            StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
            if (staggeredGridLayoutManager != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTwoFlowTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTwoFlowTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            u70.f127985m = false;
        }
        fk2.p1.f230543a.s(B3());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (!getActivity().isFinishing()) {
            fk2.p1.f230543a.j(B3(), false);
            return;
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        int iB3 = B3();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p1Var.x(iB3, jzVar != null ? jzVar.J3() : null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws Throwable {
        super.onUserVisibleFocused();
        d05.u uVar = d05.u.f207372a;
        to2.l0 l0Var = (to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class);
        B3();
        l0Var.getClass();
        ((FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class)).N3(i80.f126627d);
        androidx.lifecycle.c1 c1VarA = uVar.b(getContext()).a(tf2.v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((tf2.v) c1VarA).E3(null);
        if (this.f126884e == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        Intent intent = getActivity().getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false) : false;
        Intent intent2 = getActivity().getIntent();
        if (intent2 != null) {
            intent2.removeExtra("KEY_FINDER_JUMP_FOLLOW_TAB");
        }
        boolean zH0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().h0(B3());
        if (booleanExtra) {
            com.tencent.mm.plugin.finder.feed.la laVar = this.f126884e;
            if (laVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            laVar.v(true, false);
            com.tencent.mm.sdk.platformtools.m2.j("FinderTwoFlowTimelineUIC", "[onUserVisibleFocused] pass this check", null);
        } else {
            com.tencent.mm.plugin.finder.feed.la laVar2 = this.f126884e;
            if (laVar2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            laVar2.v(false, true);
            if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z().p()).intValue() == 1 && zH0) {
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
        h42.c cVarL3 = ((jz) uVar.c(getActivity()).a(jz.class)).L3(B3());
        if (cVarL3 != null) {
            cVarL3.b(new h42.w(B3()));
        }
        if (getActivity() instanceof MMFinderUI) {
            AppCompatActivity activity = getActivity();
            MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
            int a16 = mMFinderUI != null ? mMFinderUI.getA() : 0;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            yc2.h0.f433913i.f433967v = a16;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).G3(B3());
        if (this.f126884e == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        p1Var.v(B3());
        p1Var.j(B3(), true);
        fk2.z0 z0Var = fk2.z0.f230706a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k80(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126883d = oh5.h.a(new j80(this));
    }
}
