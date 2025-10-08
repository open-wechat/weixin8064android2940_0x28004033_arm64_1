package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import java.util.LinkedList;
import s65.q3;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveFeedLoader f15570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f15571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15573g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15574h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15575i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q3 f15576m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f15577n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ IResponse f15578o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(NearbyLiveFeedLoader nearbyLiveFeedLoader, LinkedList linkedList, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3, kotlin.jvm.internal.f0 f0Var4, q3 q3Var, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f15570d = nearbyLiveFeedLoader;
        this.f15571e = linkedList;
        this.f15572f = f0Var;
        this.f15573g = f0Var2;
        this.f15574h = f0Var3;
        this.f15575i = f0Var4;
        this.f15576m = q3Var;
        this.f15577n = lVar;
        this.f15578o = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15570d;
        nearbyLiveFeedLoader.getDataList().clear();
        nearbyLiveFeedLoader.getDataList().addAll(this.f15571e);
        kotlin.jvm.internal.f0 f0Var = this.f15572f;
        if (f0Var.f292775d >= 0) {
            kotlin.jvm.internal.f0 f0Var2 = this.f15573g;
            if (f0Var2.f292775d > 0) {
                nearbyLiveFeedLoader.getDispatcher().e(f0Var.f292775d, f0Var2.f292775d);
            }
        }
        kotlin.jvm.internal.f0 f0Var3 = this.f15574h;
        int i16 = f0Var3.f292775d;
        kotlin.jvm.internal.f0 f0Var4 = this.f15575i;
        if (i16 >= 0 && f0Var4.f292775d > 0) {
            nearbyLiveFeedLoader.getDispatcher().d(f0Var3.f292775d, f0Var4.f292775d);
        }
        int i17 = f0Var4.f292775d;
        q3 q3Var = this.f15576m;
        q3Var.f352595h = i17;
        com.tencent.mm.plugin.finder.feed.model.internal.j0.f(nearbyLiveFeedLoader.getDispatcher(), q3Var, false, 2, null);
        di5.l lVar = this.f15577n;
        if (lVar != null) {
            lVar.invoke(this.f15578o);
        }
        nearbyLiveFeedLoader.f114564v = false;
        return oh5.f0.f319900a;
    }
}
