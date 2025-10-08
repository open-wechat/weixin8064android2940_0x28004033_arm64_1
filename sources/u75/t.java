package u75;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f371177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, int i16) {
        super(0);
        this.f371177d = vVar;
        this.f371178e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar = this.f371177d.f371223q[this.f371178e];
        o oVar = qVar instanceof o ? (o) qVar : null;
        if (oVar != null) {
            return oVar.f371067b;
        }
        return null;
    }
}
