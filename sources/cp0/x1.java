package cp0;

/* loaded from: classes6.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f205100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f205102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(d dVar, pq0.r rVar, i1 i1Var) {
        super(1);
        this.f205100d = dVar;
        this.f205101e = rVar;
        this.f205102f = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f205100d.J();
        pq0.r rVar = this.f205101e;
        pq0.o oVar = rVar instanceof pq0.o ? (pq0.o) rVar : null;
        if (oVar != null) {
            oVar.B(fFloatValue);
            this.f205102f.G3().S3();
        }
        return oh5.f0.f319900a;
    }
}
