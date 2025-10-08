package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class FinderPostRemindUIC extends UIComponent implements im2.u0 {

    /* renamed from: d, reason: collision with root package name */
    public int f125596d;

    /* renamed from: e, reason: collision with root package name */
    public sf2.y1 f125597e;

    /* renamed from: f, reason: collision with root package name */
    public long f125598f;

    /* renamed from: g, reason: collision with root package name */
    public long f125599g;

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f125600h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f125601i;

    /* renamed from: m, reason: collision with root package name */
    public sf2.o4 f125602m;

    /* renamed from: n, reason: collision with root package name */
    public final tv f125603n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderPostRemindUIC$feedProgressListener$1 f125604o;

    /* renamed from: p, reason: collision with root package name */
    public final FinderPostRemindUIC$feedDeleteListener$1 f125605p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedDeleteListener$1] */
    public FinderPostRemindUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125600h = new ConcurrentHashMap();
        this.f125601i = new ConcurrentHashMap();
        this.f125602m = sf2.o4.f355505e;
        this.f125603n = new tv(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125604o = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderPostRemindUIC finderPostRemindUIC = this.f125607d;
                long j16 = finderPostRemindUIC.f125598f;
                if (j16 <= 0) {
                    return true;
                }
                dl.ha haVar = event.f51597g;
                if (haVar.f213014a != j16 || haVar.f213015b <= 0) {
                    return true;
                }
                finderPostRemindUIC.f125601i.put(Long.valueOf(j16), Integer.valueOf(haVar.f213015b));
                r65.d.b(new sv(finderPostRemindUIC, event));
                return true;
            }
        };
        this.f125605p = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                long j17 = eaVar.f212690a;
                FinderPostRemindUIC finderPostRemindUIC = this.f125606d;
                if (j16 == finderPostRemindUIC.f125598f || j17 == finderPostRemindUIC.f125599g) {
                    r65.d.b(new rv(finderPostRemindUIC));
                }
                return true;
            }
        };
    }

    public static final void B3(FinderPostRemindUIC finderPostRemindUIC, RecyclerView recyclerView, vi2.u uVar) {
        BaseFinderFeed baseFinderFeed;
        long itemId = 0;
        if (finderPostRemindUIC.f125598f <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[checkShowRemind] localId is zero, source:" + uVar, null);
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iW = linearLayoutManager.w();
        androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iW);
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        if (s0Var != null && (baseFinderFeed = (BaseFinderFeed) s0Var.f20435i) != null) {
            itemId = baseFinderFeed.getItemId();
        }
        boolean z16 = itemId == finderPostRemindUIC.f125598f || itemId == finderPostRemindUIC.f125599g;
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[checkShowRemind] curPosition:" + iW + " curShowState:" + finderPostRemindUIC.f125602m + " curFeedId:" + ah0.v.t(itemId) + " localId:" + finderPostRemindUIC.f125598f + " source:" + uVar, null);
        if (z16 && finderPostRemindUIC.f125602m == sf2.o4.f355504d) {
            finderPostRemindUIC.f125602m = sf2.o4.f355505e;
            finderPostRemindUIC.E3(uVar);
        } else {
            if (z16 || finderPostRemindUIC.f125602m != sf2.o4.f355505e) {
                return;
            }
            finderPostRemindUIC.f125602m = sf2.o4.f355504d;
            finderPostRemindUIC.E3(uVar);
        }
    }

    public static final void C3(FinderPostRemindUIC finderPostRemindUIC) {
        sf2.y1 y1Var = finderPostRemindUIC.f125597e;
        sf2.q4 q4Var = y1Var != null ? y1Var.f355684i : null;
        if (q4Var != null) {
            q4Var.f355534a = sf2.o4.f355505e;
        }
        finderPostRemindUIC.F3();
        finderPostRemindUIC.f125598f = 0L;
        finderPostRemindUIC.f125599g = 0L;
        finderPostRemindUIC.f125600h.remove(0L);
        finderPostRemindUIC.f125602m = sf2.o4.f355505e;
    }

    public final void D3(long j16, sf2.r4 r4Var, long j17) {
        sf2.q4 q4Var;
        sf2.y1 y1Var = this.f125597e;
        if (y1Var != null && (q4Var = y1Var.f355684i) != null) {
            q4Var.f355535b = j16;
            kotlin.jvm.internal.o.g(r4Var, "<set-?>");
            q4Var.f355536c = r4Var;
            q4Var.f355538e = j17;
            Integer num = (Integer) this.f125601i.get(Long.valueOf(j16));
            q4Var.f355537d = num == null ? 0 : num.intValue();
        }
        F3();
    }

    public final void E3(vi2.u uVar) {
        sf2.q4 q4Var;
        sf2.r4 r4Var = (sf2.r4) this.f125600h.get(Long.valueOf(this.f125598f));
        if (r4Var == null) {
            r4Var = sf2.r4.f355565d;
        }
        sf2.y1 y1Var = this.f125597e;
        if (y1Var != null && (q4Var = y1Var.f355684i) != null) {
            sf2.o4 o4Var = this.f125602m;
            kotlin.jvm.internal.o.g(o4Var, "<set-?>");
            q4Var.f355534a = o4Var;
            long j16 = this.f125598f;
            q4Var.f355535b = j16;
            q4Var.f355536c = r4Var;
            Integer num = (Integer) this.f125601i.get(Long.valueOf(j16));
            q4Var.f355537d = num == null ? 0 : num.intValue();
            kotlin.jvm.internal.o.g(uVar, "<set-?>");
            q4Var.f355539f = uVar;
        }
        F3();
    }

    public final void F3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).E3(this.f125596d);
        if (finderHomeTabFragmentE3 == null) {
            return;
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(finderHomeTabFragmentE3).a(l1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[notifyUpdate] result:" + ((l1) c1VarA).D3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.a(this);
        alive();
        alive();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[onCreate]", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.r(this);
        dead();
        dead();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[onDestroy]", null);
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        sf2.r4 r4Var = sf2.r4.f355569h;
        this.f125600h.put(Long.valueOf(j16), r4Var);
        D3(j16, r4Var, 0L);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[onPostEnd] localId:" + j16, null);
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        this.f125599g = j17;
        sf2.r4 r4Var = sf2.r4.f355568g;
        this.f125600h.put(Long.valueOf(j16), r4Var);
        D3(j16, r4Var, j17);
        vi2.t tVar = vi2.t.f382381d;
        oh5.g gVar = com.tencent.mm.plugin.finder.storage.c70.f119444a;
        ah0.v.T(((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.c70.L).getValue()).p()).longValue() * 1000, new qv(this));
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[onPostOk] localId:" + j16 + " svrId:" + ah0.v.t(this.f125599g), null);
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
        Long lValueOf = Long.valueOf(j16);
        ConcurrentHashMap concurrentHashMap = this.f125600h;
        sf2.r4 r4Var = (sf2.r4) concurrentHashMap.get(lValueOf);
        if (r4Var == null) {
            r4Var = sf2.r4.f355565d;
        }
        if (r4Var == sf2.r4.f355565d) {
            this.f125598f = j16;
            concurrentHashMap.put(Long.valueOf(j16), sf2.r4.f355566e);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindUIC", "[onPostStart] localId:" + j16, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedDeleteListener$1] */
    public FinderPostRemindUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125600h = new ConcurrentHashMap();
        this.f125601i = new ConcurrentHashMap();
        this.f125602m = sf2.o4.f355505e;
        this.f125603n = new tv(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125604o = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderPostRemindUIC finderPostRemindUIC = this.f125607d;
                long j16 = finderPostRemindUIC.f125598f;
                if (j16 <= 0) {
                    return true;
                }
                dl.ha haVar = event.f51597g;
                if (haVar.f213014a != j16 || haVar.f213015b <= 0) {
                    return true;
                }
                finderPostRemindUIC.f125601i.put(Long.valueOf(j16), Integer.valueOf(haVar.f213015b));
                r65.d.b(new sv(finderPostRemindUIC, event));
                return true;
            }
        };
        this.f125605p = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderPostRemindUIC$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                long j17 = eaVar.f212690a;
                FinderPostRemindUIC finderPostRemindUIC = this.f125606d;
                if (j16 == finderPostRemindUIC.f125598f || j17 == finderPostRemindUIC.f125599g) {
                    r65.d.b(new rv(finderPostRemindUIC));
                }
                return true;
            }
        };
    }
}
