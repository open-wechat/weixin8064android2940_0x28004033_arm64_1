package n8;

import c8.x;
import g8.f;
import j9.d0;
import j9.p;
import java.io.EOFException;

/* loaded from: classes15.dex */
public abstract class d {
    public static b a(f fVar) throws x, InterruptedException, EOFException {
        long j16;
        fVar.getClass();
        p pVar = new p(16);
        if (c.a(fVar, pVar).f309372a != d0.f("RIFF")) {
            return null;
        }
        g8.b bVar = (g8.b) fVar;
        bVar.b(pVar.f278621a, 0, 4, false);
        pVar.w(0);
        if (pVar.c() != d0.f("WAVE")) {
            return null;
        }
        c cVarA = c.a(fVar, pVar);
        while (true) {
            int iF = d0.f("fmt ");
            int i16 = cVarA.f309372a;
            j16 = cVarA.f309373b;
            if (i16 == iF) {
                break;
            }
            bVar.a((int) j16, false);
            cVarA = c.a(fVar, pVar);
        }
        j9.a.d(j16 >= 16);
        bVar.b(pVar.f278621a, 0, 16, false);
        pVar.w(0);
        int iG = pVar.g();
        int iG2 = pVar.g();
        int iE = pVar.e();
        if (iE < 0) {
            throw new IllegalStateException("Top bit not zero: " + iE);
        }
        int iE2 = pVar.e();
        if (iE2 < 0) {
            throw new IllegalStateException("Top bit not zero: " + iE2);
        }
        int iG3 = pVar.g();
        int iG4 = pVar.g();
        int i17 = (iG2 * iG4) / 8;
        if (iG3 != i17) {
            throw new x("Expected block alignment: " + i17 + "; got: " + iG3);
        }
        int iG5 = d0.g(iG4);
        if (iG5 == 0) {
            return null;
        }
        if (iG != 1 && iG != 65534) {
            return null;
        }
        bVar.a(((int) j16) - 16, false);
        return new b(iG2, iE, iE2, iG3, iG4, iG5);
    }
}
