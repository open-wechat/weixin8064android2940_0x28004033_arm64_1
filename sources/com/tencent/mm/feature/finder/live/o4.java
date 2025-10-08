package com.tencent.mm.feature.finder.live;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import wq4.a21;
import wq4.jp1;
import wq4.tg1;

/* loaded from: classes3.dex */
public final class o4 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f62989a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v4 f62990b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62991c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f62992d;

    public o4(long j16, v4 v4Var, int i16, kotlinx.coroutines.q qVar) {
        this.f62989a = j16;
        this.f62990b = v4Var;
        this.f62991c = i16;
        this.f62992d = qVar;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        oh5.f0 f0Var;
        StringBuilder sb6 = new StringBuilder("requestLiveInfo, liveId:");
        long j17 = this.f62989a;
        sb6.append(ah0.v.t(j17));
        sb6.append(",liveStatus:");
        sb6.append(i16);
        sb6.append(",resp:");
        sb6.append(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        a21 a21Var = obj instanceof a21 ? (a21) obj : null;
        kotlinx.coroutines.q qVar = this.f62992d;
        if (a21Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            v4 v4Var = this.f62990b;
            ConcurrentHashMap concurrentHashMap = v4Var.f63092g;
            Long lValueOf = Long.valueOf(j17);
            jp1 jp1Var = (jp1) a21Var.getCustom(1);
            concurrentHashMap.put(lValueOf, new oh5.o(Integer.valueOf(jp1Var != null ? jp1Var.getInteger(2) : 1), Long.valueOf(jCurrentTimeMillis), a21Var));
            v4Var.f63095m.put(new oh5.l(Long.valueOf(j17), Integer.valueOf(this.f62991c)), Integer.valueOf(a21Var.getInteger(25)));
            tg1 tg1Var = new tg1();
            tg1Var.set(0, Long.valueOf(jCurrentTimeMillis));
            tg1Var.set(1, a21Var);
            qVar.resumeWith(Result.m311constructorimpl(tg1Var));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            qVar.resumeWith(Result.m311constructorimpl(null));
        }
    }
}
