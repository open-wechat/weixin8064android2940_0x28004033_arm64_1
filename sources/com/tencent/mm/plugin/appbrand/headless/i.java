package com.tencent.mm.plugin.appbrand.headless;

import j11.v0;

/* loaded from: classes8.dex */
public final class i implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f73873a;

    public i(p pVar) {
        this.f73873a = pVar;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        p pVar = this.f73873a;
        if (pVar != null) {
            pVar.a(i16, str);
        }
    }

    @Override // j11.v0
    public void onSuccess() {
        throw new IllegalStateException("onError should not be called");
    }
}
