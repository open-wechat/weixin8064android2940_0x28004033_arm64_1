package ig3;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import ig3.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kg3.i0;
import kg3.j0;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;
import wq4.b5;
import wq4.d5;
import wq4.e5;
import wq4.fk;
import wq4.h5;
import wq4.i5;
import wq4.sj;
import wq4.v5;

/* loaded from: classes13.dex */
public final class j extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f269964d;

    /* renamed from: e, reason: collision with root package name */
    public final int f269965e;

    /* renamed from: f, reason: collision with root package name */
    public final d3 f269966f;

    /* renamed from: g, reason: collision with root package name */
    public final long f269967g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f269968h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f269969i;

    /* renamed from: m, reason: collision with root package name */
    public final String f269970m;

    /* renamed from: n, reason: collision with root package name */
    public di5.a f269971n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f269972o;

    /* renamed from: p, reason: collision with root package name */
    public sj f269973p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f269974q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f269975r;

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f269976s;

    /* renamed from: t, reason: collision with root package name */
    public final d f269977t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f269978u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f269979v;

    /* renamed from: w, reason: collision with root package name */
    public kg3.o f269980w;

    /* renamed from: x, reason: collision with root package name */
    public final IListener f269981x;

    public j(Context context, int i16, d3 contact, long j16, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f269964d = context;
        this.f269965e = i16;
        this.f269966f = contact;
        this.f269967g = j16;
        this.f269968h = z16;
        this.f269969i = z17;
        this.f269970m = "BizProfileTabFeaturedMsgAdapter";
        this.f269972o = new ArrayList();
        this.f269974q = 0;
        this.f269977t = new d();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f269981x = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabFeaturedMsgAdapter$tingPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                int i17 = event.f51857g.f213155a;
                if (i17 != 0 && i17 != 1 && i17 != 2 && i17 != 3 && i17 != 4 && i17 != 7 && i17 != 8) {
                    return false;
                }
                j jVar = this.f145271d;
                String str = jVar.f269970m;
                jVar.notifyDataSetChanged();
                return false;
            }
        };
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f269972o.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((g) ((oh5.o) this.f269972o.get(i16)).f319915d).f269947d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f269972o;
        if (i16 == arrayList.size() - 1 && (aVar = this.f269971n) != null) {
            aVar.invoke();
        }
        String strH1 = this.f269966f.h1();
        if (strH1 == null) {
            strH1 = "";
        }
        boolean z16 = holder instanceof g0;
        boolean z17 = this.f269969i;
        kg3.t tVar = kg3.t.f289346a;
        if (z16) {
            g0 g0Var = (g0) holder;
            h5 bizMessage = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
            if (itemStatus == f.f269926f) {
                tVar.f(bizMessage, strH1);
            }
            yi1.e.h(yi1.e.f437041a, g0Var.itemView, is4.a.b(g0Var.f269950f, 8), false, false, 12, null);
            Context context = g0Var.f269950f;
            j jVar = g0Var.f269948d;
            View view = g0Var.f269953i;
            kotlin.jvm.internal.o.d(view);
            View view2 = g0Var.f269954m;
            kotlin.jvm.internal.o.d(view2);
            tVar.c(context, jVar, bizMessage, view, view2, new f0(g0Var, bizMessage, itemStatus, z17));
            return;
        }
        if (holder instanceof kg3.f0) {
            kg3.f0 f0Var = (kg3.f0) holder;
            h5 bizMessage2 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus2 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage2, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus2, "itemStatus");
            if (itemStatus2 == f.f269926f) {
                tVar.f(bizMessage2, strH1);
            }
            yi1.e.h(yi1.e.f437041a, f0Var.itemView, is4.a.b(f0Var.f289234f, 8), false, false, 12, null);
            Context context2 = f0Var.f289234f;
            j jVar2 = f0Var.f289232d;
            View view3 = f0Var.f289235g;
            kotlin.jvm.internal.o.d(view3);
            View view4 = f0Var.f289236h;
            kotlin.jvm.internal.o.d(view4);
            tVar.c(context2, jVar2, bizMessage2, view3, view4, new kg3.e0(f0Var, bizMessage2, itemStatus2, z17));
            return;
        }
        if (holder instanceof kg3.h0) {
            kg3.h0 h0Var = (kg3.h0) holder;
            h5 bizMessage3 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus3 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage3, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus3, "itemStatus");
            if (itemStatus3 == f.f269926f) {
                tVar.f(bizMessage3, strH1);
            }
            yi1.e.h(yi1.e.f437041a, h0Var.itemView, is4.a.b(h0Var.f289252f, 8), false, false, 12, null);
            Context context3 = h0Var.f289252f;
            j jVar3 = h0Var.f289250d;
            View view5 = h0Var.f289257n;
            kotlin.jvm.internal.o.d(view5);
            View view6 = h0Var.f289258o;
            kotlin.jvm.internal.o.d(view6);
            tVar.c(context3, jVar3, bizMessage3, view5, view6, new kg3.g0(h0Var, bizMessage3, itemStatus3, z17));
            return;
        }
        if (holder instanceof kg3.v) {
            kg3.v vVar = (kg3.v) holder;
            h5 bizMessage4 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus4 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            boolean z18 = this.f269969i;
            kotlin.jvm.internal.o.g(bizMessage4, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus4, "itemStatus");
            if (itemStatus4 == f.f269926f) {
                tVar.f(bizMessage4, strH1);
            }
            yi1.e.h(yi1.e.f437041a, vVar.itemView, is4.a.b(vVar.f289372e, 8), false, false, 12, null);
            Context context4 = vVar.f289372e;
            j jVar4 = vVar.f289371d;
            View view7 = vVar.f289377m;
            kotlin.jvm.internal.o.d(view7);
            View view8 = vVar.f289378n;
            kotlin.jvm.internal.o.d(view8);
            tVar.c(context4, jVar4, bizMessage4, view7, view8, new kg3.u(vVar, bizMessage4, itemStatus4, i16, z18));
            return;
        }
        if (holder instanceof kg3.b0) {
            kg3.b0 b0Var = (kg3.b0) holder;
            h5 bizMessage5 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus5 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage5, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus5, "itemStatus");
            yi1.e.h(yi1.e.f437041a, b0Var.itemView, is4.a.b(b0Var.f289184f, 8), false, false, 12, null);
            Context context5 = b0Var.f289184f;
            j jVar5 = b0Var.f289182d;
            View view9 = b0Var.f289185g;
            kotlin.jvm.internal.o.d(view9);
            View view10 = b0Var.f289186h;
            kotlin.jvm.internal.o.d(view10);
            tVar.c(context5, jVar5, bizMessage5, view9, view10, new kg3.y(b0Var, bizMessage5, itemStatus5, z17));
            return;
        }
        if (holder instanceof kg3.d0) {
            kg3.d0 d0Var = (kg3.d0) holder;
            h5 bizMessage6 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus6 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage6, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus6, "itemStatus");
            if (itemStatus6 == f.f269926f) {
                tVar.f(bizMessage6, strH1);
            }
            yi1.e.h(yi1.e.f437041a, d0Var.itemView, is4.a.b(d0Var.f289213f, 8), false, false, 12, null);
            Context context6 = d0Var.f289213f;
            j jVar6 = d0Var.f289211d;
            View view11 = d0Var.f289214g;
            kotlin.jvm.internal.o.d(view11);
            View view12 = d0Var.f289215h;
            kotlin.jvm.internal.o.d(view12);
            tVar.c(context6, jVar6, bizMessage6, view11, view12, new kg3.c0(d0Var, bizMessage6, itemStatus6, z17));
            return;
        }
        if (holder instanceof j0) {
            j0 j0Var = (j0) holder;
            h5 bizMessage7 = (h5) ((oh5.o) arrayList.get(i16)).f319917f;
            f itemStatus7 = (f) ((oh5.o) arrayList.get(i16)).f319916e;
            kotlin.jvm.internal.o.g(bizMessage7, "bizMessage");
            kotlin.jvm.internal.o.g(itemStatus7, "itemStatus");
            if (itemStatus7 == f.f269926f) {
                tVar.f(bizMessage7, strH1);
            }
            yi1.e.h(yi1.e.f437041a, j0Var.itemView, is4.a.b(j0Var.f289276f, 8), false, false, 12, null);
            Context context7 = j0Var.f289276f;
            j jVar7 = j0Var.f289274d;
            View view13 = j0Var.f289277g;
            kotlin.jvm.internal.o.d(view13);
            View view14 = j0Var.f289278h;
            kotlin.jvm.internal.o.d(view14);
            tVar.c(context7, jVar7, bizMessage7, view13, view14, new i0(j0Var, bizMessage7, itemStatus7, z17));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        g gVar = g.f269937e;
        if (i16 == 90) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a19, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new kg3.w(viewInflate);
        }
        g gVar2 = g.f269937e;
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0x, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new g0(this, viewInflate2);
        }
        g gVar3 = g.f269937e;
        if (i16 == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0w, parent, false);
            kotlin.jvm.internal.o.d(viewInflate3);
            return new kg3.f0(this, viewInflate3);
        }
        g gVar4 = g.f269937e;
        if (i16 == 1) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0y, parent, false);
            kotlin.jvm.internal.o.d(viewInflate4);
            return new kg3.h0(this, viewInflate4);
        }
        g gVar5 = g.f269937e;
        if (i16 == 4) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0g, parent, false);
            kotlin.jvm.internal.o.d(viewInflate5);
            return new kg3.v(this, viewInflate5);
        }
        g gVar6 = g.f269937e;
        if (i16 == 5) {
            View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0t, parent, false);
            kotlin.jvm.internal.o.d(viewInflate6);
            return new kg3.b0(this, viewInflate6);
        }
        g gVar7 = g.f269937e;
        if (i16 == 6) {
            View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dno, parent, false);
            kotlin.jvm.internal.o.d(viewInflate7);
            return new kg3.d0(this, viewInflate7);
        }
        g gVar8 = g.f269937e;
        if (i16 == 7) {
            View viewInflate8 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dpu, parent, false);
            kotlin.jvm.internal.o.d(viewInflate8);
            return new j0(this, viewInflate8);
        }
        View viewInflate9 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0g, parent, false);
        kotlin.jvm.internal.o.d(viewInflate9);
        return new kg3.v(this, viewInflate9);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 holder) {
        LinkedList linkedList;
        d5 d5Var;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = this.f269978u ? holder.getAdapterPosition() - 1 : holder.getAdapterPosition();
        if (adapterPosition < 0 || adapterPosition >= this.f269972o.size() || ((oh5.o) this.f269972o.get(adapterPosition)).f319915d == g.f269937e || ((oh5.o) this.f269972o.get(adapterPosition)).f319915d == g.f269941i) {
            return;
        }
        e5 e5Var = ((h5) ((oh5.o) this.f269972o.get(adapterPosition)).f319917f).f400534i;
        if (((e5Var == null || (linkedList2 = e5Var.f397930e) == null) ? 0 : linkedList2.size()) > 0) {
            int i16 = ((h5) ((oh5.o) this.f269972o.get(adapterPosition)).f319917f).f400534i.f397929d.f395306d;
            e5 e5Var2 = ((h5) ((oh5.o) this.f269972o.get(adapterPosition)).f319917f).f400534i;
            String str = (e5Var2 == null || (linkedList = e5Var2.f397930e) == null || (d5Var = (d5) linkedList.get(0)) == null) ? null : d5Var.f397105h;
            d dVar = this.f269977t;
            if (((HashSet) dVar.f269922a).contains(dVar.a(i16, 0))) {
                return;
            }
            if (this.f269969i) {
                Long lValueOf = Long.valueOf(((h5) ((oh5.o) this.f269972o.get(adapterPosition)).f319917f).f400529d.f405388d);
                long j16 = 0;
                f fVar = (f) ((oh5.o) this.f269972o.get(adapterPosition)).f319916e;
                if (fVar == f.f269928h) {
                    j16 = 2;
                } else if (fVar == f.f269927g) {
                    j16 = 3;
                } else if (fVar == f.f269926f || fVar == f.f269929i) {
                    j16 = 1;
                }
                ((t0) t0.f344539d).j(new xf3.a(0L, str, j16, lValueOf, 0L, 101L), 100L);
            } else {
                String strH1 = this.f269966f.h1();
                long j17 = this.f269967g;
                Context context = this.f269964d;
                fg3.g.e(strH1, 107, j17, context instanceof Activity ? ((Activity) context).getIntent() : null, 0, str);
            }
            d dVar2 = this.f269977t;
            ((HashSet) dVar2.f269922a).add(dVar2.a(i16, 0));
        }
    }

    public final void v(h5 h5Var, f fVar) {
        LinkedList linkedList;
        int size = h5Var.f400534i.f397930e.size();
        d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
        ArrayList arrayList = this.f269972o;
        if (size == 1) {
            int i16 = d5Var.f397111p;
            if (i16 == 5) {
                arrayList.add(new oh5.o(g.f269939g, fVar, h5Var));
                return;
            }
            if (i16 == 8) {
                b5 b5Var = h5Var.f400534i.f397929d;
                if ((b5Var != null ? b5Var.f395310h : 0) == 1) {
                    v5 v5Var = d5Var.K;
                    if (((v5Var == null || (linkedList = v5Var.f412244d) == null) ? 0 : linkedList.size()) >= 3 && !x8.K0(((i5) d5Var.K.f412244d.get(0)).f401338g)) {
                        arrayList.add(new oh5.o(g.f269944o, fVar, h5Var));
                        return;
                    }
                }
            }
            int i17 = d5Var.f397111p;
            if (i17 == 8) {
                arrayList.add(new oh5.o(g.f269940h, fVar, h5Var));
                return;
            }
            if (i17 == 10) {
                arrayList.add(new oh5.o(g.f269938f, fVar, h5Var));
                return;
            } else if (i17 == 19) {
                arrayList.add(new oh5.o(g.f269942m, fVar, h5Var));
                return;
            } else if (i17 == 0 && h5Var.f400534i.f397929d.f395310h == 1) {
                arrayList.add(new oh5.o(g.f269943n, fVar, h5Var));
                return;
            }
        }
        arrayList.add(new oh5.o(g.f269941i, fVar, h5Var));
    }

    public final void w(h5 h5Var, f fVar) {
        String str = this.f269970m;
        if (h5Var == null) {
            m2.s(str, "addMessageWithStatus msg null", null);
            return;
        }
        e5 e5Var = h5Var.f400534i;
        boolean z16 = false;
        boolean z17 = e5Var == null || e5Var.f397930e.size() == 0;
        int i16 = h5Var.f400529d.f405389e;
        if (i16 == 1 && h5Var.f400530e == null) {
            z16 = true;
        }
        if (z17 && z16) {
            m2.e(str, "updateData fail, appMsgTypeLegal = " + z17 + ", oldTextLegal = " + z16, null);
            return;
        }
        f fVar2 = f.f269926f;
        if (fVar != fVar2) {
            v(h5Var, fVar);
        } else if (i16 == 1) {
            this.f269972o.add(new oh5.o(g.f269938f, fVar2, h5Var));
        } else {
            if (i16 != 49) {
                return;
            }
            v(h5Var, fVar);
        }
    }

    public final void x(sj v2RespMsgList, Integer num, LinkedList linkedList, LinkedList linkedList2) {
        LinkedList linkedList3;
        kotlin.jvm.internal.o.g(v2RespMsgList, "v2RespMsgList");
        this.f269973p = v2RespMsgList;
        this.f269974q = num;
        this.f269975r = linkedList;
        this.f269976s = linkedList2;
        ArrayList arrayList = this.f269972o;
        arrayList.clear();
        LinkedList linkedList4 = this.f269976s;
        String str = this.f269970m;
        if (linkedList4 == null || linkedList4.isEmpty()) {
            m2.j(str, "no draftMessage", null);
        } else {
            LinkedList linkedList5 = this.f269976s;
            kotlin.jvm.internal.o.d(linkedList5);
            Iterator it = linkedList5.iterator();
            while (it.hasNext()) {
                hg3.h hVar = (hg3.h) it.next();
                h5 h5Var = hVar.f261474a;
                f fVar = hVar.f261475b;
                if (fVar == null) {
                    fVar = f.f269926f;
                }
                w(h5Var, fVar);
            }
        }
        sj sjVar = this.f269973p;
        if (sjVar == null) {
            kotlin.jvm.internal.o.o("v2RespMsgList");
            throw null;
        }
        boolean z16 = false;
        if (x8.L0(sjVar.f409895d)) {
            m2.j(str, "no v2resp msg", null);
        } else {
            Integer num2 = this.f269974q;
            if (!((num2 == null || num2.intValue() < 0 || (linkedList3 = this.f269975r) == null || x8.L0(linkedList3)) ? false : true)) {
                m2.j(str, "no featured list", null);
            } else if (this.f269969i) {
                m2.j(str, "no featured list for author", null);
            } else {
                sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
                String strH1 = this.f269966f.h1();
                rj1.f0 f0Var = (rj1.f0) uVar;
                f0Var.getClass();
                long jP = f0Var.j().p(("Biz_" + j1.b().j() + "_EnterProfileTime") + '_' + strH1, 0L);
                Integer num3 = this.f269974q;
                kotlin.jvm.internal.o.d(num3);
                boolean z17 = (((((long) num3.intValue()) * ((long) 1000)) > jP ? 1 : ((((long) num3.intValue()) * ((long) 1000)) == jP ? 0 : -1)) > 0) || this.f269979v;
                sj sjVar2 = this.f269973p;
                if (sjVar2 == null) {
                    kotlin.jvm.internal.o.o("v2RespMsgList");
                    throw null;
                }
                if (((h5) sjVar2.f409895d.get(0)).f400536n != 0) {
                    sj sjVar3 = this.f269973p;
                    if (sjVar3 == null) {
                        kotlin.jvm.internal.o.o("v2RespMsgList");
                        throw null;
                    }
                    sjVar3.f409895d.remove(0);
                }
                if (z17) {
                    m2.j(str, "add featured expand msg", null);
                    LinkedList linkedList6 = this.f269975r;
                    kotlin.jvm.internal.o.d(linkedList6);
                    ((h5) linkedList6.get(0)).f400536n = 2;
                    sj sjVar4 = this.f269973p;
                    if (sjVar4 == null) {
                        kotlin.jvm.internal.o.o("v2RespMsgList");
                        throw null;
                    }
                    LinkedList linkedList7 = sjVar4.f409895d;
                    LinkedList linkedList8 = this.f269975r;
                    kotlin.jvm.internal.o.d(linkedList8);
                    linkedList7.add(0, linkedList8.get(0));
                } else {
                    m2.j(str, "add featured collapse msg", null);
                    LinkedList linkedList9 = this.f269975r;
                    kotlin.jvm.internal.o.d(linkedList9);
                    ((h5) linkedList9.get(0)).f400536n = 1;
                    sj sjVar5 = this.f269973p;
                    if (sjVar5 == null) {
                        kotlin.jvm.internal.o.o("v2RespMsgList");
                        throw null;
                    }
                    LinkedList linkedList10 = sjVar5.f409895d;
                    LinkedList linkedList11 = this.f269975r;
                    kotlin.jvm.internal.o.d(linkedList11);
                    linkedList10.add(0, linkedList11.get(0));
                }
            }
        }
        sj sjVar6 = this.f269973p;
        if (sjVar6 == null) {
            kotlin.jvm.internal.o.o("v2RespMsgList");
            throw null;
        }
        Iterator it5 = sjVar6.f409895d.iterator();
        while (it5.hasNext()) {
            w((h5) it5.next(), f.f269926f);
        }
        sj sjVar7 = this.f269973p;
        if (sjVar7 == null) {
            kotlin.jvm.internal.o.o("v2RespMsgList");
            throw null;
        }
        fk fkVar = sjVar7.f409898g;
        if (fkVar != null && fkVar.f399127e == 0) {
            z16 = true;
        }
        if (z16) {
            arrayList.add(new oh5.o(g.f269945p, f.f269926f, new h5()));
        }
        notifyDataSetChanged();
    }
}
