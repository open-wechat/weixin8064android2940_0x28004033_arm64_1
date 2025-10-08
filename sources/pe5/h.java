package pe5;

import he5.f0;
import he5.n0;
import he5.u;
import he5.y;
import he5.z;
import java.io.EOFException;

/* loaded from: classes15.dex */
public class h extends j {

    /* renamed from: d */
    public final n0 f326797d;

    /* renamed from: e */
    public final u f326798e;

    public h(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326797d = null;
        this.f326798e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261031o;
            this.f326797d = n0Var;
            this.f326798e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        short[] sArr;
        he5.j[] jVarArr;
        he5.l lVar = (he5.l) comparable;
        fVar.getClass();
        int i16 = lVar.f261002h;
        re5.i iVar = (re5.i) fVar;
        me5.b bVar = iVar.f344695o;
        int iE = bVar.e(i16);
        if (iE >= 0) {
            i16 = bVar.f304618e[iE];
        } else if (i16 >= 0 && iVar.E.a(i16)) {
            i16 = -1;
        }
        int i17 = i16;
        short[] sArr2 = lVar.f261003i;
        if (sArr2 == null || sArr2.length == 0) {
            sArr = sArr2;
        } else {
            re5.h hVar = new re5.h(fVar);
            ke5.h hVar2 = new ke5.h(sArr2.length);
            ke5.c cVar = new ke5.c();
            ke5.f fVar2 = new ke5.f(hVar2, cVar);
            ke5.d dVar = new ke5.d(new ke5.g(sArr2));
            try {
                dVar.a(new re5.g(hVar, cVar));
                dVar.a(new re5.g(hVar, fVar2));
                int i18 = hVar2.f288961b;
                short[] sArr3 = hVar2.f288989c;
                if (i18 != sArr3.length) {
                    short[] sArr4 = new short[i18];
                    System.arraycopy(sArr3, 0, sArr4, 0, i18);
                    sArr3 = sArr4;
                }
                sArr = sArr3;
            } catch (EOFException e16) {
                throw new z(e16);
            }
        }
        he5.j[] jVarArr2 = lVar.f261005n;
        if (jVarArr2 == null || jVarArr2.length == 0) {
            jVarArr = jVarArr2;
        } else {
            he5.j[] jVarArr3 = new he5.j[jVarArr2.length];
            for (int i19 = 0; i19 < jVarArr2.length; i19++) {
                he5.j jVar = jVarArr2[i19];
                int length = jVar.f260989d.length;
                int[] iArr = new int[length];
                for (int i26 = 0; i26 < length; i26++) {
                    iArr[i26] = fVar.g(jVar.f260989d[i26]);
                }
                jVarArr3[i19] = new he5.j(iArr, jVar.f260990e, jVar.f260991f, jVar.f260992g);
            }
            jVarArr = jVarArr3;
        }
        return new he5.l(lVar.f261010d, lVar.f260999e, lVar.f261000f, lVar.f261001g, i17, sArr, lVar.f261004m, jVarArr);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261031o;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.F.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.i();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344696p.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.l lVar = (he5.l) comparable;
        this.f326797d.f261013f++;
        u uVar = this.f326798e;
        uVar.A(uVar.f261050f.f261055a.f261031o, true);
        int iPosition = uVar.f269619a.position();
        uVar.z(lVar.f260999e);
        uVar.z(lVar.f261000f);
        uVar.z(lVar.f261001g);
        he5.k[] kVarArr = lVar.f261004m;
        uVar.z(kVarArr.length);
        uVar.w(lVar.f261002h);
        short[] sArr = lVar.f261003i;
        uVar.w(sArr.length);
        uVar.a(sArr.length * 2);
        for (short s16 : sArr) {
            uVar.y(s16);
        }
        if (uVar.f269619a.position() > uVar.f269620b) {
            uVar.f269620b = uVar.f269619a.position();
        }
        if (kVarArr.length > 0) {
            if ((sArr.length & 1) == 1) {
                uVar.y((short) 0);
            }
            int iPosition2 = uVar.f269619a.position();
            int length = kVarArr.length * 8;
            uVar.a(length * 1);
            uVar.u(length);
            int iPosition3 = uVar.f269619a.position();
            he5.j[] jVarArr = lVar.f261005n;
            f0.d(uVar, jVarArr.length);
            int[] iArr = new int[jVarArr.length];
            for (int i16 = 0; i16 < jVarArr.length; i16++) {
                iArr[i16] = uVar.f269619a.position() - iPosition3;
                he5.j jVar = jVarArr[i16];
                int i17 = jVar.f260991f;
                int[] iArr2 = jVar.f260989d;
                if (i17 != -1) {
                    f0.c(uVar, -iArr2.length);
                } else {
                    f0.c(uVar, iArr2.length);
                }
                for (int i18 = 0; i18 < iArr2.length; i18++) {
                    f0.d(uVar, iArr2[i18]);
                    f0.d(uVar, jVar.f260990e[i18]);
                }
                if (i17 != -1) {
                    f0.d(uVar, i17);
                }
            }
            int iPosition4 = uVar.f269619a.position();
            uVar.f269619a.position(iPosition2);
            for (he5.k kVar : kVarArr) {
                uVar.w(kVar.f260993d);
                uVar.z(kVar.f260994e);
                uVar.z(iArr[kVar.f260995f]);
            }
            uVar.f269619a.position(iPosition4);
        }
        return iPosition;
    }
}
