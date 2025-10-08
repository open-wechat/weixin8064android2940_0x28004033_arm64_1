package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes8.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f139391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(x4 x4Var) {
        super(0);
        this.f139391d = x4Var;
    }

    @Override // di5.a
    public Object invoke() {
        x4 x4Var = this.f139391d;
        com.tencent.mm.sdk.platformtools.q3 q3Var = x4Var.f139438c;
        q3Var.removeCallbacks(x4Var.f139440e);
        q3Var.removeCallbacks(x4Var.f139439d);
        com.tencent.mm.sdk.platformtools.q3 q3Var2 = x4Var.f139438c;
        q3Var2.post(x4Var.f139440e);
        q3Var2.postDelayed(x4Var.f139439d, x4Var.f139436a);
        return oh5.f0.f319900a;
    }
}
