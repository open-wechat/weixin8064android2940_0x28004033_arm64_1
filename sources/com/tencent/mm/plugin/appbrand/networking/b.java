package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import wq4.hu;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f81094a = new b();

    public final void a(hu huVar) {
        kotlin.jvm.internal.o.g(huVar, "<this>");
        s1 s1Var = j1.n().f345592b;
        com.tencent.mm.network.s sVar = s1Var != null ? s1Var.f66669d : null;
        if (sVar == null) {
            throw new nh5.b("dispatch is null");
        }
        long jG = sVar.G();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - jG;
        huVar.f401038d += jCurrentTimeMillis;
        huVar.f401039e += jCurrentTimeMillis;
        huVar.f401040f += jCurrentTimeMillis;
        huVar.f401041g += jCurrentTimeMillis;
        huVar.f401042h += jCurrentTimeMillis;
        huVar.f401044m += jCurrentTimeMillis;
        huVar.f401045n += jCurrentTimeMillis;
        huVar.f401048q += jCurrentTimeMillis;
    }
}
