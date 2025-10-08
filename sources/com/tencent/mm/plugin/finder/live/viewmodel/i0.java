package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f110689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(a1 a1Var) {
        super(0);
        this.f110689d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        a1 a1Var = this.f110689d;
        com.tencent.mm.sdk.platformtools.m2.j(a1Var.f110460d, "postBtn set enabled", null);
        a1Var.I3().setEnabled(true);
        return oh5.f0.f319900a;
    }
}
