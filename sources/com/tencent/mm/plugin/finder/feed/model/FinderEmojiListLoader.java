package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.af0;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderEmojiListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/q0", "com/tencent/mm/plugin/finder/feed/model/v0", "com/tencent/mm/plugin/finder/feed/model/w0", "com/tencent/mm/plugin/finder/feed/model/x0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderEmojiListLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final boolean f101531d;

    /* renamed from: e */
    public x0 f101532e;

    /* renamed from: f */
    public q0 f101533f;

    /* renamed from: g */
    public di5.a f101534g;

    /* renamed from: h */
    public di5.a f101535h;

    /* renamed from: i */
    public com.tencent.wechat.aff.emoticon.s f101536i;

    /* renamed from: m */
    public com.tencent.wechat.aff.emoticon.i f101537m;

    /* renamed from: n */
    public final List f101538n;

    /* renamed from: o */
    public boolean f101539o;

    /* renamed from: p */
    public boolean f101540p;

    public FinderEmojiListLoader(al2 al2Var, boolean z16) {
        super(al2Var);
        this.f101531d = z16;
        this.f101532e = x0.f102565d;
        this.f101533f = q0.f102405d;
        this.f101538n = new ArrayList();
    }

    public final void c(com.tencent.wechat.aff.emoticon.s sVar, com.tencent.wechat.aff.emoticon.i iVar) {
        List list = this.f101538n;
        boolean z16 = this.f101531d;
        if (z16 && iVar != null) {
            this.f101537m = iVar;
            ArrayList arrayList = iVar.f202712c;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                arrayList2.add(new sf2.n((gf5.f7) obj, i16 != 0));
                i16 = i17;
            }
            ((ArrayList) list).addAll(arrayList2);
            return;
        }
        if (sVar == null) {
            return;
        }
        this.f101536i = sVar;
        ArrayList arrayList3 = sVar.f202731c;
        ArrayList arrayList4 = sVar.f202732d;
        ArrayList arrayList5 = sVar.f202733e;
        ((ArrayList) list).clear();
        if (z16) {
            return;
        }
        this.f101539o = !arrayList4.isEmpty();
        if (arrayList4.isEmpty() && arrayList5.isEmpty()) {
            ArrayList arrayList6 = new ArrayList(ph5.d0.q(arrayList3, 10));
            int i18 = 0;
            for (Object obj2 : arrayList3) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                arrayList6.add(new sf2.n((gf5.f7) obj2, i18 != 0));
                i18 = i19;
            }
            ((ArrayList) list).addAll(arrayList6);
            return;
        }
        if (!arrayList5.isEmpty()) {
            ((ArrayList) list).add(new sf2.l0(arrayList5));
        }
        if (!arrayList3.isEmpty()) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.le6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ((ArrayList) list).add(new kj2.e(string, true));
            if (this.f101539o) {
                ArrayList arrayList7 = new ArrayList(ph5.d0.q(arrayList3, 10));
                int i26 = 0;
                for (Object obj3 : arrayList3) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    arrayList7.add(new sf2.n((gf5.f7) obj3, i26 != 0));
                    i26 = i27;
                }
                ((ArrayList) list).addAll(ph5.n0.I0(arrayList7, 5));
                if (arrayList3.size() >= 5) {
                    ((ArrayList) list).add(new kj2.d());
                }
            } else {
                ArrayList arrayList8 = new ArrayList(ph5.d0.q(arrayList3, 10));
                int i28 = 0;
                for (Object obj4 : arrayList3) {
                    int i29 = i28 + 1;
                    if (i28 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    arrayList8.add(new sf2.n((gf5.f7) obj4, i28 != 0));
                    i28 = i29;
                }
                ((ArrayList) list).addAll(arrayList8);
            }
        }
        if (this.f101539o) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.le7);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            ((ArrayList) list).add(new kj2.e(string2, false));
            ArrayList arrayList9 = new ArrayList(ph5.d0.q(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList9.add(new sf2.n0((af0) it.next()));
            }
            ((ArrayList) list).addAll(arrayList9);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new v0(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new z0(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        this.f101533f = getDataListJustForAdapter().size() > 0 ? q0.f102407f : q0.f102406e;
        if (isInitOperation(response)) {
            return;
        }
        if (!this.f101540p) {
            this.f101540p = true;
            di5.a aVar2 = this.f101535h;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        if (response.getHasMore() || (aVar = this.f101534g) == null) {
            return;
        }
        aVar.invoke();
    }
}
