package ux1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: k, reason: collision with root package name */
    public static final List f376716k = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f376717a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f376718b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f376719c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f376720d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f376721e;

    /* renamed from: f, reason: collision with root package name */
    public final a f376722f;

    /* renamed from: g, reason: collision with root package name */
    public final b f376723g;

    /* renamed from: h, reason: collision with root package name */
    public final d f376724h;

    /* renamed from: i, reason: collision with root package name */
    public final e f376725i;

    /* renamed from: j, reason: collision with root package name */
    public final c f376726j;

    public f() {
        HashMap map = new HashMap();
        this.f376717a = map;
        HashMap map2 = new HashMap();
        this.f376718b = map2;
        HashMap map3 = new HashMap();
        this.f376719c = map3;
        HashMap map4 = new HashMap();
        this.f376720d = map4;
        HashMap map5 = new HashMap();
        this.f376721e = map5;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V"));
        map.put("com/tencent/mm/plugin/finder/feed/FinderFavFeedUIContract$FavFeedViewCallback", new Pair("com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", arrayList));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Pair("onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;)V"));
        arrayList2.add(new Pair("onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V"));
        HashMap map6 = new HashMap();
        map6.put("com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$OnItemClickListener", arrayList2);
        map2.put("com/tencent/mm/plugin/finder/feed/FinderTimelineLbsViewCallback$initView$", map6);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new Pair("jumpProfileTimeline", "(ILcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V"));
        map3.put("com/tencent/mm/plugin/finder/feed/FinderProfileUIContract$ProfileViewCallback$FinderProfileAdapter", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new Pair("onGridItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V"));
        map4.put("com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", new Pair("com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", arrayList4));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new Pair("onFeedItemClick", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V"));
        HashMap map7 = new HashMap();
        map7.put("com/tencent/mm/plugin/finder/search/FinderMixSearchUIContract$Presenter", arrayList5);
        map5.put("com/tencent/mm/plugin/finder/search/FinderMixSearchPresenter", map7);
        this.f376722f = new a(this);
        this.f376723g = new b(this);
        this.f376724h = new d(this);
        this.f376725i = new e(this);
        this.f376726j = new c(this);
    }

    public final void a() {
        he0.a.h().m(this.f376717a, this.f376722f);
        he0.a.h().n(this.f376718b, this.f376723g);
        he0.a.h().l(this.f376719c, this.f376724h);
        he0.a.h().m(this.f376720d, this.f376725i);
        he0.a.h().n(this.f376721e, this.f376726j);
    }

    public final synchronized void b(Object obj, int i16) {
        Iterator it = f376716k.iterator();
        while (it.hasNext()) {
            ((wx1.c) ((r) it.next())).a(obj, i16);
        }
    }

    public final void c() {
        he0.a.h().q(this.f376717a, this.f376722f);
        he0.a.h().r(this.f376718b, this.f376723g);
        he0.a.h().p(this.f376719c, this.f376724h);
        he0.a.h().q(this.f376720d, this.f376725i);
        he0.a.h().r(this.f376721e, this.f376726j);
    }
}
