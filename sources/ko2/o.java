package ko2;

import wq4.h40;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f292678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h40 f292679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f292680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, h40 h40Var, String str) {
        super(0);
        this.f292678d = sVar;
        this.f292679e = h40Var;
        this.f292680f = str;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        s sVar = this.f292678d;
        s00.x0.Ib(x0Var, sVar.f292692c, this.f292679e, null, this.f292680f, sVar.f292696g, 4, null);
        return oh5.f0.f319900a;
    }
}
