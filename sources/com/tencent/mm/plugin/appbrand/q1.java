package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class q1 implements com.tencent.mm.ipcinvoker.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f82626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.v0 f82627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f82628f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f82629g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r1 f82630h;

    public q1(int i16, j11.v0 v0Var, AtomicBoolean atomicBoolean, String str, r1 r1Var) {
        this.f82626d = i16;
        this.f82627e = v0Var;
        this.f82628f = atomicBoolean;
        this.f82629g = str;
        this.f82630h = r1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        BindRemoteServiceResult bindRemoteServiceResult = (BindRemoteServiceResult) obj;
        j11.v0 v0Var = this.f82627e;
        if (bindRemoteServiceResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreRenderColdStartService", "bindRemoteService onCallback with NULL data, id:" + this.f82626d, null);
            if (v0Var != null) {
                j11.v0.b(v0Var, -4, null, 2, null);
                return;
            }
            return;
        }
        this.f82628f.set(true);
        int i16 = bindRemoteServiceResult.f70543d;
        if (i16 == 0) {
            if (v0Var != null) {
                v0Var.onSuccess();
            }
        } else if (v0Var != null) {
            v0Var.a(i16, bindRemoteServiceResult.f70544e);
        }
        com.tencent.mm.ipcinvoker.d0.i(this.f82629g, this.f82630h);
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreRenderColdStartService", "bindRemoteService onCaughtInvokeException, id:" + this.f82626d + ", exception:" + exc, null);
        j11.v0 v0Var = this.f82627e;
        if (v0Var != null) {
            j11.v0.b(v0Var, -4, null, 2, null);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreRenderColdStartService", "bindRemoteService onBridgeNotFound, id:" + this.f82626d, null);
        j11.v0 v0Var = this.f82627e;
        if (v0Var != null) {
            j11.v0.b(v0Var, -4, null, 2, null);
        }
    }
}
