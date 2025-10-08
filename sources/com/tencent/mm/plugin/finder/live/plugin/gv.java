package com.tencent.mm.plugin.finder.live.plugin;

import wq4.bq2;

/* loaded from: classes3.dex */
public final class gv extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ hv f106792b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv(hv hvVar, Class cls) {
        super(cls);
        this.f106792b = hvVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        bq2 result = (bq2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("#onPollingSuccess isMount=");
        hv hvVar = this.f106792b;
        sb6.append(hvVar.f106913q);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", sb6.toString(), null);
        if (hvVar.f106913q) {
            s65.a1.f(new fv(hvVar, result));
        }
    }
}
