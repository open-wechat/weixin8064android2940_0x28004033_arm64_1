package u75;

/* loaded from: classes13.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f85.f f371198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(c4 c4Var, int i16, f85.f fVar) {
        super(2);
        this.f371196d = c4Var;
        this.f371197e = i16;
        this.f371198f = fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zA;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).longValue();
        c4 c4Var = this.f371196d;
        l85.d dVar = ((e85.e) c4Var.f370882d.f209098g.getValue()).f219807n;
        if (dVar != null) {
            f85.f fVar = this.f371198f;
            int i16 = this.f371197e;
            zA = c4.a(c4Var, i16, dVar, new s3(c4Var, iIntValue, fVar, i16));
        } else {
            zA = false;
        }
        return Boolean.valueOf(zA);
    }
}
