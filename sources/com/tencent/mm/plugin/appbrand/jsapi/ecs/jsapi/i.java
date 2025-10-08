package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class i implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f76060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f76061b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76062c;

    public i(c0 c0Var, j0 j0Var, int i16) {
        this.f76060a = c0Var;
        this.f76061b = j0Var;
        this.f76062c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        EcsActionHandlerDispatcher$HandleEcsActionResult ecsActionHandlerDispatcher$HandleEcsActionResult = (EcsActionHandlerDispatcher$HandleEcsActionResult) appBrandProxyUIProcessTask$ProcessResult;
        n nVar = n.f76071a;
        if (ecsActionHandlerDispatcher$HandleEcsActionResult != null) {
            n.a(nVar, this.f76060a, this.f76061b, this.f76062c, ecsActionHandlerDispatcher$HandleEcsActionResult.f76049d, ecsActionHandlerDispatcher$HandleEcsActionResult.f76050e);
        } else {
            m2.j("MicroMsg.EcsActionHandlerDispatcher", "HandleEcsActionResult is null", null);
            n.a(nVar, this.f76060a, this.f76061b, this.f76062c, 1, "");
        }
    }
}
