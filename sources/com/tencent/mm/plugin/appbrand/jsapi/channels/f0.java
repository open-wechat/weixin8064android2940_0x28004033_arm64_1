package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class f0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75705a;

    /* renamed from: b */
    public final /* synthetic */ int f75706b;

    /* renamed from: c */
    public final /* synthetic */ g0 f75707c;

    public f0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, g0 g0Var) {
        this.f75705a = lVar;
        this.f75706b = i16;
        this.f75707c = g0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        String strR;
        ReserveChannelsLiveResult reserveChannelsLiveResult = (ReserveChannelsLiveResult) appBrandProxyUIProcessTask$ProcessResult;
        if (reserveChannelsLiveResult == null) {
            m2.s("MicroMsg.AppBrand.JsApiReserveChannelsLive", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        boolean z16 = reserveChannelsLiveResult.f75694d;
        g0 g0Var = this.f75707c;
        int i16 = reserveChannelsLiveResult.f75695e;
        if (z16) {
            strR = g0Var.r("ok", ph5.c1.h(new oh5.l("state", Integer.valueOf(i16))));
        } else {
            String str = String.format("fail:pre check fail, errCode=%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            strR = g0Var.r(str, ph5.c1.h(new oh5.l("state", 0)));
        }
        this.f75705a.a(this.f75706b, strR);
    }
}
