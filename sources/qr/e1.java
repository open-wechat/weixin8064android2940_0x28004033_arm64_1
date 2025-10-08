package qr;

/* loaded from: classes3.dex */
public abstract class e1 {
    public static final boolean a(on4.d dVar) {
        String strM;
        kotlin.jvm.internal.o.g(dVar, "<this>");
        on4.c cVarY = dVar.o().y();
        if ((cVarY != null ? cVarY.s() : 0L) <= 0) {
            return false;
        }
        on4.c cVarY2 = dVar.o().y();
        return (cVarY2 == null || (strM = cVarY2.m()) == null) ? false : wk5.n0.K(strM) ^ true;
    }
}
