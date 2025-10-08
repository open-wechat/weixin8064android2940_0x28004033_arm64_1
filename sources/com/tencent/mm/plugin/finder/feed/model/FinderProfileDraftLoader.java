package com.tencent.mm.plugin.finder.feed.model;

import android.database.Cursor;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.d30;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ha;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileDraftLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/d6", "com/tencent/mm/plugin/finder/feed/model/e6", "com/tencent/mm/plugin/finder/feed/model/f6", "com/tencent/mm/plugin/finder/feed/model/g6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileDraftLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: o */
    public static final /* synthetic */ int f101703o = 0;

    /* renamed from: d */
    public final String f101704d;

    /* renamed from: e */
    public final boolean f101705e;

    /* renamed from: f */
    public boolean f101706f;

    /* renamed from: g */
    public di5.a f101707g;

    /* renamed from: h */
    public volatile d6 f101708h;

    /* renamed from: i */
    public final FinderProfileDraftLoader$draftAddListener$1 f101709i;

    /* renamed from: m */
    public final FinderProfileDraftLoader$draftProgressListener$1 f101710m;

    /* renamed from: n */
    public final k6 f101711n;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader$draftAddListener$1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader$draftProgressListener$1] */
    public FinderProfileDraftLoader(String str, al2 al2Var, boolean z16) {
        super(al2Var);
        this.f101704d = str;
        this.f101705e = z16;
        this.f101708h = d6.f101913d;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f101709i = new IListener<FinderDraftOpEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader$draftAddListener$1
            {
                this.__eventId = -1184188978;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftOpEvent event = (FinderDraftOpEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new j6(event, this.f101712d));
                return false;
            }
        };
        this.f101710m = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader$draftProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ha haVar = event.f51597g;
                if (haVar == null) {
                    return true;
                }
                long j16 = haVar.f213014a;
                int i16 = FinderProfileDraftLoader.f101703o;
                FinderProfileDraftLoader finderProfileDraftLoader = this.f101713d;
                finderProfileDraftLoader.getClass();
                ah0.v.V(new m6(finderProfileDraftLoader, j16, false));
                return true;
            }
        };
        this.f101711n = new k6(this);
    }

    public static final ArrayList c(FinderProfileDraftLoader finderProfileDraftLoader, ArrayList arrayList, String str) {
        finderProfileDraftLoader.getClass();
        if ((str.length() == 0) || !kotlin.jvm.internal.o.b(str, np2.c.f(finderProfileDraftLoader.getContextObj()))) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        List<ad0.g> listA = ap.p0.a((ap.i) mVarC, null, Boolean.FALSE);
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listA, 10));
        for (ad0.g item : listA) {
            d30 d30Var = e30.N;
            kotlin.jvm.internal.o.g(item, "item");
            e30 e30Var = new e30();
            e30Var.M = item;
            e30Var.field_createTime = (int) item.f2491b.longValue();
            e30Var.field_localFlag = 1;
            e30Var.field_localId = ah0.v.Y(item.f2490a);
            e30Var.field_createTime = (int) item.f2491b.longValue();
            e30Var.field_objectType = 7;
            arrayList3.add(e30Var);
        }
        arrayList2.addAll(ph5.n0.D0(arrayList3, new l6()));
        dl2.m mVarWc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc();
        mVarWc.getClass();
        ArrayList arrayList4 = new ArrayList();
        Cursor cursorA = mVarWc.f214855i.a("SELECT * FROM FinderDraftItem  WHERE " + mVarWc.f214851e + " AND " + mVarWc.f214853g + " AND " + mVarWc.f214854h + " ORDER BY " + mVarWc.f214850d + ".localId DESC", null, 2);
        while (cursorA.moveToNext()) {
            e30 e30Var2 = new e30();
            e30Var2.convertFrom(cursorA);
            arrayList4.add(e30Var2);
        }
        cursorA.close();
        arrayList2.addAll(arrayList4);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e30 e30Var3 = (e30) it.next();
            Iterator it5 = arrayList4.iterator();
            int i16 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((e30) it5.next()).field_objectId == e30Var3.field_objectId) {
                    break;
                }
                i16++;
            }
            if (i16 >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF113903f(), "object exist in local: " + e30Var3.field_objectId, null);
            } else {
                arrayList2.add(e30Var3);
            }
        }
        return arrayList2;
    }

    public static final void d(FinderProfileDraftLoader finderProfileDraftLoader, boolean z16, ArrayList arrayList) {
        finderProfileDraftLoader.getClass();
        if (z16) {
            return;
        }
        dl2.m mVarWc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc();
        mVarWc.getClass();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorA = mVarWc.f214855i.a("SELECT * FROM FinderDraftItem  WHERE dbversion=0 ORDER BY " + mVarWc.f214850d + ".localId DESC", null, 2);
        while (cursorA.moveToNext()) {
            e30 e30Var = new e30();
            e30Var.convertFrom(cursorA);
            arrayList2.add(e30Var);
        }
        cursorA.close();
        arrayList.addAll(arrayList2);
        com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF113903f(), "append originalVersionItems size:" + arrayList2.size(), null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101705e ? new g6(this) : new e6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new i6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
        alive();
        alive();
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0 e0Var = im2.e0.f270956a;
        ah0.v.V(new im2.r(this.f101711n));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        dead();
        dead();
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0 e0Var = im2.e0.f270956a;
        ah0.v.V(new im2.a0(this.f101711n));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        if (2 == response.getPullType()) {
            this.f101706f = false;
        }
        super.onFetchDone(response);
        if (2 != response.getPullType()) {
            d6 d6Var = this.f101708h;
            d6 d6Var2 = d6.f101915f;
            if (d6Var != d6Var2) {
                List incrementList = response.getIncrementList();
                if ((incrementList != null ? incrementList.size() : 0) <= 0) {
                    d6Var2 = d6.f101914e;
                }
                this.f101708h = d6Var2;
                com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "onFetchDone cachedState :" + this.f101708h, null);
            }
        }
        if (response.getHasMore() || (aVar = this.f101707g) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        if (this.f101706f) {
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "isLoadingMore return", null);
            return false;
        }
        this.f101706f = true;
        return super.requestLoadMore(z16);
    }
}
