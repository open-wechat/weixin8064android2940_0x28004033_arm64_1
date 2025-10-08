package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import wq4.lu2;

/* loaded from: classes.dex */
public final class y implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75743a;

    /* renamed from: b */
    public final /* synthetic */ int f75744b;

    /* renamed from: c */
    public final /* synthetic */ z f75745c;

    public y(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, z zVar) {
        this.f75743a = lVar;
        this.f75744b = i16;
        this.f75745c = zVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        OpenChannelsRewardedVideoAdResult openChannelsRewardedVideoAdResult = (OpenChannelsRewardedVideoAdResult) appBrandProxyUIProcessTask$ProcessResult;
        JSONArray jSONArray = null;
        if (openChannelsRewardedVideoAdResult == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onReceiveResult#IProcessResultReceiver, errCode: ");
        int i16 = openChannelsRewardedVideoAdResult.f75686d;
        sb6.append(i16);
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", sb6.toString(), null);
        z zVar = this.f75745c;
        int i17 = this.f75744b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75743a;
        if (i16 != 0) {
            lVar.a(i17, zVar.o("fail:internal error"));
            return;
        }
        lu2 lu2Var = openChannelsRewardedVideoAdResult.f75687e;
        if ((lu2Var != null ? lu2Var.getString(1) : null) == null) {
            m2.j("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "onReceiveResult#IProcessResultReceiver, feedbackInfo is null", null);
            lVar.a(i17, zVar.o("ok"));
            return;
        }
        try {
            jSONArray = new JSONArray(lu2Var.getString(1));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "onReceiveResult#IProcessResultReceiver, parse feedbackInfo fail since " + e16, null);
        }
        if (jSONArray == null) {
            lVar.a(i17, zVar.o("ok"));
        } else {
            lVar.a(i17, zVar.r("ok", ph5.c1.h(new oh5.l("rewardedDuration", Integer.valueOf(lu2Var.getInteger(0))), new oh5.l("feedbackInfo", jSONArray))));
        }
    }
}
