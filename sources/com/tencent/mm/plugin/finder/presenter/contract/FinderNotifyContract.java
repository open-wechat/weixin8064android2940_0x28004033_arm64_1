package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.o1;
import androidx.recyclerview.widget.z;
import ap.i;
import ap.m0;
import c75.s;
import c75.s0;
import c75.w0;
import c75.y0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderMentionListStatusUpdateEvent;
import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.assist.j0;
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
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.wcdb.core.Database;
import com.tencent.wxmm.v2helper;
import dl.jc;
import dl.kc;
import dl.ld;
import dl2.x;
import dl2.y;
import fk2.f3;
import g32.d4;
import g32.w3;
import gj2.a;
import gj2.c;
import gl.dd;
import j42.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import k32.w;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import o55.r;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import oq4.l;
import org.json.JSONException;
import ph5.n0;
import pn2.l0;
import pp2.f5;
import pp2.xa;
import s65.a1;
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
import sf2.t3;
import sf2.u3;
import sf2.v3;
import sf2.x3;
import sf2.y3;
import sf2.z3;
import tw4.e1;
import tw4.t4;
import tw4.u7;
import us4.m;
import wq4.a94;
import wq4.c31;
import wq4.d94;
import wq4.i72;
import wq4.k92;
import wq4.ns0;
import wq4.oc2;
import wq4.p82;
import wq4.rh4;
import wq4.v82;
import wq4.v84;
import wq4.vv0;
import wq4.w82;
import wq4.x72;
import wq4.x82;
import wq4.x94;
import y42.t2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract;", "", "<init>", "()V", "NotifyPresenter", "NotifyViewCallback", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNotifyContract {

    /* renamed from: a, reason: collision with root package name */
    public static final FinderNotifyContract f116081a = new FinderNotifyContract();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f116082b = new ArrayList();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyPresenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyViewCallback;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class NotifyPresenter implements a {

        /* renamed from: d, reason: collision with root package name */
        public final int f116083d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f116084e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList f116085f;

        /* renamed from: g, reason: collision with root package name */
        public final String f116086g;

        /* renamed from: h, reason: collision with root package name */
        public final List f116087h;

        /* renamed from: i, reason: collision with root package name */
        public final ConcurrentHashMap f116088i;

        /* renamed from: m, reason: collision with root package name */
        public final ConcurrentHashMap f116089m;

        /* renamed from: n, reason: collision with root package name */
        public long f116090n;

        /* renamed from: o, reason: collision with root package name */
        public final ArrayList f116091o;

        /* renamed from: p, reason: collision with root package name */
        public FinderMsgOperateVM f116092p;

        /* renamed from: q, reason: collision with root package name */
        public final ArrayList f116093q;

        /* renamed from: r, reason: collision with root package name */
        public final FinderMsgUIItemBrowseStruct f116094r;

        /* renamed from: s, reason: collision with root package name */
        public final g f116095s;

        /* renamed from: t, reason: collision with root package name */
        public final FinderNotifyContract$NotifyPresenter$msgUpdateListener$1 f116096t;

        /* renamed from: u, reason: collision with root package name */
        public final FinderNotifyContract$NotifyPresenter$listStatusUpdateListener$1 f116097u;

        /* renamed from: v, reason: collision with root package name */
        public final FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1 f116098v;

        /* renamed from: w, reason: collision with root package name */
        public boolean f116099w;

        /* JADX WARN: Type inference failed for: r7v3, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$msgUpdateListener$1] */
        /* JADX WARN: Type inference failed for: r7v4, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$listStatusUpdateListener$1] */
        /* JADX WARN: Type inference failed for: r7v5, types: [com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1] */
        public NotifyPresenter(int i16, int[] requestScenes, ArrayList msgTypes) {
            o.g(requestScenes, "requestScenes");
            o.g(msgTypes, "msgTypes");
            this.f116083d = i16;
            this.f116084e = requestScenes;
            this.f116085f = msgTypes;
            this.f116086g = "Finder.NotifyPresenter." + hashCode();
            this.f116087h = new ArrayList();
            this.f116088i = new ConcurrentHashMap();
            this.f116089m = new ConcurrentHashMap();
            this.f116091o = new ArrayList();
            this.f116093q = new ArrayList();
            this.f116094r = new FinderMsgUIItemBrowseStruct();
            this.f116095s = h.a(new FinderNotifyContract$NotifyPresenter$finderUserName$2(this));
            final b0 b0Var = b0.f50648d;
            this.f116096t = new IListener<FinderMentionUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$msgUpdateListener$1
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
                    v.V(new FinderNotifyContract$NotifyPresenter$msgUpdateListener$1$callback$1(this.f116135d, event, kcVar.f213407a, kcVar.f213408b));
                    return false;
                }
            };
            this.f116097u = new IListener<FinderMentionListStatusUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$listStatusUpdateListener$1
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
                        final FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116122d;
                        Iterator it = ((ArrayList) notifyPresenter.f116087h).iterator();
                        final int i17 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i17 = -1;
                                break;
                            }
                            if (((Boolean) it.next()).booleanValue()) {
                                break;
                            }
                            i17++;
                        }
                        new zo.a(notifyPresenter.f116083d, notifyPresenter.f116084e[i17], (String) ((n) notifyPresenter.f116095s).getValue(), true).j().K(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$insertFoldedList$1
                            @Override // a65.a
                            public Object call(Object obj) {
                                ArrayList arrayList;
                                boolean z16;
                                Object objPrevious;
                                Iterator it5;
                                Object next;
                                LinkedList<p82> list;
                                f fVar = (f) obj;
                                if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                                    c31 c31Var = (c31) fVar.f66523d;
                                    FinderNotifyContract.NotifyPresenter notifyPresenter2 = notifyPresenter;
                                    ArrayList arrayList2 = notifyPresenter2.f116093q;
                                    int i18 = i17;
                                    Object obj2 = arrayList2.get(i18);
                                    o.f(obj2, "get(...)");
                                    final ArrayList arrayList3 = (ArrayList) obj2;
                                    final ArrayList arrayList4 = new ArrayList();
                                    w82 w82Var = (w82) c31Var.getCustom(1);
                                    x xVar = y.f214881a;
                                    if (w82Var == null || (list = w82Var.getList(0)) == null) {
                                        arrayList = null;
                                    } else {
                                        arrayList = new ArrayList();
                                        for (p82 p82Var : list) {
                                            o.d(p82Var);
                                            arrayList.add(xVar.k(notifyPresenter2.f116083d, p82Var, (String) ((n) notifyPresenter2.f116095s).getValue()));
                                        }
                                    }
                                    if (arrayList != null) {
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator it6 = arrayList.iterator();
                                        while (it6.hasNext()) {
                                            sf2.g gVarJ = xVar.j((dd) it6.next());
                                            if (gVarJ != null) {
                                                Iterator it7 = arrayList3.iterator();
                                                while (true) {
                                                    if (!it7.hasNext()) {
                                                        it5 = it6;
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it7.next();
                                                    it5 = it6;
                                                    if (((sf2.g) next).f355358d.field_svrMentionId == gVarJ.f355358d.field_svrMentionId) {
                                                        break;
                                                    }
                                                    it6 = it5;
                                                }
                                                if (next == null) {
                                                    gVarJ.f355361g = true;
                                                }
                                            } else {
                                                it5 = it6;
                                                gVarJ = null;
                                            }
                                            if (gVarJ != null) {
                                                arrayList5.add(gVarJ);
                                            }
                                            it6 = it5;
                                        }
                                        arrayList4.addAll(arrayList5);
                                    }
                                    x94 x94Var = (x94) notifyPresenter2.f116089m.get(Integer.valueOf(i18));
                                    if (x94Var != null) {
                                        ListIterator listIterator = arrayList4.listIterator(arrayList4.size());
                                        while (true) {
                                            if (!listIterator.hasPrevious()) {
                                                z16 = false;
                                                objPrevious = null;
                                                break;
                                            }
                                            objPrevious = listIterator.previous();
                                            z16 = false;
                                            if (((sf2.g) objPrevious).f355358d.field_svrMentionId > x94Var.getLong(0)) {
                                                break;
                                            }
                                        }
                                        sf2.g gVar = (sf2.g) objPrevious;
                                        if (gVar != null) {
                                            gVar.f355359e = true;
                                            gVar.f355360f = x94Var.getInteger(1) == 1 ? true : z16;
                                        }
                                    }
                                    c0 c0VarA = h0.a(new androidx.recyclerview.widget.b0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$insertFoldedList$1$result$1
                                        @Override // androidx.recyclerview.widget.b0
                                        public boolean a(int i19, int i26) {
                                            ArrayList arrayList6 = arrayList3;
                                            boolean z17 = ((sf2.g) arrayList6.get(i19)).f355359e;
                                            ArrayList arrayList7 = arrayList4;
                                            return z17 == ((sf2.g) arrayList7.get(i26)).f355359e && ((sf2.g) arrayList6.get(i19)).f355360f == ((sf2.g) arrayList7.get(i26)).f355360f;
                                        }

                                        @Override // androidx.recyclerview.widget.b0
                                        public boolean b(int i19, int i26) {
                                            return ((sf2.g) arrayList3.get(i19)).f355358d.field_svrMentionId == ((sf2.g) arrayList4.get(i26)).f355358d.field_svrMentionId;
                                        }

                                        @Override // androidx.recyclerview.widget.b0
                                        public int d() {
                                            return arrayList4.size();
                                        }

                                        @Override // androidx.recyclerview.widget.b0
                                        public int e() {
                                            return arrayList3.size();
                                        }
                                    }, true);
                                    final WxRecyclerAdapter wxRecyclerAdapter = ((FinderNotifyContract.NotifyViewCallback) notifyPresenter2.f116091o.get(i18)).f116164m;
                                    if (wxRecyclerAdapter != null) {
                                        arrayList3.clear();
                                        arrayList3.addAll(arrayList4);
                                        c0VarA.a(new o1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$insertFoldedList$1$1$1
                                            @Override // androidx.recyclerview.widget.o1
                                            public void a(int i19, int i26, Object obj3) {
                                                wxRecyclerAdapter.notifyItemRangeChanged(i19, i26, obj3);
                                            }

                                            @Override // androidx.recyclerview.widget.o1
                                            public void b(int i19, int i26) {
                                                wxRecyclerAdapter.notifyItemRangeInserted(i19, i26);
                                            }

                                            @Override // androidx.recyclerview.widget.o1
                                            public void c(int i19, int i26) {
                                                wxRecyclerAdapter.notifyItemRangeRemoved(i19, i26);
                                            }

                                            @Override // androidx.recyclerview.widget.o1
                                            public void d(int i19, int i26) {
                                                wxRecyclerAdapter.notifyItemMoved(i19, i26);
                                            }
                                        });
                                    }
                                }
                                return f0.f319900a;
                            }
                        });
                    }
                    return true;
                }
            };
            this.f116098v = new IListener<FinderThanksUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1
                {
                    this.__eventId = 1097932050;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                    o.g(event, "event");
                    ld ldVar = event.f51678g;
                    String str = ldVar != null ? ldVar.f213501c : null;
                    v.V(new FinderNotifyContract$NotifyPresenter$thanksUpdateListener$1$callback$1(this.f116152d, ldVar != null ? Long.valueOf(ldVar.f213499a) : null, str, ldVar != null ? Integer.valueOf(ldVar.f213502d) : null, event));
                    return false;
                }
            };
            int size = msgTypes.size();
            int i17 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                this.f116093q.add(new ArrayList());
                this.f116087h.add(Boolean.FALSE);
            }
            for (Object obj : this.f116093q) {
                int i19 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                m2.j(this.f116086g, "init containerList: item[" + i17 + "]: " + ((ArrayList) obj).hashCode(), null);
                i17 = i19;
            }
            this.f116099w = true;
        }

        public final void c(int i16) {
            MMActivity mMActivity;
            NotifyViewCallback notifyViewCallback = (NotifyViewCallback) n0.X(this.f116091o);
            x0 x0VarB = (notifyViewCallback == null || (mMActivity = notifyViewCallback.f116162h) == null) ? null : m.b(mMActivity);
            if (x0VarB == null) {
                m2.e(this.f116086g, "viewCallbacks.firstOrNull()?.getActivity()?.lifecycleScope is null", null);
            }
            int i17 = this.f116084e[i16];
            bv4.m mVarC = bv4.n0.c(i.class);
            o.f(mVarC, "getService(...)");
            i iVar = (i) mVarC;
            int i18 = this.f116083d;
            m0.e(iVar, i18, i17, i18 == 1 ? (String) ((n) this.f116095s).getValue() : "", null, new FinderNotifyContract$NotifyPresenter$doScene$1(x0VarB, this, i17, i16), new FinderNotifyContract$NotifyPresenter$doScene$2(this, i17, x0VarB, i16), 8, null);
            FinderNotifyContract finderNotifyContract = FinderNotifyContract.f116081a;
            long jUptimeMillis = SystemClock.uptimeMillis();
            finderNotifyContract.getClass();
            ArrayList arrayList = FinderNotifyContract.f116082b;
            if ((i16 >= 0 && i16 < arrayList.size() ? arrayList : null) != null) {
                arrayList.set(i16, Long.valueOf(jUptimeMillis));
            }
        }

        public final ArrayList e(int i16) {
            ArrayList arrayList = this.f116093q;
            ArrayList arrayList2 = (i16 >= 0 && i16 < arrayList.size() ? arrayList : null) != null ? (ArrayList) arrayList.get(i16) : null;
            return arrayList2 == null ? new ArrayList() : arrayList2;
        }

        public final NotifyViewCallback f(int i16) {
            ArrayList arrayList = this.f116091o;
            if (!(i16 >= 0 && i16 < arrayList.size())) {
                arrayList = null;
            }
            if (arrayList != null) {
                return (NotifyViewCallback) arrayList.get(i16);
            }
            return null;
        }

        public final void i(long j16, int i16, int i17, boolean z16, boolean z17, boolean z18) {
            v.J(null, new FinderNotifyContract$NotifyPresenter$loadDataAndRefresh$1(this, j16, i17, i16, z16, z17, z18));
        }

        public final void k(int i16, boolean z16) {
            NotifyViewCallback notifyViewCallbackF = f(i16);
            if (notifyViewCallbackF != null) {
                v.V(new FinderNotifyContract$NotifyViewCallback$showRefreshTip$1(null, notifyViewCallbackF, false, 0));
            }
            m2.j(this.f116086g, "requestRefresh " + i16 + ", " + z16, null);
            if (z16) {
                return;
            }
            c(i16);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyPresenter;", "Ls65/l1;", "UICallbackListener", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class NotifyViewCallback implements c, l1 {

        /* renamed from: d, reason: collision with root package name */
        public final int f116158d;

        /* renamed from: e, reason: collision with root package name */
        public final String f116159e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f116160f;

        /* renamed from: g, reason: collision with root package name */
        public final NotifyPresenter f116161g;

        /* renamed from: h, reason: collision with root package name */
        public final MMActivity f116162h;

        /* renamed from: i, reason: collision with root package name */
        public final View f116163i;

        /* renamed from: m, reason: collision with root package name */
        public WxRecyclerAdapter f116164m;

        /* renamed from: n, reason: collision with root package name */
        public RecyclerView f116165n;

        /* renamed from: o, reason: collision with root package name */
        public RefreshLoadMoreLayout f116166o;

        /* renamed from: p, reason: collision with root package name */
        public MMProcessBar f116167p;

        /* renamed from: q, reason: collision with root package name */
        public TextView f116168q;

        /* renamed from: r, reason: collision with root package name */
        public w3 f116169r;

        /* renamed from: s, reason: collision with root package name */
        public final UICallbackListener f116170s;

        /* renamed from: t, reason: collision with root package name */
        public of2.c f116171t;

        /* renamed from: u, reason: collision with root package name */
        public r f116172u;

        /* renamed from: v, reason: collision with root package name */
        public final int f116173v;

        /* renamed from: w, reason: collision with root package name */
        public final int f116174w;

        /* renamed from: x, reason: collision with root package name */
        public final int f116175x;

        /* renamed from: y, reason: collision with root package name */
        public final int f116176y;

        /* renamed from: z, reason: collision with root package name */
        public d4 f116177z;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyViewCallback$UICallbackListener;", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
        public interface UICallbackListener {
            void s(dd ddVar);
        }

        public NotifyViewCallback(MMActivity activity, View notifyView, NotifyPresenter presenter, UICallbackListener uICallbackListener, int i16) {
            o.g(activity, "activity");
            o.g(notifyView, "notifyView");
            o.g(presenter, "presenter");
            this.f116158d = i16;
            this.f116159e = "Finder.NotifyViewCallback." + hashCode();
            this.f116160f = true;
            this.f116161g = presenter;
            this.f116162h = activity;
            this.f116163i = notifyView;
            this.f116170s = uICallbackListener;
            this.f116173v = 100;
            this.f116174w = 101;
            this.f116175x = 102;
            this.f116176y = 103;
        }

        public static final void g(NotifyViewCallback notifyViewCallback, int i16) {
            MMActivity mMActivity = notifyViewCallback.f116162h;
            switch (i16) {
                case -8003:
                    e1.i(mMActivity, R.string.f47928f45, 0);
                    break;
                case -8002:
                    e1.i(mMActivity, R.string.cwu, 0);
                    break;
                case -8001:
                    e1.i(mMActivity, R.string.cv_, 0);
                    break;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:276:0x05d3  */
        /* JADX WARN: Removed duplicated region for block: B:284:0x05f4  */
        /* JADX WARN: Removed duplicated region for block: B:292:0x0615  */
        /* JADX WARN: Removed duplicated region for block: B:300:0x0636  */
        /* JADX WARN: Removed duplicated region for block: B:308:0x065d  */
        /* JADX WARN: Removed duplicated region for block: B:316:0x067f  */
        /* JADX WARN: Removed duplicated region for block: B:324:0x06a4  */
        /* JADX WARN: Removed duplicated region for block: B:332:0x06c5  */
        /* JADX WARN: Removed duplicated region for block: B:340:0x06e7  */
        /* JADX WARN: Removed duplicated region for block: B:348:0x0709  */
        /* JADX WARN: Removed duplicated region for block: B:358:0x0739  */
        /* JADX WARN: Removed duplicated region for block: B:368:0x07b9  */
        /* JADX WARN: Removed duplicated region for block: B:371:0x07c8  */
        /* JADX WARN: Removed duplicated region for block: B:374:0x07d6  */
        /* JADX WARN: Removed duplicated region for block: B:377:0x07e4  */
        /* JADX WARN: Removed duplicated region for block: B:380:0x07f2  */
        /* JADX WARN: Removed duplicated region for block: B:383:0x0810  */
        /* JADX WARN: Removed duplicated region for block: B:386:0x081f  */
        /* JADX WARN: Removed duplicated region for block: B:389:0x082b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final void j(com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback r24, boolean r25, com.tencent.mm.protocal.protobuf.FinderObject r26, long r27) {
            /*
                Method dump skipped, instructions count: 2137
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback.j(com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback, boolean, com.tencent.mm.protocal.protobuf.FinderObject, long):void");
        }

        @Override // s65.l1
        public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f116159e, "[onOverStart] dy=" + i17, null);
            MMProcessBar mMProcessBar = this.f116167p;
            if (mMProcessBar == null) {
                return false;
            }
            mMProcessBar.b(i17 / ((int) a3.f181960a.getResources().getDimension(R.dimen.f36502cj)));
            return false;
        }

        public final void b() {
            h42.n nVarM3;
            View view = this.f116163i;
            final RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e);
            this.f116166o = refreshLoadMoreLayout;
            if (this.f116160f) {
                if (refreshLoadMoreLayout != null) {
                    refreshLoadMoreLayout.setEnableRefresh(false);
                    refreshLoadMoreLayout.setEnableRefresh(false);
                    l();
                    refreshLoadMoreLayout.setLimitTopRequest(((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f36474bu)));
                    refreshLoadMoreLayout.setRefreshTargetY(((int) a3.f181960a.getResources().getDimension(R.dimen.f36539dj)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.f37309zi)));
                    refreshLoadMoreLayout.setDamping(1.85f);
                    this.f116167p = (MMProcessBar) view.findViewById(R.id.m6l);
                    refreshLoadMoreLayout.setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initRefreshLayout$2$1
                        @Override // s65.o3
                        public void b(int i16) {
                            boolean zB = zo.y.f446449t.b();
                            FinderNotifyContract.NotifyViewCallback notifyViewCallback = this;
                            if (zB) {
                                notifyViewCallback.f116161g.c(notifyViewCallback.f116158d);
                            } else {
                                FinderNotifyContract.NotifyPresenter notifyPresenter = notifyViewCallback.f116161g;
                                notifyPresenter.i(((sf2.g) n0.g0(notifyPresenter.e(notifyViewCallback.f116158d))).f355358d.field_id, 20, notifyViewCallback.f116158d, true, false, true);
                            }
                        }

                        @Override // s65.o3
                        public void c(q3 reason) {
                            o.g(reason, "reason");
                        }

                        @Override // s65.o3
                        public void d(int i16, l75.a aVar, boolean z16) {
                            refreshLoadMoreLayout.getRecyclerView().setItemAnimator(new l0());
                        }

                        @Override // s65.o3
                        public void e(q3 reason) {
                            o.g(reason, "reason");
                            final RefreshLoadMoreLayout refreshLoadMoreLayout2 = refreshLoadMoreLayout;
                            RefreshLoadMoreLayout.u(refreshLoadMoreLayout2, null, 1, null);
                            refreshLoadMoreLayout2.getRecyclerView().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initRefreshLayout$2$1$onRefreshEnd$1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    refreshLoadMoreLayout2.getRecyclerView().setItemAnimator(new z());
                                }
                            }, 1000L);
                        }
                    });
                    refreshLoadMoreLayout.setOverCallback(this);
                }
            } else if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableRefresh(false);
                l();
            }
            MMActivity context = this.f116162h;
            this.f116172u = new r(context);
            View viewFindViewById = view.findViewById(R.id.kge);
            o.f(viewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById;
            this.f116165n = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            TextView textView = (TextView) view.findViewById(R.id.kgf);
            this.f116168q = textView;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view2);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116189d;
                        notifyViewCallback.f116161g.k(notifyViewCallback.f116158d, false);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderNotifyContract$NotifyViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            }
            NotifyPresenter notifyPresenter = this.f116161g;
            if (notifyPresenter.f116083d == 2 && !zo.y.f446449t.b()) {
                this.f116171t = new of2.c(notifyPresenter.f116083d, null, context, this.f116166o);
            }
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initView$2
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (this.this$0.f116161g.f116083d == 2) {
                        if (type == x3.class.getName().hashCode()) {
                            return new xo(this.this$0.q());
                        }
                        if (type == t3.class.getName().hashCode()) {
                            return new qo(this.this$0.q());
                        }
                        if (type == j3.class.getName().hashCode()) {
                            xn xnVarQ = this.this$0.q();
                            FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.this$0;
                            return new wn(xnVarQ, new FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$1(notifyViewCallback), new FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$2(notifyViewCallback));
                        }
                        if (type == y3.class.getName().hashCode()) {
                            return new zo();
                        }
                        if (type == m3.class.getName().hashCode()) {
                            return new mo(this.this$0.q());
                        }
                        if (type == v3.class.getName().hashCode()) {
                            return new vo(this.this$0.q());
                        }
                        if (type == r3.class.getName().hashCode()) {
                            return new oo(this.this$0.q());
                        }
                        if (type == sf2.q3.class.getName().hashCode()) {
                            return new no(this.this$0.q());
                        }
                        if (type == sf2.w3.class.getName().hashCode()) {
                            return new wo();
                        }
                        if (type == sf2.o3.class.getName().hashCode()) {
                            return new ko(this.this$0.q());
                        }
                        if (type == l3.class.getName().hashCode()) {
                            return new cp(this.this$0.q());
                        }
                        if (type == p3.class.getName().hashCode()) {
                            return new jo(this.this$0.q());
                        }
                        if (type == u3.class.getName().hashCode()) {
                            return new to(this.this$0.q());
                        }
                        if (type == a4.class.getName().hashCode()) {
                            return new ep(this.this$0.q());
                        }
                        if (type == z3.class.getName().hashCode()) {
                            return new dp(this.this$0.q());
                        }
                        if (type == b4.class.getName().hashCode()) {
                            return new fp(this.this$0.q());
                        }
                        if (type == i3.class.getName().hashCode()) {
                            return new sn(this.this$0.q(), new FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$3(this.this$0));
                        }
                        k.a(this.this$0.f116159e, type);
                        return new l2();
                    }
                    a20 a20Var = a20.f118939a;
                    boolean z16 = ((Number) ((o32.g) ((n) a20.f119098k9).getValue()).p()).intValue() == 1;
                    if (type == x3.class.getName().hashCode()) {
                        return new xo(this.this$0.q());
                    }
                    if (type == t3.class.getName().hashCode()) {
                        return new qo(this.this$0.q());
                    }
                    if (type == k3.class.getName().hashCode()) {
                        return new fo(this.this$0.q());
                    }
                    if (type == j3.class.getName().hashCode()) {
                        return z16 ? new wn(this.this$0.q(), null, null, 6, null) : new tn(this.this$0.q());
                    }
                    if (type == y3.class.getName().hashCode()) {
                        return new zo();
                    }
                    if (type == m3.class.getName().hashCode()) {
                        return new io(this.this$0.q());
                    }
                    if (type == v3.class.getName().hashCode()) {
                        return new uo(this.this$0.q());
                    }
                    if (type == r3.class.getName().hashCode()) {
                        return new oo(this.this$0.q());
                    }
                    if (type == sf2.q3.class.getName().hashCode()) {
                        return new no(this.this$0.q());
                    }
                    if (type == sf2.w3.class.getName().hashCode()) {
                        return new wo();
                    }
                    if (type == n3.class.getName().hashCode()) {
                        return new ho(this.this$0.q());
                    }
                    if (type == p3.class.getName().hashCode()) {
                        return new jo(this.this$0.q());
                    }
                    if (type == u3.class.getName().hashCode()) {
                        return new to(this.this$0.q());
                    }
                    if (type == a4.class.getName().hashCode()) {
                        return new ep(this.this$0.q());
                    }
                    if (type == z3.class.getName().hashCode()) {
                        return new dp(this.this$0.q());
                    }
                    if (type == b4.class.getName().hashCode()) {
                        return new fp(this.this$0.q());
                    }
                    if (type == i3.class.getName().hashCode()) {
                        return new sn(this.this$0.q(), new FinderNotifyContract$NotifyViewCallback$initView$2$getItemConvert$4(this.this$0));
                    }
                    k.a(this.this$0.f116159e, type);
                    return new l2();
                }
            }, notifyPresenter.e(this.f116158d), true);
            this.f116164m = wxRecyclerAdapter;
            wxRecyclerAdapter.E = new y0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initView$3
                @Override // c75.y0
                public void a(RecyclerView recyclerView2, w0 data) {
                    o.g(recyclerView2, "recyclerView");
                    o.g(data, "data");
                    LinkedList<c75.x0> linkedList = data.f20470i;
                    for (c75.x0 x0Var : linkedList) {
                    }
                    FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116194a;
                    m2.j(notifyViewCallback.f116159e, "index " + notifyViewCallback.f116158d + " last firstVisibleItemPosition " + data.f20465d + "  lastVisibleItemPosition :" + data.f20466e + "    lastFirstVisibleItemPosition   " + data.f20463b + " lastLastVisibleItemPosition  " + data.f20464c + "  diffVisibleDataList.size:" + linkedList.size() + " acrossDataList " + data.f20468g.size() + "   visibleDataList:" + data.f20467f.size(), null);
                }
            };
            o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            if (jzVar != null && (nVarM3 = jzVar.M3(-1)) != null) {
                RecyclerView recyclerView2 = this.f116165n;
                if (recyclerView2 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                nVarM3.d(recyclerView2);
            }
            RecyclerView recyclerView3 = this.f116165n;
            if (recyclerView3 == null) {
                o.o("recyclerView");
                throw null;
            }
            recyclerView3.setAdapter(this.f116164m);
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f116164m;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20416o = new c75.x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initView$4
                    @Override // c75.x
                    public void y1(c2 adapter, View view2, int i16, h3 h3Var) throws JSONException {
                        FinderJumpInfo finderJumpInfo;
                        String username;
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view2, "view");
                        o.g(holder, "holder");
                        int iX = i16 - ((c75.n0) adapter).X();
                        if (iX >= 0) {
                            final FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116195d;
                            FinderNotifyContract.NotifyPresenter notifyPresenter2 = notifyViewCallback.f116161g;
                            int i17 = notifyViewCallback.f116158d;
                            if (iX >= notifyPresenter2.e(i17).size()) {
                                return;
                            }
                            FinderNotifyContract.NotifyPresenter notifyPresenter3 = notifyViewCallback.f116161g;
                            Object obj = notifyPresenter3.e(i17).get(iX);
                            o.f(obj, "get(...)");
                            sf2.g gVar = (sf2.g) obj;
                            FinderNotifyContract.NotifyViewCallback.UICallbackListener uICallbackListener = notifyViewCallback.f116170s;
                            final dd ddVar = gVar.f355358d;
                            if (uICallbackListener != null) {
                                uICallbackListener.s(ddVar);
                            }
                            m2.j(notifyViewCallback.f116159e, "onClick " + iX + " id:" + ddVar.field_id + " commentId:" + ddVar.field_commentId, null);
                            int i18 = ddVar.field_jumpType;
                            Context context2 = holder.f20431e;
                            if (i18 == 1) {
                                t2 t2Var = t2.f429717a;
                                MMActivity mMActivity = notifyViewCallback.f116162h;
                                FinderJumpInfo field_jumpInfo = ddVar.field_jumpInfo;
                                o.f(field_jumpInfo, "field_jumpInfo");
                                t2.g(t2Var, mMActivity, new y42.l0(field_jumpInfo), 0, null, 12, null);
                            } else if (notifyPresenter3.f116083d != 1 || notifyPresenter3.f116084e[i17] != 1 || iX != 0) {
                                int i19 = ddVar.field_type;
                                dd ddVar2 = gVar.f355358d;
                                MMActivity mMActivity2 = notifyViewCallback.f116162h;
                                if (i19 == 1) {
                                    ((f3) bv4.n0.c(f3.class)).Qb(ddVar.field_type, i17 + 1, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                    ((j0) bv4.n0.c(j0.class)).Hb(mMActivity2, null);
                                } else {
                                    bv4.m mVarC = bv4.n0.c(i.class);
                                    o.f(mVarC, "getService(...)");
                                    a20 a20Var = a20.f118939a;
                                    if (((Boolean) a20Var.x().p()).booleanValue() && ddVar.field_jumpType == 3) {
                                        gm2.h.f254567a.b(new WeakReference(mMActivity2), ddVar.field_extInfo.getLong(7), ddVar.field_commentId);
                                    } else {
                                        bv4.m mVarC2 = bv4.n0.c(i.class);
                                        o.f(mVarC2, "getService(...)");
                                        if (((Boolean) a20Var.x().p()).booleanValue() && gm2.h.f254567a.d(ddVar)) {
                                            gm2.h.c(new WeakReference(mMActivity2), ddVar, iX, gVar);
                                        } else {
                                            int i26 = ddVar.field_type;
                                            fz fzVar = jz.f126821y1;
                                            int i27 = notifyPresenter3.f116083d;
                                            if (i26 == 10 || i26 == 11) {
                                                if (i26 == 11 && !x8.K0(ddVar.field_username)) {
                                                    Intent intent = new Intent();
                                                    FinderMsgContract.f115902a.v(intent, i27, i17);
                                                    intent.putExtra("finder_username", ddVar.field_username);
                                                    o.f(context2, "getContext(...)");
                                                    fz.e(fzVar, context2, intent, 0L, null, 0, 9, false, 0, 192, null);
                                                    ((j0) bv4.n0.c(j0.class)).pe(context2, intent);
                                                }
                                            } else if (i26 == 17) {
                                                Intent intent2 = new Intent();
                                                j0 j0Var = (j0) bv4.n0.c(j0.class);
                                                o.f(context2, "getContext(...)");
                                                j0Var.rf(context2, intent2);
                                            } else if (i26 == 2 && (ddVar.field_extFlag & 16) > 0) {
                                                ((f3) bv4.n0.c(f3.class)).Rb(ddVar.field_type, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                                if (!FinderMsgContract.f115902a.m(mMActivity2, ddVar, i27)) {
                                                    w3 w3Var = notifyViewCallback.f116169r;
                                                    if (w3Var != null) {
                                                        w3Var.e();
                                                    }
                                                    d4 d4Var = notifyViewCallback.f116177z;
                                                    if (d4Var != null) {
                                                        d4Var.e();
                                                    }
                                                    long j16 = ddVar.field_refVideoObjectId;
                                                    String str = "";
                                                    String field_refVideoObjectNonceId = ddVar.field_refVideoObjectNonceId;
                                                    o.f(field_refVideoObjectNonceId, "field_refVideoObjectNonceId");
                                                    int i28 = 0;
                                                    jz jzVar2 = (jz) d05.z.f207384a.a(mMActivity2).a(jz.class);
                                                    d4 d4Var2 = new d4(j16, str, field_refVideoObjectNonceId, i28, jzVar2 != null ? jzVar2.J3() : null, 8, null);
                                                    notifyViewCallback.f116177z = d4Var2;
                                                    ma5.g gVarJ = d4Var2.j();
                                                    gVarJ.m(mMActivity2);
                                                    gVarJ.s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$checkMegaVideoDetail$1
                                                        @Override // a65.a
                                                        public Object call(Object obj2) {
                                                            d94 d94Var;
                                                            d94 d94Var2;
                                                            f fVar = (f) obj2;
                                                            final dd ddVar3 = ddVar;
                                                            final FinderNotifyContract.NotifyViewCallback notifyViewCallback2 = notifyViewCallback;
                                                            if (fVar == null) {
                                                                m2.j(notifyViewCallback2.f116159e, "result == null id " + ddVar3.field_id + " content " + x8.G1(ddVar3.field_content), null);
                                                            } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                                                                String str2 = notifyViewCallback2.f116159e;
                                                                StringBuilder sb6 = new StringBuilder("get mega video detail success, id = ");
                                                                d4 d4Var3 = notifyViewCallback2.f116177z;
                                                                sb6.append(d4Var3 != null ? Long.valueOf(d4Var3.f235422t) : null);
                                                                m2.j(str2, sb6.toString(), null);
                                                                x72 x72Var = new x72();
                                                                com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
                                                                o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                                                                x72Var.set(0, (v84) ((a94) fVar2).getCustom(1));
                                                                com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
                                                                o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                                                                x72Var.set(1, (FinderContact) ((a94) fVar3).getCustom(2));
                                                                FinderNotifyContract.NotifyPresenter notifyPresenter4 = notifyViewCallback2.f116161g;
                                                                int i29 = notifyPresenter4.f116083d == 1 ? 7 : 5;
                                                                v84 v84Var = (v84) x72Var.getCustom(0);
                                                                if (v84Var != null && (d94Var = (d94) v84Var.getCustom(18)) != null) {
                                                                    long j17 = d94Var.getLong(0);
                                                                    v84 v84Var2 = (v84) x72Var.getCustom(0);
                                                                    String string = (v84Var2 == null || (d94Var2 = (d94) v84Var2.getCustom(18)) == null) ? null : d94Var2.getString(1);
                                                                    int i36 = notifyPresenter4.f116083d;
                                                                    MMActivity context3 = notifyViewCallback2.f116162h;
                                                                    o.g(context3, "context");
                                                                    jz jzVar3 = (jz) d05.z.f207384a.a(context3).a(jz.class);
                                                                    w3 w3Var2 = new w3(j17, string, i29, i36, "", true, null, null, 0L, null, false, false, null, jzVar3 != null ? jzVar3.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
                                                                    notifyViewCallback2.f116169r = w3Var2;
                                                                    w3Var2.j().s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$checkMegaVideoDetail$1$1$1
                                                                        /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
                                                                        @Override // a65.a
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                                                                        */
                                                                        public java.lang.Object call(java.lang.Object r9) throws org.json.JSONException {
                                                                            /*
                                                                                r8 = this;
                                                                                com.tencent.mm.modelbase.f r9 = (com.tencent.mm.modelbase.f) r9
                                                                                r0 = 0
                                                                                gl.dd r1 = r2
                                                                                com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback r2 = r1
                                                                                if (r9 != 0) goto L2e
                                                                                java.lang.String r9 = r2.f116159e
                                                                                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                                                                                java.lang.String r3 = "result == null id "
                                                                                r2.<init>(r3)
                                                                                long r3 = r1.field_id
                                                                                r2.append(r3)
                                                                                java.lang.String r3 = " content "
                                                                                r2.append(r3)
                                                                                java.lang.String r1 = r1.field_content
                                                                                java.lang.String r1 = com.tencent.mm.sdk.platformtools.x8.G1(r1)
                                                                                r2.append(r1)
                                                                                java.lang.String r1 = r2.toString()
                                                                                com.tencent.mm.sdk.platformtools.m2.j(r9, r1, r0)
                                                                                goto Ld2
                                                                            L2e:
                                                                                int r3 = r9.f66520a
                                                                                if (r3 != 0) goto L36
                                                                                int r4 = r9.f66521b
                                                                                if (r4 == 0) goto L3e
                                                                            L36:
                                                                                int r4 = r9.f66521b
                                                                                boolean r3 = j42.o.b(r3, r4)
                                                                                if (r3 == 0) goto Lcd
                                                                            L3e:
                                                                                com.tencent.mm.protobuf.f r9 = r9.f66523d
                                                                                wq4.wz0 r9 = (wq4.wz0) r9
                                                                                r3 = 2
                                                                                com.tencent.mm.protobuf.f r9 = r9.getCustom(r3)
                                                                                com.tencent.mm.protocal.protobuf.FinderObject r9 = (com.tencent.mm.protocal.protobuf.FinderObject) r9
                                                                                if (r9 == 0) goto Ld2
                                                                                android.content.Intent r3 = new android.content.Intent
                                                                                r3.<init>()
                                                                                com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract r4 = com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract.f115902a
                                                                                com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter r5 = r2.f116161g
                                                                                int r5 = r5.f116083d
                                                                                int r6 = r2.f116158d
                                                                                r4.v(r3, r5, r6)
                                                                                java.lang.String r5 = "feed_object_id"
                                                                                long r6 = r9.getId()
                                                                                r3.putExtra(r5, r6)
                                                                                java.lang.String r5 = "feed_object_nonceid"
                                                                                java.lang.String r6 = r9.getObjectNonceId()
                                                                                r3.putExtra(r5, r6)
                                                                                long r5 = r1.field_id
                                                                                java.lang.String r7 = "mention_id"
                                                                                r3.putExtra(r7, r5)
                                                                                java.lang.String r5 = "mention_create_time"
                                                                                int r6 = r1.field_createTime
                                                                                r3.putExtra(r5, r6)
                                                                                com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter r5 = r2.f116161g
                                                                                int r6 = r5.f116083d
                                                                                java.lang.String r7 = "from_scene"
                                                                                r3.putExtra(r7, r6)
                                                                                com.tencent.mm.protocal.protobuf.FinderContact r6 = r9.getContact()
                                                                                if (r6 == 0) goto L90
                                                                                java.lang.String r6 = r6.getUsername()
                                                                                if (r6 != 0) goto L92
                                                                            L90:
                                                                                java.lang.String r6 = ""
                                                                            L92:
                                                                                java.lang.String r7 = "feed_username"
                                                                                r3.putExtra(r7, r6)
                                                                                int r5 = r5.f116083d
                                                                                r6 = 1
                                                                                com.tencent.mm.ui.MMActivity r2 = r2.f116162h
                                                                                if (r5 != r6) goto Lb3
                                                                                com.tencent.mm.protocal.protobuf.FinderContact r9 = r9.getContact()
                                                                                if (r9 == 0) goto La8
                                                                                java.lang.String r0 = r9.getUsername()
                                                                            La8:
                                                                                java.lang.String r9 = np2.c.e(r2)
                                                                                boolean r9 = com.tencent.mm.sdk.platformtools.x8.D0(r0, r9)
                                                                                if (r9 == 0) goto Lb3
                                                                                goto Lb4
                                                                            Lb3:
                                                                                r6 = 0
                                                                            Lb4:
                                                                                java.lang.String r9 = "feed_is_self"
                                                                                r3.putExtra(r9, r6)
                                                                                r4.s(r3, r1)
                                                                                com.tencent.mm.plugin.finder.viewmodel.component.fz r9 = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1
                                                                                r9.c(r2, r3)
                                                                                java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r9 = com.tencent.mm.plugin.finder.assist.j0.class
                                                                                bv4.m r9 = bv4.n0.c(r9)
                                                                                com.tencent.mm.plugin.finder.assist.j0 r9 = (com.tencent.mm.plugin.finder.assist.j0) r9
                                                                                r9.Jd(r2, r3)
                                                                                goto Ld2
                                                                            Lcd:
                                                                                int r9 = r9.f66521b
                                                                                com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback.g(r2, r9)
                                                                            Ld2:
                                                                                oh5.f0 r9 = oh5.f0.f319900a
                                                                                return r9
                                                                            */
                                                                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$checkMegaVideoDetail$1$1$1.call(java.lang.Object):java.lang.Object");
                                                                        }
                                                                    });
                                                                }
                                                            } else {
                                                                FinderNotifyContract.NotifyViewCallback.g(notifyViewCallback2, fVar.f66521b);
                                                            }
                                                            return f0.f319900a;
                                                        }
                                                    });
                                                }
                                            } else if (i26 == 18) {
                                                ((f3) bv4.n0.c(f3.class)).Qb(ddVar.field_type, i17 + 1, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                                w3 w3Var2 = notifyViewCallback.f116169r;
                                                if (w3Var2 != null) {
                                                    w3Var2.e();
                                                }
                                                x82 x82Var = ddVar.field_thankInfo;
                                                boolean z16 = false;
                                                if (x82Var != null && x82Var.getInteger(0) == 1) {
                                                    z16 = true;
                                                }
                                                if (z16) {
                                                    Intent intent3 = new Intent();
                                                    FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                                                    finderMsgContract.v(intent3, i27, i17);
                                                    intent3.putExtra("finder_username", ddVar.field_username);
                                                    intent3.putExtra("key_profile_mention_id", ddVar.field_id);
                                                    intent3.putExtra("key_profile_mention_create_time", ddVar.field_createTime);
                                                    intent3.putExtra("key_profile_mention_from_scene", i27);
                                                    intent3.putExtra("emFinderWxMsgFromIsThank", true);
                                                    finderMsgContract.s(intent3, ddVar);
                                                    o.f(context2, "getContext(...)");
                                                    fz.e(fzVar, context2, intent3, 0L, null, 0, 36, false, 0, 192, null);
                                                    ((j0) bv4.n0.c(j0.class)).pe(context2, intent3);
                                                } else {
                                                    notifyViewCallback.p(ddVar);
                                                }
                                            } else if (i26 == 33) {
                                                ((f3) bv4.n0.c(f3.class)).Qb(ddVar.field_type, i17 + 1, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                                w3 w3Var3 = notifyViewCallback.f116169r;
                                                if (w3Var3 != null) {
                                                    w3Var3.e();
                                                }
                                                notifyViewCallback.p(ddVar);
                                            } else if (i26 == 39 || i26 == 40) {
                                                notifyViewCallback.p(ddVar);
                                            } else if (i26 != 4) {
                                                ((f3) bv4.n0.c(f3.class)).Qb(ddVar.field_type, i17 + 1, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                                if (!FinderMsgContract.f115902a.m(mMActivity2, ddVar, i27)) {
                                                    w3 w3Var4 = notifyViewCallback.f116169r;
                                                    if (w3Var4 != null) {
                                                        w3Var4.e();
                                                    }
                                                    notifyViewCallback.p(ddVar);
                                                }
                                            } else {
                                                ((f3) bv4.n0.c(f3.class)).Qb(ddVar.field_type, i17 + 1, ddVar.D0() ? 1 : 0, ddVar.E0(), ddVar2.field_objectId);
                                                oc2 oc2Var = ddVar.field_notify;
                                                if (oc2Var != null) {
                                                    int integer = oc2Var.getInteger(2);
                                                    if (integer == 1) {
                                                        ((oc) ((b5) bv4.n0.c(b5.class))).Fa(notifyViewCallback.f116162h, oc2Var.getString(4), "", 0, 0, oc2Var.getString(3), new AppBrandStatObject());
                                                    } else if (integer == 2) {
                                                        Intent intent4 = new Intent();
                                                        intent4.putExtra("rawUrl", oc2Var.getString(3));
                                                        l.j(mMActivity2, "webview", ".ui.tools.WebViewUI", intent4, null);
                                                    } else if (integer == 3 || integer == 4) {
                                                        if (i27 == 2) {
                                                            w3 w3Var5 = notifyViewCallback.f116169r;
                                                            if (w3Var5 != null) {
                                                                w3Var5.e();
                                                            }
                                                            notifyViewCallback.p(ddVar);
                                                        }
                                                    } else if (integer == 6 && i27 == 2 && (finderJumpInfo = (FinderJumpInfo) oc2Var.getCustom(7)) != null) {
                                                        t2 t2Var2 = t2.f429717a;
                                                        o.f(context2, "getContext(...)");
                                                        t2.g(t2Var2, context2, new y42.l0(finderJumpInfo), 0, null, 12, null);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            long j17 = notifyPresenter3.f116083d == 2 ? 15L : 14L;
                            FinderMsgContract finderMsgContract2 = FinderMsgContract.f115902a;
                            o.f(context2, "getContext(...)");
                            int i29 = notifyPresenter3.f116083d;
                            FinderContact finderContact = ddVar.field_contact;
                            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                                username = "";
                            }
                            String strJ = FinderMsgContract.j(finderMsgContract2, context2, i29, false, username, ddVar, false, false, true, false, 356, null);
                            bv4.m mVarC3 = bv4.n0.c(f3.class);
                            o.f(mVarC3, "getService(...)");
                            f3.Mc((f3) mVarC3, notifyViewCallback.f116162h, j17, 1L, false, notifyPresenter3.f116083d, 2, strJ, 8, null);
                        }
                    }
                };
            }
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.f20415n = new c75.y() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$initView$5
                    @Override // c75.y
                    public boolean e(c2 adapter, final View view2, int i16, h3 h3Var) throws Resources.NotFoundException {
                        s0 holder = (s0) h3Var;
                        o.g(adapter, "adapter");
                        o.g(view2, "view");
                        o.g(holder, "holder");
                        final int iX = i16 - ((c75.n0) adapter).X();
                        if (iX < 0) {
                            return true;
                        }
                        final FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116196d;
                        FinderNotifyContract.NotifyPresenter notifyPresenter2 = notifyViewCallback.f116161g;
                        final int i17 = notifyViewCallback.f116158d;
                        if (iX >= notifyPresenter2.e(i17).size()) {
                            return true;
                        }
                        Object obj = notifyViewCallback.f116161g.e(i17).get(iX);
                        o.f(obj, "get(...)");
                        StringBuilder sb6 = new StringBuilder("onLongClick ");
                        sb6.append(iX);
                        sb6.append(" id:");
                        final dd ddVar = ((sf2.g) obj).f355358d;
                        sb6.append(ddVar.field_id);
                        sb6.append(" commentId:");
                        sb6.append(ddVar.field_commentId);
                        m2.j(notifyViewCallback.f116159e, sb6.toString(), null);
                        r rVar = notifyViewCallback.f116172u;
                        if (rVar == null) {
                            o.o("popupMenu");
                            throw null;
                        }
                        rVar.a();
                        r rVar2 = notifyViewCallback.f116172u;
                        if (rVar2 != null) {
                            rVar2.h(view2, new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$1
                                @Override // android.view.View.OnCreateContextMenuListener
                                public final void onCreateContextMenu(ContextMenu contextMenu, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                                    String string;
                                    FinderNotifyContract.NotifyViewCallback notifyViewCallback2 = notifyViewCallback;
                                    dd ddVar2 = ddVar;
                                    View view4 = view2;
                                    if (i17 == 1) {
                                        notifyViewCallback2.getClass();
                                        v82 v82Var = ddVar2.field_extInfo;
                                        if (v82Var == null || (string = v82Var.getString(0)) == null) {
                                            string = "";
                                        }
                                        if (!o.b(string, "music")) {
                                            contextMenu.add(0, notifyViewCallback2.f116174w, 0, view4.getResources().getString(R.string.cki));
                                        }
                                    }
                                    contextMenu.add(1, notifyViewCallback2.f116173v, 0, view4.getResources().getString(R.string.ev_));
                                    if (v.y(ddVar2.field_extFlag, 8192)) {
                                        String str = ddVar2.field_silentMentionEntityId;
                                        if (str == null || str.length() == 0) {
                                            return;
                                        }
                                        int i18 = ddVar2.field_isSilentMention;
                                        if (i18 == 0) {
                                            contextMenu.add(2, 102, 0, view4.getResources().getString(R.string.mqr));
                                        } else if (i18 == 1) {
                                            contextMenu.add(2, 103, 0, view4.getResources().getString(R.string.mqs));
                                        }
                                    }
                                }
                            }, new t4() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lwq4/vv0;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2$1, reason: invalid class name */
                                final class AnonymousClass1 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116205d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116206e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f116207f;

                                    /* renamed from: g, reason: collision with root package name */
                                    public final /* synthetic */ int f116208g;

                                    /* renamed from: h, reason: collision with root package name */
                                    public final /* synthetic */ int f116209h;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(qp2.f fVar, FinderNotifyContract.NotifyViewCallback notifyViewCallback, dd ddVar, int i16, int i17) {
                                        super(1);
                                        this.f116205d = fVar;
                                        this.f116206e = notifyViewCallback;
                                        this.f116207f = ddVar;
                                        this.f116208g = i16;
                                        this.f116209h = i17;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        vv0 it = (vv0) obj;
                                        o.g(it, "it");
                                        this.f116205d.b();
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116206e;
                                        String str = notifyViewCallback.f116159e;
                                        StringBuilder sb6 = new StringBuilder("mentionId: ");
                                        dd ddVar = this.f116207f;
                                        sb6.append(ddVar.field_id);
                                        m2.j(str, sb6.toString(), null);
                                        x xVar = y.f214881a;
                                        FinderNotifyContract.NotifyPresenter notifyPresenter = notifyViewCallback.f116161g;
                                        xVar.a(ddVar, notifyPresenter.f116083d);
                                        ArrayList arrayListE = notifyPresenter.e(this.f116208g);
                                        int i16 = this.f116209h;
                                        arrayListE.remove(i16);
                                        WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116164m;
                                        if (wxRecyclerAdapter != null) {
                                            wxRecyclerAdapter.notifyItemRemoved(i16);
                                        }
                                        MMActivity mMActivity = notifyViewCallback.f116162h;
                                        u7.makeText(mMActivity, mMActivity.getResources().getString(R.string.erj), 0).show();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/modelbase/f;", "Lwq4/vv0;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/modelbase/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2$2, reason: invalid class name */
                                final class AnonymousClass2 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116210d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116211e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f116212f;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass2(qp2.f fVar, FinderNotifyContract.NotifyViewCallback notifyViewCallback, dd ddVar) {
                                        super(1);
                                        this.f116210d = fVar;
                                        this.f116211e = notifyViewCallback;
                                        this.f116212f = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        this.f116210d.b();
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116211e;
                                        m2.j(notifyViewCallback.f116159e, "del mention network error!: " + this.f116212f.field_id, null);
                                        MMActivity mMActivity = notifyViewCallback.f116162h;
                                        u7.makeText(mMActivity, mMActivity.getResources().getString(R.string.eri), 0).show();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2$3, reason: invalid class name */
                                final class AnonymousClass3 extends q implements di5.a {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ qp2.f f116213d;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass3(qp2.f fVar) {
                                        super(0);
                                        this.f116213d = fVar;
                                    }

                                    @Override // di5.a
                                    public Object invoke() {
                                        this.f116213d.b();
                                        return f0.f319900a;
                                    }
                                }

                                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "opType", "Loh5/f0;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2$5, reason: invalid class name */
                                final class AnonymousClass5 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116215d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ int f116216e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f116217f;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass5(FinderNotifyContract.NotifyViewCallback notifyViewCallback, int i16, dd ddVar) {
                                        super(1);
                                        this.f116215d = notifyViewCallback;
                                        this.f116216e = i16;
                                        this.f116217f = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        ((Number) obj).intValue();
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116215d;
                                        int i16 = 0;
                                        for (Object obj2 : notifyViewCallback.f116161g.e(this.f116216e)) {
                                            int i17 = i16 + 1;
                                            if (i16 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            sf2.g gVar = (sf2.g) obj2;
                                            if (o.b(gVar.f355358d.field_silentMentionEntityId, this.f116217f.field_silentMentionEntityId)) {
                                                gVar.f355358d.field_isSilentMention = 1;
                                                WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116164m;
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
                                /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2$6, reason: invalid class name */
                                final class AnonymousClass6 extends q implements di5.l {

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116218d;

                                    /* renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ int f116219e;

                                    /* renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ dd f116220f;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(FinderNotifyContract.NotifyViewCallback notifyViewCallback, int i16, dd ddVar) {
                                        super(1);
                                        this.f116218d = notifyViewCallback;
                                        this.f116219e = i16;
                                        this.f116220f = ddVar;
                                    }

                                    @Override // di5.l
                                    public Object invoke(Object obj) {
                                        ((Number) obj).intValue();
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116218d;
                                        int i16 = 0;
                                        for (Object obj2 : notifyViewCallback.f116161g.e(this.f116219e)) {
                                            int i17 = i16 + 1;
                                            if (i16 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            sf2.g gVar = (sf2.g) obj2;
                                            if (o.b(gVar.f355358d.field_silentMentionEntityId, this.f116220f.field_silentMentionEntityId)) {
                                                gVar.f355358d.field_isSilentMention = 0;
                                                WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116164m;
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
                                    final FinderNotifyContract.NotifyViewCallback notifyViewCallback2 = notifyViewCallback;
                                    int i19 = notifyViewCallback2.f116173v;
                                    int i26 = i17;
                                    dd ddVar2 = ddVar;
                                    if (itemId == i19) {
                                        ((f3) bv4.n0.c(f3.class)).cb(1, 1, ddVar2.field_type);
                                        zo.x xVar = zo.y.f446449t;
                                        FinderNotifyContract.NotifyPresenter notifyPresenter3 = notifyViewCallback2.f116161g;
                                        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(zo.x.e(xVar, notifyPresenter3.f116083d, notifyPresenter3.f116084e[i26], np2.c.e(notifyViewCallback2.f116162h), false, 8, null));
                                        String strE = notifyViewCallback2.f116161g.f116083d == 1 ? np2.c.e(notifyViewCallback2.f116162h) : "";
                                        qp2.c cVar = qp2.f.f338740d;
                                        MMActivity mMActivity = notifyViewCallback2.f116162h;
                                        qp2.f fVarA = qp2.c.a(cVar, mMActivity, mMActivity.getResources().getString(R.string.f9y), 200L, null, 8, null);
                                        fVarA.a();
                                        bv4.m mVarC = bv4.n0.c(i.class);
                                        o.f(mVarC, "getService(...)");
                                        i iVar = (i) mVarC;
                                        dd ddVar3 = ddVar;
                                        long j16 = ddVar3.field_id;
                                        long j17 = ddVar3.field_objectId;
                                        long j18 = ddVar3.field_commentId;
                                        int i27 = ddVar3.field_type;
                                        long j19 = ddVar3.field_svrMentionId;
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback3 = notifyViewCallback;
                                        m0.d(iVar, strE, j16, null, j17, j18, gVarB, i27, j19, new AnonymousClass1(fVarA, notifyViewCallback3, ddVar3, i17, iX), new AnonymousClass2(fVarA, notifyViewCallback3, ddVar3), new AnonymousClass3(fVarA));
                                        return;
                                    }
                                    if (itemId == notifyViewCallback2.f116174w) {
                                        ((f3) bv4.n0.c(f3.class)).cb(1, 2, ddVar2.field_type);
                                        ((f5) bv4.n0.c(f5.class)).getClass();
                                        w wVar = w.f286066e;
                                        long j26 = ddVar2.field_commentId;
                                        long j27 = ddVar2.field_objectId;
                                        String field_objectNonceId = ddVar2.field_objectNonceId;
                                        o.f(field_objectNonceId, "field_objectNonceId");
                                        wVar.t(j26, j27, field_objectNonceId, true, new xa() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$onLongClick$2.4
                                            @Override // pp2.xa
                                            public void i5(Object obj2, ns0 ret) {
                                                k92 req = (k92) obj2;
                                                o.g(req, "req");
                                                o.g(ret, "ret");
                                                int integer = ret.getInteger(1);
                                                FinderNotifyContract.NotifyViewCallback notifyViewCallback4 = notifyViewCallback2;
                                                if (integer == 0) {
                                                    m2.j(notifyViewCallback4.f116159e, "MENU_ID_BLOCK_MENTION list succ", null);
                                                    MMActivity mMActivity2 = notifyViewCallback4.f116162h;
                                                    u7.makeText(mMActivity2, mMActivity2.getResources().getString(R.string.e7g), 0).show();
                                                } else {
                                                    m2.j(notifyViewCallback4.f116159e, "MENU_ID_BLOCK_MENTION failed:" + ret.getInteger(1), null);
                                                    MMActivity mMActivity3 = notifyViewCallback4.f116162h;
                                                    u7.makeText(mMActivity3, mMActivity3.getResources().getString(R.string.e7h), 0).show();
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    int i28 = notifyViewCallback2.f116175x;
                                    b32.r rVar3 = b32.r.f11603a;
                                    if (itemId == i28) {
                                        ((f5) bv4.n0.c(f5.class)).getClass();
                                        MMActivity mMActivity2 = notifyViewCallback2.f116162h;
                                        rVar3.c(mMActivity2, 1, ddVar2.field_svrMentionId, np2.c.e(mMActivity2), new AnonymousClass5(notifyViewCallback2, i26, ddVar2));
                                    } else if (itemId == notifyViewCallback2.f116176y) {
                                        ((f5) bv4.n0.c(f5.class)).getClass();
                                        MMActivity mMActivity3 = notifyViewCallback2.f116162h;
                                        rVar3.c(mMActivity3, 2, ddVar2.field_svrMentionId, np2.c.e(mMActivity3), new AnonymousClass6(notifyViewCallback2, i26, ddVar2));
                                    }
                                }
                            }, TouchableLayout.f200170d, TouchableLayout.f200171e);
                            return true;
                        }
                        o.o("popupMenu");
                        throw null;
                    }
                };
            }
            RecyclerView recyclerView4 = this.f116165n;
            if (recyclerView4 != null) {
                a1.g(recyclerView4, new s65.m0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$reportExpose$1

                    /* renamed from: a, reason: collision with root package name */
                    public final HashSet f116222a = new HashSet();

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
                                    HashSet hashSet = this.f116222a;
                                    dd ddVar = gVar.f355358d;
                                    if (!hashSet.contains(Long.valueOf(ddVar.field_id))) {
                                        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116223b;
                                        m2.j(notifyViewCallback.f116159e, "onChildExposeChanged:" + s0Var.getAdapterPosition(), null);
                                        FinderNotifyContract.NotifyPresenter notifyPresenter2 = notifyViewCallback.f116161g;
                                        int i16 = notifyPresenter2.f116083d == 1 ? 14 : 15;
                                        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                                        finderMsgContract.getClass();
                                        int iF = finderMsgContract.f(ddVar);
                                        hashSet.add(Long.valueOf(ddVar.field_id));
                                        bv4.m mVarC = bv4.n0.c(f3.class);
                                        o.f(mVarC, "getService(...)");
                                        f3 f3Var = (f3) mVarC;
                                        MMActivity mMActivity = notifyViewCallback.f116162h;
                                        long j16 = i16;
                                        int i17 = notifyPresenter2.f116083d;
                                        FinderContact finderContact = ddVar.field_contact;
                                        if (finderContact == null || (username = finderContact.getUsername()) == null) {
                                            username = "";
                                        }
                                        f3.Mc(f3Var, mMActivity, j16, 2L, false, iF, 2, FinderMsgContract.j(finderMsgContract, mMActivity, i17, false, username, gVar.f355358d, false, i16 == 15, false, false, v2helper.EMethodSetPlayerPreCorrectCofOn, null), 8, null);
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
            m2.j(this.f116159e, "[onOverStop]", null);
            MMProcessBar mMProcessBar = this.f116167p;
            if (mMProcessBar != null) {
                mMProcessBar.d();
            }
        }

        @Override // s65.l1
        public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
            m2.j(this.f116159e, "[onOverEnd] dy=" + i17, null);
            return false;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f116162h;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void l() throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 362
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback.l():void");
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o(java.util.List r21, boolean r22, boolean r23, int r24) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 695
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract.NotifyViewCallback.o(java.util.List, boolean, boolean, int):void");
        }

        public final void p(final dd ddVar) {
            NotifyPresenter notifyPresenter = this.f116161g;
            final int i16 = notifyPresenter.f116083d == 1 ? 7 : 5;
            FinderNotifyContract finderNotifyContract = FinderNotifyContract.f116081a;
            MMActivity context = this.f116162h;
            if (finderNotifyContract.b(ddVar, context)) {
                return;
            }
            long j16 = ddVar.field_objectId;
            String str = ddVar.field_objectNonceId;
            int i17 = notifyPresenter.f116083d;
            o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            w3 w3Var = new w3(j16, str, i16, i17, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
            this.f116169r = w3Var;
            w3Var.j().s(new a65.a() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$getCommentDetail$1
                /* JADX WARN: Removed duplicated region for block: B:149:0x029d  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
                @Override // a65.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object call(java.lang.Object r31) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 772
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyViewCallback$getCommentDetail$1.call(java.lang.Object):java.lang.Object");
                }
            });
        }

        public final xn q() {
            NotifyPresenter notifyPresenter = this.f116161g;
            return new xn(notifyPresenter.f116083d, notifyPresenter.f116084e[this.f116158d]);
        }

        public final void r(String str) {
            View viewInflate = ad.b(this.f116162h).inflate(R.layout.b3i, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.ft7)).setText(str);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f116166o;
            if (refreshLoadMoreLayout != null) {
                HeadFooterLayout.c(refreshLoadMoreLayout, viewInflate, false, 2, null);
            }
        }

        public final void s() {
            m2.j(this.f116159e, "initRefresh:" + this.f116158d, null);
            if (!zo.y.f446449t.b()) {
                NotifyPresenter notifyPresenter = this.f116161g;
                int size = notifyPresenter.f116085f.size();
                for (int i16 = 0; i16 < size; i16++) {
                    notifyPresenter.i(Database.DictDefaultMatchValue, 20, i16, false, true, true);
                }
            }
            v.T(200L, new FinderNotifyContract$NotifyViewCallback$initAndRefreshAll$1(this));
        }

        public final void t() {
            m2.j(this.f116159e, "refresh: " + this.f116158d, null);
            v.T(250L, new FinderNotifyContract$NotifyViewCallback$refresh$1(this));
        }
    }

    private FinderNotifyContract() {
    }

    public final long a(int i16) {
        ArrayList arrayList = f116082b;
        Long l16 = (i16 >= 0 && i16 < arrayList.size() ? arrayList : null) != null ? (Long) arrayList.get(i16) : null;
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public final boolean b(dd mention, Context context) {
        String string;
        com.tencent.mm.protobuf.g byteString;
        o.g(mention, "mention");
        o.g(context, "context");
        v82 v82Var = mention.field_extInfo;
        String str = "";
        if (v82Var == null || (string = v82Var.getString(0)) == null) {
            string = "";
        }
        if (!o.b(string, "music")) {
            return false;
        }
        v82 v82Var2 = mention.field_extInfo;
        if (v82Var2 == null || (byteString = v82Var2.getByteString(2)) == null) {
            m2.e("FinderNotifyContract", "jumpToMusic extBuff empty!", null);
            return false;
        }
        byte[] bArr = byteString.f181696a;
        o.f(bArr, "getBytes(...)");
        long j16 = mention.field_commentId;
        String string2 = mention.field_extInfo.getString(1);
        if (string2 == null) {
            string2 = "";
        }
        f116081a.getClass();
        try {
            i72 i72Var = new i72();
            i72Var.parseFrom(bArr);
            rh4 rh4Var = new rh4();
            Intent intent = new Intent();
            intent.putExtra("key_mv_cover_url", i72Var.getString(8));
            intent.putExtra("key_launch_mv_comment", true);
            intent.putExtra("key_refer_mv_comment_id", j16);
            intent.putExtra("key_need_update_music_ball_url", true);
            intent.putExtra("key_mv_extra_info", i72Var.getString(12));
            intent.putExtra("key_mv_identification", i72Var.getString(13));
            intent.putExtra("key_mv_music_duration", i72Var.getInteger(14));
            intent.putExtra("key_mv_song_mid", i72Var.getString(18));
            rh4Var.set(2, i72Var.getString(8));
            rh4Var.set(4, i72Var.getString(1));
            rh4Var.set(5, i72Var.getString(7));
            rh4Var.set(6, i72Var.getString(12));
            rh4Var.set(7, i72Var.getString(9));
            rh4Var.set(9, i72Var.getString(13));
            rh4Var.set(10, Integer.valueOf(i72Var.getInteger(14)));
            rh4Var.set(14, i72Var.getString(0));
            rh4Var.set(15, i72Var.getString(6));
            rh4Var.set(16, i72Var.getString(8));
            rh4Var.set(11, i72Var.getString(18));
            rh4Var.set(13, i72Var.getString(8));
            v40 v40Var = v40.f120541a;
            String string3 = i72Var.getString(5);
            if (string3 == null) {
                string3 = String.valueOf(System.currentTimeMillis());
            }
            String str2 = string3;
            o.d(str2);
            v40Var.e(i72Var, str2, 13, rh4Var);
            String string4 = rh4Var.getString(14);
            if (string4 == null) {
                string4 = "";
            }
            intent.putExtra("key_mv_song_name", string4);
            String string5 = rh4Var.getString(15);
            if (string5 == null) {
                string5 = "";
            }
            intent.putExtra("key_mv_song_lyric", string5);
            String string6 = rh4Var.getString(4);
            if (string6 == null) {
                string6 = "";
            }
            intent.putExtra("key_mv_singer_name", string6);
            String string7 = rh4Var.getString(5);
            if (string7 == null) {
                string7 = "";
            }
            intent.putExtra("key_mv_album_name", string7);
            String string8 = rh4Var.getString(7);
            if (string8 == null) {
                string8 = "";
            }
            intent.putExtra("key_mv_music_genre", string8);
            intent.putExtra("key_mv_issue_date", String.valueOf(rh4Var.getLong(8)));
            String string9 = rh4Var.getString(16);
            if (string9 == null) {
                string9 = "";
            }
            intent.putExtra("key_mv_album_cover_url", string9);
            String string10 = rh4Var.getString(9);
            if (string10 == null) {
                string10 = "";
            }
            intent.putExtra("key_mv_identification", string10);
            String string11 = rh4Var.getString(6);
            if (string11 != null) {
                str = string11;
            }
            intent.putExtra("key_mv_extra_info", str);
            intent.putExtra("key_mv_music_duration", rh4Var.getInteger(10));
            intent.putExtra("key_mv_music_operation_url", rh4Var.getString(12));
            intent.putExtra("key_mv_song_mid", rh4Var.getString(11));
            intent.putExtra("key_mv_entity_id", string2);
            ((j0) bv4.n0.c(j0.class)).Yf(context, intent);
        } catch (Exception unused) {
        }
        return true;
    }
}
