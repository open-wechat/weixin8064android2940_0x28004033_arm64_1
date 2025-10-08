package com.tencent.mm.ui.chatting.adapter;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BrandEcsTmplMsgChangeEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.k8;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.f5;
import com.tencent.mm.ui.chatting.component.q0;
import com.tencent.mm.ui.chatting.component.y6;
import com.tencent.mm.ui.chatting.na;
import com.tencent.mm.ui.chatting.s5;
import com.tencent.mm.ui.chatting.t5;
import com.tencent.mm.ui.chatting.v0;
import com.tencent.mm.ui.chatting.viewitems.ft;
import com.tencent.mm.ui.chatting.viewitems.nt;
import com.tencent.mm.ui.chatting.viewitems.ot;
import com.tencent.mm.ui.ue;
import hb0.s0;
import hx4.y0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import nt0.e2;
import nt0.n8;
import pb3.t0;
import rg0.j1;
import tw4.e1;
import wk5.n0;

/* loaded from: classes7.dex */
public final class k extends t0 implements hx4.w {
    public v0 A1;
    public final v0 B1;
    public final com.tencent.mm.pluginsdk.ui.span.x C1;
    public final s0 D1;
    public final e4 E1;
    public final s53.z F1;
    public final IListener G1;
    public boolean H1;
    public final nx4.c I;

    /* renamed from: J */
    public final m3 f186778J;
    public final List K;
    public final oh5.g L;
    public long M;
    public final Map N;
    public final Map P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final CopyOnWriteArraySet U;
    public View.OnClickListener V;
    public int W;
    public hz4.z X;
    public wu0.g Y;
    public final long Z;

    /* renamed from: l1 */
    public boolean f186779l1;

    /* renamed from: p0 */
    public long f186780p0;

    /* renamed from: p1 */
    public final ft f186781p1;

    /* renamed from: q1 */
    public Runnable f186782q1;

    /* renamed from: r1 */
    public final Set f186783r1;

    /* renamed from: s1 */
    public t5 f186784s1;

    /* renamed from: t1 */
    public final t5 f186785t1;

    /* renamed from: u1 */
    public s5 f186786u1;

    /* renamed from: v1 */
    public final s5 f186787v1;

    /* renamed from: w1 */
    public k8 f186788w1;

    /* renamed from: x0 */
    public boolean f186789x0;

    /* renamed from: x1 */
    public final k8 f186790x1;

    /* renamed from: y0 */
    public int f186791y0;

    /* renamed from: y1 */
    public ue f186792y1;

    /* renamed from: z1 */
    public final ue f186793z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(final nx4.c context, m3 mListView, MvvmList mvvmList) {
        super(mvvmList, new c75.s() { // from class: com.tencent.mm.ui.chatting.adapter.ChattingDataAdapter$Companion$buildItemConvertFactory$1
            @Override // c75.s
            public ny4.g getItemConvert(int type) {
                return new ny4.g(type, context);
            }
        }, true);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mListView, "mListView");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        this.I = context;
        this.f186778J = mListView;
        this.K = new pz4.j0();
        this.L = oh5.h.a(new d(this));
        oh5.h.a(new c(this));
        this.N = new HashMap();
        this.P = new HashMap();
        this.Q = -1L;
        this.U = new CopyOnWriteArraySet();
        this.W = -1;
        this.Z = -1L;
        this.f186780p0 = -1L;
        this.f186781p1 = new nt(context);
        this.f186783r1 = new HashSet();
        this.f20418q = true;
        context.x(hx4.w.class, this);
        t5 t5Var = new t5();
        this.f186785t1 = t5Var;
        this.f186784s1 = t5Var;
        s5 s5Var = new s5(context);
        this.f186787v1 = s5Var;
        this.f186786u1 = s5Var;
        k8 k8Var = new k8(context.g());
        this.f186790x1 = k8Var;
        this.f186788w1 = k8Var;
        ue ueVar = new ue(context);
        this.f186793z1 = ueVar;
        this.f186792y1 = ueVar;
        v0 v0Var = new v0(context);
        this.B1 = v0Var;
        this.A1 = v0Var;
        this.C1 = new na(context);
        N0();
        setHasStableIds(true);
        registerAdapterDataObserver(new a());
        this.E = new b(this);
        this.D1 = new h(this);
        this.E1 = new e4(new j(this), true);
        this.F1 = new i(this);
        IListener<BrandEcsTmplMsgChangeEvent> iListener = null;
        if (d3.v4(context.v())) {
            m2.j("MicroMsg.ChattingDataAdapterV3", "init brandEscTmplMsgChangeListener", null);
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            iListener = new IListener<BrandEcsTmplMsgChangeEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.adapter.ChattingDataAdapter$brandEscTmplMsgChangeListener$1
                {
                    this.__eventId = -1204934276;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    BrandEcsTmplMsgChangeEvent event = (BrandEcsTmplMsgChangeEvent) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    this.f186739d.L0();
                    return false;
                }
            };
        }
        this.G1 = iListener;
    }

    public boolean B0(i8 i8Var) {
        return i8Var != null && m.a(i8Var);
    }

    public void C0(int i16, int i17) {
        d3 d3VarS;
        rn0.q qVarU;
        String strH1;
        boolean z16;
        int i18 = i16;
        nx4.c cVar = this.I;
        if (cVar == null || (d3VarS = cVar.s()) == null) {
            return;
        }
        int i19 = (i17 - i18) + 2;
        ArrayList arrayList = new ArrayList(i19);
        ((sj1.u) j1.s(sj1.u.class)).getClass();
        boolean z17 = false;
        if (!d3VarS.o2()) {
            ArrayList arrayList2 = new ArrayList(i19);
            if (i18 <= i17) {
                while (true) {
                    i8 i8VarF0 = F0(i18);
                    if (i8VarF0 != null && (i8VarF0.getType() & 49) != 0 && (qVarU = rn0.q.u(i8VarF0.X1())) != null && !TextUtils.isEmpty(qVarU.f347439j)) {
                        String url = qVarU.f347439j;
                        kotlin.jvm.internal.o.f(url, "url");
                        String strA = w9.a(R.string.fy9);
                        kotlin.jvm.internal.o.f(strA, "domainString(...)");
                        if (n0.y(url, strA, z17)) {
                            nt ntVar = (nt) ot.a(this.I);
                            String strW = ntVar.a(ntVar.b(i8VarF0)).w(this.I, i8VarF0);
                            if (strW != null && (strH1 = d3VarS.h1()) != null) {
                                int iA = e2.a(strW, this.I.v());
                                rn0.f fVar = (rn0.f) qVarU.x(rn0.f.class);
                                int i26 = fVar != null ? fVar.f347255b : -1;
                                ArrayList arrayList3 = new ArrayList();
                                String url2 = qVarU.f347439j;
                                kotlin.jvm.internal.o.f(url2, "url");
                                arrayList3.add(url2);
                                arrayList3.add(String.valueOf(i26));
                                String str = qVarU.f347487v;
                                if (str == null) {
                                    str = "";
                                }
                                arrayList3.add(str);
                                arrayList3.add(String.valueOf(i8VarF0.P0()));
                                arrayList3.add(strH1);
                                arrayList3.add(String.valueOf(iA));
                                arrayList3.add(strW);
                                arrayList3.add(String.valueOf(i8VarF0.getCreateTime()));
                                arrayList3.add(String.valueOf(((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).g(strH1)));
                                arrayList2.add(arrayList3);
                            }
                        }
                    }
                    if (i18 == i17) {
                        break;
                    }
                    i18++;
                    z17 = false;
                }
            }
            if (arrayList2.size() > 0) {
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).w(arrayList2, 1);
                return;
            }
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        if (i18 <= i17) {
            while (true) {
                i8 i8VarF02 = F0(i18);
                if (i8VarF02 != null && i8VarF02.getType() == 285212721) {
                    String strH12 = d3VarS.h1();
                    if (strH12 == null) {
                        strH12 = "";
                    }
                    String strValueOf = String.valueOf(i8VarF02.getMsgId());
                    String strJ = i8VarF02.j();
                    kotlin.jvm.internal.o.f(strJ, "getContent(...)");
                    arrayList4.add(new String[]{strValueOf, strJ, "-1", strH12});
                    rn0.j0 j0Var = new rn0.j0();
                    j0Var.f347340h = i8VarF02.getMsgId();
                    j0Var.f347339g = i8VarF02.j();
                    arrayList.add(j0Var);
                }
                if (i18 == i17) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        if (arrayList4.size() > 0) {
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                String strH = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.h(((String[]) obj)[0]);
                com.tencent.mm.sdk.platformtools.d3 d3Var = rj1.f0.f346480g;
                if (d3Var.n(strH)) {
                    z16 = false;
                } else {
                    d3Var.m(strH);
                    z16 = true;
                }
                if (z16) {
                    arrayList5.add(obj);
                }
            }
            if (!arrayList5.isEmpty()) {
                StringBuilder sb6 = new StringBuilder("preloadData: preloadByInfoIdAndBuffer:");
                ArrayList arrayList6 = new ArrayList(ph5.d0.q(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList6.add(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.h(((String[]) it.next())[0]));
                }
                sb6.append(arrayList6);
                m2.j("MicroMsg.BrandServiceImpl", sb6.toString(), null);
                ((rd5.t0) rd5.t0.f344539d).h(new rj1.c0(arrayList5, 0), "tmplPreload");
            }
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (x8.L0(arrayList)) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new rj1.y(arrayList, 0), "getAppMsgRelatedInfo");
        }
    }

    public void D0(int i16) {
        i8 item = getItem(i16);
        if (item == null || item.getMsgId() == 0) {
            return;
        }
        ((f5) ((y0) this.I.f315255c.a(y0.class))).f187371f.add(new g73.a(item.getMsgId(), item.V0()));
        m2.o("MicroMsg.ChattingDataAdapterV3", "fixShowTime: " + i16 + " : " + item.getMsgId(), new Object[0]);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    /* renamed from: E0 */
    public i8 getItem(int i16) {
        return (i8) ph5.n0.Y(this.K, i16);
    }

    public final i8 F0(int i16) {
        int i17 = i16 - 1;
        List list = this.K;
        if (list == null || i17 < 0 || i17 >= ((ArrayList) list).size()) {
            return null;
        }
        return (i8) ((pz4.j0) list).get(i17);
    }

    public int G0() {
        return this.U.size();
    }

    public int H0() {
        if (-1 == this.W) {
            this.W = ((com.tencent.mm.storage.k8) n8.b().v()).V8(this.I.v());
        }
        return this.W;
    }

    public t5 I0() {
        return this.f186784s1;
    }

    public View J0(long j16) {
        WeakReference weakReference;
        Long lValueOf = Long.valueOf(j16);
        Map map = this.N;
        if (map.containsKey(lValueOf) && (weakReference = (WeakReference) map.get(Long.valueOf(j16))) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public View K0(int i16) {
        i8 item = getItem(i16);
        if (item == null) {
            return null;
        }
        long msgId = item.getMsgId();
        Map map = this.N;
        if (!((HashMap) map).containsKey(Long.valueOf(msgId))) {
            return null;
        }
        WeakReference weakReference = (WeakReference) ((HashMap) map).get(Long.valueOf(msgId));
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public void L0() {
        if (this.f186789x0) {
            this.f186791y0++;
            m2.j("MicroMsg.ChattingDataAdapterV3", "[handleMsgChange] isLockNotify:" + this.f186791y0, null);
            return;
        }
        if (!this.f186779l1) {
            m2.j("MicroMsg.ChattingDataAdapterV3", "[handleMsgChange] is not resumeState ", null);
            return;
        }
        hz4.z zVar = this.X;
        if (zVar != null) {
            zVar.b(hy4.m.ACTION_UPDATE, false);
        }
    }

    public int M0(i8 i8Var) {
        if (i8Var == null) {
            return -1;
        }
        int i16 = 0;
        for (Object obj : this.K) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((i8) obj).getMsgId() == i8Var.getMsgId()) {
                return i16;
            }
            i16 = i17;
        }
        return -1;
    }

    public final void N0() {
        if (this.Y == null) {
            wu0.f fVar = new wu0.f();
            fVar.f417286g = cu0.r.k(this.I.v());
            fVar.f417281b = true;
            fVar.f417298s = true;
            fVar.f417294o = R.raw.default_avatar;
            try {
                this.Y = fVar.a();
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.ChattingDataAdapterV3", e16, "", new Object[0]);
            }
        }
    }

    public void O0(String talker, long j16, boolean z16, boolean z17, boolean z18, int i16, boolean z19, hy4.m mVar) {
        kotlin.jvm.internal.o.g(talker, "talker");
        P0(talker, j16, z16, z17, z18, i16, z19, mVar, null);
    }

    public void P0(String talker, long j16, boolean z16, boolean z17, boolean z18, int i16, boolean z19, hy4.m mVar, wn4.d dVar) {
        kotlin.jvm.internal.o.g(talker, "talker");
        m2.j("MicroMsg.ChattingDataAdapterV3", "[locationByMsgId] messageId:%s loadAllBottomMsg:%s mode:%s topOffset:%s", Long.valueOf(j16), Boolean.valueOf(z16), mVar, Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        bundle.putLong("MSG_ID", j16);
        bundle.putString("MSG_TALKER", talker);
        bundle.putInt("SCENE", 1);
        bundle.putBoolean("IS_LOAD_ALL", z16);
        bundle.putBoolean("IS_HIGHLIGHT_ITEM", z17);
        bundle.putBoolean("IS_IDLE_VISBLE", z18);
        bundle.putInt("SELECTION_TOP_OFFSET", i16);
        bundle.putBoolean("IS_SMOOTH_SCROLL", z19);
        if (dVar != null) {
            bundle.putInt("locate_start", dVar.f394024a);
            bundle.putInt("locate_end", dVar.f394025b);
        }
        hz4.z zVar = this.X;
        if (zVar != null) {
            zVar.a(mVar, true, bundle);
        }
    }

    public void Q0(int i16, boolean z16, boolean z17) {
        d55.g toSendEt;
        ChatFooter chatFooterJ0 = ((y6) ((hx4.c0) this.I.f315255c.a(hx4.c0.class))).j0();
        iw4.g sizeAnimController = (chatFooterJ0 == null || (toSendEt = chatFooterJ0.getToSendEt()) == null) ? null : toSendEt.getSizeAnimController();
        if (sizeAnimController == null) {
            return;
        }
        sizeAnimController.hashCode();
    }

    public void R0(int i16) {
        i8 item = getItem(i16);
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(item == null);
        m2.j("MicroMsg.ChattingDataAdapterV3", "[setShowHistoryMsgTipId] pos:%s msg is null? %s", objArr);
        if (item != null && item.getMsgId() != 0) {
            if (this.M == item.getMsgId()) {
                return;
            } else {
                this.M = item.getMsgId();
            }
        }
        h(null);
    }

    public boolean S0(g73.a msgIdTalker) throws Resources.NotFoundException {
        String string;
        View childAt;
        View view;
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        CopyOnWriteArraySet copyOnWriteArraySet = this.U;
        boolean zContains = copyOnWriteArraySet.contains(msgIdTalker);
        nx4.c cVar = this.I;
        if (zContains) {
            copyOnWriteArraySet.remove(msgIdTalker);
        } else {
            if (copyOnWriteArraySet.size() >= 100) {
                if (this.S) {
                    string = cVar.q().getString(R.string.c1y, 100);
                    kotlin.jvm.internal.o.d(string);
                } else {
                    string = cVar.q().getString(R.string.c1x, 100);
                    kotlin.jvm.internal.o.d(string);
                }
                e1.r(cVar.g(), string, "");
                return false;
            }
            copyOnWriteArraySet.add(msgIdTalker);
        }
        long j16 = msgIdTalker.f236580a;
        m3 m3Var = this.f186778J;
        if (m3Var == null) {
            childAt = null;
        } else {
            int childCount = m3Var.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                childAt = m3Var.getChildAt(i16);
                Object tag = childAt != null ? childAt.getTag() : null;
                com.tencent.mm.ui.chatting.viewitems.g0 g0Var = tag instanceof com.tencent.mm.ui.chatting.viewitems.g0 ? (com.tencent.mm.ui.chatting.viewitems.g0) tag : null;
                if (g0Var != null && (view = g0Var.maskView) != null) {
                    Object tag2 = view.getTag();
                    kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.plugin.msg.MsgIdTalker");
                    if (((g73.a) tag2).f236580a == j16) {
                        break;
                    }
                }
            }
            childAt = null;
        }
        if (childAt != null) {
            Object tag3 = childAt.getTag();
            kotlin.jvm.internal.o.e(tag3, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItem.BaseViewHolder");
            com.tencent.mm.ui.chatting.viewitems.g0 g0Var2 = (com.tencent.mm.ui.chatting.viewitems.g0) tag3;
            CheckBox checkBox = g0Var2.checkBox;
            if (checkBox != null && checkBox.getVisibility() == 0) {
                g0Var2.checkBox.setChecked(copyOnWriteArraySet.contains(msgIdTalker));
            }
        } else {
            h(null);
        }
        cVar.f315257e.R(j16, msgIdTalker.a());
        return true;
    }

    public void T0(g73.a msgIdTalker) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        if (this.U.contains(msgIdTalker)) {
            return;
        }
        S0(msgIdTalker);
    }

    @Override // androidx.recyclerview.widget.c2, com.tencent.mm.pluginsdk.ui.tools.l3
    public int getCount() {
        return this.K.size();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public void h(Object obj) {
        getCount();
        Runnable runnable = this.f186782q1;
        if (runnable != null) {
            runnable.run();
        }
        this.f186783r1.clear();
        if (obj == null) {
            notifyDataSetChanged();
        } else {
            this.H.u(py4.b.f331871a.a(this.I, this.K), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    @Override // pb3.t0, pb3.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(pb3.o0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "pendingData"
            kotlin.jvm.internal.o.g(r6, r0)
            super.i(r6)
            java.lang.String r0 = "MicroMsg.ChattingDataAdapterV3"
            java.lang.String r1 = "[onDataSetChangeFinish]"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            r5.getCount()
            nx4.c r0 = r5.I
            r0.getClass()
            java.lang.String r1 = "setOnDataSetChangedCalled:true"
            java.lang.String r3 = "MicroMsg.ChattingContext"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            r1 = 1
            r0.f315271s = r1
            java.util.List r3 = r5.K
            r4 = 0
            java.lang.Object r3 = ph5.n0.Y(r3, r4)
            com.tencent.mm.storage.i8 r3 = (com.tencent.mm.storage.i8) r3
            if (r3 == 0) goto L32
            java.lang.String r2 = r3.V0()
        L32:
            java.lang.String r3 = r0.v()
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 != 0) goto L53
            oh5.g r2 = hy4.i.f265724h
            java.lang.String r2 = r0.v()
            boolean r2 = com.tencent.mm.storage.d3.v4(r2)
            if (r2 == 0) goto L4a
        L48:
            r1 = r4
            goto L51
        L4a:
            boolean r2 = r0.C()
            if (r2 == 0) goto L51
            goto L48
        L51:
            if (r1 != 0) goto L61
        L53:
            com.tencent.mm.pluginsdk.ui.tools.m3 r1 = r0.o()
            r1.setVisibility(r4)
            com.tencent.mm.ui.chatting.la r1 = r0.f315266n
            com.tencent.mm.ui.chatting.ChattingUIFragment r1 = (com.tencent.mm.ui.chatting.ChattingUIFragment) r1
            r1.O0(r4)
        L61:
            com.tencent.mm.ui.chatting.component.e6 r0 = r0.f315257e
            r0.P(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.adapter.k.i(pb3.o0):void");
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        long jNanoTime = System.nanoTime();
        super.C(holder, i16);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        nx4.c cVar = this.I;
        ix4.u uVar = ((ix4.x) ((ix4.j0) cVar.f315255c.a(ix4.j0.class))).f275050f;
        int itemViewType = holder.getItemViewType();
        uVar.getClass();
        HashMap map = uVar.f275039k;
        Integer numValueOf = Integer.valueOf(itemViewType);
        Object arrayList = map.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(numValueOf, arrayList);
        }
        ((List) arrayList).add(new ix4.d(itemViewType, jNanoTime2, "", uVar.f275029a, 0, 16, null));
        holder.itemView.setTag(R.id.ego, Integer.valueOf(holder.getItemViewType()));
        m2.j("MicroMsg.ChattingDataAdapterV3", "_onBindViewHolder[" + holder.getItemViewType() + "][" + i16 + "] cost[" + jNanoTime2 + ']', null);
        hx4.l lVar = (hx4.l) cVar.f315255c.a(hx4.l.class);
        i8 msgInfo = (i8) ((pz4.j0) this.K).get(i16);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        com.tencent.mm.ui.chatting.component.s0 s0Var = (com.tencent.mm.ui.chatting.component.s0) lVar;
        s0Var.getClass();
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        View viewFindViewById = itemView.findViewById(R.id.bkj);
        if (viewFindViewById != null) {
            itemView = viewFindViewById;
        }
        UIPendingEventNotifier uIPendingEventNotifier = s0Var.f188059f;
        if (uIPendingEventNotifier != null) {
            uIPendingEventNotifier.a(new q0(msgInfo, itemView), true);
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: n0 */
    public c75.s0 I(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        c75.s0 s0VarI = super.I(parent, i16);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        ix4.u uVar = ((ix4.x) ((ix4.j0) this.I.f315255c.a(ix4.j0.class))).f275050f;
        uVar.getClass();
        HashMap map = uVar.f275038j;
        Integer numValueOf = Integer.valueOf(i16);
        Object arrayList = map.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(numValueOf, arrayList);
        }
        ((List) arrayList).add(new ix4.d(i16, jCurrentTimeMillis2, "", uVar.f275029a, 0, 16, null));
        return s0VarI;
    }

    @Override // pb3.t0, com.tencent.mm.view.recyclerview.WxRecyclerAdapter
    public boolean t0() {
        return false;
    }
}
