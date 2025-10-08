package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.o1;
import ap.m0;
import bv4.m;
import bv4.n0;
import c75.s;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderMentionListStatusUpdateEvent;
import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.plugin.finder.convert.cp;
import com.tencent.mm.plugin.finder.convert.dp;
import com.tencent.mm.plugin.finder.convert.ep;
import com.tencent.mm.plugin.finder.convert.fo;
import com.tencent.mm.plugin.finder.convert.fp;
import com.tencent.mm.plugin.finder.convert.ho;
import com.tencent.mm.plugin.finder.convert.io;
import com.tencent.mm.plugin.finder.convert.jo;
import com.tencent.mm.plugin.finder.convert.ko;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.mo;
import com.tencent.mm.plugin.finder.convert.no;
import com.tencent.mm.plugin.finder.convert.oo;
import com.tencent.mm.plugin.finder.convert.po;
import com.tencent.mm.plugin.finder.convert.qo;
import com.tencent.mm.plugin.finder.convert.sn;
import com.tencent.mm.plugin.finder.convert.tn;
import com.tencent.mm.plugin.finder.convert.to;
import com.tencent.mm.plugin.finder.convert.uo;
import com.tencent.mm.plugin.finder.convert.vo;
import com.tencent.mm.plugin.finder.convert.wn;
import com.tencent.mm.plugin.finder.convert.wo;
import com.tencent.mm.plugin.finder.convert.xn;
import com.tencent.mm.plugin.finder.convert.xo;
import com.tencent.mm.plugin.finder.convert.zo;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageDbSource;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.shadow.core.common.HostConstants;
import d05.e;
import d05.z;
import di5.l;
import dl.jc;
import dl.kc;
import dl.ld;
import dl2.x;
import dl2.y;
import dz0.w6;
import fk2.f3;
import gj2.a;
import gl.dd;
import hi2.a1;
import hi2.p0;
import hi2.u;
import hi2.x0;
import j42.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import k32.w;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import o55.r;
import of2.c;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.f5;
import pp2.xa;
import s65.l1;
import s65.o3;
import s65.q3;
import sf2.a4;
import sf2.b4;
import sf2.i3;
import sf2.j3;
import sf2.k3;
import sf2.l3;
import sf2.m3;
import sf2.n3;
import sf2.p3;
import sf2.r3;
import sf2.s3;
import sf2.t3;
import sf2.u3;
import sf2.v3;
import sf2.w3;
import sf2.x3;
import sf2.y3;
import sf2.z3;
import tw4.t4;
import tw4.u7;
import wq4.c31;
import wq4.k92;
import wq4.kr2;
import wq4.ns0;
import wq4.p82;
import wq4.v82;
import wq4.vv0;
import wq4.w82;
import wq4.x94;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew;", "", "<init>", "()V", "NotifyPresenter", "NotifyViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNotifyContractNew {

    /* renamed from: a, reason: collision with root package name */
    public static final FinderNotifyContractNew f116228a = new FinderNotifyContractNew();

    /* renamed from: b, reason: collision with root package name */
    public static final FinderMsgUIItemBrowseStruct f116229b = new FinderMsgUIItemBrowseStruct();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyPresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyViewCallback;", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class NotifyPresenter implements a {
        public static final String B = "Finder.NotifyPresenter." + new Companion(null).hashCode();
        public final FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1 A;

        /* renamed from: d, reason: collision with root package name */
        public final Fragment f116230d;

        /* renamed from: e, reason: collision with root package name */
        public final int f116231e;

        /* renamed from: f, reason: collision with root package name */
        public final int f116232f;

        /* renamed from: g, reason: collision with root package name */
        public final int[] f116233g;

        /* renamed from: h, reason: collision with root package name */
        public final int f116234h;

        /* renamed from: i, reason: collision with root package name */
        public final int f116235i;

        /* renamed from: m, reason: collision with root package name */
        public final g f116236m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f116237n;

        /* renamed from: o, reason: collision with root package name */
        public long f116238o;

        /* renamed from: p, reason: collision with root package name */
        public x94 f116239p;

        /* renamed from: q, reason: collision with root package name */
        public long f116240q;

        /* renamed from: r, reason: collision with root package name */
        public long f116241r;

        /* renamed from: s, reason: collision with root package name */
        public long f116242s;

        /* renamed from: t, reason: collision with root package name */
        public a1 f116243t;

        /* renamed from: u, reason: collision with root package name */
        public c f116244u;

        /* renamed from: v, reason: collision with root package name */
        public NotifyViewCallback f116245v;

        /* renamed from: w, reason: collision with root package name */
        public FinderMsgOperateVM f116246w;

        /* renamed from: x, reason: collision with root package name */
        public FinderMessageDbSource f116247x;

        /* renamed from: y, reason: collision with root package name */
        public final FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1 f116248y;

        /* renamed from: z, reason: collision with root package name */
        public final FinderNotifyContractNew$NotifyPresenter$listStatusUpdateListener$1 f116249z;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyPresenter$Companion;", "", "()V", "TAG", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1] */
        /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$listStatusUpdateListener$1] */
        /* JADX WARN: Type inference failed for: r3v3, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1] */
        public NotifyPresenter(Fragment fragment, int i16, int i17, int[] msgTypes, int i18, int i19) {
            o.g(fragment, "fragment");
            o.g(msgTypes, "msgTypes");
            this.f116230d = fragment;
            this.f116231e = i16;
            this.f116232f = i17;
            this.f116233g = msgTypes;
            this.f116234h = i18;
            this.f116235i = i19;
            this.f116236m = h.a(new FinderNotifyContractNew$NotifyPresenter$userName$2(this));
            final b0 b0Var = b0.f50648d;
            this.f116248y = new IListener<FinderMentionUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1
                {
                    this.__eventId = -2136143875;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderMentionUpdateEvent event = (FinderMentionUpdateEvent) iEvent;
                    o.g(event, "event");
                    kc kcVar = event.f51651g;
                    if (kcVar == null) {
                        return false;
                    }
                    v.V(new FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1$callback$1(this.f116256d, event, kcVar.f213407a, kcVar.f213408b));
                    return false;
                }
            };
            this.f116249z = new IListener<FinderMentionListStatusUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$listStatusUpdateListener$1
                {
                    this.__eventId = 1226247341;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderMentionListStatusUpdateEvent event = (FinderMentionListStatusUpdateEvent) iEvent;
                    o.g(event, "event");
                    jc jcVar = event.f51650g;
                    Integer numValueOf = jcVar != null ? Integer.valueOf(jcVar.f213268a) : null;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        final FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116254d;
                        if (notifyPresenter.f116237n) {
                            FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = notifyPresenter.f116245v;
                            if (notifyViewCallback == null) {
                                o.o("viewCallback");
                                throw null;
                            }
                            new zo.a(notifyPresenter.f116231e, notifyPresenter.f116232f, np2.c.e(notifyViewCallback.getActivity()), true).j().K(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$insertFoldedList$1
                                @Override // a65.a
                                public Object call(Object obj) {
                                    ArrayList arrayList;
                                    Object objPrevious;
                                    Object next;
                                    LinkedList<p82> list;
                                    f fVar = (f) obj;
                                    if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                                        c31 c31Var = (c31) fVar.f66523d;
                                        final ArrayList arrayList2 = new ArrayList();
                                        w82 w82Var = (w82) c31Var.getCustom(1);
                                        x xVar = y.f214881a;
                                        final FinderNotifyContractNew.NotifyPresenter notifyPresenter2 = notifyPresenter;
                                        if (w82Var == null || (list = w82Var.getList(0)) == null) {
                                            arrayList = null;
                                        } else {
                                            arrayList = new ArrayList();
                                            for (p82 p82Var : list) {
                                                int i26 = notifyPresenter2.f116231e;
                                                o.d(p82Var);
                                                arrayList.add(xVar.k(i26, p82Var, (String) ((n) notifyPresenter2.f116236m).getValue()));
                                            }
                                        }
                                        if (arrayList != null) {
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                sf2.g gVarJ = xVar.j((dd) it.next());
                                                if (gVarJ != null) {
                                                    Iterator it5 = notifyPresenter2.c().iterator();
                                                    while (true) {
                                                        if (!it5.hasNext()) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it5.next();
                                                        if (((sf2.g) next).f355358d.field_svrMentionId == gVarJ.f355358d.field_svrMentionId) {
                                                            break;
                                                        }
                                                    }
                                                    if (next == null) {
                                                        gVarJ.f355361g = true;
                                                    }
                                                } else {
                                                    gVarJ = null;
                                                }
                                                if (gVarJ != null) {
                                                    arrayList3.add(gVarJ);
                                                }
                                            }
                                            arrayList2.addAll(arrayList3);
                                        }
                                        if (notifyPresenter2.f116239p != null) {
                                            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                                            while (true) {
                                                if (!listIterator.hasPrevious()) {
                                                    objPrevious = null;
                                                    break;
                                                }
                                                objPrevious = listIterator.previous();
                                                long j16 = ((sf2.g) objPrevious).f355358d.field_svrMentionId;
                                                x94 x94Var = notifyPresenter2.f116239p;
                                                if (j16 > (x94Var != null ? x94Var.getLong(0) : 0L)) {
                                                    break;
                                                }
                                            }
                                            sf2.g gVar = (sf2.g) objPrevious;
                                            if (gVar != null) {
                                                gVar.f355359e = true;
                                            }
                                        }
                                        c0 c0VarA = h0.a(new androidx.recyclerview.widget.b0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$insertFoldedList$1$result$1
                                            @Override // androidx.recyclerview.widget.b0
                                            public boolean a(int i27, int i28) {
                                                FinderNotifyContractNew.NotifyPresenter notifyPresenter3 = notifyPresenter2;
                                                boolean z16 = ((sf2.g) notifyPresenter3.c().get(i27)).f355359e;
                                                ArrayList arrayList4 = arrayList2;
                                                return z16 == ((sf2.g) arrayList4.get(i28)).f355359e && ((sf2.g) notifyPresenter3.c().get(i27)).f355360f == ((sf2.g) arrayList4.get(i28)).f355360f;
                                            }

                                            @Override // androidx.recyclerview.widget.b0
                                            public boolean b(int i27, int i28) {
                                                return ((sf2.g) notifyPresenter2.c().get(i27)).f355358d.field_svrMentionId == ((sf2.g) arrayList2.get(i28)).f355358d.field_svrMentionId;
                                            }

                                            @Override // androidx.recyclerview.widget.b0
                                            public int d() {
                                                return arrayList2.size();
                                            }

                                            @Override // androidx.recyclerview.widget.b0
                                            public int e() {
                                                return notifyPresenter2.c().size();
                                            }
                                        }, true);
                                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = notifyPresenter2.f116245v;
                                        if (notifyViewCallback2 == null) {
                                            o.o("viewCallback");
                                            throw null;
                                        }
                                        final WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback2.f116284s;
                                        if (wxRecyclerAdapter != null) {
                                            notifyPresenter2.c().clear();
                                            notifyPresenter2.c().addAll(arrayList2);
                                            c0VarA.a(new o1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$insertFoldedList$1$1$1
                                                @Override // androidx.recyclerview.widget.o1
                                                public void a(int i27, int i28, Object obj2) {
                                                    wxRecyclerAdapter.notifyItemRangeChanged(i27, i28, obj2);
                                                }

                                                @Override // androidx.recyclerview.widget.o1
                                                public void b(int i27, int i28) {
                                                    wxRecyclerAdapter.notifyItemRangeInserted(i27, i28);
                                                }

                                                @Override // androidx.recyclerview.widget.o1
                                                public void c(int i27, int i28) {
                                                    wxRecyclerAdapter.notifyItemRangeRemoved(i27, i28);
                                                }

                                                @Override // androidx.recyclerview.widget.o1
                                                public void d(int i27, int i28) {
                                                    wxRecyclerAdapter.notifyItemMoved(i27, i28);
                                                }
                                            });
                                        }
                                    }
                                    return f0.f319900a;
                                }
                            });
                        }
                    }
                    return true;
                }
            };
            this.A = new IListener<FinderThanksUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1
                {
                    this.__eventId = 1097932050;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                    o.g(event, "event");
                    ld ldVar = event.f51678g;
                    String str = ldVar != null ? ldVar.f213501c : null;
                    v.V(new FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1$callback$1(ldVar != null ? Long.valueOf(ldVar.f213499a) : null, str, this.f116264d, ldVar != null ? Integer.valueOf(ldVar.f213502d) : null, event));
                    return false;
                }
            };
        }

        public final ArrayList c() {
            a1 a1Var = this.f116243t;
            if (a1Var == null) {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
            List list = a1Var.f261755d;
            o.e(list, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.model.BaseFinderMsg>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.model.BaseFinderMsg> }");
            return (ArrayList) list;
        }

        public final void e() {
            a1 a1Var = this.f116243t;
            if (a1Var != null) {
                a1Var.E3(new FinderNotifyContractNew$NotifyPresenter$observeLoaderState$1(this));
            } else {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
        }

        public final void f() {
            m2.j(B, "requestRefresh:", null);
            NotifyViewCallback notifyViewCallback = this.f116245v;
            if (notifyViewCallback == null) {
                o.o("viewCallback");
                throw null;
            }
            notifyViewCallback.l(null, 0, false);
            this.f116241r = nt0.kc.a();
            a1 a1Var = this.f116243t;
            if (a1Var != null) {
                e.launch$default(a1Var, null, null, new x0(a1Var, null), 3, null);
            } else {
                o.o(HostConstants.LOADER_APPID);
                throw null;
            }
        }

        public final void i(sf2.g msg) throws Resources.NotFoundException {
            o.g(msg, "msg");
            FinderMsgOperateVM finderMsgOperateVM = this.f116246w;
            if (finderMsgOperateVM != null) {
                finderMsgOperateVM.h(msg);
            } else {
                o.o("msgOperateVM");
                throw null;
            }
        }

        @Override // gj2.a
        public void onDetach() {
            m2.j(B, "onDetach " + this.f116231e + ' ' + this.f116232f, null);
            dead();
            dead();
            dead();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyPresenter;", "Ls65/l1;", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class NotifyViewCallback implements gj2.c, l1 {

        /* renamed from: t, reason: collision with root package name */
        public static final String f116271t = "Finder.NotifyViewCallback." + new Companion(null).hashCode();

        /* renamed from: d, reason: collision with root package name */
        public final Fragment f116272d;

        /* renamed from: e, reason: collision with root package name */
        public final NotifyPresenter f116273e;

        /* renamed from: f, reason: collision with root package name */
        public final int f116274f;

        /* renamed from: g, reason: collision with root package name */
        public RefreshLoadMoreLayout f116275g;

        /* renamed from: h, reason: collision with root package name */
        public volatile Runnable f116276h;

        /* renamed from: i, reason: collision with root package name */
        public final Context f116277i;

        /* renamed from: m, reason: collision with root package name */
        public final View f116278m;

        /* renamed from: n, reason: collision with root package name */
        public MMProcessBar f116279n;

        /* renamed from: o, reason: collision with root package name */
        public TextView f116280o;

        /* renamed from: p, reason: collision with root package name */
        public View f116281p;

        /* renamed from: q, reason: collision with root package name */
        public RecyclerView f116282q;

        /* renamed from: r, reason: collision with root package name */
        public r f116283r;

        /* renamed from: s, reason: collision with root package name */
        public WxRecyclerAdapter f116284s;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyViewCallback$Companion;", "", "()V", "MENU_ID_BLOCK_MENTION", "", "MENU_ID_DEL_MENTION", "MENU_ID_SILENT_MENTION", "MENU_ID_SILENT_MENTION_RECOVER", "TAG", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        public NotifyViewCallback(Fragment fragment, View notifyView, NotifyPresenter presenter, int i16) throws Resources.NotFoundException {
            String strK4;
            o.g(fragment, "fragment");
            o.g(notifyView, "notifyView");
            o.g(presenter, "presenter");
            this.f116272d = fragment;
            this.f116273e = presenter;
            this.f116274f = i16;
            Context context = fragment.getContext();
            this.f116277i = context;
            this.f116278m = notifyView;
            final RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) notifyView.findViewById(R.id.m6e);
            this.f116275g = refreshLoadMoreLayout;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableRefresh(false);
                if (presenter.f116231e == 1) {
                    String string = "";
                    if (context != null) {
                        z zVar = z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        strK4 = ((or) zVar.a((AppCompatActivity) context).a(or.class)).k4(i16);
                    } else {
                        strK4 = i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : "NotificationCenterFollow" : "NotificationCenterComment" : "NotificationCenterLike";
                    }
                    kr2 kr2VarB0 = ((w6) n0.c(w6.class)).ke().b0(strK4, context != null ? np2.c.e(context) : null);
                    if (kr2VarB0 != null) {
                        long j16 = 1;
                        if (i16 == 0) {
                            string = getResources().getString(R.string.enw, String.valueOf(kr2VarB0.f403373e));
                            o.f(string, "getString(...)");
                        } else if (i16 == 1) {
                            string = getResources().getString(R.string.enu, String.valueOf(kr2VarB0.f403373e));
                            o.f(string, "getString(...)");
                            j16 = 2;
                        } else if (i16 == 2) {
                            string = getResources().getString(R.string.env, String.valueOf(kr2VarB0.f403373e));
                            o.f(string, "getString(...)");
                            j16 = 4;
                        }
                        if (!j42.r.d(b32.h.f11556a.b(np2.c.e(getActivity())), j16)) {
                            View viewInflate = ad.b(context).inflate(R.layout.b3i, (ViewGroup) null);
                            ((TextView) viewInflate.findViewById(R.id.ft7)).setText(string);
                            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f116275g;
                            if (refreshLoadMoreLayout2 != null) {
                                HeadFooterLayout.c(refreshLoadMoreLayout2, viewInflate, false, 2, null);
                            }
                        }
                    }
                }
                refreshLoadMoreLayout.setLimitTopRequest(((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f36474bu)));
                refreshLoadMoreLayout.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.f36539dj)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)));
                refreshLoadMoreLayout.setDamping(1.85f);
                this.f116279n = (MMProcessBar) notifyView.findViewById(R.id.m6l);
                refreshLoadMoreLayout.setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initRefreshLayout$1$1
                    @Override // s65.o3
                    public void b(int i17) {
                        final FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116273e;
                        a1 a1Var = notifyPresenter.f116243t;
                        if (a1Var != null) {
                            a1Var.F3(new u() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyPresenter$loadMore$1
                                @Override // hi2.u
                                public void a(List dataList) {
                                    o.g(dataList, "dataList");
                                    FinderNotifyContractNew.NotifyPresenter notifyPresenter2 = notifyPresenter;
                                    a1 a1Var2 = notifyPresenter2.f116243t;
                                    if (a1Var2 == null) {
                                        o.o(HostConstants.LOADER_APPID);
                                        throw null;
                                    }
                                    long j17 = ((sf2.g) ph5.n0.g0(a1Var2.f261755d)).f355358d.field_id;
                                    notifyPresenter2.f116242s = nt0.kc.a();
                                    m2.j(FinderNotifyContractNew.NotifyPresenter.B, "loadMore:  lastMentionId-" + j17, null);
                                    FinderMessageDbSource finderMessageDbSource = notifyPresenter2.f116247x;
                                    if (finderMessageDbSource != null) {
                                        finderMessageDbSource.f116356m = 20;
                                        finderMessageDbSource.f116355i = j17;
                                    }
                                    a1 a1Var3 = notifyPresenter2.f116243t;
                                    if (a1Var3 != null) {
                                        e.launch$default(a1Var3, null, null, new p0(a1Var3, null), 3, null);
                                    } else {
                                        o.o(HostConstants.LOADER_APPID);
                                        throw null;
                                    }
                                }
                            });
                        } else {
                            o.o(HostConstants.LOADER_APPID);
                            throw null;
                        }
                    }

                    @Override // s65.o3
                    public void c(q3 reason) {
                        o.g(reason, "reason");
                    }

                    @Override // s65.o3
                    public void d(int i17, l75.a aVar, boolean z16) {
                        refreshLoadMoreLayout.getRecyclerView().setItemAnimator(null);
                    }

                    @Override // s65.o3
                    public void e(q3 reason) {
                        o.g(reason, "reason");
                        final RefreshLoadMoreLayout refreshLoadMoreLayout3 = refreshLoadMoreLayout;
                        RefreshLoadMoreLayout.u(refreshLoadMoreLayout3, null, 1, null);
                        refreshLoadMoreLayout3.getRecyclerView().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initRefreshLayout$1$1$onRefreshEnd$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                refreshLoadMoreLayout3.getRecyclerView().setItemAnimator(null);
                            }
                        }, 1000L);
                    }
                });
                refreshLoadMoreLayout.setOverCallback(this);
            }
        }

        public static final sf2.g g(NotifyViewCallback notifyViewCallback, c2 c2Var, int i16) {
            notifyViewCallback.getClass();
            o.e(c2Var, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<com.tencent.mm.view.recyclerview.SimpleViewHolder>");
            int iX = i16 - ((c75.n0) c2Var).X();
            ArrayList arrayListC = notifyViewCallback.f116273e.c();
            if (iX < 0 || iX >= arrayListC.size()) {
                return null;
            }
            Object obj = arrayListC.get(iX);
            o.f(obj, "get(...)");
            sf2.g gVar = (sf2.g) obj;
            m2.j(f116271t, "filterMention " + iX, null);
            return gVar;
        }

        @Override // s65.l1
        public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
            MMProcessBar mMProcessBar = this.f116279n;
            if (mMProcessBar == null) {
                return false;
            }
            mMProcessBar.b(i17 / ((int) a3.f181960a.getResources().getDimension(R.dimen.f36502cj)));
            return false;
        }

        public final void b() {
            this.f116283r = new r(getActivity());
            View view = this.f116278m;
            View viewFindViewById = view.findViewById(R.id.kge);
            o.f(viewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.f116282q = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f116277i));
            TextView textView = (TextView) view.findViewById(R.id.kgf);
            this.f116280o = textView;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view2);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        String str = FinderNotifyContractNew.NotifyViewCallback.f116271t;
                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116301d;
                        notifyViewCallback.l(null, 0, false);
                        notifyViewCallback.f116273e.f();
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContractNew$NotifyViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            }
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initAdapter$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (this.this$0.f116273e.f116231e == 2) {
                        if (type == x3.class.getName().hashCode()) {
                            return new xo(this.this$0.j());
                        }
                        if (type == t3.class.getName().hashCode()) {
                            return new qo(this.this$0.j());
                        }
                        if (type == j3.class.getName().hashCode()) {
                            xn xnVarJ = this.this$0.j();
                            FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.this$0;
                            return new wn(xnVarJ, new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$1(notifyViewCallback), new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$2(notifyViewCallback));
                        }
                        if (type == y3.class.getName().hashCode()) {
                            return new zo();
                        }
                        if (type == m3.class.getName().hashCode()) {
                            return new mo(this.this$0.j());
                        }
                        if (type == v3.class.getName().hashCode()) {
                            return new vo(this.this$0.j());
                        }
                        if (type == r3.class.getName().hashCode()) {
                            return new oo(this.this$0.j());
                        }
                        if (type == sf2.q3.class.getName().hashCode()) {
                            return new no(this.this$0.j());
                        }
                        if (type == w3.class.getName().hashCode()) {
                            return new wo();
                        }
                        if (type == sf2.o3.class.getName().hashCode()) {
                            return new ko(this.this$0.j());
                        }
                        if (type == l3.class.getName().hashCode()) {
                            return new cp(this.this$0.j());
                        }
                        if (type == p3.class.getName().hashCode()) {
                            return new jo(this.this$0.j());
                        }
                        if (type == u3.class.getName().hashCode()) {
                            return new to(this.this$0.j());
                        }
                        if (type == a4.class.getName().hashCode()) {
                            return new ep(this.this$0.j());
                        }
                        if (type == b4.class.getName().hashCode()) {
                            return new fp(this.this$0.j());
                        }
                        if (type == s3.class.getName().hashCode()) {
                            return new po(this.this$0.j());
                        }
                        if (type == i3.class.getName().hashCode()) {
                            return new sn(this.this$0.j(), new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$3(this.this$0));
                        }
                        k.a(FinderNotifyContractNew.NotifyViewCallback.f116271t, type);
                        return new l2();
                    }
                    a20 a20Var = a20.f118939a;
                    boolean z16 = ((Number) ((o32.g) ((n) a20.f119098k9).getValue()).p()).intValue() == 1;
                    if (type == x3.class.getName().hashCode()) {
                        return new xo(this.this$0.j());
                    }
                    if (type == t3.class.getName().hashCode()) {
                        return new qo(this.this$0.j());
                    }
                    if (type == k3.class.getName().hashCode()) {
                        return new fo(this.this$0.j());
                    }
                    if (type == j3.class.getName().hashCode()) {
                        if (!z16) {
                            return new tn(this.this$0.j());
                        }
                        xn xnVarJ2 = this.this$0.j();
                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = this.this$0;
                        return new wn(xnVarJ2, new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$4(notifyViewCallback2), new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$5(notifyViewCallback2));
                    }
                    if (type == y3.class.getName().hashCode()) {
                        return new zo();
                    }
                    if (type == m3.class.getName().hashCode()) {
                        return new io(this.this$0.j());
                    }
                    if (type == v3.class.getName().hashCode()) {
                        return new uo(this.this$0.j());
                    }
                    if (type == r3.class.getName().hashCode()) {
                        return new oo(this.this$0.j());
                    }
                    if (type == sf2.q3.class.getName().hashCode()) {
                        return new no(this.this$0.j());
                    }
                    if (type == w3.class.getName().hashCode()) {
                        return new wo();
                    }
                    if (type == n3.class.getName().hashCode()) {
                        return new ho(this.this$0.j());
                    }
                    if (type == p3.class.getName().hashCode()) {
                        return new jo(this.this$0.j());
                    }
                    if (type == u3.class.getName().hashCode()) {
                        return new to(this.this$0.j());
                    }
                    if (type == a4.class.getName().hashCode()) {
                        return new ep(this.this$0.j());
                    }
                    if (type == z3.class.getName().hashCode()) {
                        return new dp(this.this$0.j());
                    }
                    if (type == b4.class.getName().hashCode()) {
                        return new fp(this.this$0.j());
                    }
                    if (type == s3.class.getName().hashCode()) {
                        return new po(this.this$0.j());
                    }
                    if (type == i3.class.getName().hashCode()) {
                        return new sn(this.this$0.j(), new FinderNotifyContractNew$NotifyViewCallback$initAdapter$1$getItemConvert$6(this.this$0));
                    }
                    k.a(FinderNotifyContractNew.NotifyViewCallback.f116271t, type);
                    return new l2();
                }
            }, this.f116273e.c(), true);
            this.f116284s = wxRecyclerAdapter;
            RecyclerView recyclerView2 = this.f116282q;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView2.setAdapter(wxRecyclerAdapter);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f116284s;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20416o = new c75.x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initMessageClickListener$1
                    /* JADX WARN: Removed duplicated region for block: B:102:0x033f  */
                    /* JADX WARN: Removed duplicated region for block: B:103:0x0342  */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x034e  */
                    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x030a  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x030c  */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x0324  */
                    @Override // c75.x
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void y1(androidx.recyclerview.widget.c2 r38, android.view.View r39, int r40, androidx.recyclerview.widget.h3 r41) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 875
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initMessageClickListener$1.y1(androidx.recyclerview.widget.c2, android.view.View, int, androidx.recyclerview.widget.h3):void");
                    }
                };
            }
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20415n = new c75.y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$initMessageClickListener$2
                    @Override // c75.y
                    public boolean e(c2 adapter, final View view2, int i16, h3 h3Var) throws Resources.NotFoundException {
                        f0 f0Var;
                        dd ddVar;
                        dd ddVar2;
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view2, "view");
                        o.g(holder, "holder");
                        final FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116297d;
                        sf2.g gVarG = FinderNotifyContractNew.NotifyViewCallback.g(notifyViewCallback, adapter, i16);
                        String str = FinderNotifyContractNew.NotifyViewCallback.f116271t;
                        StringBuilder sb6 = new StringBuilder("onLongClick id:");
                        sb6.append((gVarG == null || (ddVar2 = gVarG.f355358d) == null) ? null : Long.valueOf(ddVar2.field_id));
                        sb6.append(" commentId:");
                        sb6.append((gVarG == null || (ddVar = gVarG.f355358d) == null) ? null : Long.valueOf(ddVar.field_commentId));
                        m2.j(str, sb6.toString(), null);
                        if (gVarG != null) {
                            final int iX = i16 - ((c75.n0) adapter).X();
                            r rVar = notifyViewCallback.f116283r;
                            if (rVar == null) {
                                o.o("popupMenu");
                                throw null;
                            }
                            rVar.a();
                            r rVar2 = notifyViewCallback.f116283r;
                            if (rVar2 == null) {
                                o.o("popupMenu");
                                throw null;
                            }
                            final int i17 = notifyViewCallback.f116274f;
                            final dd ddVar3 = gVarG.f355358d;
                            rVar2.h(view2, new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$1
                                @Override // android.view.View.OnCreateContextMenuListener
                                public final void onCreateContextMenu(ContextMenu contextMenu, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                                    String string;
                                    dd ddVar4 = ddVar3;
                                    View view4 = view2;
                                    if (i17 == 1) {
                                        String str2 = FinderNotifyContractNew.NotifyViewCallback.f116271t;
                                        notifyViewCallback.getClass();
                                        v82 v82Var = ddVar4.field_extInfo;
                                        if (v82Var == null || (string = v82Var.getString(0)) == null) {
                                            string = "";
                                        }
                                        if (!o.b(string, "music")) {
                                            contextMenu.add(0, 101, 0, view4.getResources().getString(R.string.cki));
                                        }
                                    }
                                    contextMenu.add(1, 100, 0, view4.getResources().getString(R.string.ev_));
                                    if (v.y(ddVar4.field_extFlag, 8192)) {
                                        String str3 = ddVar4.field_silentMentionEntityId;
                                        if (str3 == null || str3.length() == 0) {
                                            return;
                                        }
                                        int i18 = ddVar4.field_isSilentMention;
                                        if (i18 == 0) {
                                            contextMenu.add(2, 102, 0, view4.getResources().getString(R.string.mqr));
                                        } else if (i18 == 1) {
                                            contextMenu.add(2, 103, 0, view4.getResources().getString(R.string.mqs));
                                        }
                                    }
                                }
                            }, new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lwq4/vv0;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2$1, reason: invalid class name */
                                final class AnonymousClass1 extends q implements l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116309d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ dd f116310e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116311f;

                                    /* renamed from: g, reason: collision with root package name */
                                    public final /* synthetic */ int f116312g;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(qp2.f fVar, dd ddVar, FinderNotifyContractNew.NotifyViewCallback notifyViewCallback, int i16) {
                                        super(1);
                                        this.f116309d = fVar;
                                        this.f116310e = ddVar;
                                        this.f116311f = notifyViewCallback;
                                        this.f116312g = i16;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) throws Resources.NotFoundException {
                                        vv0 it = (vv0) obj;
                                        o.g(it, "it");
                                        this.f116309d.b();
                                        String str = FinderNotifyContractNew.NotifyViewCallback.f116271t;
                                        StringBuilder sb6 = new StringBuilder("mentionId: ");
                                        dd ddVar = this.f116310e;
                                        sb6.append(ddVar.field_id);
                                        m2.j(str, sb6.toString(), null);
                                        x xVar = y.f214881a;
                                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116311f;
                                        xVar.a(ddVar, notifyViewCallback.f116273e.f116231e);
                                        ArrayList arrayListC = notifyViewCallback.f116273e.c();
                                        int i16 = this.f116312g;
                                        arrayListC.remove(i16);
                                        WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116284s;
                                        if (wxRecyclerAdapter != null) {
                                            wxRecyclerAdapter.notifyItemRemoved(i16);
                                        }
                                        u7.makeText(notifyViewCallback.f116277i, a3.f181960a.getResources().getString(R.string.erj), 0).show();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/modelbase/f;", "Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/modelbase/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2$2, reason: invalid class name */
                                final class AnonymousClass2 extends q implements l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116313d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ dd f116314e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116315f;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass2(qp2.f fVar, dd ddVar, FinderNotifyContractNew.NotifyViewCallback notifyViewCallback) {
                                        super(1);
                                        this.f116313d = fVar;
                                        this.f116314e = ddVar;
                                        this.f116315f = notifyViewCallback;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        this.f116313d.b();
                                        m2.j(FinderNotifyContractNew.NotifyViewCallback.f116271t, "del mention network error!: " + this.f116314e.field_id, null);
                                        u7.makeText(this.f116315f.f116277i, a3.f181960a.getResources().getString(R.string.eri), 0).show();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2$3, reason: invalid class name */
                                final class AnonymousClass3 extends q implements di5.a {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116316d;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass3(qp2.f fVar) {
                                        super(0);
                                        this.f116316d = fVar;
                                    }

                                    @Override // di5.a
                                    public Object invoke() {
                                        this.f116316d.b();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "opType", "Loh5/f0;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2$5, reason: invalid class name */
                                final class AnonymousClass5 extends q implements l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116318d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ dd f116319e;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass5(FinderNotifyContractNew.NotifyViewCallback notifyViewCallback, dd ddVar) {
                                        super(1);
                                        this.f116318d = notifyViewCallback;
                                        this.f116319e = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        ((Number) obj).intValue();
                                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116318d;
                                        int i16 = 0;
                                        for (Object obj2 : notifyViewCallback.f116273e.c()) {
                                            int i17 = i16 + 1;
                                            if (i16 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            sf2.g gVar = (sf2.g) obj2;
                                            if (o.b(gVar.f355358d.field_silentMentionEntityId, this.f116319e.field_silentMentionEntityId)) {
                                                gVar.f355358d.field_isSilentMention = 1;
                                                WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116284s;
                                                if (wxRecyclerAdapter != null) {
                                                    wxRecyclerAdapter.notifyItemChanged(i16, 4);
                                                }
                                            }
                                            i16 = i17;
                                        }
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "opType", "Loh5/f0;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2$6, reason: invalid class name */
                                final class AnonymousClass6 extends q implements l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116320d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ dd f116321e;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(FinderNotifyContractNew.NotifyViewCallback notifyViewCallback, dd ddVar) {
                                        super(1);
                                        this.f116320d = notifyViewCallback;
                                        this.f116321e = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        ((Number) obj).intValue();
                                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116320d;
                                        int i16 = 0;
                                        for (Object obj2 : notifyViewCallback.f116273e.c()) {
                                            int i17 = i16 + 1;
                                            if (i16 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            sf2.g gVar = (sf2.g) obj2;
                                            if (o.b(gVar.f355358d.field_silentMentionEntityId, this.f116321e.field_silentMentionEntityId)) {
                                                gVar.f355358d.field_isSilentMention = 0;
                                                WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116284s;
                                                if (wxRecyclerAdapter != null) {
                                                    wxRecyclerAdapter.notifyItemChanged(i16, 4);
                                                }
                                            }
                                            i16 = i17;
                                        }
                                        return f0.f319900a;
                                    }
                                }

                                @Override // tw4.t4
                                public final void onMMMenuItemSelected(MenuItem menuItem, int i18) {
                                    int itemId = menuItem.getItemId();
                                    b32.r rVar3 = b32.r.f11603a;
                                    dd ddVar4 = ddVar3;
                                    final FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = notifyViewCallback;
                                    switch (itemId) {
                                        case 100:
                                            ((f3) n0.c(f3.class)).cb(1, 1, ddVar4.field_type);
                                            zo.x xVar = zo.y.f446449t;
                                            FinderNotifyContractNew.NotifyPresenter notifyPresenter = notifyViewCallback2.f116273e;
                                            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(zo.x.e(xVar, notifyPresenter.f116231e, notifyPresenter.f116232f, np2.c.e(notifyViewCallback2.getActivity()), false, 8, null));
                                            qp2.f fVarA = qp2.c.a(qp2.f.f338740d, notifyViewCallback2.getActivity(), a3.f181960a.getResources().getString(R.string.f9y), 200L, null, 8, null);
                                            fVarA.a();
                                            m mVarC = n0.c(ap.i.class);
                                            o.f(mVarC, "getService(...)");
                                            m0.d((ap.i) mVarC, (String) ((n) notifyViewCallback2.f116273e.f116236m).getValue(), ddVar4.field_id, null, ddVar4.field_objectId, ddVar4.field_commentId, gVarB, ddVar4.field_type, ddVar4.field_svrMentionId, new AnonymousClass1(fVarA, ddVar4, notifyViewCallback2, iX), new AnonymousClass2(fVarA, ddVar4, notifyViewCallback2), new AnonymousClass3(fVarA));
                                            break;
                                        case 101:
                                            ((f3) n0.c(f3.class)).cb(1, 2, ddVar4.field_type);
                                            ((f5) n0.c(f5.class)).getClass();
                                            w wVar = w.f286066e;
                                            long j16 = ddVar4.field_commentId;
                                            long j17 = ddVar4.field_objectId;
                                            String field_objectNonceId = ddVar4.field_objectNonceId;
                                            o.f(field_objectNonceId, "field_objectNonceId");
                                            wVar.t(j16, j17, field_objectNonceId, true, new xa() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$onLongClick$2.4
                                                @Override // pp2.xa
                                                public void i5(Object obj, ns0 ret) {
                                                    k92 req = (k92) obj;
                                                    o.g(req, "req");
                                                    o.g(ret, "ret");
                                                    int integer = ret.getInteger(1);
                                                    FinderNotifyContractNew.NotifyViewCallback notifyViewCallback3 = notifyViewCallback2;
                                                    if (integer == 0) {
                                                        m2.j(FinderNotifyContractNew.NotifyViewCallback.f116271t, "MENU_ID_BLOCK_MENTION list succ", null);
                                                        u7.makeText(notifyViewCallback3.f116277i, a3.f181960a.getResources().getString(R.string.e7g), 0).show();
                                                        return;
                                                    }
                                                    m2.j(FinderNotifyContractNew.NotifyViewCallback.f116271t, "MENU_ID_BLOCK_MENTION failed:" + ret.getInteger(1), null);
                                                    u7.makeText(notifyViewCallback3.f116277i, a3.f181960a.getResources().getString(R.string.e7h), 0).show();
                                                }
                                            });
                                            break;
                                        case 102:
                                            if (notifyViewCallback2.f116277i != null) {
                                                ((f5) n0.c(f5.class)).getClass();
                                                long j18 = ddVar4.field_svrMentionId;
                                                Context context = notifyViewCallback2.f116277i;
                                                rVar3.c(context, 1, j18, np2.c.e(context), new AnonymousClass5(notifyViewCallback2, ddVar4));
                                                break;
                                            }
                                            break;
                                        case 103:
                                            if (notifyViewCallback2.f116277i != null) {
                                                ((f5) n0.c(f5.class)).getClass();
                                                long j19 = ddVar4.field_svrMentionId;
                                                Context context2 = notifyViewCallback2.f116277i;
                                                rVar3.c(context2, 2, j19, np2.c.e(context2), new AnonymousClass6(notifyViewCallback2, ddVar4));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, TouchableLayout.f200170d, TouchableLayout.f200171e);
                            f0Var = f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var != null) {
                            return true;
                        }
                        m2.j(str, "onItemLongClick: null", null);
                        return true;
                    }
                };
            }
            RecyclerView recyclerView3 = this.f116282q;
            if (recyclerView3 != null) {
                s65.a1.g(recyclerView3, new s65.m0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew$NotifyViewCallback$reportExpose$1

                    /* renamed from: a, reason: collision with root package name */
                    public final HashSet f116322a = new HashSet();

                    @Override // s65.m0
                    public boolean d() {
                        return false;
                    }

                    @Override // s65.m0
                    public void e(View parent, List exposedHolders) {
                        String username;
                        o.g(parent, "parent");
                        o.g(exposedHolders, "exposedHolders");
                        Iterator it = exposedHolders.iterator();
                        while (it.hasNext()) {
                            h3 h3Var = (h3) it.next();
                            s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
                            if (s0Var != null) {
                                Object obj = s0Var.f20435i;
                                sf2.g gVar = obj instanceof sf2.g ? (sf2.g) obj : null;
                                if (gVar != null) {
                                    HashSet hashSet = this.f116322a;
                                    dd ddVar = gVar.f355358d;
                                    if (!hashSet.contains(Long.valueOf(ddVar.field_id))) {
                                        m2.j(FinderNotifyContractNew.NotifyViewCallback.f116271t, "onChildExposeChanged:" + s0Var.getAdapterPosition(), null);
                                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116323b;
                                        FinderNotifyContractNew.NotifyPresenter notifyPresenter = notifyViewCallback.f116273e;
                                        boolean z16 = notifyPresenter.f116235i == 1;
                                        int i16 = z16 ? 16 : notifyPresenter.f116231e == 1 ? 14 : 15;
                                        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                                        finderMsgContract.getClass();
                                        int iF = finderMsgContract.f(ddVar);
                                        hashSet.add(Long.valueOf(ddVar.field_id));
                                        Context context = notifyViewCallback.f116277i;
                                        if (context != null) {
                                            m mVarC = n0.c(f3.class);
                                            o.f(mVarC, "getService(...)");
                                            f3 f3Var = (f3) mVarC;
                                            long j16 = i16;
                                            int i17 = notifyViewCallback.f116273e.f116231e;
                                            FinderContact finderContact = ddVar.field_contact;
                                            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                                                username = "";
                                            }
                                            f3.Mc(f3Var, context, j16, 2L, false, iF, 2, FinderMsgContract.j(finderMsgContract, context, i17, false, username, gVar.f355358d, z16, i16 == 15, false, false, j61.s0.CTRL_INDEX, null), 8, null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
            } else {
                o.o("recyclerView");
                throw null;
            }
        }

        @Override // s65.l1
        public void e(int i16) {
            m2.j(f116271t, "[onOverStop]", null);
            MMProcessBar mMProcessBar = this.f116279n;
            if (mMProcessBar != null) {
                mMProcessBar.d();
            }
        }

        @Override // s65.l1
        public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(f116271t, "[onOverEnd] dy=" + i17, null);
            return false;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            FragmentActivity activity = this.f116272d.getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            return (MMFragmentActivity) activity;
        }

        public final xn j() {
            NotifyPresenter notifyPresenter = this.f116273e;
            return new xn(notifyPresenter.f116231e, notifyPresenter.f116232f);
        }

        public final void l(String str, int i16, boolean z16) {
            v.V(new FinderNotifyContractNew$NotifyViewCallback$showRefreshTip$1(str, this, z16, i16));
        }
    }

    private FinderNotifyContractNew() {
    }
}
