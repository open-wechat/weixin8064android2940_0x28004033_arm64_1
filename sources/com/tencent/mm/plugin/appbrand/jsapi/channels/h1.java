package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import pp2.m4;

/* loaded from: classes8.dex */
public final class h1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f75709a;

    public h1(j1 j1Var) {
        this.f75709a = j1Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        m2.j("MicroMsg.AppBrand.JsApiReserveChannelsLive", "onCallback#successCallback, state: " + num, null);
        kotlin.jvm.internal.o.d(num);
        this.f75709a.finishProcess(new ReserveChannelsLiveResult(true, num.intValue()));
    }
}
