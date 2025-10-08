package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f15535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v0 v0Var) {
        super(1);
        this.f15535d = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        NearbyLiveFeedLoader nearbyLiveFeedLoader;
        com.tencent.mm.plugin.finder.feed.model.internal.j0 dispatcher;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g12.g gVar = g12.g.f235098a;
        if (!(((Number) n32.b.f308597b.p()).intValue() == 1) && (nearbyLiveFeedLoader = this.f15535d.f15657w) != null && (dispatcher = nearbyLiveFeedLoader.getDispatcher()) != null) {
            dispatcher.a();
        }
        m2.j("Finder.NearbyLivePresenter", " receive FinderNearbyDataUpdateEvent mergeInsert done", null);
        return oh5.f0.f319900a;
    }
}
