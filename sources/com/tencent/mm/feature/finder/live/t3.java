package com.tencent.mm.feature.finder.live;

/* loaded from: classes9.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f63046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.o f63048f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(s00.u0 u0Var, long j16, oh5.o oVar) {
        super(0);
        this.f63046d = u0Var;
        this.f63047e = j16;
        this.f63048f = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        s00.u0 u0Var = this.f63046d;
        if (u0Var != null) {
            oh5.o oVar = this.f63048f;
            u0Var.onLiveStatusCallback(this.f63047e, ((Number) oVar.f319915d).intValue(), oVar.f319917f);
        }
        return oh5.f0.f319900a;
    }
}
