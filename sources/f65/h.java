package f65;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a */
    public volatile d f226149a;

    /* renamed from: b */
    public volatile g f226150b;

    public h(d dVar, g gVar) {
        synchronized (this) {
            this.f226149a = dVar;
        }
        this.f226150b = gVar;
    }

    public void a(a65.a aVar, Object obj, boolean z16) {
        synchronized (this) {
            d dVarD = this.f226149a;
            if (aVar instanceof e) {
                e eVar = (e) aVar;
                if (!"Vending.ANY".equals(eVar.a())) {
                    dVarD = i.d(eVar.a());
                }
            }
            if (dVarD == null) {
                if (this.f226150b != null) {
                    ((e65.h) this.f226150b).f219417a.e(true);
                }
                return;
            }
            f fVar = new f(this, aVar, obj, new RuntimeException("object is not right: " + obj));
            if (z16 && i.a() == dVarD) {
                fVar.run();
            } else {
                dVarD.a(fVar);
            }
        }
    }
}
