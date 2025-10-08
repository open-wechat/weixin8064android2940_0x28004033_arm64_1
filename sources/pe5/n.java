package pe5;

import he5.k0;
import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class n extends j {

    /* renamed from: d */
    public final n0 f326810d;

    /* renamed from: e */
    public final u f326811e;

    public n(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326810d = null;
        this.f326811e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261020d;
            this.f326810d = n0Var;
            this.f326811e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        k0 k0Var = (k0) comparable;
        fVar.getClass();
        int iF = fVar.f(k0Var.f260996e);
        int iG = fVar.g(k0Var.f260997f);
        re5.i iVar = (re5.i) fVar;
        me5.b bVar = iVar.f344688h;
        int i16 = k0Var.f260998g;
        int iE = bVar.e(i16);
        if (iE >= 0) {
            i16 = bVar.f304618e[iE];
        } else if (i16 >= 0 && iVar.f344704x.a(i16)) {
            i16 = -1;
        }
        return new k0(k0Var.f261010d, iF, iG, i16);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261020d;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344699s.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.q();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344683c.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        k0 k0Var = (k0) comparable;
        this.f326810d.f261013f++;
        u uVar = this.f326811e;
        uVar.A(uVar.f261050f.f261055a.f261020d, true);
        int iPosition = uVar.f269619a.position();
        uVar.w(k0Var.f260996e);
        uVar.w(k0Var.f260997f);
        uVar.w(k0Var.f260998g);
        return iPosition;
    }
}
