package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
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
import ap.i;
import bv4.m;
import bv4.n0;
import c75.s0;
import c75.x;
import c75.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.convert.k;
import com.tencent.mm.plugin.finder.convert.l;
import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.hd0;
import com.tencent.mm.plugin.finder.storage.id0;
import com.tencent.mm.plugin.finder.storage.r;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.plugin.finder.view.w;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gj2.a;
import gj2.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import oh5.d;
import ph5.d0;
import pn2.l0;
import s65.l1;
import s65.o3;
import s65.q3;
import sf2.i0;
import sf2.s;
import sf2.z;
import tw4.t4;
import tw4.u7;
import yy0.h;
import zo.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract;", "", "<init>", "()V", "BlockListPresenter", "BlockListViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderBlockListContract {

    /* renamed from: a, reason: collision with root package name */
    public static final String f115649a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f115650b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListPresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class BlockListPresenter implements a {

        /* renamed from: d, reason: collision with root package name */
        public final id0 f115651d;

        /* renamed from: e, reason: collision with root package name */
        public BlockListViewCallback f115652e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList f115653f;

        /* renamed from: g, reason: collision with root package name */
        public g f115654g;

        public BlockListPresenter(id0 config) {
            o.g(config, "config");
            this.f115651d = config;
            this.f115653f = new ArrayList();
        }

        public final void c() {
            id0 id0Var = this.f115651d;
            if ((id0Var instanceof r ? (r) id0Var : null) != null) {
                g gVar = this.f115654g;
                FinderBlockListContract$BlockListPresenter$doScene$1 finderBlockListContract$BlockListPresenter$doScene$1 = new FinderBlockListContract$BlockListPresenter$doScene$1(this);
                FinderBlockListContract$BlockListPresenter$doScene$2 finderBlockListContract$BlockListPresenter$doScene$2 = FinderBlockListContract$BlockListPresenter$doScene$2.f115656d;
                m mVarC = n0.c(i.class);
                o.f(mVarC, "getService(...)");
                new f(gVar, null).j().i(new ap.m(finderBlockListContract$BlockListPresenter$doScene$1, finderBlockListContract$BlockListPresenter$doScene$2));
            }
        }

        public final void e() {
            ArrayList arrayList = new ArrayList();
            LinkedList linkedListG = this.f115651d.g();
            if (linkedListG != null) {
                Iterator it = linkedListG.iterator();
                while (it.hasNext()) {
                    arrayList.add(new i0((FinderContact) it.next()));
                }
            }
            if (!arrayList.isEmpty()) {
                BlockListViewCallback blockListViewCallback = this.f115652e;
                if (blockListViewCallback != null) {
                    blockListViewCallback.g(arrayList, true);
                }
            } else {
                BlockListViewCallback blockListViewCallback2 = this.f115652e;
                if (blockListViewCallback2 != null) {
                    blockListViewCallback2.j();
                }
            }
            v.T(300L, new FinderBlockListContract$BlockListPresenter$initData$1(this));
        }

        @Override // gj2.a
        public void onDetach() {
            this.f115652e = null;
            id0 id0Var = this.f115651d;
            h hVarH = id0Var.h();
            if (hVarH != null) {
                hVarH.a();
            }
            ArrayList arrayList = this.f115653f;
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((i0) it.next()).f355403d);
            }
            LinkedList linkedList = new LinkedList(arrayList2);
            h hVarH2 = id0Var.h();
            if (hVarH2 != null) {
                hVarH2.c(linkedList);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListPresenter;", "Ls65/l1;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class BlockListViewCallback implements c, l1 {

        /* renamed from: d, reason: collision with root package name */
        public final BlockListPresenter f115658d;

        /* renamed from: e, reason: collision with root package name */
        public final MMActivity f115659e;

        /* renamed from: f, reason: collision with root package name */
        public final View f115660f;

        /* renamed from: g, reason: collision with root package name */
        public RecyclerView f115661g;

        /* renamed from: h, reason: collision with root package name */
        public RefreshLoadMoreLayout f115662h;

        /* renamed from: i, reason: collision with root package name */
        public s f115663i;

        /* renamed from: m, reason: collision with root package name */
        public WxRecyclerAdapter f115664m;

        public BlockListViewCallback(MMActivity activity, View rootView, BlockListPresenter presenter) {
            o.g(activity, "activity");
            o.g(rootView, "rootView");
            o.g(presenter, "presenter");
            this.f115658d = presenter;
            this.f115659e = activity;
            this.f115660f = rootView;
        }

        @Override // s65.l1
        public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(FinderBlockListContract.f115649a, "[onOverStart] dy=" + i17, null);
            return false;
        }

        public final void b() {
            View viewFindViewById = this.f115660f.findViewById(R.id.m6e);
            o.f(viewFindViewById, "findViewById(...)");
            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
            this.f115662h = refreshLoadMoreLayout;
            refreshLoadMoreLayout.setLimitTopRequest(((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f36474bu)));
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f115662h;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.f36539dj)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)));
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f115662h;
            if (refreshLoadMoreLayout3 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setDamping(1.85f);
            RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f115662h;
            if (refreshLoadMoreLayout4 == null) {
                o.o("rlLayout");
                throw null;
            }
            RecyclerView recyclerView = refreshLoadMoreLayout4.getRecyclerView();
            this.f115661g = recyclerView;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            MMActivity mMActivity = this.f115659e;
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.f115662h;
            if (refreshLoadMoreLayout5 == null) {
                o.o("rlLayout");
                throw null;
            }
            BlockListPresenter blockListPresenter = this.f115658d;
            refreshLoadMoreLayout5.setEnableLoadMore(blockListPresenter.f115651d.c());
            boolean z16 = true;
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type == -3) {
                        return new l();
                    }
                    if (type == -8) {
                        return new com.tencent.mm.plugin.finder.convert.m();
                    }
                    if (type == i0.class.getName().hashCode()) {
                        return new k();
                    }
                    o.d(null);
                    throw new d();
                }
            }, blockListPresenter.f115653f, true);
            this.f115664m = wxRecyclerAdapter;
            if (this.f115663i == null) {
                this.f115663i = new s();
            }
            s sVar = this.f115663i;
            o.d(sVar);
            c75.n0.O(wxRecyclerAdapter, sVar, false, 2, null);
            RecyclerView recyclerView2 = this.f115661g;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView2.post(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$2
                /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        r15 = this;
                        com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback r1 = r15.f115673d
                        com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r1.f115664m
                        r2 = 1
                        r3 = 0
                        if (r0 == 0) goto L15
                        sf2.s r4 = r1.f115663i
                        kotlin.jvm.internal.o.d(r4)
                        boolean r0 = r0.S(r4)
                        if (r0 != 0) goto L15
                        r0 = r2
                        goto L16
                    L15:
                        r0 = r3
                    L16:
                        if (r0 == 0) goto L1a
                        goto L98
                    L1a:
                        androidx.recyclerview.widget.RecyclerView r0 = r1.f115661g
                        r4 = 0
                        java.lang.String r5 = "recyclerView"
                        if (r0 == 0) goto L9d
                        androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
                        boolean r6 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
                        if (r6 == 0) goto L2e
                        androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
                        r14 = r0
                        goto L2f
                    L2e:
                        r14 = r4
                    L2f:
                        if (r14 == 0) goto L85
                        java.util.ArrayList r0 = new java.util.ArrayList
                        r0.<init>()
                        java.lang.ThreadLocal r6 = je0.c.f279565a
                        java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
                        r0.add(r6)
                        java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
                        r0.add(r6)
                        java.util.Collections.reverse(r0)
                        java.lang.Object[] r7 = r0.toArray()
                        java.lang.String r8 = "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback"
                        java.lang.String r9 = "hideSearchBar"
                        java.lang.String r10 = "(JZ)V"
                        java.lang.String r11 = "Undefined"
                        java.lang.String r12 = "scrollToPositionWithOffset"
                        java.lang.String r13 = "(II)V"
                        r6 = r14
                        ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
                        java.lang.Object r3 = r0.get(r3)
                        java.lang.Integer r3 = (java.lang.Integer) r3
                        int r3 = r3.intValue()
                        java.lang.Object r0 = r0.get(r2)
                        java.lang.Integer r0 = (java.lang.Integer) r0
                        int r0 = r0.intValue()
                        r14.P(r3, r0)
                        java.lang.String r7 = "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback"
                        java.lang.String r8 = "hideSearchBar"
                        java.lang.String r9 = "(JZ)V"
                        java.lang.String r10 = "Undefined"
                        java.lang.String r11 = "scrollToPositionWithOffset"
                        java.lang.String r12 = "(II)V"
                        ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
                    L85:
                        androidx.recyclerview.widget.RecyclerView r6 = r1.f115661g
                        if (r6 == 0) goto L99
                        com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$hideSearchBar$1 r7 = new com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$hideSearchBar$1
                        r2 = 0
                        r4 = 200(0xc8, double:9.9E-322)
                        r0 = r7
                        r3 = r14
                        r0.<init>()
                        r0 = 200(0xc8, double:9.9E-322)
                        r6.postDelayed(r7, r0)
                    L98:
                        return
                    L99:
                        kotlin.jvm.internal.o.o(r5)
                        throw r4
                    L9d:
                        kotlin.jvm.internal.o.o(r5)
                        throw r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$2.run():void");
                }
            });
            CharSequence charSequenceF = blockListPresenter.f115651d.f(mMActivity);
            if (charSequenceF != null && charSequenceF.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                WxRecyclerAdapter wxRecyclerAdapter2 = this.f115664m;
                o.d(wxRecyclerAdapter2);
                c75.n0.O(wxRecyclerAdapter2, new z(blockListPresenter.f115651d), false, 2, null);
            }
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f115664m;
            if (wxRecyclerAdapter3 != null) {
                wxRecyclerAdapter3.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$3
                    @Override // c75.x
                    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view, "view");
                        o.g(holder, "holder");
                        FinderBlockListContract.BlockListViewCallback blockListViewCallback = this.f115674d;
                        if (i16 == 0) {
                            blockListViewCallback.f115658d.f115651d.l(blockListViewCallback.f115659e);
                            return;
                        }
                        int iX = i16 - ((c75.n0) adapter).X();
                        if (iX < 0 || iX >= blockListViewCallback.f115658d.f115653f.size()) {
                            return;
                        }
                        FinderContact finderContact = ((i0) blockListViewCallback.f115658d.f115653f.get(iX)).f355403d;
                        if (!d3.L3(finderContact.getUsername())) {
                            ((j0) n0.c(j0.class)).Ye(finderContact.getUsername(), blockListViewCallback.f115659e);
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtra("finder_username", finderContact.getUsername());
                        j0 j0Var = (j0) n0.c(j0.class);
                        Context context = holder.f20431e;
                        o.f(context, "getContext(...)");
                        j0Var.pe(context, intent);
                    }
                };
            }
            if (wxRecyclerAdapter3 != null) {
                wxRecyclerAdapter3.f20415n = new y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$4
                    @Override // c75.y
                    public boolean e(final c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view, "view");
                        o.g(holder, "holder");
                        final FinderBlockListContract.BlockListViewCallback blockListViewCallback = this.f115675d;
                        o55.r rVar = new o55.r(blockListViewCallback.f115659e);
                        final int iX = i16 - ((c75.n0) adapter).X();
                        rVar.g(view, iX, 0L, new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$4$onItemLongClick$1
                            @Override // android.view.View.OnCreateContextMenuListener
                            public void onCreateContextMenu(ContextMenu contextMenu, View view2, ContextMenu.ContextMenuInfo contextMenuInfo) {
                                if (contextMenu != null) {
                                    blockListViewCallback.getClass();
                                    contextMenu.add(0, 0, 0, R.string.eoj);
                                }
                            }
                        }, new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$4$onItemLongClick$2
                            @Override // tw4.t4
                            public void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                                final int i18 = iX;
                                if (i18 >= 0) {
                                    final FinderBlockListContract.BlockListViewCallback blockListViewCallback2 = blockListViewCallback;
                                    if (i18 < blockListViewCallback2.f115658d.f115653f.size()) {
                                        FinderBlockListContract.BlockListPresenter blockListPresenter2 = blockListViewCallback2.f115658d;
                                        id0 id0Var = blockListPresenter2.f115651d;
                                        FinderContact finderContact = ((i0) blockListPresenter2.f115653f.get(i18)).f355403d;
                                        final c2 c2Var = adapter;
                                        id0Var.d(finderContact, new hd0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$4$onItemLongClick$2$onMMMenuItemSelected$1
                                            @Override // com.tencent.mm.plugin.finder.storage.hd0
                                            public void a(boolean z17) {
                                                FinderBlockListContract.BlockListViewCallback blockListViewCallback3 = blockListViewCallback2;
                                                if (z17) {
                                                    int size = blockListViewCallback3.f115658d.f115653f.size();
                                                    int i19 = i18;
                                                    if (i19 < size && i19 >= 0) {
                                                        blockListViewCallback3.f115658d.f115653f.remove(i19);
                                                    }
                                                    c2 c2Var2 = c2Var;
                                                    c2Var2.notifyItemRemoved(((c75.n0) c2Var2).X() + i19);
                                                } else {
                                                    u7.makeText(blockListViewCallback3.f115659e, StateEvent.ProcessResult.FAILED, 0).show();
                                                }
                                                blockListViewCallback3.j();
                                            }
                                        });
                                    }
                                }
                            }
                        }, TouchableLayout.f200170d, TouchableLayout.f200171e);
                        rVar.m();
                        return true;
                    }
                };
            }
            RecyclerView recyclerView3 = this.f115661g;
            if (recyclerView3 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView3.setAdapter(wxRecyclerAdapter3);
            RefreshLoadMoreLayout refreshLoadMoreLayout6 = this.f115662h;
            if (refreshLoadMoreLayout6 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout6.setOverCallback(this);
            RefreshLoadMoreLayout refreshLoadMoreLayout7 = this.f115662h;
            if (refreshLoadMoreLayout7 != null) {
                refreshLoadMoreLayout7.setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$5
                    @Override // s65.o3
                    public void b(int i16) {
                        this.f115683a.f115658d.c();
                    }

                    @Override // s65.o3
                    public void c(q3 reason) {
                        o.g(reason, "reason");
                    }

                    @Override // s65.o3
                    public void d(int i16, l75.a aVar, boolean z17) {
                        FinderBlockListContract.BlockListViewCallback blockListViewCallback = this.f115683a;
                        blockListViewCallback.f115658d.c();
                        RecyclerView recyclerView4 = blockListViewCallback.f115661g;
                        if (recyclerView4 != null) {
                            recyclerView4.setItemAnimator(new l0());
                        } else {
                            o.o("recyclerView");
                            throw null;
                        }
                    }

                    @Override // s65.o3
                    public void e(q3 reason) {
                        o.g(reason, "reason");
                        final FinderBlockListContract.BlockListViewCallback blockListViewCallback = this.f115683a;
                        RefreshLoadMoreLayout refreshLoadMoreLayout8 = blockListViewCallback.f115662h;
                        if (refreshLoadMoreLayout8 == null) {
                            o.o("rlLayout");
                            throw null;
                        }
                        RefreshLoadMoreLayout.u(refreshLoadMoreLayout8, null, 1, null);
                        RecyclerView recyclerView4 = blockListViewCallback.f115661g;
                        if (recyclerView4 != null) {
                            recyclerView4.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract$BlockListViewCallback$initView$5$onRefreshEnd$1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclerView recyclerView5 = blockListViewCallback.f115661g;
                                    if (recyclerView5 != null) {
                                        recyclerView5.setItemAnimator(new kr.k());
                                    } else {
                                        o.o("recyclerView");
                                        throw null;
                                    }
                                }
                            }, 1000L);
                        } else {
                            o.o("recyclerView");
                            throw null;
                        }
                    }
                });
            } else {
                o.o("rlLayout");
                throw null;
            }
        }

        @Override // s65.l1
        public void e(int i16) {
            m2.j(FinderBlockListContract.f115649a, "[onOverStop]", null);
        }

        @Override // s65.l1
        public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(FinderBlockListContract.f115649a, "[onOverEnd] dy=" + i17, null);
            return false;
        }

        public final void g(List newList, boolean z16) {
            o.g(newList, "newList");
            f0 f0Var = new f0();
            f0Var.f292775d = this.f115658d.f115653f.size();
            long jUptimeMillis = SystemClock.uptimeMillis() - FinderBlockListContract.f115650b;
            a20 a20Var = a20.f118939a;
            v.T(jUptimeMillis >= ((Number) a20Var.a1().p()).longValue() ? 0L : ((Number) a20Var.a1().p()).longValue() - jUptimeMillis, new FinderBlockListContract$BlockListViewCallback$finishLoadMore$1(z16, this, newList, f0Var));
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115659e;
        }

        public final void j() {
            BlockListPresenter blockListPresenter = this.f115658d;
            int size = blockListPresenter.f115653f.size();
            View view = this.f115660f;
            if (size != 0) {
                View viewFindViewById = view.findViewById(R.id.m6e);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = view.findViewById(R.id.lrd);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View viewFindViewById3 = view.findViewById(R.id.m6e);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = view.findViewById(R.id.lrd);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/presenter/contract/FinderBlockListContract$BlockListViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) view.findViewById(R.id.lrd)).setText(blockListPresenter.f115651d.k(this.f115659e));
            w wVar = CollapsibleTextView.f123041x;
            View viewFindViewById5 = view.findViewById(R.id.lrd);
            o.f(viewFindViewById5, "findViewById(...)");
            wVar.a((TextView) viewFindViewById5);
        }
    }

    static {
        new FinderBlockListContract();
        f115649a = "Finder.FinderBlockListContract";
        f115650b = SystemClock.uptimeMillis();
    }

    private FinderBlockListContract() {
    }
}
