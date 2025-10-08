package y62;

import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes9.dex */
public final class tp implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f431842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f431843e;

    public tp(HashMap map, CountDownLatch countDownLatch) {
        this.f431842d = map;
        this.f431843e = countDownLatch;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.modelbase.u0 u0Var = (com.tencent.mm.modelbase.u0) this.f431842d.get(n1Var);
        if (u0Var != null) {
            u0Var.onSceneEnd(i16, i17, str, n1Var);
            CountDownLatch countDownLatch = this.f431843e;
            countDownLatch.countDown();
            String str2 = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "countdown " + n1Var.hashCode() + ", remain" + countDownLatch.getCount(), null);
        }
    }
}
