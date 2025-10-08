package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ NearbyLiveFeedLoader f15613d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f15614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(NearbyLiveFeedLoader nearbyLiveFeedLoader, IResponse iResponse) {
        super(0);
        this.f15613d = nearbyLiveFeedLoader;
        this.f15614e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f15613d.f114554i;
        if (lVar != null) {
            lVar.invoke(this.f15614e);
        }
        return oh5.f0.f319900a;
    }
}
