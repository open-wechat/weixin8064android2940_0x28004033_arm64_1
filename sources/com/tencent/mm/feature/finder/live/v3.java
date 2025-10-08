package com.tencent.mm.feature.finder.live;

import java.util.concurrent.ConcurrentHashMap;
import wq4.b21;
import wq4.gx3;
import x52.nl;

/* loaded from: classes9.dex */
public final class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f63083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63084e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f63085f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f63086g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f63087h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ gx3 f63088i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b21 f63089m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c65.b f63090n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f63091o;

    public v3(v4 v4Var, long j16, boolean z16, int i16, String str, gx3 gx3Var, b21 b21Var, c65.b bVar, s00.u0 u0Var) {
        this.f63083d = v4Var;
        this.f63084e = j16;
        this.f63085f = z16;
        this.f63086g = i16;
        this.f63087h = str;
        this.f63088i = gx3Var;
        this.f63089m = b21Var;
        this.f63090n = bVar;
        this.f63091o = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var = this.f63083d;
        ConcurrentHashMap concurrentHashMap = v4Var.f63092g;
        long j16 = this.f63084e;
        oh5.o oVar = (oh5.o) concurrentHashMap.get(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("getLiveInfo cache: liveID=");
        sb6.append(j16);
        sb6.append(", forceRefresh=");
        boolean z16 = this.f63085f;
        sb6.append(z16);
        sb6.append(", status=");
        sb6.append(v4Var.Kd(oVar));
        sb6.append(", scene=");
        sb6.append(this.f63086g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (z16) {
            v4Var.f63092g.remove(Long.valueOf(j16));
        }
        s00.u0 u0Var = this.f63091o;
        if (!z16 && oVar != null) {
            v4Var.getClass();
            int i16 = pp2.r.f329564b;
            if (i16 <= 0) {
                i16 = nl.E2;
            }
            if (v4Var.ge(oVar, i16 * 1000)) {
                ah0.v.V(new t3(u0Var, j16, oVar));
                return;
            }
        }
        if (rg0.j1.d().f66669d == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "getLiveInfo dispatcher is null!", null);
            ah0.v.V(new u3(u0Var, j16));
            return;
        }
        long j17 = this.f63084e;
        int i17 = this.f63086g;
        String str = this.f63087h;
        gx3 gx3Var = this.f63088i;
        b21 b21Var = this.f63089m;
        s00.u0 u0Var2 = this.f63091o;
        ma5.g gVarJ = new rb2.t(j17, i17, str, gx3Var, b21Var, null).j();
        gVarJ.K(new j2(v4Var, j17, i17, u0Var2));
        c65.b bVar = this.f63090n;
        if (bVar != null) {
            gVarJ.m(bVar);
        }
    }
}
