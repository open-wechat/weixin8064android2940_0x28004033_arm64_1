package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderAtFeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/loader/FinderAtFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/q;", "Lcom/tencent/mm/plugin/finder/feed/p;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAtTimelineUI extends FinderLoaderFeedUI<FinderAtFeedLoader, com.tencent.mm.plugin.finder.feed.q, com.tencent.mm.plugin.finder.feed.p> {
    public static final ConcurrentHashMap H = new ConcurrentHashMap();
    public final com.tencent.mm.sdk.platformtools.q3 F;
    public int G;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.p f103375w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.q f103376x;

    /* renamed from: y, reason: collision with root package name */
    public FinderAtFeedLoader f103377y;

    /* renamed from: u, reason: collision with root package name */
    public final String f103373u = "Finder.FinderAtTimelineUI";

    /* renamed from: v, reason: collision with root package name */
    public int f103374v = -1;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f103378z = oh5.h.a(new q1(this));
    public final oh5.g A = oh5.h.a(new d1(this));
    public final oh5.g B = oh5.h.a(new l1(this));
    public final oh5.g C = oh5.h.a(new p1(this));
    public final oh5.g D = oh5.h.a(new e1(this));
    public final int E = 2;

    public FinderAtTimelineUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<FinderAtFeedUpdateEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderAtTimelineUI$updateAtFeedListener$1
            {
                this.__eventId = 1648420458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderAtFeedUpdateEvent event = (FinderAtFeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                return true;
            }
        };
        this.F = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new f1(this));
        this.G = -1;
    }

    public static final void b7(FinderAtTimelineUI finderAtTimelineUI) {
        FinderItem feedObject;
        com.tencent.mm.plugin.finder.feed.q qVar = finderAtTimelineUI.f103376x;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = qVar.getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iT = linearLayoutManager != null ? linearLayoutManager.t() : -1;
        if (finderAtTimelineUI.f103374v != iT) {
            FinderAtFeedLoader finderAtFeedLoader = finderAtTimelineUI.f103377y;
            if (finderAtFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            DataBuffer dataListJustForAdapter = finderAtFeedLoader.getDataListJustForAdapter();
            if (!(dataListJustForAdapter.size() > iT && iT >= 0)) {
                dataListJustForAdapter = null;
            }
            sf2.j5 j5Var = dataListJustForAdapter != null ? (sf2.j5) dataListJustForAdapter.get(iT) : null;
            BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && feedObject.getMentionListSelected() == 3) {
                String strSa = ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(feedObject.getId());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", strSa);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                jz jzVar = (jz) d05.z.f207384a.a(finderAtTimelineUI).a(jz.class);
                f3Var.df(0, "if_show_mentionedfeed", string, jzVar != null ? jzVar.J3() : null);
            }
            finderAtTimelineUI.f103374v = iT;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (c7() == 1) {
            return d7() ? 62 : 63;
        }
        return 13;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderAtFeedLoader finderAtFeedLoader = this.f103377y;
        if (finderAtFeedLoader != null) {
            return finderAtFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.p pVar = this.f103375w;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.q qVar = this.f103376x;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        oh5.g gVar = this.C;
        String str = (String) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(str, "<get-title>(...)");
        if ((str.length() == 0) == true) {
            setMMTitle(R.string.cln);
        } else {
            setMMTitle((String) ((oh5.n) gVar).getValue());
        }
        StringBuilder sb6 = new StringBuilder("[initOnCreate] username=");
        oh5.g gVar2 = this.f103378z;
        sb6.append((String) ((oh5.n) gVar2).getValue());
        sb6.append(" fromScene=");
        sb6.append(c7());
        com.tencent.mm.sdk.platformtools.m2.j(this.f103373u, sb6.toString(), null);
        H.clear();
        if (c7() == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str2 = (String) ((oh5.n) gVar2).getValue();
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            g0Var.c(21206, Integer.valueOf(kotlin.jvm.internal.o.b(str2, np2.c.e(context)) ? 1 : 0), 2);
        }
        boolean zD7 = d7();
        String str3 = (String) ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(str3, "<get-username>(...)");
        int i16 = this.E;
        int iC7 = c7();
        oh5.g gVar3 = this.A;
        com.tencent.mm.plugin.finder.feed.p pVar = new com.tencent.mm.plugin.finder.feed.p(this, zD7, str3, i16, iC7, (al2) ((oh5.n) gVar3).getValue());
        this.f103375w = pVar;
        this.f103376x = new com.tencent.mm.plugin.finder.feed.q(this, pVar, this.E, getA(), c7() != 1);
        View viewFindViewById = findViewById(R.id.imf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderAtTimelineUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.C;
        String str4 = (String) ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(str4, "<get-username>(...)");
        FinderAtFeedLoader finderAtFeedLoader = new FinderAtFeedLoader(m0Var, str4, (al2) ((oh5.n) gVar3).getValue());
        finderAtFeedLoader.initFromCache(getIntent());
        finderAtFeedLoader.f113908n = getIntent().getIntExtra("key_from_page", 100);
        finderAtFeedLoader.f113904g = new i1(this);
        finderAtFeedLoader.f113905h = new j1(this);
        finderAtFeedLoader.setInitDone(new k1(this, finderAtFeedLoader));
        this.f103377y = finderAtFeedLoader;
        com.tencent.mm.plugin.finder.feed.q qVar = this.f103376x;
        if (qVar != null) {
            qVar.l().getRecyclerView().f(new h1(this));
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    public final int c7() {
        return ((Number) ((oh5.n) this.D).getValue()).intValue();
    }

    public final boolean d7() {
        return ((Boolean) ((oh5.n) this.B).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ae7;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.FinderAtTimelineUI;
        ((kq1.a) vVar).Ld(this, cVar);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new m1(this));
        if (getIntent().getBooleanExtra("force_show_ad_tip", false)) {
            com.tencent.mm.plugin.finder.feed.q qVar = this.f103376x;
            if (qVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            qVar.getRecyclerView().f(new g1(this));
        }
        com.tencent.mm.plugin.finder.feed.q qVar2 = this.f103376x;
        if (qVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        qVar2.getRecyclerView().post(new n1(this));
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, cVar);
        aVar.sd(this, qq1.a.Finder);
        aVar.da(this, new o1(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        H.clear();
        this.F.removeCallbacksAndMessages(null);
    }
}
