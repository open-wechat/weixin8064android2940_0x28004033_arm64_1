package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb1.y f79396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t91.z f79397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(vb1.y yVar, t91.z zVar) {
        super(0);
        this.f79396d = yVar;
        this.f79397e = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("recreateCallback old bizInstanceName: ");
        vb1.y yVar = this.f79396d;
        sb6.append(yVar.f380783c.f79381i);
        sb6.append(" update ");
        t91.z zVar = this.f79397e;
        sb6.append(zVar.c());
        m2.j("MicroMsg.WAMagicBrushFrameLauncher", sb6.toString(), null);
        yVar.f380783c.f79381i = zVar.c();
        return oh5.f0.f319900a;
    }
}
