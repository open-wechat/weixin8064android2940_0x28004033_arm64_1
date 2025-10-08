package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.z;
import b32.s1;
import bv4.m;
import bv4.n0;
import c75.r;
import c75.s;
import c75.s0;
import c75.x;
import c75.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.hl;
import com.tencent.mm.plugin.finder.convert.jl;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.live.loader.FinderLivePurchaseContentListLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import f12.a1;
import fk2.f3;
import fk2.p5;
import gj2.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lf0.g;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.j0;
import pp2.f5;
import pp2.qa;
import s65.m0;
import s65.o3;
import s65.q1;
import s65.q3;
import sf2.e2;
import sf2.j5;
import sf2.o2;
import tw4.u7;
import v52.p3;
import wk5.i0;
import wq4.jp1;
import y42.l0;
import y42.t2;
import yc2.h0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLivePurchaseListContract;", "", "<init>", "()V", "PurchaseListPresenter", "PurchaseListViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLivePurchaseListContract {

    /* renamed from: a */
    public static final FinderLivePurchaseListContract f115814a = new FinderLivePurchaseListContract();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLivePurchaseListContract$PurchaseListPresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLivePurchaseListContract$PurchaseListViewCallback;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class PurchaseListPresenter implements a {

        /* renamed from: d */
        public final BaseFeedLoader f115815d;

        /* renamed from: e */
        public PurchaseListViewCallback f115816e;

        /* renamed from: f */
        public WxRecyclerAdapter f115817f;

        /* renamed from: g */
        public int f115818g;

        public PurchaseListPresenter(BaseFeedLoader loader) {
            o.g(loader, "loader");
            this.f115815d = loader;
            this.f115818g = 1;
        }

        public static final void c(PurchaseListPresenter purchaseListPresenter) {
            if (purchaseListPresenter.e().v() == 0 && purchaseListPresenter.f115815d.getDataListJustForAdapter().size() == 0) {
                PurchaseListViewCallback purchaseListViewCallbackF = purchaseListPresenter.f();
                purchaseListViewCallbackF.a(false);
                purchaseListViewCallbackF.f115836g.setVisibility(0);
            }
        }

        public final WxRecyclerAdapter e() {
            WxRecyclerAdapter wxRecyclerAdapter = this.f115817f;
            if (wxRecyclerAdapter != null) {
                return wxRecyclerAdapter;
            }
            o.o("adapter");
            throw null;
        }

        public final PurchaseListViewCallback f() {
            PurchaseListViewCallback purchaseListViewCallback = this.f115816e;
            if (purchaseListViewCallback != null) {
                return purchaseListViewCallback;
            }
            o.o("viewCallback");
            throw null;
        }

        public void i(final PurchaseListViewCallback callback) {
            o.g(callback, "callback");
            this.f115816e = callback;
            s sVar = new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return type == e2.class.hashCode() ? new hl() : type == o2.class.hashCode() ? new jl() : new jl();
                }
            };
            BaseFeedLoader baseFeedLoader = this.f115815d;
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, baseFeedLoader.getDataListJustForAdapter(), false);
            wxRecyclerAdapter.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$2$1
                @Override // c75.x
                public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
                    FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter;
                    String strO0;
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view, "view");
                    o.g(holder, "holder");
                    FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter2 = this.f115823d;
                    DataBuffer<T> dataListJustForAdapter = purchaseListPresenter2.f115815d.getDataListJustForAdapter();
                    if (i16 >= 0 && i16 < dataListJustForAdapter.size()) {
                        j5 j5Var = (j5) dataListJustForAdapter.get(i16);
                        boolean z16 = j5Var instanceof e2;
                        Context context = holder.f20431e;
                        if (z16) {
                            Object obj = dataListJustForAdapter.get(i16);
                            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderLiveEcSourceData");
                            e2 e2Var = (e2) obj;
                            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) e2Var.f355327d.getCustom(3);
                            if (finderJumpInfo != null) {
                                if (finderJumpInfo.getJumpinfo_type() == 0) {
                                    finderJumpInfo.setJumpinfo_type(1);
                                }
                                t2 t2Var = t2.f429717a;
                                o.f(context, "getContext(...)");
                                t2.g(t2Var, context, new l0(finderJumpInfo), 0, null, 12, null);
                            }
                            g gVar = new g();
                            gVar.h("tabtype", "\u76f4\u64ad\u56de\u653e");
                            m mVarC = n0.c(f3.class);
                            o.f(mVarC, "getService(...)");
                            o.f(context, "getContext(...)");
                            String string = gVar.toString();
                            o.f(string, "toString(...)");
                            f3.Mc((f3) mVarC, context, 16L, 1L, false, 0, 0, i0.r(string, ",", ";", false), 56, null);
                            FinderLivePurchaseListContract.a(FinderLivePurchaseListContract.f115814a, context, "course", true, i16 + 1, Long.valueOf(e2Var.f355327d.getLong(11)), null, 32, null);
                            return;
                        }
                        if (j5Var instanceof o2) {
                            Object obj2 = dataListJustForAdapter.get(i16);
                            o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderLiveReplayFeed");
                            o2 o2Var = (o2) obj2;
                            boolean zX1 = o2Var.X1();
                            FinderObject finderObject = o2Var.f355502n;
                            if (!zX1) {
                                jp1 liveInfo = finderObject.getLiveInfo();
                                String string2 = liveInfo != null ? liveInfo.getString(49) : null;
                                if (string2 == null || string2.length() == 0) {
                                    u7.g(context, context.getResources().getString(R.string.e_f));
                                    return;
                                } else {
                                    u7.g(context, string2);
                                    return;
                                }
                            }
                            g gVar2 = new g();
                            s1 contact = o2Var.getContact();
                            if (contact != null) {
                                purchaseListPresenter = purchaseListPresenter2;
                                strO0 = contact.O0();
                            } else {
                                purchaseListPresenter = purchaseListPresenter2;
                                strO0 = null;
                            }
                            gVar2.h("finderusername", strO0);
                            gVar2.h("tabtype", "\u76f4\u64ad\u56de\u653e");
                            m mVarC2 = n0.c(f3.class);
                            o.f(mVarC2, "getService(...)");
                            f3 f3Var = (f3) mVarC2;
                            o.f(context, "getContext(...)");
                            String string3 = gVar2.toString();
                            o.f(string3, "toString(...)");
                            f3.Mc(f3Var, context, 16L, 1L, false, 0, 0, i0.r(string3, ",", ";", false), 56, null);
                            FinderLivePurchaseListContract finderLivePurchaseListContract = FinderLivePurchaseListContract.f115814a;
                            int i17 = i16 + 1;
                            jp1 liveInfo2 = finderObject.getLiveInfo();
                            FinderLivePurchaseListContract.a(finderLivePurchaseListContract, context, "live", true, i17, null, liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null, 16, null);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("object_id", v.t(finderObject.getId()));
                            jSONObject.put("page_type", "pay");
                            jSONObject.put("object_type", o2Var.U1() ? 1 : 2);
                            qa qaVar = (qa) n0.c(qa.class);
                            yc2.f3[] f3VarArr = yc2.f3.f433863d;
                            String string4 = jSONObject.toString();
                            o.f(string4, "toString(...)");
                            ((h0) qaVar).sd("watch_live_record", string4);
                            List listG = j0.G(dataListJustForAdapter, o2.class);
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((ArrayList) listG).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                o2 o2Var2 = (o2) next;
                                if (o2Var2.X1() && o2Var2.Q1() == o2Var.Q1()) {
                                    arrayList.add(next);
                                }
                            }
                            int iIndexOf = arrayList.indexOf(o2Var);
                            if (iIndexOf < 0) {
                                iIndexOf = 0;
                            }
                            Intent intent = new Intent();
                            FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter3 = purchaseListPresenter;
                            intent.putExtra("KEY_PARAMS_KEY_VALUE", o2.f355499p.a(arrayList, purchaseListPresenter3.f115815d.getLastBuffer(), purchaseListPresenter3.f115818g, iIndexOf).toByteArray());
                            intent.putExtra("KEY_PARAMS_SOURCE_TYPE", 1);
                            ((w6) ((f5) n0.c(f5.class))).getClass();
                            p3.f378610a.b(intent, "pay", 0);
                            ((a1) ((dz0.qa) n0.c(dz0.qa.class))).Na(purchaseListPresenter3.f().f115830a, intent, true);
                        }
                    }
                }
            };
            wxRecyclerAdapter.f20415n = new y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$2$2
                /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
                /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
                @Override // c75.y
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public boolean e(androidx.recyclerview.widget.c2 r5, final android.view.View r6, final int r7, androidx.recyclerview.widget.h3 r8) throws android.content.res.Resources.NotFoundException {
                    /*
                        r4 = this;
                        c75.s0 r8 = (c75.s0) r8
                        java.lang.String r0 = "adapter"
                        kotlin.jvm.internal.o.g(r5, r0)
                        java.lang.String r5 = "view"
                        kotlin.jvm.internal.o.g(r6, r5)
                        java.lang.String r5 = "holder"
                        kotlin.jvm.internal.o.g(r8, r5)
                        com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter r5 = r4.f115824d
                        com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r8 = r5.f115815d
                        com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r8 = r8.getDataListJustForAdapter()
                        java.lang.Object r8 = ph5.n0.Y(r8, r7)
                        sf2.j5 r8 = (sf2.j5) r8
                        r0 = 0
                        if (r8 == 0) goto L81
                        boolean r1 = r8 instanceof sf2.o2
                        r2 = 0
                        if (r1 == 0) goto L2b
                        r1 = r8
                        sf2.o2 r1 = (sf2.o2) r1
                        goto L2c
                    L2b:
                        r1 = r2
                    L2c:
                        r3 = 1
                        if (r1 == 0) goto L3a
                        int r1 = r1.f355503o
                        if (r1 != r3) goto L35
                        r1 = r3
                        goto L36
                    L35:
                        r1 = r0
                    L36:
                        if (r1 != r3) goto L3a
                        r1 = r3
                        goto L3b
                    L3a:
                        r1 = r0
                    L3b:
                        if (r1 != 0) goto L54
                        boolean r1 = r8 instanceof sf2.e2
                        if (r1 == 0) goto L44
                        r2 = r8
                        sf2.e2 r2 = (sf2.e2) r2
                    L44:
                        if (r2 == 0) goto L51
                        int r8 = r2.f355328e
                        if (r8 != r3) goto L4c
                        r8 = r3
                        goto L4d
                    L4c:
                        r8 = r0
                    L4d:
                        if (r8 != r3) goto L51
                        r8 = r3
                        goto L52
                    L51:
                        r8 = r0
                    L52:
                        if (r8 == 0) goto L81
                    L54:
                        o55.r r8 = new o55.r
                        android.content.Context r1 = r6.getContext()
                        r8.<init>(r1, r6)
                        r8.C = r3
                        com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$showLongClickMenu$1 r1 = new com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$showLongClickMenu$1
                        r1.<init>()
                        r8.f316751y = r1
                        com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$showLongClickMenu$2 r1 = new com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$showLongClickMenu$2
                        r1.<init>()
                        r8.f316750x = r1
                        r5 = 2
                        int[] r7 = new int[r5]
                        r6.getLocationInWindow(r7)
                        r0 = r7[r0]
                        r7 = r7[r3]
                        int r6 = r6.getWidth()
                        int r0 = r0 + r6
                        int r0 = r0 / r5
                        r8.n(r0, r7)
                        r0 = r3
                    L81:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$2$2.e(androidx.recyclerview.widget.c2, android.view.View, int, androidx.recyclerview.widget.h3):boolean");
                }
            };
            this.f115817f = wxRecyclerAdapter;
            WxRecyclerView wxRecyclerView = callback.f115834e;
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getRootView().getContext()));
            wxRecyclerView.setAdapter(callback.f115831b.e());
            wxRecyclerView.N(new m2() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$1$1
                @Override // androidx.recyclerview.widget.m2
                public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
                    o.g(outRect, "outRect");
                    o.g(view, "view");
                    o.g(parent, "parent");
                    o.g(state, "state");
                    outRect.left = 0;
                    outRect.right = 0;
                    outRect.top = 0;
                    outRect.bottom = callback.f115830a.getResources().getDimensionPixelOffset(R.dimen.cn);
                }
            });
            s65.a1.h(wxRecyclerView, new s65.n0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$1$2
                @Override // s65.n0
                public void onViewExposed(View view, long j16, long j17, boolean z16) {
                    o.g(view, "view");
                }
            });
            s65.a1.g(wxRecyclerView, new m0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$1$3

                /* renamed from: a, reason: collision with root package name */
                public final HashSet f115839a = new HashSet();

                /* renamed from: b, reason: collision with root package name */
                public final HashSet f115840b = new HashSet();

                @Override // s65.m0
                public boolean d() {
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:44:0x01b9  */
                @Override // s65.m0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void e(android.view.View r35, java.util.List r36) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 451
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$1$3.e(android.view.View, java.util.List):void");
                }
            });
            callback.f115833d.setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$2
                @Override // s65.o3
                public void b(int i16) {
                    BaseFeedLoader.requestLoadMore$default(callback.f115831b.f115815d, false, 1, null);
                }

                @Override // s65.o3
                public void c(q3 reason) {
                    o.g(reason, "reason");
                    callback.a(false);
                }

                @Override // s65.o3
                public void d(int i16, l75.a aVar, boolean z16) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = callback;
                    purchaseListViewCallback.f115831b.f115815d.requestRefresh();
                    ((d2) ((pa) n0.c(pa.class))).getClass();
                    purchaseListViewCallback.f115834e.setItemAnimator(new pn2.l0());
                }

                @Override // s65.o3
                public void e(q3 reason) {
                    o.g(reason, "reason");
                    final FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = callback;
                    RefreshLoadMoreLayout refreshLoadMoreLayout = purchaseListViewCallback.f115833d;
                    o.f(refreshLoadMoreLayout, "<get-rfLayout>(...)");
                    RefreshLoadMoreLayout.u(refreshLoadMoreLayout, null, 1, null);
                    purchaseListViewCallback.f115834e.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$2$onRefreshEnd$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            purchaseListViewCallback.f115834e.setItemAnimator(new z());
                        }
                    }, 1000L);
                    purchaseListViewCallback.a(false);
                }
            });
            callback.a(true);
            callback.f115832c.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$initView$3
                @Override // java.lang.Runnable
                public final void run() {
                    callback.f115831b.f115815d.requestRefresh();
                }
            }, 300L);
            o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.loader.FinderLivePurchaseContentListLoader");
            ((FinderLivePurchaseContentListLoader) baseFeedLoader).f105812e = new FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$3(this);
            Dispatcher.register$default(baseFeedLoader, f().f115837h, false, 2, null);
        }

        @Override // gj2.a
        public void onDetach() {
            this.f115815d.unregister(f().f115837h);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLivePurchaseListContract$PurchaseListViewCallback;", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class PurchaseListViewCallback {

        /* renamed from: a */
        public final MMActivity f115830a;

        /* renamed from: b */
        public final PurchaseListPresenter f115831b;

        /* renamed from: c */
        public final View f115832c;

        /* renamed from: d */
        public final RefreshLoadMoreLayout f115833d;

        /* renamed from: e */
        public final WxRecyclerView f115834e;

        /* renamed from: f */
        public final ProgressBar f115835f;

        /* renamed from: g */
        public final TextView f115836g;

        /* renamed from: h */
        public final q1 f115837h;

        public PurchaseListViewCallback(MMActivity activity, PurchaseListPresenter presenter, View rootView) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            o.g(rootView, "rootView");
            this.f115830a = activity;
            this.f115831b = presenter;
            this.f115832c = rootView;
            this.f115833d = (RefreshLoadMoreLayout) rootView.findViewById(R.id.fjn);
            this.f115834e = (WxRecyclerView) rootView.findViewById(R.id.fjm);
            this.f115835f = (ProgressBar) rootView.findViewById(R.id.ld1);
            this.f115836g = (TextView) rootView.findViewById(R.id.dft);
            this.f115837h = new q1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract$PurchaseListViewCallback$proxyRLayout$1
                @Override // s65.m1
                public void onChanged() {
                    this.f115844d.f115833d.onChanged();
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = this.f115844d;
                    purchaseListViewCallback.f115833d.onItemRangeChanged(i16 + purchaseListViewCallback.f115831b.e().X(), i17);
                }

                @Override // s65.m1
                public void onItemRangeInserted(int i16, int i17) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = this.f115844d;
                    purchaseListViewCallback.f115833d.onItemRangeInserted(i16 + purchaseListViewCallback.f115831b.e().X(), i17);
                }

                @Override // s65.m1
                public void onItemRangeMoved(int i16, int i17, int i18) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = this.f115844d;
                    purchaseListViewCallback.f115833d.onItemRangeMoved(i16 + purchaseListViewCallback.f115831b.e().X(), i17 + purchaseListViewCallback.f115831b.e().X(), i18);
                }

                @Override // s65.m1
                public void onItemRangeRemoved(int i16, int i17) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = this.f115844d;
                    purchaseListViewCallback.f115833d.onItemRangeRemoved(i16 + purchaseListViewCallback.f115831b.e().X(), i17);
                }

                @Override // s65.p1
                public void onPreFinishLoadMore(q3 reason) {
                    o.g(reason, "reason");
                    RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115844d.f115833d;
                    refreshLoadMoreLayout.getClass();
                    refreshLoadMoreLayout.O(reason);
                }

                @Override // s65.p1
                public void onPreFinishLoadMoreSmooth(q3 reason) {
                    o.g(reason, "reason");
                    this.f115844d.f115833d.onPreFinishLoadMoreSmooth(reason);
                }

                @Override // s65.p1
                public void onPreFinishRefresh(q3 reason) {
                    o.g(reason, "reason");
                    this.f115844d.f115833d.onPreFinishRefresh(reason);
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17, Object obj) {
                    FinderLivePurchaseListContract.PurchaseListViewCallback purchaseListViewCallback = this.f115844d;
                    purchaseListViewCallback.f115833d.onItemRangeChanged(i16 + purchaseListViewCallback.f115831b.e().X(), i17, obj);
                }
            };
        }

        public final void a(boolean z16) {
            this.f115835f.setVisibility(z16 ? 0 : 8);
        }
    }

    private FinderLivePurchaseListContract() {
    }

    public static void a(FinderLivePurchaseListContract finderLivePurchaseListContract, Context context, String itemType, boolean z16, int i16, Long l16, Long l17, int i17, Object obj) throws JSONException {
        if ((i17 & 16) != 0) {
            l16 = -1L;
        }
        if ((i17 & 32) != 0) {
            l17 = -1L;
        }
        finderLivePurchaseListContract.getClass();
        o.g(context, "context");
        o.g(itemType, "itemType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("card_type", itemType);
        if (o.b(itemType, "course")) {
            jSONObject.put("product_id", l16);
        } else if (o.b(itemType, "live")) {
            jSONObject.put("live_id", l17);
        }
        jSONObject.put(TPReportKeys.Common.COMMON_SEQ, i16);
        p5 p5Var = p5.f230556a;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p5Var.d(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), "paid_content_card", z16, jSONObject);
    }
}
