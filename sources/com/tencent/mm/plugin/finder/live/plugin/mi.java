package com.tencent.mm.plugin.finder.live.plugin;

import wq4.zp2;

/* loaded from: classes13.dex */
public final class mi extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ ni f107445b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi(ni niVar, Class cls) {
        super(cls);
        this.f107445b = niVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        zp2 result = (zp2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("#onPollingSuccess isMount=");
        ni niVar = this.f107445b;
        sb6.append(niVar.f107570q);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePlugin", sb6.toString(), null);
        if (niVar.f107570q) {
            s65.a1.f(new li(niVar, result));
        }
    }
}
