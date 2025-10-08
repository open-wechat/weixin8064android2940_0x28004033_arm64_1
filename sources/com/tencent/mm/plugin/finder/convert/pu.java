package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import java.util.LinkedList;
import wq4.al2;
import wq4.ho2;
import wq4.o41;
import wq4.u06;

/* loaded from: classes2.dex */
public final class pu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tu f98597d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.kr f98598e;

    /* renamed from: f */
    public final /* synthetic */ u06 f98599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(tu tuVar, com.tencent.mm.plugin.finder.feed.kr krVar, u06 u06Var) {
        super(1);
        this.f98597d = tuVar;
        this.f98598e = krVar;
        this.f98599f = u06Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList list;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        tu tuVar = this.f98597d;
        al2 al2Var = tuVar.f98938h;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        u06 u06Var = this.f98599f;
        FinderStreamCardAlbumConvert$preloadContent$1$loader$1 finderStreamCardAlbumConvert$preloadContent$1$loader$1 = new FinderFeedRelTimelineLoader(al2Var) { // from class: com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$preloadContent$1$loader$1
            public FinderStreamCardAlbumConvert$preloadContent$1$loader$1(al2 al2Var2) {
                super(0L, null, 0, null, 10, false, null, null, null, null, 0, null, al2Var2, 0.0f, 0.0f, 28655, null);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
            public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
                return new ou(this, u06Var);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public boolean isObservePostEvent() {
                return false;
            }
        };
        Dispatcher.register$default(finderStreamCardAlbumConvert$preloadContent$1$loader$1, new s65.w(), false, 2, null);
        finderStreamCardAlbumConvert$preloadContent$1$loader$1.setPreload(tuVar.f98942o);
        com.tencent.mm.plugin.finder.feed.kr krVar = this.f98598e;
        ho2 ho2Var = (ho2) krVar.f101352d.getCustom(22);
        o41 o41Var = ho2Var != null ? (o41) ho2Var.getCustom(2) : null;
        finderStreamCardAlbumConvert$preloadContent$1$loader$1.f101559q = o41Var;
        if (u06Var != null && o41Var != null && (list = o41Var.getList(22)) != null) {
            list.add(u06Var);
        }
        finderStreamCardAlbumConvert$preloadContent$1$loader$1.requestPreload(new nu(tuVar, krVar, task));
        return oh5.f0.f319900a;
    }
}
