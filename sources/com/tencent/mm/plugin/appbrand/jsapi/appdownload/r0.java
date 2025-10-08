package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class r0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t8 f74509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f74510b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f74511c;

    public r0(v0 v0Var, t8 t8Var, int i16) {
        this.f74511c = v0Var;
        this.f74509a = t8Var;
        this.f74510b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f74509a.a(this.f74510b, this.f74511c.o("ok"));
    }
}
