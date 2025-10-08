package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import org.json.JSONObject;
import ox.m1;
import ox.y1;

/* loaded from: classes.dex */
public final class e implements y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f76059a;

    public e(com.tencent.mm.ipcinvoker.r rVar) {
        this.f76059a = rVar;
    }

    @Override // ox.y1
    public void a() {
        com.tencent.mm.ipcinvoker.r rVar = this.f76059a;
        if (rVar != null) {
            rVar.a(new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(1, null));
        }
    }

    @Override // ox.y1
    public void b(m1 event) {
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.ipcinvoker.r rVar = this.f76059a;
        if (rVar != null) {
            rVar.a(new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(3, ((ay.a) event).a()));
        }
    }

    @Override // ox.y1
    public void c(JSONObject jSONObject) {
        com.tencent.mm.ipcinvoker.r rVar = this.f76059a;
        if (rVar != null) {
            rVar.a(new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(0, String.valueOf(jSONObject)));
        }
    }

    @Override // ox.y1
    public void d(JSONObject jSONObject) {
        com.tencent.mm.ipcinvoker.r rVar = this.f76059a;
        if (rVar != null) {
            rVar.a(new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(1, String.valueOf(jSONObject)));
        }
    }

    @Override // ox.y1
    public void onCancel() {
        com.tencent.mm.ipcinvoker.r rVar = this.f76059a;
        if (rVar != null) {
            rVar.a(new EcsActionHandlerDispatcher$IPCHandleEcsActionResult(2, null));
        }
    }
}
