package pe5;

import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class e extends j {

    /* renamed from: d */
    public final n0 f326789d;

    /* renamed from: e */
    public final u f326790e;

    public e(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326789d = null;
        this.f326790e = null;
        n0 n0Var = yVar2.f261055a.f261024h;
        this.f326789d = n0Var;
        this.f326790e = yVar2.d(n0Var);
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.e eVar = (he5.e) comparable;
        fVar.getClass();
        int i16 = eVar.f260959e;
        re5.i iVar = (re5.i) fVar;
        me5.b bVar = iVar.f344693m;
        int iE = bVar.e(i16);
        if (iE >= 0) {
            i16 = bVar.f304618e[iE];
        } else if (i16 >= 0 && iVar.C.a(i16)) {
            i16 = -1;
        }
        return new he5.e(eVar.f261010d, i16);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261024h;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344702v.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return new he5.e(bVar.f269619a.position(), bVar.m());
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344686f.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        this.f326789d.f261013f++;
        u uVar = this.f326790e;
        int iPosition = uVar.f269619a.position();
        uVar.w(((he5.e) comparable).f260959e);
        return iPosition;
    }
}
