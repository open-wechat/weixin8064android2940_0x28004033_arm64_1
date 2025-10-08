package pe5;

import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class q extends j {

    /* renamed from: d */
    public final n0 f326818d;

    /* renamed from: e */
    public final u f326819e;

    public q(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326818d = null;
        this.f326819e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261019c;
            this.f326818d = n0Var;
            this.f326819e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        return Integer.valueOf(fVar.f(((Integer) comparable).intValue()));
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261019c;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344698r.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return Integer.valueOf(bVar.m());
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344682b.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        u uVar = this.f326819e;
        int iPosition = uVar.f269619a.position();
        uVar.w(((Integer) comparable).intValue());
        this.f326818d.f261013f++;
        return iPosition;
    }
}
