package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class pa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ra f99989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.v8 f99990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ra f99991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f99992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa(ra raVar, pp2.v8 v8Var, ra raVar2, long j16) {
        super(0);
        this.f99989d = raVar;
        this.f99990e = v8Var;
        this.f99991f = raVar2;
        this.f99992g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        ra raVar = this.f99989d;
        boolean zM1 = raVar.m1();
        ra raVar2 = this.f99991f;
        pp2.v8 v8Var = this.f99990e;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "[store] ret=" + (zM1 ? v8Var.c(raVar2) : v8Var.b(raVar2, true)) + ' ' + raVar + " cost=" + (System.currentTimeMillis() - this.f99992g), null);
        return oh5.f0.f319900a;
    }
}
