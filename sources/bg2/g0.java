package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1;

/* loaded from: classes9.dex */
public final class g0 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.c0 f15520a;

    /* renamed from: b */
    public final /* synthetic */ v0 f15521b;

    /* renamed from: c */
    public final /* synthetic */ NearbyLivePresenter$createFeedLoader$1 f15522c;

    public g0(kotlin.jvm.internal.c0 c0Var, v0 v0Var, NearbyLivePresenter$createFeedLoader$1 nearbyLivePresenter$createFeedLoader$1) {
        this.f15520a = c0Var;
        this.f15521b = v0Var;
        this.f15522c = nearbyLivePresenter$createFeedLoader$1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        ah0.v.V(new f0(this.f15520a, this.f15521b, i16, this.f15522c));
    }
}
