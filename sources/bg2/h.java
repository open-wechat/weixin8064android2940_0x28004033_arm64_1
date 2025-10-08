package bg2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h implements e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f15524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveFeedLoader f15525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f15526f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pj0.r f15527g;

    public h(k kVar, NearbyLiveFeedLoader nearbyLiveFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar) {
        this.f15524d = kVar;
        this.f15525e = nearbyLiveFeedLoader;
        this.f15526f = n0Var;
        this.f15527g = rVar;
    }

    @Override // bg2.e
    public void a(m response, l request) {
        al2 contextObj;
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(request, "request");
        k kVar = this.f15524d;
        m2.j(kVar.getTAG(), "[call] onFetchDone... pullType: " + response.getPullType() + "  hasMore: " + response.getHasMore() + "list: " + j42.i0.o(response.getIncrementList()) + "lastBuffer: " + response.getLastBuffer() + "refresh_interval: " + response.getRefreshInterval(), null);
        List incrementList = response.getIncrementList();
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15525e;
        if (incrementList != null && ((j5) ph5.n0.X(nearbyLiveFeedLoader.getDataListJustForAdapter())) == null && (!incrementList.isEmpty()) && nearbyLiveFeedLoader.f114550e == 1001) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(incrementList);
            response.setIncrementList(linkedList);
        }
        nearbyLiveFeedLoader.f114559q = response.getLastBuffer();
        response.setRequest(request);
        List<j5> incrementList2 = response.getIncrementList();
        if (incrementList2 != null) {
            for (j5 j5Var : incrementList2) {
                if ((j5Var instanceof BaseFinderFeed) && (contextObj = nearbyLiveFeedLoader.getContextObj()) != null) {
                    bv4.m mVarC = bv4.n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), contextObj.getInteger(5), null);
                }
            }
        }
        if (response.getPullType() != 2) {
            LinkedList linkedList2 = new LinkedList();
            List<j5> incrementList3 = response.getIncrementList();
            if (incrementList3 != null) {
                for (j5 j5Var2 : incrementList3) {
                    if (j5Var2 instanceof sf2.f1) {
                        linkedList2.add(new cl2.k0(j5Var2.h(), j5Var2.getItemId(), ((sf2.f1) j5Var2).getFeedObject().getFeedObject(), j42.y.d(nearbyLiveFeedLoader.f114557o), false, 16, null));
                    } else if (j5Var2 instanceof sf2.i1) {
                        j5Var2.h();
                        j5Var2.getItemId();
                        throw null;
                    }
                }
            }
            if (linkedList2.size() > 0) {
                cl2.e0.f24667a.a(nearbyLiveFeedLoader.f114558p, np2.c.f(nearbyLiveFeedLoader.getContextObj()), linkedList2);
            }
            m2.j(kVar.getTAG(), "cache FinderPage size: " + linkedList2.size(), null);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f15526f.onFetchDone(response);
        this.f15527g.b(pj0.u.f327774f);
    }
}
