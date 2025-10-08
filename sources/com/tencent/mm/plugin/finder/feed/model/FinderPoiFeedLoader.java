package com.tencent.mm.plugin.finder.feed.model;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.ka;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import wq4.al2;
import wq4.bh2;
import wq4.kw5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderPoiFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/o5", "com/tencent/mm/plugin/finder/feed/model/p5", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderPoiFeedLoader extends BaseFinderFeedLoader {
    public static final o5 A = new o5(null);
    public static final HashMap B = new HashMap();
    public static final ReentrantLock C = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f101672d;

    /* renamed from: e, reason: collision with root package name */
    public kw5 f101673e;

    /* renamed from: f, reason: collision with root package name */
    public pp2.l8 f101674f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f101675g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f101676h;

    /* renamed from: i, reason: collision with root package name */
    public int f101677i;

    /* renamed from: m, reason: collision with root package name */
    public int f101678m;

    /* renamed from: n, reason: collision with root package name */
    public List f101679n;

    /* renamed from: o, reason: collision with root package name */
    public int f101680o;

    /* renamed from: p, reason: collision with root package name */
    public long f101681p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f101682q;

    /* renamed from: r, reason: collision with root package name */
    public String f101683r;

    /* renamed from: s, reason: collision with root package name */
    public final List f101684s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f101685t;

    /* renamed from: u, reason: collision with root package name */
    public bh2 f101686u;

    /* renamed from: v, reason: collision with root package name */
    public int f101687v;

    /* renamed from: w, reason: collision with root package name */
    public IResponse f101688w;

    /* renamed from: x, reason: collision with root package name */
    public long f101689x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f101690y;

    /* renamed from: z, reason: collision with root package name */
    public String f101691z;

    public FinderPoiFeedLoader() {
        this(null);
    }

    public final boolean c() {
        if (getLastBuffer() == null) {
            return false;
        }
        List list = this.f101679n;
        return !(list == null || list.isEmpty());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return (ga) ((oh5.n) this.f101672d).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new r5(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void onFeedUpdateEventCallback(FeedUpdateEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        super.onFeedUpdateEventCallback(event);
        if (this.f101680o == 2) {
            ka kaVar = event.f51600g;
            if (kaVar.f213390b == 4) {
                Iterator it = getDataList().iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == kaVar.f213389a) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1) {
                    getDispatcher().c(i16, 1, new oh5.l(3, 1));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        this.f101685t = false;
        if (isInitOperation(response)) {
            return;
        }
        di5.l lVar = this.f101676h;
        if (lVar != null) {
            lVar.invoke(response);
        }
        if (this.f101688w == null) {
            this.f101689x = System.currentTimeMillis() / 1000;
            this.f101688w = response;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        this.f101685t = true;
        return super.requestLoadMore(z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestRefresh() {
        getF113903f();
        c();
        if (this.f101688w != null && this.f101690y) {
            new Handler(Looper.getMainLooper()).post(new t5(this));
            return;
        }
        if (this.f101685t) {
            com.tencent.mm.sdk.platformtools.m2.s(getF113903f(), "requestRefresh() skip since it is requesting", null);
            return;
        }
        this.f101686u = null;
        this.f101687v = 0;
        ((ArrayList) this.f101684s).clear();
        this.f101682q = null;
        this.f101683r = null;
        this.f101688w = null;
        this.f101689x = 0L;
        this.f101685t = true;
        if (c()) {
            return;
        }
        super.requestRefresh();
    }

    public FinderPoiFeedLoader(al2 al2Var) {
        super(al2Var);
        this.f101672d = oh5.h.a(new s5(this));
        this.f101684s = new ArrayList();
        this.f101691z = "";
    }
}
