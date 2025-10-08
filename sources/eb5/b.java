package eb5;

/* loaded from: classes14.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f220177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar) {
        super(0);
        this.f220177d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f220177d;
        db5.b bVar = lVar.f220266d;
        long jD = lVar.d();
        long jA = ((db5.e) bVar).a((jD > wa5.t.f390264b ? 1 : (jD == wa5.t.f390264b ? 0 : -1)) != 0 ? wa5.h.a(fi5.d.b(wa5.t.b(jD)), fi5.d.b(wa5.t.a(jD))) : wa5.g.f390238b, lVar.f220263a, lVar.f220268f);
        return new wa5.l(wa5.m.a((int) (jA >> 32), wa5.c.a(jA)));
    }
}
