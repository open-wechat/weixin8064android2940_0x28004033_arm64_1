package pe5;

import he5.b0;
import he5.d0;
import he5.n0;
import he5.u;
import he5.y;
import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class a extends j {

    /* renamed from: d */
    public final n0 f326781d;

    /* renamed from: e */
    public final u f326782e;

    public a(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326781d = null;
        this.f326782e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261034r;
            this.f326781d = n0Var;
            this.f326782e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.a aVar = (he5.a) comparable;
        fVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(aVar.f260945f.f260949e.length);
        re5.e eVar = new re5.e(fVar, new re5.d(fVar, byteArrayOutputStream));
        b0 b0Var = aVar.f260945f;
        eVar.b(new d0(b0Var, 29));
        return new he5.a(aVar.f261010d, aVar.f260944e, new b0(b0Var.f261010d, byteArrayOutputStream.toByteArray()));
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261034r;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.f344705y.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.b();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344689i.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.a aVar = (he5.a) comparable;
        this.f326781d.f261013f++;
        u uVar = this.f326782e;
        uVar.A(uVar.f261050f.f261055a.f261034r, true);
        int iPosition = uVar.f269619a.position();
        uVar.e(aVar.f260944e);
        uVar.B(aVar.f260945f);
        return iPosition;
    }
}
