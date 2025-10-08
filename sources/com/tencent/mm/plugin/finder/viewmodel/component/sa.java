package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class sa extends vh5.l implements di5.p {
    public sa(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sa(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        sa saVar = new sa((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        saVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        wg.c cVarC = tVar.c();
        ua.f128000e = cVarC.b();
        ua.f128001f = cVarC.c();
        cVarC.f();
        ua.f128002g = false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DeviceBatteryInfoUIC", "batteryPercentage=" + ua.f128000e + " isPowerSaveMode=" + ua.f128001f + " isLowBattery=" + ua.f128002g, null);
        return oh5.f0.f319900a;
    }
}
