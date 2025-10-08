package y62;

import wq4.uy1;

/* loaded from: classes.dex */
public final class hk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nk f430831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uy1 f430832e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(nk nkVar, uy1 uy1Var) {
        super(0);
        this.f430831d = nkVar;
        this.f430832e = uy1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf = Integer.valueOf(this.f430832e.getInteger(2));
        nk nkVar = this.f430831d;
        nkVar.f4(6, numValueOf);
        nkVar.a4("clickClose", false);
        nkVar.g4(121, 20, null);
        return oh5.f0.f319900a;
    }
}
