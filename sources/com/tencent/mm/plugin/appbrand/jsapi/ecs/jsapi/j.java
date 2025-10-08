package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.service.c0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class j implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f76063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f76064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76065f;

    public j(c0 c0Var, j0 j0Var, int i16) {
        this.f76063d = c0Var;
        this.f76064e = j0Var;
        this.f76065f = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        EcsActionHandlerDispatcher$IPCHandleEcsActionResult ecsActionHandlerDispatcher$IPCHandleEcsActionResult = (EcsActionHandlerDispatcher$IPCHandleEcsActionResult) obj;
        n.a(n.f76071a, this.f76063d, this.f76064e, this.f76065f, ecsActionHandlerDispatcher$IPCHandleEcsActionResult.f76053d, ecsActionHandlerDispatcher$IPCHandleEcsActionResult.f76054e);
    }
}
