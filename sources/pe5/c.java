package pe5;

import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class c extends j {

    /* renamed from: d */
    public final n0 f326785d;

    /* renamed from: e */
    public final u f326786e;

    public c(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326785d = null;
        this.f326786e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261029m;
            this.f326785d = n0Var;
            this.f326786e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.b bVar = (he5.b) comparable;
        fVar.getClass();
        int length = bVar.f260948e.length;
        int[] iArr = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = bVar.f260948e[i16];
            re5.i iVar = (re5.i) fVar;
            me5.b bVar2 = iVar.f344689i;
            int iE = bVar2.e(i17);
            if (iE >= 0) {
                i17 = bVar2.f304618e[iE];
            } else if (i17 >= 0 && iVar.f344705y.a(i17)) {
                i17 = -1;
            }
            iArr[i16] = i17;
        }
        return new he5.b(bVar.f261010d, iArr);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261029m;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.f344706z.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.c();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344690j.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.b bVar = (he5.b) comparable;
        this.f326785d.f261013f++;
        u uVar = this.f326786e;
        uVar.A(uVar.f261050f.f261055a.f261029m, true);
        int iPosition = uVar.f269619a.position();
        uVar.w(bVar.f260948e.length);
        for (int i16 : bVar.f260948e) {
            uVar.w(i16);
        }
        return iPosition;
    }
}
