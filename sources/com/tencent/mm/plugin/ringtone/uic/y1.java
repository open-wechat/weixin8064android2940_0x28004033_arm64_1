package com.tencent.mm.plugin.ringtone.uic;

/* loaded from: classes9.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f149216a;

    /* renamed from: b, reason: collision with root package name */
    public final xl3.o f149217b;

    public y1() {
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c);
        this.f149216a = x0VarA;
        xl3.o oVar = new xl3.o(x0VarA);
        this.f149217b = oVar;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(oVar.f424731d, null, null, new xl3.n(oVar, null), 3, null);
        oVar.f424740p = q2VarD;
        ((kotlinx.coroutines.b3) q2VarD).c0();
    }

    public final void a(cm3.i item, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePlayUIC", "on play ringtone " + item.n() + ",and id is " + j16 + " with action is play " + z16, null);
        xl3.o oVar = this.f149217b;
        r64.a aVar = item.f25276a;
        oVar.C3(item, j16, z16, true, aVar != null ? aVar.f342876l : false);
    }
}
