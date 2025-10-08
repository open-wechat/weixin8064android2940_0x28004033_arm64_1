package pe5;

import he5.f0;
import he5.m0;
import he5.n0;
import he5.u;
import he5.y;
import java.util.Arrays;

/* loaded from: classes15.dex */
public abstract class j {

    /* renamed from: a */
    public final qe5.a f326801a;

    /* renamed from: b */
    public final y f326802b;

    /* renamed from: c */
    public final re5.i f326803c;

    public j(qe5.a aVar, y yVar, re5.i iVar) {
        this.f326801a = aVar;
        this.f326802b = yVar;
        this.f326803c = iVar;
    }

    public Comparable a(re5.f fVar, Comparable comparable) {
        return comparable;
    }

    public void b() {
        u uVarD;
        int i16;
        int i17;
        int i18;
        qe5.a aVar = this.f326801a;
        ie5.b bVar = aVar.f336360a;
        bVar.getClass();
        int[] iArrG = g(f0.b(bVar));
        ie5.b bVar2 = aVar.f336360a;
        bVar2.getClass();
        int[] iArrG2 = g(f0.b(bVar2));
        bVar2.getClass();
        int[] iArrG3 = g(f0.b(bVar2));
        y yVar = this.f326802b;
        n0 n0VarC = c(yVar);
        int i19 = 0;
        if (n0VarC.h()) {
            uVarD = yVar.d(n0VarC);
            i16 = n0VarC.f261013f;
        } else {
            uVarD = null;
            i16 = 0;
        }
        int length = iArrG.length;
        int length2 = iArrG2.length;
        int length3 = iArrG3.length;
        int i26 = (i16 + length2) - length;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i36 = 0;
        while (true) {
            if (i36 >= i16 && i19 >= i26) {
                break;
            }
            int i37 = i26;
            if (i29 < length2 && iArrG2[i29] == i19) {
                i(e(bVar2));
                i29++;
            } else if (i28 >= length3 || iArrG3[i28] != i19) {
                int iBinarySearch = Arrays.binarySearch(iArrG, i36);
                int i38 = i28;
                re5.i iVar = this.f326803c;
                if (iBinarySearch >= 0) {
                    Comparable comparableE = e(uVarD);
                    i17 = i29;
                    d(iVar, i36, comparableE instanceof m0 ? ((m0) comparableE).f261010d : i36);
                    i36++;
                    i27++;
                } else {
                    i17 = i29;
                    if (Arrays.binarySearch(iArrG3, i36) >= 0) {
                        Comparable comparableE2 = e(uVarD);
                        d(iVar, i36, comparableE2 instanceof m0 ? ((m0) comparableE2).f261010d : i36);
                        i36++;
                    } else if (i36 < i16) {
                        Comparable comparableA = a(iVar, e(uVarD));
                        int i39 = i27;
                        int i46 = i19;
                        h(this.f326803c, i36, comparableA instanceof m0 ? ((m0) comparableA).f261010d : i36, i46, i(comparableA));
                        i36++;
                        i19 = i46 + 1;
                        i26 = i37;
                        i28 = i38;
                        i29 = i17;
                        i27 = i39;
                    } else {
                        i18 = i19;
                        i26 = i37;
                        i28 = i38;
                        i29 = i17;
                        i19 = i18;
                    }
                }
                i18 = i19;
                i26 = i37;
                i28 = i38;
                i29 = i17;
                i19 = i18;
            } else {
                i(e(bVar2));
                i28++;
            }
            i19++;
            i26 = i37;
        }
        if (i29 != length2 || i27 != length || i28 != length3) {
            throw new IllegalStateException(String.format("bad patch operation sequence. addCounter: %d, addCount: %d, delCounter: %d, delCount: %d, replaceCounter: %d, replaceCount:%d", Integer.valueOf(i29), Integer.valueOf(length2), Integer.valueOf(i27), Integer.valueOf(length), Integer.valueOf(i28), Integer.valueOf(length3)));
        }
        f();
    }

    public abstract n0 c(y yVar);

    public void d(re5.i iVar, int i16, int i17) {
    }

    public abstract Comparable e(ie5.b bVar);

    public void f() {
    }

    public final int[] g(int i16) {
        int[] iArr = new int[i16];
        int iA = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            ie5.b bVar = this.f326801a.f336360a;
            bVar.getClass();
            iA += f0.a(bVar);
            iArr[i17] = iA;
        }
        return iArr;
    }

    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
    }

    public abstract int i(Comparable comparable);
}
