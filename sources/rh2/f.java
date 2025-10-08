package rh2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements tr.e {
    @Override // tr.e
    public void a(String reddotId, int i16, float f16) {
        o.g(reddotId, "reddotId");
        f0 f0Var = new f0();
        f0Var.f292775d = i16;
        e0 e0Var = new e0();
        e0Var.f292774d = f16;
        String str = z.f182616a;
        m2.j("NearbyRefreshServiceImp", "finderLiveHomeEntranceExposePredict: start preload, op=" + f0Var.f292775d + ", reddotId=" + reddotId + ", predictScore=" + e0Var.f292774d + ", isMock=false", null);
        v.V(new e(f0Var, e0Var, i16));
    }

    @Override // tr.e
    public void start(String reddotId) {
        o.g(reddotId, "reddotId");
        m2.j("NearbyRefreshServiceImp", "finderLiveHomeEntranceExposePredict: start kara predict", null);
    }
}
