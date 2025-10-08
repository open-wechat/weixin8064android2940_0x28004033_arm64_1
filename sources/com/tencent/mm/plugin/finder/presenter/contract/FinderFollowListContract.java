package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import b32.d;
import b32.s1;
import bv4.m;
import bv4.n0;
import c75.s;
import c75.s0;
import c75.x;
import c75.y;
import cl2.p;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.vj;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import e65.u;
import fk2.f3;
import g32.i5;
import gj2.a;
import gj2.c;
import iw1.d0;
import j42.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import jm2.g0;
import k12.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import o55.r;
import oh5.l;
import oh5.n;
import ph5.c1;
import pp2.ia;
import pp2.qa;
import rg0.j1;
import s65.l1;
import s65.o3;
import s65.q3;
import sf2.t1;
import sf2.x1;
import tw4.t4;
import w90.e;
import wq4.al2;
import wq4.ir0;
import wq4.jr0;
import wq4.mj;
import wq4.nr0;
import xt.q;
import yc2.h0;
import yc2.u1;
import yc2.w;
import yt.v2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract;", "", "<init>", "()V", "FollowListPresent", "FollowListViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowListContract {

    /* renamed from: a */
    public static final FinderFollowListContract f115685a = new FinderFollowListContract();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListPresent;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class FollowListPresent implements a, u0 {

        /* renamed from: e */
        public FollowListViewCallback f115687e;

        /* renamed from: f */
        public g f115688f;

        /* renamed from: m */
        public boolean f115692m;

        /* renamed from: d */
        public final String f115686d = "Finder.FinderFollowListContract.FollowListPresent." + hashCode();

        /* renamed from: g */
        public final ArrayList f115689g = new ArrayList();

        /* renamed from: h */
        public final p f115690h = new p("followList.fp");

        /* renamed from: i */
        public boolean f115691i = true;

        /* renamed from: n */
        public long f115693n = SystemClock.uptimeMillis();

        public final void c(boolean z16) {
            this.f115693n = SystemClock.uptimeMillis();
            this.f115692m = z16;
            j1.d().g(new i5(this.f115688f));
        }

        @Override // gj2.a
        public void onDetach() {
            j1.d().s(713, this);
            j1.d().s(3867, this);
            FollowListViewCallback followListViewCallback = this.f115687e;
            if (followListViewCallback == null) {
                o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = followListViewCallback.f115711o;
            if (recyclerView != null) {
                recyclerView.U0(followListViewCallback.f115715s);
            } else {
                o.o("recyclerView");
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:137:0x0102  */
        @Override // com.tencent.mm.modelbase.u0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSceneEnd(int r8, int r9, java.lang.String r10, final com.tencent.mm.modelbase.n1 r11) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 416
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract.FollowListPresent.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListPresent;", "Ls65/l1;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class FollowListViewCallback implements c, l1 {

        /* renamed from: d */
        public final MMActivity f115703d;

        /* renamed from: e */
        public final View f115704e;

        /* renamed from: f */
        public final FollowListPresent f115705f;

        /* renamed from: g */
        public final boolean f115706g;

        /* renamed from: h */
        public final String f115707h;

        /* renamed from: i */
        public final int f115708i;

        /* renamed from: m */
        public TextView f115709m;

        /* renamed from: n */
        public r f115710n;

        /* renamed from: o */
        public RecyclerView f115711o;

        /* renamed from: p */
        public RefreshLoadMoreLayout f115712p;

        /* renamed from: q */
        public MMProcessBar f115713q;

        /* renamed from: r */
        public WxRecyclerAdapter f115714r;

        /* renamed from: s */
        public final FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1 f115715s;

        /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1] */
        public FollowListViewCallback(MMActivity activity, View contentView, FollowListPresent presenter, boolean z16) {
            o.g(activity, "activity");
            o.g(contentView, "contentView");
            o.g(presenter, "presenter");
            this.f115703d = activity;
            this.f115704e = contentView;
            this.f115705f = presenter;
            this.f115706g = z16;
            this.f115707h = "Finder.FinderFollowListContract.FollowListViewCallback." + hashCode();
            this.f115708i = 1001;
            this.f115715s = new t2() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1
                @Override // androidx.recyclerview.widget.t2
                public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(recyclerView);
                    arrayList.add(Integer.valueOf(i16));
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                }

                @Override // androidx.recyclerview.widget.t2
                public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(recyclerView);
                    arrayList.add(Integer.valueOf(i16));
                    arrayList.add(Integer.valueOf(i17));
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
                    o.g(recyclerView, "recyclerView");
                    m mVarC = n0.c(qa.class);
                    o.f(mVarC, "getService(...)");
                    qa.K3((qa) mVarC, recyclerView, u1.f434585e, "12", w.f434642d, 0, 0L, 0, 112, null);
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$mHellScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                }
            };
        }

        @Override // s65.l1
        public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f115707h, "[onOverStart] dy=" + i17, null);
            MMProcessBar mMProcessBar = this.f115713q;
            if (mMProcessBar != null) {
                mMProcessBar.b(i17 / ((int) a3.f181960a.getResources().getDimension(R.dimen.cj)));
                return false;
            }
            o.o("rlProcessBar");
            throw null;
        }

        public final void b() throws Resources.NotFoundException {
            View view = this.f115704e;
            View viewFindViewById = view.findViewById(R.id.m6e);
            o.f(viewFindViewById, "findViewById(...)");
            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
            this.f115712p = refreshLoadMoreLayout;
            refreshLoadMoreLayout.setLimitTopRequest(((int) a3.f181960a.getResources().getDimension(R.dimen.zi)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.bu)));
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115712p;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.dj)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.zi)));
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115712p;
            if (refreshLoadMoreLayout3 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setDamping(1.85f);
            View viewFindViewById2 = view.findViewById(R.id.m6l);
            o.f(viewFindViewById2, "findViewById(...)");
            this.f115713q = (MMProcessBar) viewFindViewById2;
            RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f115712p;
            if (refreshLoadMoreLayout4 == null) {
                o.o("rlLayout");
                throw null;
            }
            RecyclerView recyclerView = refreshLoadMoreLayout4.getRecyclerView();
            this.f115711o = recyclerView;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            MMActivity mMActivity = this.f115703d;
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            s sVar = new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type == t1.class.getName().hashCode()) {
                        return new vj();
                    }
                    k.a(this.this$0.f115707h, type);
                    return new l2();
                }
            };
            FollowListPresent followListPresent = this.f115705f;
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, followListPresent.f115689g, true);
            this.f115714r = wxRecyclerAdapter;
            RecyclerView recyclerView2 = this.f115711o;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView2.setAdapter(wxRecyclerAdapter);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f115714r;
            o.d(wxRecyclerAdapter2);
            wxRecyclerAdapter2.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$2
                @Override // c75.x
                public void y1(c2 adapter, View view2, int i16, h3 h3Var) {
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view2, "view");
                    o.g(holder, "holder");
                    FinderFollowListContract.FollowListViewCallback followListViewCallback = this.f115716d;
                    ArrayList arrayList = followListViewCallback.f115705f.f115689g;
                    if (i16 < 0 || i16 >= arrayList.size()) {
                        m2.e(followListViewCallback.f115707h, "[-] position out of bound, position:%s, length:%s", Integer.valueOf(i16), Integer.valueOf(arrayList.size()));
                        return;
                    }
                    if (((t1) arrayList.get(i16)).f355602d.field_liveStatus == 1) {
                        ((h0) ((qa) n0.c(qa.class))).lb(null, ((t1) arrayList.get(i16)).f355602d.O0(), i16, u1.f434588h, "12");
                    }
                    FinderFollowListContract finderFollowListContract = FinderFollowListContract.f115685a;
                    s1 s1Var = ((t1) arrayList.get(i16)).f355602d;
                    boolean z16 = followListViewCallback.f115706g;
                    MMActivity context = followListViewCallback.f115703d;
                    finderFollowListContract.a(context, s1Var, z16);
                    o.g(context, "context");
                    jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
                    if (jzVar != null) {
                        ((f3) n0.c(f3.class)).ya(6, 0L, jzVar.J3(), 1, ((t1) arrayList.get(i16)).f355602d.O0());
                    }
                }
            };
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f115714r;
            o.d(wxRecyclerAdapter3);
            wxRecyclerAdapter3.f20415n = new y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$3
                @Override // c75.y
                public boolean e(c2 adapter, View view2, int i16, h3 h3Var) throws Resources.NotFoundException {
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view2, "view");
                    o.g(holder, "holder");
                    final FinderFollowListContract.FollowListViewCallback followListViewCallback = this.f115717d;
                    ArrayList arrayList = followListViewCallback.f115705f.f115689g;
                    if (b.f285577e.h(((t1) arrayList.get(i16)).f355602d.O0())) {
                        return true;
                    }
                    Object obj = arrayList.get(i16);
                    o.f(obj, "get(...)");
                    final t1 t1Var = (t1) obj;
                    r rVar = followListViewCallback.f115710n;
                    if (rVar == null) {
                        o.o("popupMenu");
                        throw null;
                    }
                    rVar.a();
                    r rVar2 = followListViewCallback.f115710n;
                    if (rVar2 == null) {
                        o.o("popupMenu");
                        throw null;
                    }
                    View.OnCreateContextMenuListener onCreateContextMenuListener = new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$showPopupMenu$1
                        @Override // android.view.View.OnCreateContextMenuListener
                        public final void onCreateContextMenu(ContextMenu contextMenu, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                            FinderFollowListContract.FollowListViewCallback followListViewCallback2 = followListViewCallback;
                            contextMenu.add(0, followListViewCallback2.f115708i, 0, followListViewCallback2.f115703d.getString(R.string.f92));
                        }
                    };
                    final s1 s1Var = t1Var.f355602d;
                    rVar2.h(view2, onCreateContextMenuListener, new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$showPopupMenu$2
                        @Override // tw4.t4
                        public final void onMMMenuItemSelected(MenuItem menuItem, int i17) throws Resources.NotFoundException {
                            LinkedList list;
                            Object next;
                            nr0 nr0Var;
                            LinkedList list2;
                            mj mjVar;
                            int itemId = menuItem.getItemId();
                            FinderFollowListContract.FollowListViewCallback followListViewCallback2 = followListViewCallback;
                            if (itemId == followListViewCallback2.f115708i) {
                                s1 s1Var2 = s1Var;
                                int i18 = s1Var2.B2 & 4;
                                MMActivity activity = followListViewCallback2.f115703d;
                                t1 t1Var2 = t1Var;
                                if (i18 > 0) {
                                    v2 v2Var = (v2) n0.c(v2.class);
                                    mj mjVarA = d.a(s1Var2, false);
                                    String string = mjVarA != null ? mjVarA.getString(0) : null;
                                    ((q) v2Var).getClass();
                                    vj.o oVarB = bu0.z.b(string);
                                    yt.m2 m2Var = (yt.m2) n0.c(yt.m2.class);
                                    d3 d3Var = new d3();
                                    jr0 jr0Var = s1Var2.field_bindInfoList;
                                    if (jr0Var != null && (list = jr0Var.getList(0)) != null) {
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            } else {
                                                next = it.next();
                                                if (((ir0) next).getInteger(0) == 1) {
                                                    break;
                                                }
                                            }
                                        }
                                        ir0 ir0Var = (ir0) next;
                                        if (ir0Var != null && (nr0Var = (nr0) ir0Var.getCustom(1)) != null && (list2 = nr0Var.getList(0)) != null && (mjVar = (mj) ph5.n0.X(list2)) != null) {
                                            d3Var.U1(mjVar.getString(1));
                                            x90.x xVar = (x90.x) n0.c(x90.x.class);
                                            Context context = a3.f181960a;
                                            String string2 = mjVar.getString(1);
                                            ((e) xVar).getClass();
                                            d3Var.C2 = a0.i(context, string2);
                                            d3Var.c2(mjVar.getString(0));
                                        }
                                    }
                                    ((xt.e) m2Var).aa(oVarB, activity, d3Var, false);
                                    followListViewCallback2.f115705f.f115689g.remove(t1Var2);
                                    followListViewCallback2.j(false, -1, -1);
                                    r2 r2VarD = j1.u().d();
                                    y2 y2Var = y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC;
                                    int iR = r2VarD.r(y2Var, 0);
                                    m2.j(followListViewCallback2.f115707h, "oldFollowCnt %d", Integer.valueOf(iR));
                                    if (iR > 0) {
                                        j1.u().d().x(y2Var, Integer.valueOf(iR - 1));
                                    }
                                    followListViewCallback2.l();
                                } else {
                                    o.g(activity, "activity");
                                    al2 al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
                                    al2VarJ3.set(7, 12);
                                    x1 x1Var = x1.f355650a;
                                    String strO0 = s1Var2.O0();
                                    t1Var2.getClass();
                                    x1.c(x1Var, al2VarJ3, strO0, 2, 0L, false, 0, null, null, 0L, e0.CTRL_INDEX, null);
                                }
                                v vVar = (v) n0.c(v.class);
                                l[] lVarArr = new l[4];
                                fz fzVar = jz.f126821y1;
                                jz jzVarF = fzVar.f(activity);
                                lVarArr[0] = new l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
                                jz jzVarF2 = fzVar.f(activity);
                                lVarArr[1] = new l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
                                jz jzVarF3 = fzVar.f(activity);
                                lVarArr[2] = new l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
                                jz jzVarF4 = fzVar.f(activity);
                                lVarArr[3] = new l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
                                ((kq1.a) vVar).hc("un_follow_click", null, c1.j(lVarArr), 24617);
                                ((jm2.v) ((g0) n0.c(g0.class))).da(1, s1Var2.O0(), true);
                                if (followListViewCallback2.f115706g) {
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20911, 3, s1Var2.O0(), s1Var2.G0());
                                }
                            }
                        }
                    }, TouchableLayout.f200170d, TouchableLayout.f200171e);
                    return true;
                }
            };
            RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.f115712p;
            if (refreshLoadMoreLayout5 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout5.setOverCallback(this);
            RefreshLoadMoreLayout refreshLoadMoreLayout6 = this.f115712p;
            if (refreshLoadMoreLayout6 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout6.setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$4
                @Override // s65.o3
                public void b(int i16) {
                    this.f115718a.f115705f.c(true);
                }

                @Override // s65.o3
                public void c(q3 reason) {
                    o.g(reason, "reason");
                    this.f115718a.g();
                }

                @Override // s65.o3
                public void d(int i16, l75.a aVar, boolean z16) {
                    FinderFollowListContract.FollowListPresent followListPresent2 = this.f115718a.f115705f;
                    followListPresent2.f115688f = null;
                    followListPresent2.c(false);
                }

                @Override // s65.o3
                public void e(q3 reason) {
                    View viewFindViewById3;
                    TextView textView;
                    o.g(reason, "reason");
                    boolean z16 = reason.f352593f;
                    FinderFollowListContract.FollowListViewCallback followListViewCallback = this.f115718a;
                    if (z16) {
                        RefreshLoadMoreLayout refreshLoadMoreLayout7 = followListViewCallback.f115712p;
                        if (refreshLoadMoreLayout7 == null) {
                            o.o("rlLayout");
                            throw null;
                        }
                        if (!refreshLoadMoreLayout7.isHasBottomMore) {
                            if (refreshLoadMoreLayout7 == null) {
                                o.o("rlLayout");
                                throw null;
                            }
                            refreshLoadMoreLayout7.setHasBottomMore(true);
                            RefreshLoadMoreLayout refreshLoadMoreLayout8 = followListViewCallback.f115712p;
                            if (refreshLoadMoreLayout8 == null) {
                                o.o("rlLayout");
                                throw null;
                            }
                            View f200111x = refreshLoadMoreLayout8.getF200111x();
                            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                                textView.setVisibility(0);
                            }
                            RefreshLoadMoreLayout refreshLoadMoreLayout9 = followListViewCallback.f115712p;
                            if (refreshLoadMoreLayout9 == null) {
                                o.o("rlLayout");
                                throw null;
                            }
                            View f200111x2 = refreshLoadMoreLayout9.getF200111x();
                            if (f200111x2 != null && (viewFindViewById3 = f200111x2.findViewById(R.id.ilg)) != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(8);
                                Collections.reverse(arrayList);
                                ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }
                    RefreshLoadMoreLayout refreshLoadMoreLayout10 = followListViewCallback.f115712p;
                    if (refreshLoadMoreLayout10 == null) {
                        o.o("rlLayout");
                        throw null;
                    }
                    RefreshLoadMoreLayout.u(refreshLoadMoreLayout10, null, 1, null);
                    m mVarC = n0.c(qa.class);
                    o.f(mVarC, "getService(...)");
                    qa.K3((qa) mVarC, null, u1.f434585e, "12", w.f434645g, 0, 0L, 0, 112, null);
                }
            });
            View viewFindViewById3 = view.findViewById(R.id.dft);
            o.f(viewFindViewById3, "findViewById(...)");
            this.f115709m = (TextView) viewFindViewById3;
            l();
            this.f115710n = new r(mMActivity);
            mMActivity.setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$5
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem it) {
                    o.g(it, "it");
                    this.f115719d.f115703d.finish();
                    return true;
                }
            });
            followListPresent.getClass();
            Pattern pattern = ah0.v.f3296a;
            ah0.v.S(ah0.v.I(u.d(), new FinderFollowListContract$FollowListPresent$loadStart$1(followListPresent)), new FinderFollowListContract$FollowListPresent$loadStart$2(followListPresent));
            followListPresent.c(false);
            a20 a20Var = a20.f118939a;
            if ((((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_open_finder_search_watchlist_android, 1) == 1) && !((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
                mMActivity.addIconOptionMenu(0, R.raw.icons_outlined_search, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract$FollowListViewCallback$initView$6
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem it) {
                        o.g(it, "it");
                        k4 k4Var = k4.f118307a;
                        k4.f118309c = null;
                        Intent intent = new Intent();
                        intent.putExtra("request_type", 3);
                        intent.putExtra("need_history", false);
                        ((j0) n0.c(j0.class)).cb(this.f115720d.f115703d, null, intent);
                        return true;
                    }
                });
            }
            RecyclerView recyclerView3 = this.f115711o;
            if (recyclerView3 != null) {
                recyclerView3.f(this.f115715s);
            } else {
                o.o("recyclerView");
                throw null;
            }
        }

        @Override // s65.l1
        public void e(int i16) {
            m2.j(this.f115707h, "[onOverStop]", null);
            MMProcessBar mMProcessBar = this.f115713q;
            if (mMProcessBar != null) {
                mMProcessBar.d();
            } else {
                o.o("rlProcessBar");
                throw null;
            }
        }

        @Override // s65.l1
        public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f115707h, "[onOverEnd] dy=" + i17, null);
            return false;
        }

        public final void g() {
            TextView textView;
            int iR = j1.u().d().r(y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC, 0);
            if (this.f115705f.f115691i) {
                return;
            }
            a20 a20Var = a20.f118939a;
            if (!((Boolean) ((o32.g) ((n) a20.B6).getValue()).p()).booleanValue()) {
                RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115712p;
                if (refreshLoadMoreLayout != null) {
                    RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
                    return;
                } else {
                    o.o("rlLayout");
                    throw null;
                }
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115712p;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            View f200111x = refreshLoadMoreLayout2.getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(textView.getContext().getResources().getString(R.string.cxk, Integer.valueOf(iR)));
                textView.setVisibility(0);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115712p;
            if (refreshLoadMoreLayout3 == null) {
                o.o("rlLayout");
                throw null;
            }
            View f200111x2 = refreshLoadMoreLayout3.getF200111x();
            View viewFindViewById = f200111x2 != null ? f200111x2.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback", "refreshFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderFollowListContract$FollowListViewCallback", "refreshFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115703d;
        }

        public final void j(boolean z16, int i16, int i17) {
            if (i16 < 0 || i17 <= 0) {
                WxRecyclerAdapter wxRecyclerAdapter = this.f115714r;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
            } else {
                WxRecyclerAdapter wxRecyclerAdapter2 = this.f115714r;
                if (wxRecyclerAdapter2 != null) {
                    wxRecyclerAdapter2.notifyItemRangeInserted(i16, i17);
                }
            }
            if (!z16) {
                RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115712p;
                if (refreshLoadMoreLayout == null) {
                    o.o("rlLayout");
                    throw null;
                }
                refreshLoadMoreLayout.P(0);
                g();
                return;
            }
            q3 q3Var = new q3(0);
            q3Var.f352593f = this.f115705f.f115691i;
            q3Var.f352595h = i17;
            if (i17 > 0) {
                q3Var.f352594g = false;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115712p;
            if (refreshLoadMoreLayout2 != null) {
                refreshLoadMoreLayout2.onPreFinishLoadMoreSmooth(q3Var);
            } else {
                o.o("rlLayout");
                throw null;
            }
        }

        public final void l() throws Resources.NotFoundException {
            int iR = j1.u().d().r(y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC, 0);
            String string = getResources().getString(R.string.m8z, Integer.valueOf(iR));
            MMActivity mMActivity = this.f115703d;
            mMActivity.setMMTitle(string);
            if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
                mMActivity.setMMSubTitle(getResources().getString(R.string.f6s));
            }
            if (iR != 0) {
                TextView textView = this.f115709m;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                } else {
                    o.o("emptyTip");
                    throw null;
                }
            }
            TextView textView2 = this.f115709m;
            if (textView2 == null) {
                o.o("emptyTip");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.f115709m;
            if (textView3 != null) {
                textView3.setText(mMActivity.getString(R.string.cxi));
            } else {
                o.o("emptyTip");
                throw null;
            }
        }
    }

    private FinderFollowListContract() {
    }

    public final void a(MMActivity activity, s1 s1Var, boolean z16) {
        String string;
        o.g(activity, "activity");
        if (s1Var == null) {
            return;
        }
        int i16 = s1Var.B2 & 4;
        fz fzVar = jz.f126821y1;
        if (i16 <= 0) {
            Intent intent = new Intent();
            intent.putExtra("finder_username", s1Var.O0());
            intent.putExtra("from_teen_mode_setting_page", z16);
            intent.putExtra("KEY_FROM_TIMELINE", true);
            intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", d.a(s1Var, false) == null);
            fz.e(fzVar, activity, intent, 0L, null, 0, 1, false, 0, 192, null);
            ((j0) n0.c(j0.class)).pe(activity, intent);
            return;
        }
        Intent intent2 = new Intent();
        fz.e(fzVar, activity, intent2, 0L, null, 0, 0, false, 0, 252, null);
        mj mjVarA = d.a(s1Var, false);
        if (mjVarA == null || (string = mjVarA.getString(0)) == null) {
            string = "";
        }
        intent2.putExtra("Contact_User", string);
        intent2.putExtra("Contact_Scene", 213);
        intent2.putExtra("force_get_contact", true);
        intent2.putExtra("key_use_new_contact_profile", true);
        intent2.putExtra("biz_profile_tab_type", 1);
        oq4.l.j(activity, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
    }
}
