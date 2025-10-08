package com.tencent.mm.sns_compose.page;

import j1.z1;

/* loaded from: classes12.dex */
public final class e0 implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f182970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.v f182971b;

    public e0(androidx.lifecycle.y yVar, androidx.lifecycle.v vVar) {
        this.f182970a = yVar;
        this.f182971b = vVar;
    }

    @Override // j1.z1
    public void dispose() {
        this.f182970a.getLifecycle().c(this.f182971b);
    }
}
