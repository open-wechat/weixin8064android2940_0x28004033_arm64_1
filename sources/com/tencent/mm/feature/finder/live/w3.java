package com.tencent.mm.feature.finder.live;

/* loaded from: classes9.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f63128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.o f63130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(s00.u0 u0Var, long j16, oh5.o oVar) {
        super(0);
        this.f63128d = u0Var;
        this.f63129e = j16;
        this.f63130f = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        s00.u0 u0Var = this.f63128d;
        if (u0Var != null) {
            oh5.o oVar = this.f63130f;
            u0Var.onLiveStatusCallback(this.f63129e, ((Number) oVar.f319915d).intValue(), oVar.f319917f);
        }
        return oh5.f0.f319900a;
    }
}
