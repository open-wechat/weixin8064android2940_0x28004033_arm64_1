package g1;

import j1.u2;

/* loaded from: classes12.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3.f f234825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f234826e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i3.f fVar, u2 u2Var) {
        super(1);
        this.f234825d = fVar;
        this.f234826e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((i3.k) obj).f266504a;
        float fB = i3.k.b(j16);
        i3.f fVar = this.f234825d;
        this.f234826e.setValue(new i3.q(i3.r.a(fVar.J(fB), fVar.J(i3.k.a(j16)))));
        return oh5.f0.f319900a;
    }
}
