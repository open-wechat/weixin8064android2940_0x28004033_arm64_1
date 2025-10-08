package pe5;

import he5.f0;
import he5.n0;
import he5.u;
import he5.y;

/* loaded from: classes15.dex */
public class f extends j {

    /* renamed from: d */
    public final n0 f326791d;

    /* renamed from: e */
    public final u f326792e;

    public f(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326791d = null;
        this.f326792e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261030n;
            this.f326791d = n0Var;
            this.f326792e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.h hVar = (he5.h) comparable;
        fVar.getClass();
        he5.f[] fVarArr = hVar.f260970e;
        he5.f[] fVarArr2 = new he5.f[fVarArr.length];
        for (int i16 = 0; i16 < fVarArr.length; i16++) {
            he5.f fVar2 = fVarArr[i16];
            fVarArr2[i16] = new he5.f(fVar.b(fVar2.f260963d), fVar2.f260964e);
        }
        he5.f[] fVarArr3 = hVar.f260971f;
        he5.f[] fVarArr4 = new he5.f[fVarArr3.length];
        for (int i17 = 0; i17 < fVarArr3.length; i17++) {
            he5.f fVar3 = fVarArr3[i17];
            fVarArr4[i17] = new he5.f(fVar.b(fVar3.f260963d), fVar3.f260964e);
        }
        return new he5.h(hVar.f261010d, fVarArr2, fVarArr4, fVar.d(hVar.f260972g), fVar.d(hVar.f260973h));
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261030n;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.D.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.g();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344694n.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.h hVar = (he5.h) comparable;
        this.f326791d.f261013f++;
        u uVar = this.f326792e;
        uVar.A(uVar.f261050f.f261055a.f261030n, true);
        int iPosition = uVar.f269619a.position();
        f0.d(uVar, hVar.f260970e.length);
        he5.f[] fVarArr = hVar.f260971f;
        f0.d(uVar, fVarArr.length);
        he5.g[] gVarArr = hVar.f260972g;
        f0.d(uVar, gVarArr.length);
        he5.g[] gVarArr2 = hVar.f260973h;
        f0.d(uVar, gVarArr2.length);
        he5.f[] fVarArr2 = hVar.f260970e;
        int length = fVarArr2.length;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            he5.f fVar = fVarArr2[i17];
            f0.d(uVar, fVar.f260963d - i18);
            f0.d(uVar, fVar.f260964e);
            i17++;
            i18 = fVar.f260963d;
        }
        int length2 = fVarArr.length;
        int i19 = 0;
        while (i16 < length2) {
            he5.f fVar2 = fVarArr[i16];
            f0.d(uVar, fVar2.f260963d - i19);
            f0.d(uVar, fVar2.f260964e);
            i16++;
            i19 = fVar2.f260963d;
        }
        uVar.x(gVarArr);
        uVar.x(gVarArr2);
        return iPosition;
    }
}
