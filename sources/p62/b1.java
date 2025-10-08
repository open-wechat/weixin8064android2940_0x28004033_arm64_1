package p62;

import qb2.be;

/* loaded from: classes3.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f324628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f324629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be f324630f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(p1 p1Var, boolean z16, be beVar) {
        super(0);
        this.f324628d = p1Var;
        this.f324629e = z16;
        this.f324630f = beVar;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = this.f324628d;
        ld2.u.n(p1Var.f325034g, null, null, new a1(p1Var, this.f324629e, this.f324630f, null), 3, null);
        return oh5.f0.f319900a;
    }
}
