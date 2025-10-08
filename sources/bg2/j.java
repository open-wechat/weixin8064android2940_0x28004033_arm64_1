package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f15537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f15538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f15539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveFeedLoader f15540g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, l lVar, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, NearbyLiveFeedLoader nearbyLiveFeedLoader) {
        super(1);
        this.f15537d = kVar;
        this.f15538e = lVar;
        this.f15539f = n0Var;
        this.f15540g = nearbyLiveFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        qp2.x xVar = (qp2.x) obj;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (xVar != null) {
            IResponse iResponse = (IResponse) xVar.f338777d;
            this.f15540g.f114559q = iResponse.getLastBuffer();
            this.f15539f.onFetchDone(iResponse);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this.f15537d, this.f15538e, this.f15539f, false, 4, null);
        }
        return f0Var2;
    }
}
