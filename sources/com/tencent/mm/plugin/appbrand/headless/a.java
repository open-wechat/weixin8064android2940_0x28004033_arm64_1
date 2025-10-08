package com.tencent.mm.plugin.appbrand.headless;

import j11.v0;

/* loaded from: classes8.dex */
public final class a implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f73852a;

    public a(com.tencent.mm.ipcinvoker.r rVar) {
        this.f73852a = rVar;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        com.tencent.mm.ipcinvoker.r rVar = this.f73852a;
        if (rVar != null) {
            rVar.a(new BindRemoteServiceResult(i16, str));
        }
    }

    @Override // j11.v0
    public void onSuccess() {
        com.tencent.mm.ipcinvoker.r rVar = this.f73852a;
        if (rVar != null) {
            rVar.a(new BindRemoteServiceResult(0, null, 2, 0 == true ? 1 : 0));
        }
    }
}
