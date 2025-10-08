package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1319;
    public static final String NAME = "operateTingAudio";

    /* renamed from: g, reason: collision with root package name */
    public JsApiSetTingAudioState$SetTingAudioListenerTask f74820g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) {
        com.tencent.luggage.sdk.jsapi.component.service.x service = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        String appId = service.getAppId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateTingAudio", "operateTingAudio appId:%s", appId);
        if (this.f74820g == null) {
            this.f74820g = new JsApiSetTingAudioState$SetTingAudioListenerTask(this, service, i16);
        }
        JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask = this.f74820g;
        kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask);
        jsApiSetTingAudioState$SetTingAudioListenerTask.O(i16);
        JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask2 = this.f74820g;
        kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask2);
        jsApiSetTingAudioState$SetTingAudioListenerTask2.K(appId);
        if (this.f74820g != null) {
            AppBrandSysConfigLU appBrandSysConfigLUI0 = service.I0().i0();
            kotlin.jvm.internal.o.f(appBrandSysConfigLUI0, "getSysConfig(...)");
            JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask3 = this.f74820g;
            kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask3);
            jsApiSetTingAudioState$SetTingAudioListenerTask3.U(appBrandSysConfigLUI0.f258277r.f71036d);
            JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask4 = this.f74820g;
            kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask4);
            jsApiSetTingAudioState$SetTingAudioListenerTask4.N(appBrandSysConfigLUI0.f258266d);
            JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask5 = this.f74820g;
            kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask5);
            jsApiSetTingAudioState$SetTingAudioListenerTask5.L(AppBrandRuntimeWCAccessible.a(service));
            String strA = nt0.k2.a("AppBrandService#" + service.hashCode());
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            kotlin.jvm.internal.o.d(i2VarC);
            synchronized (i2VarC) {
                if (((com.tencent.mm.plugin.appbrand.v0) i2VarC.c("AppBrandLifeCycle.Listener", null)) == null) {
                    s1 s1Var = new s1(i2VarC, this, strA);
                    i2VarC.i("AppBrandLifeCycle.Listener", s1Var);
                    i2VarC.i("appId", service.getAppId());
                    JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask6 = this.f74820g;
                    kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask6);
                    jsApiSetTingAudioState$SetTingAudioListenerTask6.T(s1Var);
                }
            }
        }
        JsApiOperateTingAudio$OperateTingAudioTask jsApiOperateTingAudio$OperateTingAudioTask = new JsApiOperateTingAudio$OperateTingAudioTask(this, service, i16);
        jsApiOperateTingAudio$OperateTingAudioTask.E(i16);
        jsApiOperateTingAudio$OperateTingAudioTask.D(appId);
        jsApiOperateTingAudio$OperateTingAudioTask.G(data.toString());
        jsApiOperateTingAudio$OperateTingAudioTask.d();
    }
}
