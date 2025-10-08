package vn5;

/* loaded from: classes14.dex */
public class l0 extends rn5.q implements rn5.s {

    /* renamed from: h */
    public static final rn5.s f385146h = new h0();

    /* renamed from: e */
    public final rn5.q f385147e;

    /* renamed from: f */
    public final rn5.m f385148f;

    /* renamed from: g */
    public final rn5.s f385149g;

    public l0(tn5.e eVar, rn5.q qVar) {
        this.f385147e = qVar;
        bo5.g gVar = new bo5.g();
        gVar.f17273h = new bo5.a(gVar);
        this.f385148f = new yn5.c(new bo5.b(gVar, gVar));
        rn5.h hVar = (rn5.h) eVar.call(rn5.l.b(new un5.k(gVar, un5.x.f374518a)));
        hVar.getClass();
        co5.e eVar2 = new co5.e();
        rn5.d dVar = new rn5.d(hVar, eVar2);
        try {
            rn5.f fVar = hVar.f347592a;
            if (zn5.m.f446399e != null) {
                zn5.r.f446407e.a().getClass();
            }
            fVar.call(dVar);
            this.f385149g = eVar2;
        } catch (NullPointerException e16) {
            throw e16;
        } catch (Throwable th6) {
            th = th6;
            sn5.f.b(th);
            tn5.e eVar3 = zn5.m.f446404j;
            th = eVar3 != null ? (Throwable) ((zn5.c) eVar3).call(th) : th;
            zn5.m.a(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385149g.b();
    }

    @Override // rn5.s
    public void c() {
        this.f385149g.c();
    }

    @Override // rn5.q
    public rn5.p createWorker() {
        rn5.p pVarCreateWorker = this.f385147e.createWorker();
        un5.e eVar = new un5.e(new un5.d());
        yn5.c cVar = new yn5.c(eVar);
        rn5.l lVarB = rn5.l.b(new un5.m(eVar, new f0(this, pVarCreateWorker)));
        g0 g0Var = new g0(this, pVarCreateWorker, cVar);
        this.f385148f.a(lVarB);
        return g0Var;
    }
}
