package com.tencent.mm.feature.finder.live;

/* loaded from: classes9.dex */
public final class j2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v4 f62916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f62917b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62918c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f62919d;

    public j2(v4 v4Var, long j16, int i16, s00.u0 u0Var) {
        this.f62916a = v4Var;
        this.f62917b = j16;
        this.f62918c = i16;
        this.f62919d = u0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        v4 v4Var = this.f62916a;
        return Boolean.valueOf(v4Var.f63096n.post(new i2(fVar, v4Var, this.f62917b, this.f62918c, this.f62919d)));
    }
}
