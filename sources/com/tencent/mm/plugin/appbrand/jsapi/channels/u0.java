package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import pp2.m4;
import wq4.lu2;

/* loaded from: classes.dex */
public final class u0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f75740a;

    public u0(w0 w0Var) {
        this.f75740a = w0Var;
    }

    @Override // pp2.m4
    public final void a(Object obj) {
        lu2 lu2Var = obj instanceof lu2 ? (lu2) obj : null;
        int i16 = lu2Var != null ? 0 : -1;
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "succCallback#handleRequest#OpenChannelsRewardedVideoAdTask, errCode: " + i16, null);
        this.f75740a.finishProcess(new OpenChannelsRewardedVideoAdResult(i16, lu2Var));
    }
}
