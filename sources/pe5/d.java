package pe5;

import he5.n0;
import he5.u;
import he5.y;
import java.lang.reflect.Array;

/* loaded from: classes15.dex */
public class d extends j {

    /* renamed from: d */
    public final n0 f326787d;

    /* renamed from: e */
    public final u f326788e;

    public d(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326787d = null;
        this.f326788e = null;
        if (yVar2 != null) {
            n0 n0Var = yVar2.f261055a.f261036t;
            this.f326787d = n0Var;
            this.f326788e = yVar2.d(n0Var);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        he5.d dVar = (he5.d) comparable;
        fVar.getClass();
        int iA = fVar.a(dVar.f260951e);
        int[][] iArr = dVar.f260952f;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr.length, 2);
        for (int i16 = 0; i16 < iArr2.length; i16++) {
            iArr2[i16][0] = fVar.b(iArr[i16][0]);
            iArr2[i16][1] = fVar.a(iArr[i16][1]);
        }
        int[][] iArr3 = dVar.f260953g;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr3.length, 2);
        for (int i17 = 0; i17 < iArr4.length; i17++) {
            iArr4[i17][0] = fVar.c(iArr3[i17][0]);
            iArr4[i17][1] = fVar.a(iArr3[i17][1]);
        }
        int[][] iArr5 = dVar.f260954h;
        int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr5.length, 2);
        for (int i18 = 0; i18 < iArr6.length; i18++) {
            iArr6[i18][0] = fVar.c(iArr5[i18][0]);
            int[] iArr7 = iArr6[i18];
            int i19 = iArr5[i18][1];
            re5.i iVar = (re5.i) fVar;
            me5.b bVar = iVar.f344691k;
            int iE = bVar.e(i19);
            if (iE >= 0) {
                i19 = bVar.f304618e[iE];
            } else if (i19 >= 0 && iVar.A.a(i19)) {
                i19 = -1;
            }
            iArr7[1] = i19;
        }
        return new he5.d(dVar.f261010d, iA, iArr2, iArr4, iArr6);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261036t;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i17 < 0) {
            iVar.getClass();
        } else {
            iVar.B.b(i17, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.f();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i17 != i19) {
            iVar.f344692l.g(i17, i19);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        he5.d dVar = (he5.d) comparable;
        this.f326787d.f261013f++;
        u uVar = this.f326788e;
        uVar.A(uVar.f261050f.f261055a.f261036t, true);
        int iPosition = uVar.f269619a.position();
        uVar.w(dVar.f260951e);
        int[][] iArr = dVar.f260952f;
        uVar.w(iArr.length);
        int[][] iArr2 = dVar.f260953g;
        uVar.w(iArr2.length);
        int[][] iArr3 = dVar.f260954h;
        uVar.w(iArr3.length);
        for (int[] iArr4 : iArr) {
            uVar.w(iArr4[0]);
            uVar.w(iArr4[1]);
        }
        for (int[] iArr5 : iArr2) {
            uVar.w(iArr5[0]);
            uVar.w(iArr5[1]);
        }
        for (int[] iArr6 : iArr3) {
            uVar.w(iArr6[0]);
            uVar.w(iArr6[1]);
        }
        return iPosition;
    }
}
