package pe5;

import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class b extends j {

    /* renamed from: d */
    public final n0 f326783d;

    /* renamed from: e */
    public final u f326784e;

    public b(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326783d = null;
        this.f326784e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261028l;
            this.f326783d = n0Var;
            this.f326784e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.c cVar = (he5.c) comparable;
        fVar.getClass();
        int length = cVar.f260950e.length;
        int[] iArr = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = fVar.a(cVar.f260950e[i16]);
        }
        return new he5.c(cVar.f261010d, iArr);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261028l;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.A.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.d();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344691k.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.c cVar = (he5.c) comparable;
        this.f326783d.f261013f++;
        u uVar = this.f326784e;
        uVar.A(uVar.f261050f.f261055a.f261028l, true);
        int iPosition = uVar.f269619a.position();
        uVar.w(cVar.f260950e.length);
        for (int i16 : cVar.f260950e) {
            uVar.w(i16);
        }
        return iPosition;
    }
}
