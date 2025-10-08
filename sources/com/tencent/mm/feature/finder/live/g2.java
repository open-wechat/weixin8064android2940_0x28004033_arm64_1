package com.tencent.mm.feature.finder.live;

/* loaded from: classes9.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f62849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f62850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f62851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f62852g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(s00.u0 u0Var, long j16, int i16, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f62849d = u0Var;
        this.f62850e = j16;
        this.f62851f = i16;
        this.f62852g = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        s00.u0 u0Var = this.f62849d;
        if (u0Var != null) {
            u0Var.onLiveStatusCallback(this.f62850e, this.f62851f, this.f62852g.f66523d);
        }
        return oh5.f0.f319900a;
    }
}
