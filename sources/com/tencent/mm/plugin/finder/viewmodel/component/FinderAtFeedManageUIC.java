package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedRemoveEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.plugin.finder.storage.FinderAtFeedManagerLayoutConfig$getItemConvertFactory$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;

/* loaded from: classes2.dex */
public final class FinderAtFeedManageUIC extends UIComponent {

    /* renamed from: d */
    public FinderAtFeedLoader f125446d;

    /* renamed from: e */
    public final al2 f125447e;

    /* renamed from: f */
    public final String f125448f;

    /* renamed from: g */
    public final oh5.g f125449g;

    /* renamed from: h */
    public final uo2.a f125450h;

    /* renamed from: i */
    public final oh5.g f125451i;

    /* renamed from: m */
    public final oh5.g f125452m;

    /* renamed from: n */
    public final oh5.g f125453n;

    /* renamed from: o */
    public final oh5.g f125454o;

    /* renamed from: p */
    public final oh5.g f125455p;

    /* renamed from: q */
    public final oh5.g f125456q;

    /* renamed from: r */
    public final oh5.g f125457r;

    /* renamed from: s */
    public final k4 f125458s;

    /* renamed from: t */
    public final FinderAtFeedManageUIC$removeFeedEventListener$1 f125459t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderAtFeedManageUIC$removeFeedEventListener$1] */
    public FinderAtFeedManageUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125447e = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        String stringExtra = getIntent().getStringExtra("KEY_PARAMS_USERNAME");
        this.f125448f = stringExtra == null ? "" : stringExtra;
        this.f125449g = oh5.h.a(new o4(this));
        this.f125450h = new uo2.a();
        this.f125451i = oh5.h.a(new p4(this));
        this.f125452m = oh5.h.a(new q4(this, activity));
        this.f125453n = oh5.h.a(new j4(this));
        this.f125454o = oh5.h.a(new u4(this));
        this.f125455p = oh5.h.a(new t4(this));
        this.f125456q = oh5.h.a(new s4(this));
        this.f125457r = oh5.h.a(new v4(this));
        this.f125458s = new k4(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125459t = new IListener<FeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderAtFeedManageUIC$removeFeedEventListener$1
            {
                this.__eventId = 719772616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedRemoveEvent event = (FeedRemoveEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                this.f125460d.D3().remove(event.f51598g.f213138a, true);
                return false;
            }
        };
    }

    public static final FrameLayout B3(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        return (FrameLayout) ((oh5.n) finderAtFeedManageUIC.f125454o).getValue();
    }

    public static final y32.d C3(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        return (y32.d) ((oh5.n) finderAtFeedManageUIC.f125457r).getValue();
    }

    public final FinderAtFeedLoader D3() {
        FinderAtFeedLoader finderAtFeedLoader = this.f125446d;
        if (finderAtFeedLoader != null) {
            return finderAtFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    public final RecyclerView E3() {
        return (RecyclerView) ((oh5.n) this.f125456q).getValue();
    }

    public final RefreshLoadMoreLayout F3() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f125455p).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.finder.feed.model.internal.t0 t0Var;
        this.f125446d = new FinderAtFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0.A, this.f125448f, this.f125447e);
        Dispatcher.register$default(D3(), (i4) ((oh5.n) this.f125453n).getValue(), false, 2, null);
        F3().setEnableRefresh(false);
        F3().setSuperNestedScroll(false);
        F3().setActionCallback(new n4(this));
        RefreshLoadMoreLayout refreshLoadMoreLayoutF3 = F3();
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutF3.setLoadMoreFooter(viewInflate);
        E3().setLayoutManager((RecyclerView.LayoutManager) ((oh5.n) this.f125452m).getValue());
        RecyclerView recyclerViewE3 = E3();
        oh5.g gVar = this.f125451i;
        ((com.tencent.mm.plugin.finder.storage.p) ((oh5.n) gVar).getValue()).getClass();
        recyclerViewE3.N(new com.tencent.mm.plugin.finder.storage.d70());
        RecyclerView recyclerViewE32 = E3();
        com.tencent.mm.plugin.finder.storage.p pVar = (com.tencent.mm.plugin.finder.storage.p) ((oh5.n) gVar).getValue();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        recyclerViewE32.setRecycledViewPool(pVar.e((MMActivity) activity));
        RecyclerView recyclerViewE33 = E3();
        com.tencent.mm.plugin.finder.storage.p pVar2 = (com.tencent.mm.plugin.finder.storage.p) ((oh5.n) gVar).getValue();
        pVar2.getClass();
        recyclerViewE33.setAdapter(new WxRecyclerAdapter(new FinderAtFeedManagerLayoutConfig$getItemConvertFactory$1(pVar2, null), D3().getDataListJustForAdapter(), false));
        D3().setInitDone(new l4(this));
        D3().f113904g = new m4(this);
        BaseFeedLoader.requestInit$default(D3(), false, 1, null);
        D3().requestRefresh();
        D3().f113905h = new r4(this);
        alive();
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.feed.model.internal.v0.f102194a;
        k4 owner = this.f125458s;
        kotlin.jvm.internal.o.g(owner, "owner");
        ConcurrentHashMap concurrentHashMap2 = com.tencent.mm.plugin.finder.feed.model.internal.v0.f102194a;
        if (concurrentHashMap2.keySet().contains("atFeedManage")) {
            com.tencent.mm.plugin.finder.feed.model.internal.t0 t0Var2 = (com.tencent.mm.plugin.finder.feed.model.internal.t0) concurrentHashMap2.get("atFeedManage");
            if (t0Var2 != null) {
                t0Var2.f102185a = owner;
            }
        } else {
            com.tencent.mm.plugin.finder.feed.model.internal.t0 t0Var3 = new com.tencent.mm.plugin.finder.feed.model.internal.t0();
            t0Var3.f102185a = owner;
            concurrentHashMap2.put("atFeedManage", t0Var3);
        }
        if (concurrentHashMap2.keySet().contains("atFeedManage") && (t0Var = (com.tencent.mm.plugin.finder.feed.model.internal.t0) concurrentHashMap2.get("atFeedManage")) != null && t0Var.f102185a != null) {
            Iterator it = ((ArrayList) t0Var.f102186b).iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LoaderShareStore", "", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.feed.model.internal.t0 t0Var;
        D3().unregister((i4) ((oh5.n) this.f125453n).getValue());
        dead();
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.feed.model.internal.v0.f102194a;
        k4 owner = this.f125458s;
        kotlin.jvm.internal.o.g(owner, "owner");
        ConcurrentHashMap concurrentHashMap2 = com.tencent.mm.plugin.finder.feed.model.internal.v0.f102194a;
        if (!concurrentHashMap2.keySet().contains("atFeedManage")) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LoaderShareStore", "unregisterOwner not exit", null);
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.internal.t0 t0Var2 = (com.tencent.mm.plugin.finder.feed.model.internal.t0) concurrentHashMap2.get("atFeedManage");
        if (t0Var2 != null) {
            if (concurrentHashMap2.keySet().contains("atFeedManage") && (t0Var = (com.tencent.mm.plugin.finder.feed.model.internal.t0) concurrentHashMap2.get("atFeedManage")) != null && t0Var.f102185a != null) {
                Iterator it = ((ArrayList) t0Var.f102186b).iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
            }
            ArrayList arrayList = (ArrayList) t0Var2.f102186b;
            Iterator it5 = arrayList.iterator();
            if (it5.hasNext()) {
                s.e.a(it5.next());
                throw null;
            }
            if (arrayList.isEmpty()) {
                concurrentHashMap2.remove("atFeedManage");
            }
        }
    }
}
