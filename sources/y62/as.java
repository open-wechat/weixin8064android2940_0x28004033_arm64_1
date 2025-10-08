package y62;

import wq4.b25;

/* loaded from: classes.dex */
public final class as extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cs f430249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f430250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b25 f430251f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as(cs csVar, boolean z16, b25 b25Var) {
        super(0);
        this.f430249d = csVar;
        this.f430250e = z16;
        this.f430251f = b25Var;
    }

    @Override // di5.a
    public Object invoke() {
        cs csVar = this.f430249d;
        ((zd2.v0) csVar.business(zd2.v0.class)).T = this.f430250e;
        String string = this.f430251f.getString(1);
        if (string == null) {
            string = "";
        }
        long integer = r0.getInteger(3) * 1000;
        kotlinx.coroutines.q2 q2Var = csVar.f430397n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        csVar.f430397n = ld2.u.p(csVar, null, null, new zr(csVar, string, integer, null), 3, null);
        return oh5.f0.f319900a;
    }
}
