package qb2;

/* loaded from: classes3.dex */
public final class yb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f335166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.t f335167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(tb2.e eVar, boolean z16, di5.t tVar) {
        super(1);
        this.f335166d = eVar;
        this.f335167e = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n5 n5Var = nc.f334693g;
        dd ddVar = nc.f334713y;
        n5Var.getClass();
        tb2.e liveData = this.f335166d;
        kotlin.jvm.internal.o.g(liveData, "liveData");
        di5.t callback = this.f335167e;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (ddVar != null) {
            ((e4) ddVar).u(new j5(liveData, ddVar, n5Var, callback));
        }
        return oh5.f0.f319900a;
    }
}
