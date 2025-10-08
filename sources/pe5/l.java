package pe5;

import he5.h0;
import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class l extends j {

    /* renamed from: d */
    public final n0 f326806d;

    /* renamed from: e */
    public final u f326807e;

    public l(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326806d = null;
        this.f326807e = null;
        n0 n0Var = yVar2.f261055a.f261025i;
        this.f326806d = n0Var;
        this.f326807e = yVar2.d(n0Var);
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        h0 h0Var = (h0) comparable;
        fVar.getClass();
        int iOrdinal = h0Var.f260974e.ordinal();
        boolean z16 = true;
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            z16 = false;
        }
        int i16 = h0Var.f260976g;
        return new h0(h0Var.f261010d, h0Var.f260974e, h0Var.f260975f, z16 ? fVar.b(i16) : fVar.c(i16), h0Var.f260977h);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261025i;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344703w.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.n();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344687g.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        h0 h0Var = (h0) comparable;
        this.f326806d.f261013f++;
        u uVar = this.f326807e;
        int iPosition = uVar.f269619a.position();
        uVar.z(h0Var.f260974e.f260969d);
        uVar.z(h0Var.f260975f);
        uVar.z(h0Var.f260976g);
        uVar.z(h0Var.f260977h);
        return iPosition;
    }
}
