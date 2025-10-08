package b95;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13633e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, int i16) {
        super(0);
        this.f13632d = vVar;
        this.f13633e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar = this.f13632d.f13645q[this.f13633e];
        o oVar = qVar instanceof o ? (o) qVar : null;
        if (oVar != null) {
            return oVar.f13622b;
        }
        return null;
    }
}
