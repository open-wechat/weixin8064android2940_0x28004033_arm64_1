package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import org.json.JSONObject;
import ox.m1;
import ox.y1;

/* loaded from: classes.dex */
public final class c implements y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f76058a;

    public c(d dVar) {
        this.f76058a = dVar;
    }

    @Override // ox.y1
    public void a() {
        this.f76058a.finishProcess(new EcsActionHandlerDispatcher$HandleEcsActionResult(1, ""));
    }

    @Override // ox.y1
    public void b(m1 event) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f76058a.finishProcess(new EcsActionHandlerDispatcher$HandleEcsActionResult(3, ((ay.a) event).a()));
    }

    @Override // ox.y1
    public void c(JSONObject jSONObject) {
        this.f76058a.finishProcess(new EcsActionHandlerDispatcher$HandleEcsActionResult(0, jSONObject != null ? jSONObject.toString() : null));
    }

    @Override // ox.y1
    public void d(JSONObject jSONObject) {
        this.f76058a.finishProcess(new EcsActionHandlerDispatcher$HandleEcsActionResult(1, jSONObject != null ? jSONObject.toString() : null));
    }

    @Override // ox.y1
    public void onCancel() {
        this.f76058a.finishProcess(new EcsActionHandlerDispatcher$HandleEcsActionResult(2, ""));
    }
}
