package com.tencent.mm.plugin.finder.live;

import ah0.v;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveSwipeToNextEvent;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.view.w8;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d05.u;
import d05.z;
import ex1.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import md2.j4;
import ni0.b;
import nz.q;
import oh5.g;
import oh5.h;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k9;
import qb2.nc;
import rg0.j1;
import t52.c;
import tb2.e;
import v52.n4;
import v52.q4;
import v52.r2;
import v52.s1;
import v52.s3;
import v52.s4;
import v52.t1;
import v52.u1;
import v52.u3;
import v52.u4;
import v52.w3;
import v52.x3;
import wd2.o6;
import wq4.al2;
import wq4.jp1;
import x52.nl;
import xb5.s;
import xd2.m;
import xd2.n;
import xh0.d0;
import yc2.p0;
import yc2.q3;
import zd2.v0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u00a2\u0006\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/FinderLiveViewCallback;", "Lv52/u1;", "Lt52/c;", "Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "rfLayout", "Landroid/view/View;", "liveContainer", "Lcom/tencent/mm/ui/MMActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Landroidx/fragment/app/Fragment;", "fragment", "Lv52/t1;", "presenter", "", "isFromFloat", "autoScrollToNext", "<init>", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout;Landroid/view/View;Lcom/tencent/mm/ui/MMActivity;Landroidx/fragment/app/Fragment;Lv52/t1;ZZ)V", "v52/q3", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveViewCallback implements u1, c {
    public static int N;
    public final int A;
    public boolean B;
    public boolean C;
    public w8 D;
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J */
    public boolean f105641J;
    public long K;
    public boolean L;
    public long M;

    /* renamed from: d */
    public final RefreshLoadMoreLayout f105642d;

    /* renamed from: e */
    public final View f105643e;

    /* renamed from: f */
    public final MMActivity f105644f;

    /* renamed from: g */
    public final Fragment f105645g;

    /* renamed from: h */
    public final t1 f105646h;

    /* renamed from: i */
    public final boolean f105647i;

    /* renamed from: m */
    public final boolean f105648m;

    /* renamed from: n */
    public final x0 f105649n;

    /* renamed from: o */
    public final o f105650o;

    /* renamed from: p */
    public final g f105651p;

    /* renamed from: q */
    public final FinderLiveRecyclerView f105652q;

    /* renamed from: r */
    public FinderLiveLayoutManager f105653r;

    /* renamed from: s */
    public final al2 f105654s;

    /* renamed from: t */
    public final u4 f105655t;

    /* renamed from: u */
    public final g f105656u;

    /* renamed from: v */
    public final g f105657v;

    /* renamed from: w */
    public boolean f105658w;

    /* renamed from: x */
    public final FinderLiveViewCallback$LiveUninterestedListener$1 f105659x;

    /* renamed from: y */
    public final FinderLiveViewCallback$LiveSwipeToNextListener$1 f105660y;

    /* renamed from: z */
    public final int f105661z;

    /* JADX WARN: Type inference failed for: r2v13, types: [com.tencent.mm.plugin.finder.live.FinderLiveViewCallback$LiveUninterestedListener$1] */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.tencent.mm.plugin.finder.live.FinderLiveViewCallback$LiveSwipeToNextListener$1] */
    public FinderLiveViewCallback(RefreshLoadMoreLayout rfLayout, View liveContainer, final MMActivity activity, Fragment fragment, t1 t1Var, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(rfLayout, "rfLayout");
        kotlin.jvm.internal.o.g(liveContainer, "liveContainer");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f105642d = rfLayout;
        this.f105643e = liveContainer;
        this.f105644f = activity;
        this.f105645g = fragment;
        this.f105646h = t1Var;
        this.f105647i = z16;
        this.f105648m = z17;
        this.f105649n = y0.b();
        this.f105650o = fragment != null ? fragment.getLifecycle() : null;
        this.f105651p = h.a(s4.f378651d);
        RecyclerView recyclerView = rfLayout.getRecyclerView();
        kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView");
        this.f105652q = (FinderLiveRecyclerView) recyclerView;
        al2 al2VarJ3 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).J3();
        this.f105654s = al2VarJ3;
        this.f105655t = new u4(activity, al2VarJ3);
        this.f105656u = h.a(new w3(this));
        this.f105657v = h.a(x3.f378723d);
        this.f105659x = new IListener<FinderLiveUninterestedEvent>(activity) { // from class: com.tencent.mm.plugin.finder.live.FinderLiveViewCallback$LiveUninterestedListener$1
            {
                this.__eventId = -1131845930;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveUninterestedEvent event = (FinderLiveUninterestedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                v.V(new u3(event, this.f105663d));
                return true;
            }
        };
        this.f105660y = new IListener<FinderLiveSwipeToNextEvent>(activity) { // from class: com.tencent.mm.plugin.finder.live.FinderLiveViewCallback$LiveSwipeToNextListener$1
            {
                this.__eventId = 698339348;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveSwipeToNextEvent event = (FinderLiveSwipeToNextEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                v.V(new s3(event, this.f105662d));
                return true;
            }
        };
        this.f105661z = activity.getResources().getDimensionPixelSize(R.dimen.c4) + activity.getResources().getDimensionPixelSize(R.dimen.cn) + nk.h(activity);
        this.A = activity.getResources().getDimensionPixelSize(R.dimen.c4) + nk.c(activity);
        this.E = true;
        this.F = -1;
        this.H = -1;
        this.I = -1;
        this.M = -1L;
    }

    public static final void a(FinderLiveViewCallback finderLiveViewCallback, int i16, boolean z16) {
        View viewFindViewByPosition;
        FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = (finderLiveLayoutManager == null || (viewFindViewByPosition = finderLiveLayoutManager.findViewByPosition(i16)) == null) ? null : (FinderLiveVisitorPluginLayout) viewFindViewByPosition.findViewById(R.id.fq1);
        StringBuilder sb6 = new StringBuilder("notifyViewShowFinderNewGuide viewPos:");
        sb6.append(i16);
        sb6.append(",view:");
        sb6.append(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.hashCode() : 0);
        m2.j("Finder.FinderLiveViewCallback", sb6.toString(), null);
        if (finderLiveVisitorPluginLayout != null) {
            finderLiveVisitorPluginLayout.showFinderNewGuide(z16);
        }
    }

    public static final void f(FinderLiveViewCallback finderLiveViewCallback, int i16, ArrayList arrayList) {
        n nVar;
        finderLiveViewCallback.getClass();
        arrayList.remove(i16);
        c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRemoved(i16);
        }
        if (finderLiveViewCallback.f105646h == null || (nVar = nc.D) == null || i16 >= nVar.d()) {
            return;
        }
        nVar.i(nVar.d() - 1);
    }

    public static final void g(FinderLiveViewCallback finderLiveViewCallback, int i16) throws Throwable {
        m mVarY;
        FinderLiveLayoutManager finderLiveLayoutManager;
        View viewFindViewByPosition;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
        if (!(adapter instanceof s1) || (mVarY = ((s1) adapter).y(i16)) == null || (finderLiveLayoutManager = finderLiveViewCallback.f105653r) == null || (viewFindViewByPosition = finderLiveLayoutManager.findViewByPosition(i16)) == null || (finderLiveVisitorPluginLayout = (FinderLiveVisitorPluginLayout) viewFindViewByPosition.findViewById(R.id.fq1)) == null) {
            return;
        }
        jp1 jp1VarMc = ((v4) ((s00.x0) n0.c(s00.x0.class))).mc(mVarY.f422690d.f64540e);
        if (jp1VarMc != null && jp1VarMc.getInteger(2) == 2) {
            m2.j("Finder.FinderLiveViewCallback", "pre startPlay pos = " + i16 + ", live name = " + mVarY.f422690d.K + ", live id = " + mVarY.f422690d.f64540e + " fail, live is finish!", null);
            return;
        }
        LiveConfig liveConfig = mVarY.f422690d;
        boolean zPreloadNextLive = finderLiveVisitorPluginLayout.preloadNextLive(liveConfig.f64540e, liveConfig.f64548p, Integer.valueOf(liveConfig.f64549q));
        finderLiveViewCallback.G = true;
        mVarY.f422695i = zPreloadNextLive;
        mVarY.f422697n = true;
        m2.j("Finder.FinderLiveViewCallback", "pre startPlay pos = " + i16 + ", live name = " + mVarY.f422690d.K + ", live id = " + mVarY.f422690d.f64540e + ", preloadSuccess:" + zPreloadNextLive, null);
    }

    public static final void j(FinderLiveViewCallback finderLiveViewCallback, int i16) {
        m mVarY;
        View viewFindViewByPosition;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
        if ((adapter instanceof s1) && (mVarY = ((s1) adapter).y(i16)) != null) {
            jp1 jp1VarMc = ((v4) ((s00.x0) n0.c(s00.x0.class))).mc(mVarY.f422690d.f64540e);
            if (!(jp1VarMc != null && jp1VarMc.getInteger(2) == 2)) {
                long j16 = mVarY.f422690d.f64540e;
                FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
                if (finderLiveLayoutManager == null || (viewFindViewByPosition = finderLiveLayoutManager.findViewByPosition(i16)) == null || (finderLiveVisitorPluginLayout = (FinderLiveVisitorPluginLayout) viewFindViewByPosition.findViewById(R.id.fq1)) == null) {
                    return;
                }
                finderLiveVisitorPluginLayout.notifyShowCommentStorage(j16);
                return;
            }
            m2.j("Finder.FinderLiveViewCallback", "startPreShowComment pos = " + i16 + ", live name = " + mVarY.f422690d.K + ", live id = " + mVarY.f422690d.f64540e + " fail, live is finish!", null);
        }
    }

    public static final void l(FinderLiveViewCallback finderLiveViewCallback, int i16) {
        m mVarY;
        c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
        if ((adapter instanceof s1) && (mVarY = ((s1) adapter).y(i16)) != null) {
            m2.j("Finder.FinderLiveViewCallback", "pre stopPlay pos = " + i16 + ", live name = " + mVarY.f422690d.K + ", live id = " + mVarY.f422690d.f64540e + ", audienceMode:" + mVarY.f422690d.f64549q, null);
            b bVarC = b.T1.c(mVarY.f422690d.f64540e);
            if (bVarC != null) {
                bVarC.O0(false);
            }
        }
    }

    @Override // xd2.s
    public void e(int i16, int i17) {
        c2 adapter;
        n nVar;
        ArrayList arrayList;
        m2.j("Finder.FinderLiveViewCallback", "onItemRemove startIndex=" + i16 + " count=" + i17, null);
        MMActivity mMActivity = this.f105644f;
        boolean zIsDestroyed = mMActivity.isDestroyed() | mMActivity.isFinishing();
        boolean z16 = false;
        int size = (this.f105646h == null || (nVar = nc.D) == null || (arrayList = nVar.f422709e) == null) ? 0 : arrayList.size();
        if (zIsDestroyed) {
            return;
        }
        if (i16 >= 0 && i16 < size) {
            z16 = true;
        }
        if (!z16 || (adapter = this.f105652q.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemRangeRemoved(i16, i17);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f105644f;
    }

    public final void o() {
        m2.j("Finder.FinderLiveViewCallback", "#attachSnapHelperToRV", null);
        ((i6) ((oh5.n) this.f105651p).getValue()).b(this.f105652q);
    }

    @Override // t52.c
    public void onCreate(y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        alive();
        alive();
        m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onCreate " + this + ", lifecycleOwner:" + var1, null);
        d0.H.b("LiveOnCreate", SystemClock.elapsedRealtime());
    }

    @Override // t52.c
    public void onDestroy(y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onDestroy " + this + ", lifecycleOwner:" + var1, null);
        c2 adapter = this.f105652q.getAdapter();
        s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
        if (s1Var != null) {
            String str = s1Var.f378646m;
            m2.j(str, "releasePAG", null);
            Vector vector = new Vector();
            vector.addAll(s1Var.f378648o);
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = (FinderLiveVisitorPluginLayout) ((WeakReference) it.next()).get();
                if (finderLiveVisitorPluginLayout != null) {
                    int uiState = finderLiveVisitorPluginLayout.getUiState();
                    int i16 = s.f422307a;
                    if (uiState != 3) {
                        m2.j(str, "releasePAG onDestroy", null);
                        finderLiveVisitorPluginLayout.releasePAG();
                        m2.j(str, "releasePAG done", null);
                    }
                }
            }
        }
        this.f105653r = null;
        y0.e(this.f105649n, null, 1, null);
        dead();
        dead();
        N = 0;
        ((mz.m) ((q) n0.c(q.class))).getClass();
        a.f224465h.clear();
        u uVar = u.f207372a;
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f105642d;
        Context context = refreshLoadMoreLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((bd2.v) uVar.b(context).a(bd2.v.class)).B3(false);
        Context context2 = refreshLoadMoreLayout.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (kotlin.jvm.internal.o.b(((bd2.v) uVar.b(context2).a(bd2.v.class)).f14523g, this.f105646h)) {
            Context context3 = refreshLoadMoreLayout.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            ((bd2.v) uVar.b(context3).a(bd2.v.class)).f14522f = null;
            Context context4 = refreshLoadMoreLayout.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            ((bd2.v) uVar.b(context4).a(bd2.v.class)).f14523g = null;
        }
    }

    @Override // t52.c
    public void onPause(y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onPause " + this + ", lifecycleOwner:" + var1, null);
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = this.f105655t.f378679e;
        if (finderLiveVisitorPluginLayout != null) {
            finderLiveVisitorPluginLayout.pause();
        }
    }

    @Override // t52.c
    public void onResume(y var1) throws Throwable {
        kotlin.jvm.internal.o.g(var1, "var1");
        m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onResume " + this + ", lifecycleOwner:" + var1, null);
        u4 u4Var = this.f105655t;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = u4Var.f378679e;
        if (finderLiveVisitorPluginLayout != null) {
            m data = finderLiveVisitorPluginLayout.getData();
            nc ncVar = nc.f334681a;
            e eVarK0 = ncVar.k0(data);
            boolean shouldReactiveAfterResume = finderLiveVisitorPluginLayout.getShouldReactiveAfterResume();
            if (eVarK0 != null && shouldReactiveAfterResume) {
                ncVar.g(eVarK0, data.f422692f, finderLiveVisitorPluginLayout, 0, this.f105654s);
                finderLiveVisitorPluginLayout.bindData(data);
                LiveConfig liveConfig = data.f422690d;
                finderLiveVisitorPluginLayout.preloadLive(liveConfig.f64540e, liveConfig.f64548p, Integer.valueOf(liveConfig.f64549q), (8 & 8) != 0 ? false : false, (8 & 16) != 0 ? false : true);
                finderLiveVisitorPluginLayout.activate(data, false, false);
                finderLiveVisitorPluginLayout.mount();
                finderLiveVisitorPluginLayout.setShouldReactiveAfterResume(false);
            }
        }
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = u4Var.f378679e;
        if (finderLiveVisitorPluginLayout2 != null) {
            finderLiveVisitorPluginLayout2.resume();
        }
        nc ncVar2 = nc.f334681a;
        v0 v0Var = (v0) ncVar2.i(v0.class);
        if (v0Var != null) {
            v0Var.E1 = true;
        }
        v0 v0Var2 = (v0) ncVar2.i(v0.class);
        if (v0Var2 == null) {
            return;
        }
        v0Var2.J5(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0073  */
    @Override // t52.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onStart(androidx.lifecycle.y r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.FinderLiveViewCallback.onStart(androidx.lifecycle.y):void");
    }

    @Override // t52.c
    public void onStop(y var1) throws JSONException {
        kotlin.jvm.internal.o.g(var1, "var1");
        m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onStop " + this + ", lifecycleOwner:" + var1, null);
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = this.f105655t.f378679e;
        if (finderLiveVisitorPluginLayout != null) {
            finderLiveVisitorPluginLayout.stop();
        }
    }

    public final void p(int i16) {
        View viewFindViewByPosition;
        FinderLiveLayoutManager finderLiveLayoutManager = this.f105653r;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = (finderLiveLayoutManager == null || (viewFindViewByPosition = finderLiveLayoutManager.findViewByPosition(i16)) == null) ? null : (FinderLiveVisitorPluginLayout) viewFindViewByPosition.findViewById(R.id.fq1);
        StringBuilder sb6 = new StringBuilder("notifyViewHideFinderNewGuide viewPos:");
        sb6.append(i16);
        sb6.append(",view:");
        sb6.append(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.hashCode() : 0);
        m2.j("Finder.FinderLiveViewCallback", sb6.toString(), null);
        if (finderLiveVisitorPluginLayout != null) {
            finderLiveVisitorPluginLayout.hideFinderNewGuide();
        }
    }

    public final void q(int i16, String str, int i17) throws Throwable {
        o6 o6Var;
        if (!((Boolean) ((oh5.n) this.f105657v).getValue()).booleanValue()) {
            m2.j("Finder.FinderLiveViewCallback", "prepareNextLive: switch off", null);
            return;
        }
        Fragment fragment = this.f105645g;
        MMActivity activity = this.f105644f;
        if (fragment == null || (o6Var = (o6) z.f207384a.b(fragment).e(o6.class)) == null) {
            kotlin.jvm.internal.o.g(activity, "activity");
            o6Var = (o6) z.f207384a.a(activity).e(o6.class);
        }
        if (o6Var == null) {
            m2.e("Finder.FinderLiveViewCallback", "prepareNextLive: uic is null, source=" + str + ", activity=" + activity + ", fragment=" + fragment, null);
            return;
        }
        if (o6Var.f391001h) {
            m2.s("Finder.FinderLiveViewCallback", "prepareNextLive: has been uninited, source=" + str + ", isFinishing=" + activity.isFinishing(), null);
            return;
        }
        int i18 = i17 >= 0 ? i17 : i16 + 1;
        if (Math.abs(i18 - i16) != 1) {
            m2.e("Finder.FinderLiveViewCallback", "prepareNextLive: pos error, source=" + str + ", curPos=" + i16 + ", nextPos=" + i17 + ", realNextPos=" + i18, null);
            return;
        }
        c2 adapter = this.f105652q.getAdapter();
        if (!(adapter instanceof s1)) {
            m2.s("Finder.FinderLiveViewCallback", "prepareNextLive: source=" + str + ", realNextPos=" + i18 + " liveAdapter cast err!", null);
            return;
        }
        m mVarY = ((s1) adapter).y(i18);
        if (mVarY == null) {
            m2.s("Finder.FinderLiveViewCallback", "prepareNextLive: source=" + str + ", realNextPos=" + i18 + " data is empty!", null);
            return;
        }
        FinderLiveLayoutManager finderLiveLayoutManager = this.f105653r;
        View viewFindViewByPosition = finderLiveLayoutManager != null ? finderLiveLayoutManager.findViewByPosition(i18) : null;
        if (viewFindViewByPosition == null) {
            m2.s("Finder.FinderLiveViewCallback", "prepareNextLive: source=" + str + ", realNextPos=" + i18 + " layout manager child is empty!", null);
            return;
        }
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = (FinderLiveVisitorPluginLayout) viewFindViewByPosition.findViewById(R.id.fq1);
        if (finderLiveVisitorPluginLayout == null) {
            m2.s("Finder.FinderLiveViewCallback", "prepareNextLive: source=" + str + ", realNextPos=" + i18 + " pluginLayout is null!", null);
            return;
        }
        LiveConfig liveConfig = mVarY.f422690d;
        long j16 = liveConfig.f64540e;
        String str2 = liveConfig.f64548p;
        m2.j("Finder.FinderLiveViewCallback", "prepareNextLive: trigger preload, ret=" + finderLiveVisitorPluginLayout.prepareNextLive(j16, str2, liveConfig.f64549q) + ", source=" + str + ", curPos=" + i16 + ", realNextPos=" + i18 + ", liveId=" + v.t(j16) + ", url=" + str2, null);
    }

    public final void r() {
        Boolean boolValueOf;
        xd2.q qVar;
        t1 t1Var = this.f105646h;
        if (t1Var != null) {
            r2 r2Var = (r2) t1Var;
            n nVar = nc.D;
            boolean z16 = (nVar == null || (qVar = nVar.f422707c) == null || qVar.f422756l != 1) ? false : true;
            m2.j("FinderLivePresenter", "isEnableNestedScroll hasLoadMore:" + r2Var.f378629g + ", canPullMore:" + z16, null);
            boolean z17 = r2Var.f378629g || z16;
            m2.j("FinderLivePresenter", "isEnableNestedScroll " + z17, null);
            boolValueOf = Boolean.valueOf(z17);
        } else {
            boolValueOf = null;
        }
        m2.j("Finder.FinderLiveViewCallback", "refreshLoadMoreAbility:" + boolValueOf, null);
        this.f105642d.setEnableNestedScroll(true ^ kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE));
    }

    public final void s(boolean z16, boolean z17) throws JSONException {
        m2.j("Finder.FinderLiveViewCallback", "reportScrollEvent isLoadMore=" + z16 + " isExposure=" + z17, null);
        if (z17 || !this.C) {
            if (!z17) {
                this.C = true;
            }
            p0 p0Var = (p0) n0.c(p0.class);
            p0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", z16 ? 1 : 2);
            jSONObject.put("event_res", z17 ? 1 : 2);
            p0.Ma(p0Var, q3.W, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    public final void t(boolean z16) {
        if (N == 0) {
            return;
        }
        m2.j("Finder.FinderLiveViewCallback", "#cancelNewGuide isRealHistory=" + z16, null);
        N = 0;
        if (z16) {
            j1.u().d().x(y2.USERINFO_FINDER_HAS_SHOW_LIVE_REAL_HISTORY_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
            return;
        }
        j1.u().d().x(y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        j4 j4Var = j4.f304079a;
        j1.u().d().x(y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_SERVER_FLAG_BOOLEAN_SYNC, Boolean.FALSE);
    }

    public final void u(int i16, int i17) {
        v52.q3 q3Var = new v52.q3(this, i17);
        q3Var.f7684a = i16;
        RecyclerView.LayoutManager layoutManager = this.f105652q.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(q3Var);
        }
    }

    public final void v(int i16, boolean z16) {
        m2.j("Finder.FinderLiveViewCallback", "#setNewGuide itemCount=" + i16 + " isRealHistory=" + z16, null);
        Context context = this.f105642d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            m2.j("Finder.FinderLiveViewCallback", "#setNewGuide inSideBarStatus, return", null);
            return;
        }
        if (z16) {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.X0).getValue()).p()).intValue() == 0) {
                m2.j("Finder.FinderLiveViewCallback", "#setNewGuide FINDER_LIVE_REAL_HISTORY_GUIDE_ENABLE false, return", null);
                return;
            }
        } else if (!z16) {
            nl nlVar2 = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.U0).getValue()).p()).intValue() == 0) {
                m2.j("Finder.FinderLiveViewCallback", "#setNewGuide FINDER_LIVE_GUIDE_ENABLE false, return", null);
                return;
            }
        }
        if (z16) {
            j4 j4Var = j4.f304079a;
            Object objM = j1.u().d().m(y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) objM).booleanValue()) {
                m2.j("Finder.FinderLiveViewCallback", "#setNewGuide is show history guide but more guide not showed, return", null);
                return;
            }
        }
        if (z16) {
            j4 j4Var2 = j4.f304079a;
            Object objM2 = j1.u().d().m(y2.USERINFO_FINDER_HAS_SHOW_LIVE_REAL_HISTORY_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objM2).booleanValue()) {
                m2.j("Finder.FinderLiveViewCallback", "#setNewGuide you was showed, return", null);
                return;
            }
        } else {
            j4 j4Var3 = j4.f304079a;
            Object objM3 = j1.u().d().m(y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_SERVER_FLAG_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM3, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) objM3).booleanValue()) {
                m2.j("Finder.FinderLiveViewCallback", "#setNewGuide you was showed, return", null);
                return;
            }
        }
        if (!(z16 || i16 > 1)) {
            m2.j("Finder.FinderLiveViewCallback", "#setNewGuide isCanBeShow is false, return", null);
            return;
        }
        if (this.B) {
            m2.j("Finder.FinderLiveViewCallback", "#setNewGuide hasShowNewGuide is true, return", null);
            return;
        }
        this.B = true;
        m2.j("Finder.FinderLiveViewCallback", "#setNewGuide finally come in!!!", null);
        n4 n4Var = new n4(this, z16);
        FinderLiveRecyclerView finderLiveRecyclerView = this.f105652q;
        finderLiveRecyclerView.f(n4Var);
        finderLiveRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new q4(this, z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:364:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0311 A[Catch: all -> 0x0384, TryCatch #0 {all -> 0x0384, blocks: (B:434:0x030d, B:436:0x0311, B:438:0x034c, B:439:0x0370, B:440:0x0379, B:441:0x037a, B:442:0x0383), top: B:634:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x037a A[Catch: all -> 0x0384, TryCatch #0 {all -> 0x0384, blocks: (B:434:0x030d, B:436:0x0311, B:438:0x034c, B:439:0x0370, B:440:0x0379, B:441:0x037a, B:442:0x0383), top: B:634:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0483 A[Catch: Exception -> 0x050b, TRY_LEAVE, TryCatch #1 {Exception -> 0x050b, blocks: (B:484:0x044f, B:486:0x0469, B:493:0x0477, B:499:0x0483), top: B:635:0x044f }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x044f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v47, types: [java.lang.Object[], java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(int r44, com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout r45, xd2.m r46, boolean r47, boolean r48) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.FinderLiveViewCallback.w(int, com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout, xd2.m, boolean, boolean):void");
    }

    public /* synthetic */ FinderLiveViewCallback(RefreshLoadMoreLayout refreshLoadMoreLayout, View view, MMActivity mMActivity, Fragment fragment, t1 t1Var, boolean z16, boolean z17, int i16, i iVar) {
        this(refreshLoadMoreLayout, view, mMActivity, fragment, t1Var, z16, (i16 & 64) != 0 ? false : z17);
    }
}
