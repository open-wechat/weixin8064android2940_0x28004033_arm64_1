package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.LinkedList;
import java.util.List;
import wq4.go2;
import wq4.h56;
import wq4.ho2;
import wq4.o41;

/* loaded from: classes2.dex */
public final class nu implements com.tencent.mm.plugin.finder.feed.model.internal.n0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tu f98433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.kr f98434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pj0.r f98435f;

    public nu(tu tuVar, com.tencent.mm.plugin.finder.feed.kr krVar, pj0.r rVar) {
        this.f98433d = tuVar;
        this.f98434e = krVar;
        this.f98435f = rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        o41 o41Var;
        h56 h56Var;
        sf2.j5 j5Var;
        pj0.r rVar = this.f98435f;
        tu tuVar = this.f98433d;
        kotlin.jvm.internal.o.g(response, "response");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", "[preloadContent] errType=" + response.getErrType() + " errCode=" + response.getErrCode(), null);
        try {
            if (response.getErrType() == 0 && response.getErrCode() == 0) {
                List incrementList = response.getIncrementList();
                if ((incrementList == null || (j5Var = (sf2.j5) ph5.n0.X(incrementList)) == null || j5Var.h() != 4) ? false : true) {
                    List incrementList2 = response.getIncrementList();
                    sf2.j5 j5Var2 = incrementList2 != null ? (sf2.j5) ph5.n0.X(incrementList2) : null;
                    BaseFinderFeed baseFinderFeed = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
                    if (baseFinderFeed == null) {
                        tuVar.f98951x = false;
                        rVar.b(pj0.u.f327774f);
                        return;
                    }
                    BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(baseFinderFeed.getFeedObject().getFeedObject(), j42.y.d(tuVar.f98936f)));
                    LinkedList linkedList = new LinkedList();
                    linkedList.addAll(baseFinderFeedP.getFeedObject().getMediaList());
                    oh5.l lVar = new oh5.l(baseFinderFeedP, ph5.n0.T0(linkedList));
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(lVar);
                    ((ej2.b0) ((oh5.n) tuVar.f98937g).getValue()).f(new s64.b(1, -1, j42.y.b(tuVar.f98936f), 1, 0L, null, 0, 112, null), FeedData.Companion.b(baseFinderFeed.getFeedObject()), ph5.n0.T0(linkedList2), 0);
                    if (response instanceof com.tencent.mm.plugin.finder.feed.model.n1) {
                        go2 go2Var = (go2) ph5.n0.X(((com.tencent.mm.plugin.finder.feed.model.n1) response).f102332c);
                        String string = go2Var != null ? go2Var.getString(1) : null;
                        long j16 = 0;
                        String strT = ah0.v.t(go2Var != null ? go2Var.getLong(14) : 0L);
                        StringBuilder sb6 = new StringBuilder("preload this feed video. cardId=");
                        sb6.append(strT);
                        sb6.append(" titleWording=");
                        sb6.append(string);
                        sb6.append(" card request id=");
                        ho2 ho2Var = (ho2) this.f98434e.f101352d.getCustom(22);
                        if (ho2Var != null && (o41Var = (o41) ho2Var.getCustom(2)) != null && (h56Var = (h56) o41Var.getCustom(20)) != null) {
                            j16 = h56Var.getLong(0);
                        }
                        sb6.append(ah0.v.t(j16));
                        sb6.append(" first feedId=");
                        sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", sb6.toString(), null);
                    }
                }
            }
            tuVar.f98951x = false;
            rVar.b(pj0.u.f327774f);
        } catch (Throwable th6) {
            tuVar.f98951x = false;
            rVar.b(pj0.u.f327774f);
            throw th6;
        }
    }
}
