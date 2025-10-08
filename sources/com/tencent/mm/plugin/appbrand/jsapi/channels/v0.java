package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import pp2.m4;

/* loaded from: classes.dex */
public final class v0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f75742a;

    public v0(w0 w0Var) {
        this.f75742a = w0Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "failedCallback#handleRequest#OpenChannelsRewardedVideoAdTask, errCode: " + num, null);
        kotlin.jvm.internal.o.d(num);
        this.f75742a.finishProcess(new OpenChannelsRewardedVideoAdResult(num.intValue(), null));
    }
}
