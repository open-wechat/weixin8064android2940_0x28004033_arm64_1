package pe5;

import he5.n0;
import he5.p0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class r extends j {

    /* renamed from: d */
    public final n0 f326820d;

    /* renamed from: e */
    public final u f326821e;

    public r(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326820d = null;
        this.f326821e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261027k;
            this.f326820d = n0Var;
            this.f326821e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        p0 p0Var = (p0) comparable;
        fVar.getClass();
        if (p0Var == p0.f261044f) {
            return p0Var;
        }
        int length = p0Var.f261045e.length;
        short[] sArr = new short[length];
        for (int i16 = 0; i16 < length; i16++) {
            sArr[i16] = (short) fVar.g(p0Var.f261045e[i16]);
        }
        return new p0(p0Var.f261010d, sArr);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261027k;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.f344704x.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.s();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344688h.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        this.f326820d.f261013f++;
        u uVar = this.f326821e;
        uVar.A(uVar.f261050f.f261055a.f261027k, true);
        int iPosition = uVar.f269619a.position();
        short[] sArr = ((p0) comparable).f261045e;
        uVar.w(sArr.length);
        for (short s16 : sArr) {
            uVar.y(s16);
        }
        return iPosition;
    }
}
