package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f15531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveFeedLoader f15533f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f15534g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Object obj, NearbyLiveFeedLoader nearbyLiveFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f15531d = kVar;
        this.f15532e = obj;
        this.f15533f = nearbyLiveFeedLoader;
        this.f15534g = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        k kVar = this.f15531d;
        String tag = kVar.getTAG();
        StringBuilder sb6 = new StringBuilder("[call] pullType=");
        l lVar = (l) this.f15532e;
        sb6.append(lVar.f15548a);
        m2.j(tag, sb6.toString(), null);
        g gVar = new g(kVar.f15543d, task);
        f fVar = kVar.f15544e;
        kotlin.jvm.internal.o.d(fVar);
        fVar.l0(lVar, new h(kVar, this.f15533f, this.f15534g, task), gVar);
        return oh5.f0.f319900a;
    }
}
