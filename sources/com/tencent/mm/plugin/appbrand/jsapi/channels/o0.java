package com.tencent.mm.plugin.appbrand.jsapi.channels;

import pp2.m4;

/* loaded from: classes8.dex */
public final class o0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f75734a;

    public o0(p0 p0Var) {
        this.f75734a = p0Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        kotlin.jvm.internal.o.d(num);
        this.f75734a.finishProcess(new OpenChannelsLiveCollectionResult(num.intValue()));
    }
}
