package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(q0 q0Var) {
        super(0);
        this.f171818d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f171818d.d0().getStringExtra("KWebPrefetcherId");
        return stringExtra == null ? "" : stringExtra;
    }
}
