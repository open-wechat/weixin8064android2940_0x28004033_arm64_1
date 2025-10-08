package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f83763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.v0 f83764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(int i16, j11.v0 v0Var) {
        super(3);
        this.f83763d = i16;
        this.f83764e = v0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String strI;
        AppBrandInitConfigWC config = (AppBrandInitConfigWC) obj;
        AppBrandStatObject stat = (AppBrandStatObject) obj2;
        com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) obj3;
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(stat, "stat");
        int i16 = this.f83763d;
        if (jVar == null || (strI = jVar.i()) == null) {
            strI = com.tencent.mm.sdk.platformtools.z9.f182654f;
        }
        kotlin.jvm.internal.o.d(strI);
        j11.v0 v0Var = this.f83764e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreRenderColdStartService", "bindRemoteService id:" + i16 + ", appId:" + config.f72848d + ", remoteProcessName:" + strI, null);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        r1 r1Var = new r1(strI, i16, atomicBoolean, v0Var);
        com.tencent.mm.ipcinvoker.d0.a(strI, r1Var);
        com.tencent.mm.ipcinvoker.d0.d(strI, new BindRemoteServiceData(config, stat, i16), p1.f81266d.getClass(), new q1(i16, v0Var, atomicBoolean, strI, r1Var));
        return oh5.f0.f319900a;
    }
}
