package j1;

/* loaded from: classes12.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p1 f275903d;

    /* renamed from: e */
    public final /* synthetic */ k1.d f275904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(p1 p1Var, k1.d dVar) {
        super(1);
        this.f275903d = p1Var;
        this.f275904e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        ((j1) this.f275903d).r(value);
        k1.d dVar = this.f275904e;
        if (dVar != null) {
            dVar.add(value);
        }
        return oh5.f0.f319900a;
    }
}
