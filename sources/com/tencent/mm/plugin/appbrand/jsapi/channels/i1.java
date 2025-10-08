package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import pp2.m4;

/* loaded from: classes8.dex */
public final class i1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f75713a;

    public i1(j1 j1Var) {
        this.f75713a = j1Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        m2.j("MicroMsg.AppBrand.JsApiReserveChannelsLive", "onCallback#failCallback, errCode: " + num, null);
        kotlin.jvm.internal.o.d(num);
        this.f75713a.finishProcess(new ReserveChannelsLiveResult(false, num.intValue()));
    }
}
