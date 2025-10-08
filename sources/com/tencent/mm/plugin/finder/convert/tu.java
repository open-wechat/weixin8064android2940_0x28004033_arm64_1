package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderFeedAlbumView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.al2;
import wq4.h56;
import wq4.ho2;
import wq4.js2;
import wq4.o41;
import wq4.q04;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class tu extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final yx f98935e;

    /* renamed from: f, reason: collision with root package name */
    public final int f98936f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f98937g;

    /* renamed from: h, reason: collision with root package name */
    public al2 f98938h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f98939i;

    /* renamed from: m, reason: collision with root package name */
    public final pj0.t f98940m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f98941n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.internal.z0 f98942o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f98943p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f98944q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f98945r;

    /* renamed from: s, reason: collision with root package name */
    public final su f98946s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderStreamCardAlbumConvert$lifecycleObserver$1 f98947t;

    /* renamed from: u, reason: collision with root package name */
    public RecyclerView f98948u;

    /* renamed from: v, reason: collision with root package name */
    public View f98949v;

    /* renamed from: w, reason: collision with root package name */
    public final ut f98950w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f98951x;

    /* JADX WARN: Type inference failed for: r10v11, types: [com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$lifecycleObserver$1] */
    public tu(yx contract, int i16) {
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98935e = contract;
        this.f98936f = i16;
        this.f98937g = oh5.h.a(qu.f98701d);
        this.f98939i = oh5.h.a(bu.f97470d);
        pj0.t tVar = new pj0.t("StreamCardFeedLoader");
        tVar.e();
        this.f98940m = tVar;
        this.f98942o = new com.tencent.mm.plugin.finder.feed.model.internal.z0(0L, 1, null);
        ArrayList arrayList = new ArrayList(4);
        for (int i17 = 0; i17 < 4; i17++) {
            arrayList.add(new q04());
        }
        this.f98943p = arrayList;
        this.f98944q = new Rect();
        this.f98945r = new Rect();
        this.f98946s = new su(this);
        this.f98947t = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$lifecycleObserver$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                ut utVar;
                com.tencent.mm.plugin.finder.feed.kr krVar;
                tu tuVar = this.f97321d;
                View view = tuVar.f98949v;
                if (view == null || !tu.n(tuVar, view) || (krVar = (utVar = tuVar.f98950w).f99034a) == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - utVar.f99036c;
                int iIndexOf = tuVar.f98935e.C.getDataListJustForAdapter().indexOf(krVar);
                fk2.l4 l4Var = fk2.l4.f230460a;
                String string = krVar.f101352d.getString(1);
                if (string == null) {
                    string = "";
                }
                String str = string;
                al2 al2Var = tuVar.f98938h;
                if (al2Var != null) {
                    l4Var.a(str, krVar, iIndexOf, jCurrentTimeMillis, al2Var);
                } else {
                    kotlin.jvm.internal.o.o("contextObj");
                    throw null;
                }
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                tu tuVar = this.f97321d;
                View view = tuVar.f98949v;
                if (view == null || !tu.n(tuVar, view)) {
                    return;
                }
                tuVar.f98950w.f99036c = System.currentTimeMillis();
            }
        };
        this.f98950w = new ut(null, 0L, 0L, 0L, -1);
    }

    public static final boolean n(tu tuVar, View view) {
        Rect rect = tuVar.f98944q;
        view.getHitRect(rect);
        RecyclerView recyclerView = tuVar.f98948u;
        Rect rect2 = tuVar.f98945r;
        if (recyclerView != null) {
            recyclerView.getLocalVisibleRect(rect2);
        }
        int i16 = rect.top;
        if (i16 < 0) {
            rect.top = 0;
        } else {
            int i17 = rect2.bottom;
            if (i16 > i17) {
                rect.top = i17;
            }
        }
        int i18 = rect.bottom;
        if (i18 < 0) {
            rect.bottom = 0;
        } else {
            int i19 = rect2.bottom;
            if (i18 > i19) {
                rect.bottom = i19;
            }
        }
        return view.getHeight() > 0 && rect.height() > 0 && rect.height() >= view.getHeight() / 6;
    }

    public static final void o(tu tuVar, Context context, int i16, c75.s0 s0Var) throws JSONException {
        tuVar.getClass();
        com.tencent.mm.plugin.finder.feed.kr krVar = (com.tencent.mm.plugin.finder.feed.kr) s0Var.f20435i;
        LinkedList linkedList = krVar.f101354f;
        if (com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
            return;
        }
        int iIndexOf = tuVar.f98935e.C.getDataListJustForAdapter().indexOf(krVar);
        fk2.l4 l4Var = fk2.l4.f230460a;
        String string = krVar.f101352d.getString(1);
        if (string == null) {
            string = "";
        }
        long j16 = krVar.f101352d.getLong(14);
        long itemId = ((BaseFinderFeed) linkedList.get(0)).getItemId();
        al2 al2Var = tuVar.f98938h;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        l4Var.b(string, j16, i16, itemId, al2Var, iIndexOf);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", "[jumpRelatedTimelineUI] parentIndex=" + iIndexOf + " cardBuffer=" + krVar.f101352d.getByteString(6), null);
        if (((BaseFinderFeed) linkedList.get(0)).getItemId() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("TITLE_WORDING", krVar.f101352d.getString(1));
        intent.putExtra("CARD_ID", krVar.f101352d.getLong(14));
        intent.putExtra("GET_REL_SCENE", krVar.f101352d.getInteger(9));
        intent.putExtra("STREAM_CARD", krVar.f101352d.toByteArray());
        intent.putExtra("COMMENT_SCENE", 51);
        j42.z.b(intent, 0, new LinkedList(linkedList), krVar.f101352d.getByteString(6), null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ma(context, intent);
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43943n;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f98948u = recyclerView;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f98938h = ((jz) d05.z.f207384a.a((MMActivity) context).a(jz.class)).K3(this.f98936f);
        su suVar = this.f98946s;
        recyclerView.U0(suVar);
        recyclerView.f(suVar);
        Context context2 = recyclerView.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        androidx.lifecycle.o lifecycle = ((MMActivity) context2).getLifecycle();
        FinderStreamCardAlbumConvert$lifecycleObserver$1 finderStreamCardAlbumConvert$lifecycleObserver$1 = this.f98947t;
        lifecycle.c(finderStreamCardAlbumConvert$lifecycleObserver$1);
        Context context3 = recyclerView.getContext();
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context3).getLifecycle().a(finderStreamCardAlbumConvert$lifecycleObserver$1);
        LinearLayout linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.f42876lr1);
        linearLayout.post(new eu(linearLayout));
        linearLayout.setOnClickListener(new gu(this, holder, i16));
        holder.itemView.findViewById(R.id.f43046mh2).setOnClickListener(new hu(holder));
        holder.itemView.findViewById(R.id.f40240b72).setOnClickListener(new iu(holder));
        com.tencent.mm.ui.oj.o0(((TextView) holder.itemView.findViewById(R.id.f40240b72)).getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(((TextView) holder.itemView.findViewById(R.id.lqz)).getPaint(), 0.8f);
        holder.itemView.findViewById(R.id.f43043mh0).setOnClickListener(new ju(holder, this));
        holder.itemView.findViewById(R.id.f40242b74).setOnClickListener(new ku(holder, this));
        FinderFeedAlbumView finderFeedAlbumView = (FinderFeedAlbumView) holder.itemView.findViewById(R.id.f40930dz4);
        lu luVar = new lu(holder, this, this.f98943p);
        luVar.f321100c = new mu(holder, this);
        finderFeedAlbumView.setAdapter(luVar);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", "[onDetachedFromRecyclerView] ret=" + this.f98942o.a() + " report unReadItem", null);
        IResponse iResponse = this.f98942o.f102210c;
        if (iResponse != null) {
            int i16 = this.f98936f;
            Iterable<sf2.j5> incrementList = iResponse.getIncrementList();
            if (incrementList == null) {
                incrementList = new LinkedList();
            }
            al2 al2Var = this.f98938h;
            if (al2Var == null) {
                kotlin.jvm.internal.o.o("contextObj");
                throw null;
            }
            LinkedList linkedList = new LinkedList();
            for (sf2.j5 j5Var : incrementList) {
                if (!cl2.k.f24702a.i(i16, j5Var.getItemId())) {
                    js2 js2Var = new js2();
                    js2Var.set(0, Long.valueOf(j5Var.getItemId()));
                    if (j5Var instanceof BaseFinderFeed) {
                        js2Var.set(1, ((BaseFinderFeed) j5Var).getFeedObject().getObjectNonceId());
                    }
                    js2Var.set(3, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(js2Var.getLong(0), al2Var.getInteger(5)));
                    js2Var.set(2, 4);
                    linkedList.add(js2Var);
                }
            }
            if (!linkedList.isEmpty()) {
                new g32.f(linkedList, al2Var).j();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$fetchContent$loader$1, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher] */
    public final void p(boolean z16, com.tencent.mm.plugin.finder.feed.kr krVar, final u06 u06Var, di5.l lVar) {
        o41 o41Var;
        h56 h56Var;
        StringBuilder sb6 = new StringBuilder("[fetchContent] isRefresh=");
        sb6.append(z16);
        sb6.append(" hasCache=");
        sb6.append(this.f98942o.f102210c != null);
        sb6.append(" card request id=");
        ho2 ho2Var = (ho2) krVar.f101352d.getCustom(22);
        sb6.append(ah0.v.t((ho2Var == null || (o41Var = (o41) ho2Var.getCustom(2)) == null || (h56Var = (h56) o41Var.getCustom(20)) == null) ? 0L : h56Var.getLong(0)));
        sb6.append(i32.j.a(krVar.f101352d));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", sb6.toString(), null);
        final al2 al2Var = this.f98938h;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        ?? r36 = new FinderFeedRelTimelineLoader(al2Var) { // from class: com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$fetchContent$loader$1
            @Override // com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
            public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
                return new au(this, u06Var);
            }
        };
        Dispatcher.register$default(r36, new s65.w(), false, 2, null);
        this.f98940m.b(new pj0.r(new zt(z16, krVar, r36, this, u06Var, lVar), null, 2, null));
    }

    public final u06 q(com.tencent.mm.plugin.finder.feed.kr krVar) {
        u06 u06Var = new u06();
        u06Var.set(2, new xj6());
        u06Var.set(1, new wq4.gh());
        u06Var.set(3, new yq4());
        u06Var.set(0, Long.valueOf(krVar.getItemId()));
        u06Var.set(8, krVar.f101352d.getString(15));
        u06Var.set(10, Integer.valueOf(j42.y.b(this.f98936f)));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u06Var.set(5, np2.c.e(context));
        u06Var.set(11, Long.valueOf(krVar.f101355g));
        u06Var.set(6, Long.valueOf(nt0.kc.c()));
        u06Var.set(13, 11);
        return u06Var;
    }

    @Override // c75.r
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void h(c75.s0 holder, com.tencent.mm.plugin.finder.feed.kr item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", "[onBindViewHolder] isHotPatch=" + z16 + " pos=" + i16 + " item=" + i32.j.a(item.f101352d) + " rvFeedList isEmpty=" + item.f101354f.isEmpty(), null);
        this.f98949v = holder.itemView;
        long itemId = item.getItemId();
        ut utVar = this.f98950w;
        utVar.f99035b = itemId;
        utVar.f99037d = i16;
        utVar.f99034a = item;
        item.f101356h = i16;
        if (!z16 && item.f101354f.isEmpty()) {
            ho2 ho2Var = (ho2) item.f101352d.getCustom(20);
            if (ho2Var != null && ho2Var.getInteger(0) == 1) {
                p(false, item, null, new cu(this, holder, i16, i17, z16, list));
            }
        } else if (!item.f101354f.isEmpty()) {
            ArrayList arrayList = this.f98943p;
            arrayList.clear();
            LinkedList linkedList = item.f101354f;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BaseFinderFeed) it.next()).getFeedObject().getMediaList().getFirst());
            }
            arrayList.addAll(arrayList2.subList(0, Math.min(4, item.f101354f.size())));
            FinderFeedAlbumView finderFeedAlbumView = (FinderFeedAlbumView) holder.itemView.findViewById(R.id.f40930dz4);
            finderFeedAlbumView.f123284i = true;
            finderFeedAlbumView.isInLayout();
            finderFeedAlbumView.post(new com.tencent.mm.plugin.finder.view.s8(finderFeedAlbumView));
            finderFeedAlbumView.post(new du(this));
            s(item, q(item));
        }
        ((NeatTextView) holder.itemView.findViewById(R.id.obc)).b(item.f101352d.getString(1));
        ((TextView) holder.itemView.findViewById(R.id.nq_)).setText(item.f101352d.getString(13));
        String string = item.f101352d.getString(21);
        if (string != null) {
            View viewFindViewById = holder.itemView.findViewById(R.id.f42876lr1);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) holder.itemView.findViewById(R.id.lqz)).setText(string);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            View viewFindViewById2 = holder.itemView.findViewById(R.id.f42876lr1);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void s(com.tencent.mm.plugin.finder.feed.kr krVar, u06 u06Var) {
        o41 o41Var;
        h56 h56Var;
        if (((Boolean) ((oh5.n) this.f98939i).getValue()).booleanValue()) {
            String string = krVar.f101352d.getString(21);
            if (string == null || string.length() == 0) {
                return;
            }
            if (this.f98942o.f102210c != null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderStreamCardAlbumConvert", "has cache never use. just return.", null);
                return;
            }
            if (this.f98951x) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderStreamCardAlbumConvert", "isPreloadContenting. just return.", null);
                return;
            }
            this.f98951x = true;
            StringBuilder sb6 = new StringBuilder("[preloadContent] now title=");
            sb6.append(krVar.f101352d.getString(1));
            sb6.append(" stats=");
            long j16 = 0;
            sb6.append(ah0.v.t(u06Var != null ? u06Var.getLong(0) : 0L));
            sb6.append(" card request id=");
            ho2 ho2Var = (ho2) krVar.f101352d.getCustom(22);
            if (ho2Var != null && (o41Var = (o41) ho2Var.getCustom(2)) != null && (h56Var = (h56) o41Var.getCustom(20)) != null) {
                j16 = h56Var.getLong(0);
            }
            sb6.append(ah0.v.t(j16));
            sb6.append(' ');
            sb6.append(i32.j.a(krVar.f101352d));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", sb6.toString(), null);
            this.f98940m.b(new pj0.r(new pu(this, krVar, u06Var), null, 2, null));
        }
    }
}
