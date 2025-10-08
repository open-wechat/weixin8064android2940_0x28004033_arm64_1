package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveItemConvertFactory f15632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory) {
        super(0);
        this.f15632d = nearbyLiveItemConvertFactory;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f15632d.presenter;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter");
        NearbyLiveFeedLoader nearbyLiveFeedLoader = ((v0) cVar).f15657w;
        kotlin.jvm.internal.o.d(nearbyLiveFeedLoader);
        nearbyLiveFeedLoader.requestRefresh();
        return oh5.f0.f319900a;
    }
}
