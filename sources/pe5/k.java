package pe5;

import he5.e0;
import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class k extends j {

    /* renamed from: d */
    public final n0 f326804d;

    /* renamed from: e */
    public final u f326805e;

    public k(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326804d = null;
        this.f326805e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261021e;
            this.f326804d = n0Var;
            this.f326805e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        e0 e0Var = (e0) comparable;
        fVar.getClass();
        return new e0(e0Var.f261010d, fVar.g(e0Var.f260960e), fVar.g(e0Var.f260961f), fVar.f(e0Var.f260962g));
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261021e;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344700t.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.l();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344684d.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        e0 e0Var = (e0) comparable;
        this.f326804d.f261013f++;
        u uVar = this.f326805e;
        uVar.A(uVar.f261050f.f261055a.f261021e, true);
        int iPosition = uVar.f269619a.position();
        uVar.z(e0Var.f260960e);
        uVar.z(e0Var.f260961f);
        uVar.w(e0Var.f260962g);
        return iPosition;
    }
}
