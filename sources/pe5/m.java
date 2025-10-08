package pe5;

import he5.i0;
import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class m extends j {

    /* renamed from: d */
    public final n0 f326808d;

    /* renamed from: e */
    public final u f326809e;

    public m(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326808d = null;
        this.f326809e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261022f;
            this.f326808d = n0Var;
            this.f326809e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        i0 i0Var = (i0) comparable;
        fVar.getClass();
        return new i0(i0Var.f261010d, fVar.g(i0Var.f260986e), fVar.e(i0Var.f260987f), fVar.f(i0Var.f260988g));
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261022f;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344701u.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.o();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344685e.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        i0 i0Var = (i0) comparable;
        this.f326808d.f261013f++;
        u uVar = this.f326809e;
        uVar.A(uVar.f261050f.f261055a.f261022f, true);
        int iPosition = uVar.f269619a.position();
        uVar.z(i0Var.f260986e);
        uVar.z(i0Var.f260987f);
        uVar.w(i0Var.f260988g);
        return iPosition;
    }
}
