package un5;

/* loaded from: classes14.dex */
public final class k implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final rn5.i f374473d;

    /* renamed from: e, reason: collision with root package name */
    public final rn5.j f374474e;

    public k(rn5.i iVar, rn5.j jVar) {
        this.f374473d = iVar;
        this.f374474e = jVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        try {
            rn5.j jVar = this.f374474e;
            tn5.e eVar = zn5.m.f446405k;
            if (eVar != null) {
                jVar = (rn5.j) ((zn5.l) eVar).call(jVar);
            }
            rn5.r rVar2 = (rn5.r) jVar.call(rVar);
            try {
                rVar2.f();
                this.f374473d.call(rVar2);
            } catch (Throwable th6) {
                sn5.f.b(th6);
                rVar2.onError(th6);
            }
        } catch (Throwable th7) {
            sn5.f.b(th7);
            rVar.onError(th7);
        }
    }
}
