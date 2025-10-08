package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import wq4.yf5;

/* loaded from: classes.dex */
public final class r implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.r f89053d;

    public r(di5.r rVar) {
        this.f89053d = rVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        di5.r rVar = this.f89053d;
        if (rVar == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        if (str == null) {
            str = "";
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type T of com.tencent.mm.plugin.brandservice.ui.timeline.preload.CGIExKt.runCGI");
        rVar.E(numValueOf, numValueOf2, str, (yf5) fVar);
        return 0;
    }
}
