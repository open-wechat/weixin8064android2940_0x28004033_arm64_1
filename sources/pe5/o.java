package pe5;

import he5.b0;
import he5.d0;
import he5.f0;
import he5.n0;
import he5.u;
import he5.y;
import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class o extends j {

    /* renamed from: d */
    public final n0 f326812d;

    /* renamed from: e */
    public final u f326813e;

    public o(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326812d = null;
        this.f326813e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261035s;
            this.f326812d = n0Var;
            this.f326813e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        b0 b0Var = (b0) comparable;
        fVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(b0Var.f260949e.length);
        re5.c cVar = new re5.c(fVar, byteArrayOutputStream);
        re5.e eVar = new re5.e(fVar, cVar);
        d0 d0Var = new d0(b0Var, 28);
        d0Var.a(28);
        d0Var.f260956b = -1;
        int iB = f0.b(d0Var.f260955a);
        f0.d(cVar, iB);
        for (int i16 = 0; i16 < iB; i16++) {
            eVar.a(d0Var);
        }
        return new b0(b0Var.f261010d, byteArrayOutputStream.toByteArray());
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261035s;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.C.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.k();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344693m.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        this.f326812d.f261013f++;
        return this.f326813e.B((b0) comparable);
    }
}
