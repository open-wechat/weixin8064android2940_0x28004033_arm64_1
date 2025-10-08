package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.f94;

/* loaded from: classes13.dex */
public final class pg extends UIComponent {

    /* renamed from: z */
    public static boolean f127391z;

    /* renamed from: d */
    public boolean f127392d;

    /* renamed from: e */
    public boolean f127393e;

    /* renamed from: f */
    public boolean f127394f;

    /* renamed from: g */
    public boolean f127395g;

    /* renamed from: h */
    public boolean f127396h;

    /* renamed from: i */
    public boolean f127397i;

    /* renamed from: m */
    public long f127398m;

    /* renamed from: n */
    public BaseFeedLoader f127399n;

    /* renamed from: o */
    public com.tencent.mm.plugin.finder.feed.model.fa f127400o;

    /* renamed from: p */
    public boolean f127401p;

    /* renamed from: q */
    public Bundle f127402q;

    /* renamed from: r */
    public boolean f127403r;

    /* renamed from: s */
    public boolean f127404s;

    /* renamed from: t */
    public boolean f127405t;

    /* renamed from: u */
    public boolean f127406u;

    /* renamed from: v */
    public boolean f127407v;

    /* renamed from: w */
    public final mg f127408w;

    /* renamed from: x */
    public final oh5.g f127409x;

    /* renamed from: y */
    public final oh5.g f127410y;

    static {
        new fg(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127404s = true;
        this.f127408w = new mg(this);
        this.f127409x = oh5.h.a(ng.f127201d);
        this.f127410y = oh5.h.a(new lg(activity));
    }

    public static void B3(pg pgVar, boolean z16, boolean z17, boolean z18, kotlinx.coroutines.x0 x0Var, boolean z19, boolean z26, int i16, Object obj) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView;
        c75.c cVar;
        boolean z27 = (i16 & 1) != 0 ? true : z16;
        boolean z28 = (i16 & 2) != 0 ? false : z17;
        boolean z29 = (i16 & 4) != 0 ? false : z18;
        kotlinx.coroutines.x0 coroutine = (i16 & 8) != 0 ? pgVar.getMainScope() : x0Var;
        boolean z36 = (i16 & 32) != 0 ? false : z26;
        pgVar.getClass();
        kotlin.jvm.internal.o.g(coroutine, "coroutine");
        l52.o0 o0Var = l52.p1.L;
        if (!o0Var.a().D2(z28, false)) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "addFloatBall: unable to add float ball", null);
            return;
        }
        if (pgVar.getActivity() instanceof FinderHomeUI) {
            AppCompatActivity activity = pgVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderHomeUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            View view = ((FinderHomeUIC) c1VarA).getActiveFragment().f193371h;
            if (view != null && (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) != null && (recyclerView = refreshLoadMoreLayout.getRecyclerView()) != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                if (finderLinearLayoutManager != null) {
                    androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(finderLinearLayoutManager.w());
                    c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                    Integer numValueOf = (s0Var == null || (cVar = (c75.c) s0Var.f20435i) == null) ? null : Integer.valueOf(cVar.h());
                    if (numValueOf != null && numValueOf.intValue() == 15) {
                        Activity context = pgVar.getContext();
                        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                        b4Var.d(R.string.nga);
                        b4Var.c();
                        return;
                    }
                }
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ma(2);
        }
        boolean zFa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa();
        if (!pgVar.f127397i) {
            pgVar.J3(z28, true, zFa);
            pgVar.f127397i = true;
        }
        if (z27) {
            o0Var.a().E2(1);
        }
        if (z28) {
            o0Var.a().E2(3);
        }
        pgVar.f127396h = true;
        kotlinx.coroutines.l.d(coroutine, null, null, new gg(z29, z28, zFa, pgVar, z36, z27, null), 3, null);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, pgVar.getActivity().getClass().getName() + " addFloatBall step1: coroutine=" + coroutine + ", needTriggerBack=" + z27 + ", isPassive=" + z28 + ", addFromSwipe=" + z29, null);
    }

    public final boolean C3(boolean z16) {
        Boolean boolValueOf;
        if (this.f127393e) {
            F3().w1();
            if (!F3().v2() || this.f127405t) {
                return false;
            }
            this.f127405t = true;
            F3().i2(new hg(this));
            return true;
        }
        boolean z17 = !this.f127395g && this.f127392d && this.f127403r && !l52.p1.L.a().B1();
        boolean z18 = !this.f127405t && (z16 || z17);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "checkBackPressedAnim: isActiveAddFloatBall=" + z16 + ", needExitAnimation=" + z18 + ", canAddPassiveFloatBall=" + z17 + ", activity=" + pg.class.getSimpleName(), null);
        if (!z18) {
            return false;
        }
        if (!z16 && z17) {
            B3(this, false, true, false, null, false, false, 60, null);
        }
        xh1.m.a(getActivity(), false);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        o1 o1Var = (o1) zVar.a((AppCompatActivity) context).e(o1.class);
        if (o1Var != null) {
            o1Var.f127242e = false;
        }
        this.f127405t = true;
        ef2.c cVar = FinderMegaVideoMiniView.f114121s;
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        Size sizeA = cVar.a(resources, ef2.e.f220862g);
        wt.h0 h0Var = (wt.h0) ((oh5.n) this.f127409x).getValue();
        if (h0Var != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            com.tencent.mm.ui.y9 controller = ((MMActivity) activity).getController();
            boolValueOf = Boolean.valueOf(((xh1.k) h0Var).e(null, controller != null ? controller.w() : null, new Point(sizeA.getWidth(), sizeA.getHeight()), null, new ig(this)));
        } else {
            boolValueOf = null;
        }
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            Activity activity2 = getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (!(activity2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!((pg) zVar.a((AppCompatActivity) activity2).a(pg.class)).f127401p) {
                f127391z = true;
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "resumeFromClickFloatBallAndBack:true", null);
            }
            this.f127401p = true;
            AppCompatActivity activity3 = getActivity();
            MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
            if (mMActivity != null) {
                mMActivity.setNavigationbarColor(getResources().getColor(R.color.b));
            }
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void D3(RecyclerView rv5) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        RecyclerView.LayoutManager layoutManager = rv5.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return;
        }
        rv5.post(new kg(this, finderLinearLayoutManager, rv5));
    }

    public final void E3() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutH;
        if (this.f127407v) {
            return;
        }
        l52.o0 o0Var = l52.p1.L;
        this.f127394f = o0Var.a().F;
        o0Var.a().f87720d.f87647t = false;
        o0Var.a().w2();
        this.f127407v = true;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        View rootView = getRootView();
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup == null || (refreshLoadMoreLayoutH = j42.a1.h(viewGroup)) == null) {
            return;
        }
        androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayoutH.getRecyclerView().getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || wxRecyclerAdapter.getItemCount() <= 0) {
            return;
        }
        wxRecyclerAdapter.notifyItemRangeChanged(0, wxRecyclerAdapter.getItemCount(), new oh5.l(30, 1));
    }

    public final l52.w F3() {
        return (l52.w) ((oh5.n) this.f127410y).getValue();
    }

    public final void G3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n2 n2Var = (n2) d05.z.f207384a.a(activity).e(n2.class);
        if (n2Var != null) {
            ah0.v.T(0L, new j2(n2Var));
        }
    }

    public final void I3(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("key_anim_intent_id");
        }
        if (bundle != null) {
            bundle.remove("key_intent_animating_flag");
        }
        this.f127402q = bundle;
    }

    public final void J3(boolean z16, boolean z17, boolean z18) {
        RecyclerView recyclerView;
        ArrayList arrayList;
        f94 f94Var;
        c75.s0 s0VarE3;
        c75.s0 s0VarF;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView2;
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "saveData: isPassive=" + z16 + ", checkAutoPlay=" + z17 + ", activity=" + getActivity().getClass().getSimpleName(), null);
        if (getActivity() instanceof FinderHomeUI) {
            l52.p1 p1VarA = l52.p1.L.a();
            AppCompatActivity activity = getActivity();
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            FinderHomeTabFragment fragment = ((FinderHomeUIC) d05.z.f207384a.a(activity2).a(FinderHomeUIC.class)).getActiveFragment();
            long j16 = z17 ? this.f127398m : 0L;
            p1VarA.getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlin.jvm.internal.o.g(fragment, "fragment");
            l52.q0 q0Var = p1VarA.f295939w;
            if (q0Var != null) {
                p1VarA.H = q0Var;
            }
            p1VarA.f295939w = null;
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119140n6).getValue()).p()).intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderVideoPassive", "saveCurrentVideo: FINDER_PASSIVE_VIDEO_SWITCH is close", null);
                return;
            }
            if (!fragment.isVisible()) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderVideoPassive", "saveCurrentVideo: fragment is invisible, tabType=" + fragment.f121580p, null);
                return;
            }
            View view = fragment.f193371h;
            if (view == null || (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) == null || (recyclerView2 = refreshLoadMoreLayout.getRecyclerView()) == null) {
                return;
            }
            l52.p1.M2(p1VarA, activity, recyclerView2, fragment.f121580p, z16, j16, false, 32, null);
            l52.q0 q0Var2 = p1VarA.f295939w;
            if (q0Var2 == null) {
                return;
            }
            FragmentActivity activity3 = fragment.getActivity();
            q0Var2.f295966o = activity3 != null ? activity3.getClass() : FinderHomeAffinityUI.class;
            return;
        }
        l52.p1 p1VarA2 = l52.p1.L.a();
        AppCompatActivity activity4 = getActivity();
        BaseFeedLoader baseFeedLoader = this.f127399n;
        List dataListJustForAdapter = baseFeedLoader != null ? baseFeedLoader.getDataListJustForAdapter() : null;
        BaseFeedLoader baseFeedLoader2 = this.f127399n;
        com.tencent.mm.protobuf.g lastBuffer = baseFeedLoader2 != null ? baseFeedLoader2.getLastBuffer() : null;
        Bundle bundle = this.f127402q;
        long j17 = z17 ? this.f127398m : 0L;
        p1VarA2.getClass();
        kotlin.jvm.internal.o.g(activity4, "activity");
        if (p1VarA2.B1()) {
            p1VarA2.G2().b();
            p1VarA2.G2().c();
        }
        l52.q0 q0Var3 = p1VarA2.f295939w;
        if (q0Var3 != null) {
            p1VarA2.H = q0Var3;
        }
        p1VarA2.f295939w = null;
        View viewFindViewById = activity4.findViewById(R.id.m6e);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = viewFindViewById instanceof RefreshLoadMoreLayout ? (RefreshLoadMoreLayout) viewFindViewById : null;
        if (refreshLoadMoreLayout2 == null || (recyclerView = refreshLoadMoreLayout2.getRecyclerView()) == null) {
            View viewFindViewById2 = activity4.findViewById(R.id.lr8);
            FinderRefreshLayout finderRefreshLayout = viewFindViewById2 instanceof FinderRefreshLayout ? (FinderRefreshLayout) viewFindViewById2 : null;
            if (finderRefreshLayout != null) {
                RecyclerView recyclerView3 = finderRefreshLayout.getRecyclerView();
                recyclerView = recyclerView3;
            } else {
                recyclerView = null;
            }
        } else {
            recyclerView = recyclerView3;
        }
        if (recyclerView != null) {
            yq yqVar = (yq) d05.z.f207384a.a(activity4).e(yq.class);
            if (dataListJustForAdapter == null) {
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                dataListJustForAdapter = wxRecyclerAdapter != null ? wxRecyclerAdapter.getData() : null;
            }
            if (dataListJustForAdapter != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : dataListJustForAdapter) {
                    if (obj instanceof BaseFinderFeed) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            if (yqVar == null) {
                if (arrayList == null || arrayList.isEmpty()) {
                    StringBuilder sb6 = new StringBuilder("saveNormalUICurrVideo: data.size = ");
                    sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
                    com.tencent.mm.sdk.platformtools.m2.e("FinderVideoPassive", sb6.toString(), null);
                    return;
                }
            }
            ArrayList arrayList3 = arrayList;
            com.tencent.mm.protobuf.g gVar = lastBuffer;
            l52.p1.M2(p1VarA2, activity4, recyclerView, 0, z16, j17, z18, 4, null);
            l52.q0 q0Var4 = p1VarA2.f295939w;
            if (q0Var4 != null && (f94Var = q0Var4.f295965n) != null) {
                f94Var.set(4, gVar);
                c75.c cVar = (yqVar == null || (s0VarF = yqVar.f128411d.f()) == null) ? null : (c75.c) s0VarF.f20435i;
                BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
                if (baseFinderFeed != null) {
                    f94Var.set(11, baseFinderFeed.getFeedObject().getFeedObject());
                }
                pn pnVar = (pn) d05.z.f207384a.a(activity4).e(pn.class);
                c75.c cVar2 = (pnVar == null || (s0VarE3 = pnVar.E3()) == null) ? null : (c75.c) s0VarE3.f20435i;
                BaseFinderFeed baseFinderFeed2 = cVar2 instanceof BaseFinderFeed ? (BaseFinderFeed) cVar2 : null;
                if (baseFinderFeed2 != null) {
                    f94Var.set(11, baseFinderFeed2.getFeedObject().getFeedObject());
                }
                if (!(arrayList3 == null || arrayList3.isEmpty())) {
                    LinkedList list = f94Var.getList(6);
                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((BaseFinderFeed) it.next()).getFeedObject().getFeedObject());
                    }
                    list.addAll(arrayList4);
                }
            }
            l52.q0 q0Var5 = p1VarA2.f295939w;
            if (q0Var5 != null) {
                q0Var5.f295966o = activity4.getClass();
            }
            l52.q0 q0Var6 = p1VarA2.f295939w;
            if (q0Var6 == null) {
                return;
            }
            q0Var6.f295967p = bundle;
        }
    }

    public final void K3(boolean z16, boolean z17) {
        View viewFindViewById = getContext().findViewById(R.id.g8o);
        if (viewFindViewById != null) {
            int i16 = z16 ? 0 : z17 ? 4 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFloatBallNormalUIC", "setEnableAddFloatBall", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFloatBallNormalUIC", "setEnableAddFloatBall", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        l52.p1.L.a().E = z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        if (this.f127396h || !this.f127392d || !this.f127403r || l52.p1.L.a().B1()) {
            return;
        }
        B3(this, false, true, false, null, this.f127394f, false, 44, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa()) {
            Intent intent = getIntent();
            this.f127393e = intent != null && intent.getIntExtra("key_enter_group_type", 0) == 1;
            String stringExtra = getActivity().getIntent().getStringExtra("FLOAT_BALL_KEY");
            if (this.f127393e) {
                if (!(stringExtra == null || stringExtra.length() == 0)) {
                    F3().x(49, stringExtra);
                }
            }
        }
        String stringExtra2 = !this.f127393e ? getActivity().getIntent().getStringExtra("FLOAT_BALL_KEY") : null;
        this.f127392d = true;
        l52.o0 o0Var = l52.p1.L;
        if (o0Var.a().B1()) {
            if ((stringExtra2 == null || stringExtra2.length() == 0) && !o0Var.a().P2(getActivity())) {
                this.f127392d = false;
            }
            stringExtra2 = o0Var.a().f87720d.f87637g;
        }
        this.f127403r = o0Var.a().N2(getActivity());
        this.f127398m = getIntent().getLongExtra("KEY_ENTER_PLAYING_FEED_ID", 0L);
        if (stringExtra2 == null) {
            o0Var.a().w2();
            stringExtra2 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).je();
            this.f127392d = false;
        }
        if (this.f127392d && this.f127398m == 0) {
            this.f127398m = o0Var.a().I2();
        }
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "initFinderFloatBall key: %s", stringExtra2);
        if ((this.f127403r && this.f127392d) || !o0Var.a().B1()) {
            o0Var.a().x(32, stringExtra2);
        }
        if (getActivity() instanceof MMActivity) {
            if ((stringExtra2.length() == 0) || this.f127393e) {
                return;
            }
            this.f127406u = true;
            wt.h0 h0Var = (wt.h0) ((oh5.n) this.f127409x).getValue();
            if (h0Var != null) {
                Intent intent2 = getActivity().getIntent();
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                com.tencent.mm.ui.y9 controller = ((MMActivity) activity).getController();
                ((xh1.k) h0Var).c(intent2, controller != null ? controller.w() : null, new og(), this.f127408w);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        l52.p1.L.a().R2();
        F3().r2();
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.m0();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        l52.p1.L.a().w1();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("FLOAT_BALL_KEY") : null;
        this.f127392d = !(stringExtra == null || stringExtra.length() == 0);
        this.f127403r = l52.p1.L.a().N2(getActivity());
        if (intent != null) {
            this.f127398m = intent.getLongExtra("KEY_ENTER_PLAYING_FEED_ID", 0L);
        }
        this.f127404s = true;
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onNewIntent %s", Boolean.valueOf(this.f127406u));
        if (this.f127392d && (getActivity() instanceof MMActivity) && !this.f127393e) {
            this.f127406u = true;
            wt.h0 h0Var = (wt.h0) ((oh5.n) this.f127409x).getValue();
            if (h0Var != null) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                com.tencent.mm.ui.y9 controller = ((MMActivity) activity).getController();
                ((xh1.k) h0Var).c(intent, controller != null ? controller.w() : null, null, this.f127408w);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        if (!this.f127397i) {
            J3(true, false, false);
        }
        if (this.f127407v) {
            l52.p1.L.a().F1();
            if (this.f127393e) {
                F3().F1();
            }
        }
        l52.p1 p1VarA = l52.p1.L.a();
        zh1.x xVar = p1VarA.f87724h;
        if (xVar != null) {
            xVar.j0(p1VarA.f87720d);
        }
        this.f127407v = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        zh1.x xVarDa;
        if (this.f127403r && this.f127392d && this.f127404s) {
            if (xh1.m.g(getIntent())) {
                xh1.m.a(getActivity(), false);
            }
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onResume %s", Boolean.valueOf(this.f127406u));
            if (!this.f127406u) {
                E3();
            }
        } else if (!f127391z) {
            l52.p1.V2(l52.p1.L.a(), true, false, false, 4, null);
        }
        if (!this.f127392d && !f127391z && (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) != null) {
            xVarDa.e0();
        }
        this.f127404s = false;
        if (!this.f127392d) {
            l52.o0 o0Var = l52.p1.L;
            if (o0Var.a().P2(getActivity()) && o0Var.a().N2(getActivity())) {
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onResume: remove exceptional floating ball", null);
                E3();
            }
        }
        if (this.f127393e) {
            F3().E1();
        }
    }
}
