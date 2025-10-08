package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class e8 implements i10, c75.x, c75.y, c65.b {

    /* renamed from: d, reason: collision with root package name */
    public final Context f100769d;

    /* renamed from: e, reason: collision with root package name */
    public final int f100770e;

    /* renamed from: f, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f100771f;

    /* renamed from: g, reason: collision with root package name */
    public int f100772g;

    /* renamed from: h, reason: collision with root package name */
    public int f100773h;

    /* renamed from: i, reason: collision with root package name */
    public int f100774i;

    /* renamed from: m, reason: collision with root package name */
    public int f100775m;

    /* renamed from: n, reason: collision with root package name */
    public FinderItem f100776n;

    /* renamed from: o, reason: collision with root package name */
    public pj0.t f100777o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f100778p;

    /* renamed from: q, reason: collision with root package name */
    public tn2.c f100779q;

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArraySet f100780r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f100781s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f100782t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f100783u;

    /* renamed from: v, reason: collision with root package name */
    public final FinderFavListDrawerPresenter$thanksUpdateListener$1 f100784v;

    /* renamed from: w, reason: collision with root package name */
    public final n7 f100785w;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.feed.FinderFavListDrawerPresenter$thanksUpdateListener$1] */
    public e8(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f100769d = context;
        this.f100770e = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36506cn);
        this.f100778p = new ArrayList();
        nt0.w1.s();
        this.f100780r = new CopyOnWriteArraySet();
        this.f100783u = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f100784v = new IListener<FinderThanksUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderFavListDrawerPresenter$thanksUpdateListener$1
            {
                this.__eventId = 1097932050;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ld ldVar = event.f51678g;
                if (ldVar != null && ldVar.f213502d == 3) {
                    ah0.v.V(new d8(ldVar != null ? oh5.x.a(ldVar.f213499a) : null, ldVar != null ? ldVar.f213501c : null, this.f100283d, event));
                }
                return false;
            }
        };
        this.f100785w = new n7(this);
    }

    public static void c(e8 e8Var, boolean z16, di5.l lVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        pj0.t tVar = e8Var.f100777o;
        if (tVar != null) {
            tVar.b(new pj0.r(new x7(z16, e8Var, lVar), null, 2, null));
        }
    }

    public final FinderItem a() {
        FinderItem finderItem = this.f100776n;
        if (finderItem != null) {
            return finderItem;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public void b() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        if (!this.f100781s) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        Context context = this.f100769d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.dr) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class)).C3();
        this.f100781s = false;
        pj0.t tVar = this.f100777o;
        if (tVar != null) {
            tVar.f();
        }
        this.f100777o = null;
        dead();
        Iterator it = this.f100780r.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        this.f100780r.clear();
        this.f100778p.clear();
        this.f100771f = null;
        this.f100782t = false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set upContinue false", null);
        f(true);
        tn2.c cVar = this.f100779q;
        RefreshLoadMoreLayout refreshLoadMoreLayoutN = cVar != null ? cVar.n() : null;
        if (refreshLoadMoreLayoutN != null) {
            refreshLoadMoreLayoutN.setHasBottomMore(true);
        }
        tn2.c cVar2 = this.f100779q;
        if (cVar2 != null && (recyclerView = cVar2.n().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        tn2.c cVar3 = this.f100779q;
        RecyclerView recyclerView2 = cVar3 != null ? cVar3.n().getRecyclerView() : null;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutFrozen(true);
        }
        tn2.c cVar4 = this.f100779q;
        RefreshLoadMoreLayout refreshLoadMoreLayoutN2 = cVar4 != null ? cVar4.n() : null;
        if (refreshLoadMoreLayoutN2 != null) {
            refreshLoadMoreLayoutN2.setActionCallback(null);
        }
        this.f100779q = null;
    }

    public final void d(String str, TextView textView, int i16, int i17) {
        Context context = this.f100769d;
        int i18 = this.f100770e;
        CharSequence charSequenceI = j42.q0.i(str, context, '#', i16, i17, i18, i18);
        if (textView == null) {
            return;
        }
        textView.setText(charSequenceI);
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        return false;
    }

    public final void f(boolean z16) {
        this.f100783u = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set downContinue " + z16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.e8.g():void");
    }

    public final void h(String str, int i16, String str2, TextView textView, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "loadHighLightIcon: iconUrl" + str + " highLightColor:" + i16, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119621e), p1Var.h(oe2.o1.B));
        z7 z7Var = new z7(this, str2, textView, i17, i18, str);
        cVarB.getClass();
        cVarB.f247285d = z7Var;
        cVarB.f247291j = new b8(str, this, str2, textView, i17, i18);
        cVarB.f247290i = new c8(this, str2, textView, i17, i18);
        cVarB.f();
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f100780r.add(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    @Override // c75.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y1(androidx.recyclerview.widget.c2 r11, android.view.View r12, int r13, androidx.recyclerview.widget.h3 r14) {
        /*
            r10 = this;
            c75.s0 r14 = (c75.s0) r14
            java.lang.String r13 = "adapter"
            kotlin.jvm.internal.o.g(r11, r13)
            java.lang.String r11 = "view"
            kotlin.jvm.internal.o.g(r12, r11)
            java.lang.String r11 = "holder"
            kotlin.jvm.internal.o.g(r14, r11)
            java.lang.Object r11 = r14.f20435i
            sf2.b1 r11 = (sf2.b1) r11
            r12 = 0
            if (r11 == 0) goto L1b
            wq4.ix0 r11 = r11.f355268d
            goto L1c
        L1b:
            r11 = r12
        L1c:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "click likeInfo:"
            r13.<init>(r0)
            if (r11 == 0) goto L28
            java.lang.String r0 = r11.f401937g
            goto L29
        L28:
            r0 = r12
        L29:
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.String r0 = "Finder.FavListDrawerPresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r12)
            if (r11 == 0) goto Lda
            java.lang.String r12 = r11.f401937g
            java.lang.String r13 = ""
            if (r12 != 0) goto L3f
            r2 = r13
            goto L40
        L3f:
            r2 = r12
        L40:
            com.tencent.mm.plugin.finder.storage.FinderItem r12 = r10.a()
            long r0 = r12.getId()
            com.tencent.mm.plugin.finder.storage.FinderItem r12 = r10.a()
            java.lang.String r12 = r12.getObjectNonceId()
            java.lang.String r3 = r11.f401936f
            if (r3 != 0) goto L55
            goto L56
        L55:
            r13 = r3
        L56:
            java.lang.String r3 = "nonceId"
            kotlin.jvm.internal.o.g(r12, r3)
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            java.lang.String r5 = "feedUser"
            java.lang.String r6 = "getContext(...)"
            java.lang.String r7 = "IsPoster"
            r8 = 1
            android.content.Context r14 = r14.f20431e
            if (r4 != 0) goto L83
            kotlin.jvm.internal.o.f(r14, r6)
            java.lang.String r4 = np2.c.e(r14)
            boolean r4 = kotlin.jvm.internal.o.b(r2, r4)
            if (r4 == 0) goto L83
            r3.putExtra(r7, r8)
            r3.putExtra(r5, r2)
            goto L87
        L83:
            r4 = 0
            r3.putExtra(r7, r4)
        L87:
            java.lang.String r4 = "Action"
            r3.putExtra(r4, r8)
            java.lang.String r4 = "Avatar"
            java.lang.String r9 = r11.f401935e
            r3.putExtra(r4, r9)
            java.lang.String r4 = "Nickname"
            java.lang.String r9 = r11.f401934d
            r3.putExtra(r4, r9)
            java.lang.String r4 = "FeedId"
            r3.putExtra(r4, r0)
            kotlin.jvm.internal.o.f(r14, r6)
            java.lang.String r0 = np2.c.e(r14)
            r3.putExtra(r5, r0)
            java.lang.String r0 = "FeedNonceId"
            r3.putExtra(r0, r12)
            java.lang.String r12 = "FavId"
            r3.putExtra(r12, r13)
            r3.putExtra(r7, r8)
            java.lang.String r12 = "V5UserName"
            java.lang.String r11 = r11.f401937g
            r3.putExtra(r12, r11)
            java.lang.String r11 = "isFingerLike"
            r3.putExtra(r11, r8)
            java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r11 = com.tencent.mm.plugin.finder.assist.j0.class
            bv4.m r11 = bv4.n0.c(r11)
            java.lang.String r12 = "getService(...)"
            kotlin.jvm.internal.o.f(r11, r12)
            r0 = r11
            com.tencent.mm.plugin.finder.assist.j0 r0 = (com.tencent.mm.plugin.finder.assist.j0) r0
            r4 = 8
            r5 = 0
            r6 = 16
            r7 = 0
            r1 = r14
            com.tencent.mm.plugin.finder.assist.j0.Gh(r0, r1, r2, r3, r4, r5, r6, r7)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.e8.y1(androidx.recyclerview.widget.c2, android.view.View, int, androidx.recyclerview.widget.h3):void");
    }
}
