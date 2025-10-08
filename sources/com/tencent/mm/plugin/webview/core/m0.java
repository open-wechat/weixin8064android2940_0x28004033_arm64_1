package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(q0 q0Var) {
        super(0);
        this.f171854d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f171854d.d0().getBooleanExtra("shareMiddlePage", false));
    }
}
