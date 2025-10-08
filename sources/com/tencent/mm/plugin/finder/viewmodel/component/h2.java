package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f126513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h42.a f126514e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(n2 n2Var, h42.a aVar) {
        super(0);
        this.f126513d = n2Var;
        this.f126514e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = ((g42.f) this.f126514e).f236022j;
        n2 n2Var = this.f126513d;
        n2Var.getClass();
        ah0.v.K("addHistory", true, new c2(n2Var, j16));
        return oh5.f0.f319900a;
    }
}
