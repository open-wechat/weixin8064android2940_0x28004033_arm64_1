package j52;

/* loaded from: classes.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f276998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f276999e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(di5.l lVar, m5 m5Var) {
        super(4);
        this.f276998d = lVar;
        this.f276999e = m5Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ah0.v.V(new e5(((Number) obj).intValue(), ((Number) obj2).intValue(), this.f276998d, (com.tencent.mm.modelbase.n1) obj4, this.f276999e));
        return oh5.f0.f319900a;
    }
}
