package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ vb1.y f79406d;

    /* renamed from: e */
    public final /* synthetic */ t91.z f79407e;

    /* renamed from: f */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79408f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(vb1.y yVar, t91.z zVar, WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams) {
        super(0);
        this.f79406d = yVar;
        this.f79407e = zVar;
        this.f79408f = wAMagicBrushFrameLaunchParams;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("task(");
        vb1.y yVar = this.f79406d;
        sb6.append(yVar);
        sb6.append(") INITIALIZED, ");
        t91.z zVar = this.f79407e;
        sb6.append(y0.h(zVar.f362732g));
        m2.j("MicroMsg.WAMagicBrushFrameLauncher", sb6.toString(), null);
        x0 x0Var = zVar.f362732g;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new e0(zVar, yVar, this.f79408f, null), 2, null);
        return oh5.f0.f319900a;
    }
}
