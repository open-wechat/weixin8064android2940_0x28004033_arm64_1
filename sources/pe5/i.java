package pe5;

import he5.f0;
import he5.n0;
import he5.u;
import he5.y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/* loaded from: classes15.dex */
public class i extends j {

    /* renamed from: d */
    public final n0 f326799d;

    /* renamed from: e */
    public final u f326800e;

    public i(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326799d = null;
        this.f326800e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261033q;
            this.f326799d = n0Var;
            this.f326800e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.m mVar = (he5.m) comparable;
        fVar.getClass();
        int[] iArr = mVar.f261008f;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr2[i16] = fVar.f(iArr[i16]);
        }
        byte[] bArr = mVar.f261009g;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        re5.a aVar = new re5.a(fVar, byteArrayInputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 512);
        re5.b bVar = new re5.b(fVar, byteArrayOutputStream);
        while (true) {
            int i17 = byteArrayInputStream.read() & 255;
            byteArrayOutputStream.write(i17);
            if (i17 != 9) {
                switch (i17) {
                    case 0:
                        return new he5.m(mVar.f261010d, mVar.f261007e, iArr2, byteArrayOutputStream.toByteArray());
                    case 1:
                        f0.d(bVar, f0.b(aVar));
                        break;
                    case 2:
                        f0.c(bVar, f0.a(aVar));
                        break;
                    case 3:
                    case 4:
                        f0.d(bVar, f0.b(aVar));
                        f0.d(bVar, fVar.f(f0.b(aVar) - 1) + 1);
                        f0.d(bVar, fVar.g(f0.b(aVar) - 1) + 1);
                        if (i17 == 4) {
                            f0.d(bVar, fVar.f(f0.b(aVar) - 1) + 1);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                    case 6:
                        f0.d(bVar, f0.b(aVar));
                        break;
                }
            } else {
                f0.d(bVar, fVar.f(f0.b(aVar) - 1) + 1);
            }
        }
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261033q;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.E.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.j();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344695o.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.m mVar = (he5.m) comparable;
        this.f326799d.f261013f++;
        u uVar = this.f326800e;
        uVar.A(uVar.f261050f.f261055a.f261033q, true);
        int iPosition = uVar.f269619a.position();
        f0.d(uVar, mVar.f261007e);
        int[] iArr = mVar.f261008f;
        f0.d(uVar, iArr.length);
        for (int i16 : iArr) {
            f0.d(uVar, i16 + 1);
        }
        uVar.v(mVar.f261009g);
        return iPosition;
    }
}
