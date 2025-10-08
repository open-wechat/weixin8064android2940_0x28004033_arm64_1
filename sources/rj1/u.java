package rj1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.w2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.x2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes6.dex */
public final class u implements sj1.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f346513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f346514b;

    public u(long j16, f0 f0Var) {
        this.f346513a = j16;
        this.f346514b = f0Var;
    }

    @Override // sj1.a0
    public final void a(List list) {
        sj1.f0 f0Var = (sj1.f0) j1.s(sj1.f0.class);
        long j16 = this.f346513a;
        ((c1) f0Var).getClass();
        x2 x2Var = x2.f89097a;
        ((rd5.t0) rd5.t0.f344539d).h(new w2(j16), "MicroMsg.WebPrefetcherCallbackManager");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sj1.d0 d0Var = (sj1.d0) it.next();
                this.f346514b.getClass();
                StringBuilder sb6 = new StringBuilder("onPrefetchResult result: ");
                sb6.append(d0Var.f356778b);
                sb6.append(", ");
                sj1.b0 b0Var = d0Var.f356777a;
                sb6.append(b0Var != null ? b0Var.f356750a : null);
                m2.j("MicroMsg.BrandServiceImpl", sb6.toString(), null);
            }
        }
    }
}
