package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.a81;
import wq4.eu0;

/* loaded from: classes2.dex */
public class hd implements h10, c75.x, c75.y, c65.b {
    public final FinderLikeDrawerPresenter$thanksUpdateListener$1 A;
    public final vc B;

    /* renamed from: d, reason: collision with root package name */
    public final Context f101034d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f101035e;

    /* renamed from: f, reason: collision with root package name */
    public FinderItem f101036f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f101037g;

    /* renamed from: h, reason: collision with root package name */
    public String f101038h;

    /* renamed from: i, reason: collision with root package name */
    public pj0.t f101039i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f101040m;

    /* renamed from: n, reason: collision with root package name */
    public final String f101041n;

    /* renamed from: o, reason: collision with root package name */
    public c75.s0 f101042o;

    /* renamed from: p, reason: collision with root package name */
    public tn2.f f101043p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f101044q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f101045r;

    /* renamed from: s, reason: collision with root package name */
    public int f101046s;

    /* renamed from: t, reason: collision with root package name */
    public final sf2.m6 f101047t;

    /* renamed from: u, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f101048u;

    /* renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArraySet f101049v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f101050w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f101051x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f101052y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f101053z;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.feed.FinderLikeDrawerPresenter$thanksUpdateListener$1] */
    public hd(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f101034d = context;
        this.f101035e = z16;
        this.f101038h = "";
        this.f101040m = new ArrayList();
        this.f101041n = nt0.w1.s();
        this.f101045r = true;
        this.f101047t = new sf2.m6();
        this.f101049v = new CopyOnWriteArraySet();
        this.f101053z = oh5.h.a(new zc(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<FinderThanksUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderLikeDrawerPresenter$thanksUpdateListener$1
            {
                this.__eventId = 1097932050;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ld ldVar = event.f51678g;
                if (ldVar != null && ldVar.f213502d == 2) {
                    ah0.v.V(new gd(ldVar != null ? oh5.x.a(ldVar.f213499a) : null, ldVar != null ? ldVar.f213501c : null, this.f100294d, event));
                }
                return false;
            }
        };
        this.B = new vc(this);
    }

    public static final boolean i(hd hdVar) {
        hdVar.getClass();
        return (((Number) ((o32.g) ((oh5.n) a20.V1).getValue()).p()).intValue() == 1 || hdVar.f101051x) && !j42.r.b();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public WxRecyclerAdapter a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(j(), this.f101040m, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = this;
        wxRecyclerAdapter.f20415n = this;
        return wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public androidx.recyclerview.widget.m2 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new uc();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void c(tn2.f builder, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, LinkedList linkedList) {
        tn2.f fVar;
        pj0.t tVar;
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f101036f = finderItem;
        this.f101037g = gVar;
        this.f101039i = new pj0.t("FinderLikeExecutor");
        this.f101043p = builder;
        StringBuilder sb6 = new StringBuilder("onAttach ");
        sb6.append(finderItem != null ? Long.valueOf(finderItem.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        pj0.t tVar2 = this.f101039i;
        if (tVar2 != null) {
            tVar2.e();
        }
        l();
        this.f101040m.clear();
        alive();
        try {
            androidx.recyclerview.widget.c2 adapter = builder.o().getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.B);
            }
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.DrawerPresenter", e16, "", new Object[0]);
        }
        builder.g(false);
        tn2.f fVar2 = this.f101043p;
        if (fVar2 != null) {
            fVar2.k().l(true);
        }
        builder.o().getRecyclerView().setLayoutFrozen(false);
        builder.o().setActionCallback(new bd(this, finderItem));
        tn2.f fVar3 = this.f101043p;
        if (fVar3 != null) {
            FrameLayout frameLayout = fVar3.f365998h;
            if (frameLayout == null) {
                kotlin.jvm.internal.o.o("loadingLayout");
                throw null;
            }
            frameLayout.setVisibility(8);
            fVar3.n().setOnClickListener(null);
        }
        tn2.f fVar4 = this.f101043p;
        if (fVar4 != null) {
            fVar4.p();
        }
        if (finderItem != null && (tVar = this.f101039i) != null) {
            tVar.b(new pj0.r(new fd(true, finderItem, this, null), null, 2, null));
        }
        if (!this.f101045r && (fVar = this.f101043p) != null) {
            RefreshLoadMoreLayout.I(fVar.o(), null, 1, null);
        }
        this.f101050w = true;
        Context context = this.f101034d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.dr) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class)).B3();
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void d(Context context, FrameLayout headerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public int f() {
        return this.f101046s;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void g(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public int getScene() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public RecyclerView.LayoutManager h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new LinearLayoutManager(context, 1, false);
    }

    public c75.s j() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderLikeDrawerPresenter$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                boolean zI = hd.i(this.this$0);
                hd hdVar = this.this$0;
                return new com.tencent.mm.plugin.finder.convert.hg(zI, new qc(hdVar), new rc(hdVar), new sc(hdVar), new tc(hdVar));
            }
        };
    }

    public final void k(boolean z16) {
        this.f101045r = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set downContinue " + z16, null);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f101049v.add(aVar);
    }

    public void l() {
        FinderObject feedObject;
        tn2.f fVar = this.f101043p;
        if (fVar != null) {
            TextView textViewH = fVar.h();
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            pp2.p5 p5Var = new pp2.p5();
            FinderItem finderItem = this.f101036f;
            p5Var.f329543b = finderItem != null ? finderItem.getFeedObject() : null;
            p5Var.f329544c = this.f101046s;
            p5Var.f329546e = this.f101047t;
            p5Var.f329545d = true;
            dl2.c0 c0Var = dl2.c0.f214813a;
            FinderItem finderItem2 = this.f101036f;
            p5Var.f329542a = c0Var.e((finderItem2 == null || (feedObject = finderItem2.getFeedObject()) == null) ? 0 : feedObject.getObjectType());
            ((jk2.m0) w5Var).ma(textViewH, p5Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.h10
    public void onDetach() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        if (!this.f101050w) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        Context context = this.f101034d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.dr) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.dr.class)).C3();
        this.f101050w = false;
        pj0.t tVar = this.f101039i;
        if (tVar != null) {
            tVar.f();
        }
        this.f101039i = null;
        dead();
        Iterator it = this.f101049v.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        this.f101049v.clear();
        this.f101040m.clear();
        this.f101048u = null;
        this.f101044q = false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set upContinue false", null);
        k(true);
        tn2.f fVar = this.f101043p;
        RefreshLoadMoreLayout refreshLoadMoreLayoutO = fVar != null ? fVar.o() : null;
        if (refreshLoadMoreLayoutO != null) {
            refreshLoadMoreLayoutO.setHasBottomMore(true);
        }
        tn2.f fVar2 = this.f101043p;
        if (fVar2 != null && (recyclerView = fVar2.o().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        tn2.f fVar3 = this.f101043p;
        RecyclerView recyclerView2 = fVar3 != null ? fVar3.o().getRecyclerView() : null;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutFrozen(true);
        }
        tn2.f fVar4 = this.f101043p;
        RefreshLoadMoreLayout refreshLoadMoreLayoutO2 = fVar4 != null ? fVar4.o() : null;
        if (refreshLoadMoreLayoutO2 != null) {
            refreshLoadMoreLayoutO2.setActionCallback(null);
        }
        this.f101043p = null;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.e1 e1Var = (sf2.e1) holder.f20435i;
        a81 a81Var = e1Var != null ? e1Var.f355321d : null;
        StringBuilder sb6 = new StringBuilder("click likeInfo:");
        sb6.append(a81Var != null ? a81Var.getString(5) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        FinderItem finderItem = this.f101036f;
        if (finderItem == null || a81Var == null) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String feedUserName = finderItem.getUserName();
        long id6 = finderItem.getId();
        String nonceId = finderItem.getObjectNonceId();
        j0Var.getClass();
        kotlin.jvm.internal.o.g(feedUserName, "feedUserName");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        Intent intent = new Intent();
        if (com.tencent.mm.sdk.platformtools.x8.K0(feedUserName) || !kotlin.jvm.internal.o.b(feedUserName, np2.c.e(context))) {
            intent.putExtra("IsPoster", false);
            intent.putExtra("Action", 2);
        } else {
            intent.putExtra("IsPoster", true);
            intent.putExtra("Action", 1);
            intent.putExtra("feedUser", feedUserName);
        }
        intent.putExtra("Avatar", a81Var.getString(1));
        intent.putExtra("Nickname", a81Var.getString(0));
        intent.putExtra("CommentId", a81Var.getLong(2));
        intent.putExtra("FeedId", id6);
        intent.putExtra("FeedNonceId", nonceId);
        intent.putExtra("V5UserName", a81Var.getString(5));
        intent.putExtra("hideSendMsg", this.f101035e);
        if (((eu0) a81Var.getCustom(8)) != null) {
            eu0 eu0Var = (eu0) a81Var.getCustom(8);
            intent.putExtra("ContactMsgInfo", eu0Var != null ? eu0Var.toByteArray() : null);
        }
        com.tencent.mm.plugin.finder.view.w2 w2VarDh = j0Var.Dh(context, a81Var.getString(5), intent, 4, new com.tencent.mm.plugin.finder.assist.g0(context));
        Dialog dialog = w2VarDh.f125214d;
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.addFlags(2);
        }
        Dialog dialog2 = w2VarDh.f125214d;
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 != null) {
            window2.setDimAmount(0.6f);
        }
        if (((eu0) a81Var.getCustom(8)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "msgInfo is null ,feedId:" + id6 + ",likeId:" + a81Var.getLong(2), null);
        }
    }
}
