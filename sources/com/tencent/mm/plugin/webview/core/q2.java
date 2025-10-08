package com.tencent.mm.plugin.webview.core;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(c3 c3Var) {
        super(0);
        this.f171933d = c3Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f171933d.d0().getBooleanExtra("finishviewifloadfailed", false));
    }
}
