package ss;

import bv4.n0;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import p53.t0;

/* loaded from: classes7.dex */
public final class x extends h {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0105 A[PHI: r0
  0x0105: PHI (r0v8 java.lang.Object) = (r0v6 java.lang.Object), (r0v1 java.lang.Object) binds: [B:30:0x0102, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ss.h, qs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(qs.j r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.x.a(qs.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ss.h, qs.f
    public Object b(qs.j jVar, Continuation continuation) throws IOException {
        g73.d dVar = jVar.f339435d;
        if (dVar != null) {
            String strL = l(dVar);
            bv4.m mVarC = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            h.g(this, t0.re((t0) mVarC, dVar, strL, false, 4, null), jVar.f339434c, jVar.f339433b, 0, 8, null);
            bv4.m mVarC2 = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            h.e(this, t0.J5((t0) mVarC2, dVar, v55.w.f378991s, strL, false, 8, null), jVar.f339434c, jVar.f339433b, 0, 8, null);
        } else {
            g73.f fVar = jVar.f339436e;
            if (fVar != null) {
                int i16 = a80.k.f1541b0;
                a80.j jVar2 = a80.j.f1540a;
                xn4.h hVar = jVar.f339434c;
                int i17 = fVar.f236587d;
                String strB = jVar2.b(hVar, fVar.getLong(i17 + 0), fVar.getLong(i17 + 1), fVar.getString(i17 + 3), 1);
                xn4.h hVar2 = jVar.f339434c;
                g73.f fVar2 = jVar.f339433b;
                f(strB, hVar2, fVar2, 1);
                d(jVar2.a(jVar.f339434c, fVar.getLong(i17 + 0), fVar.getLong(i17 + 1), fVar.getString(i17 + 3), 1), hVar2, fVar2, 1);
            }
        }
        return super.b(jVar, continuation);
    }

    @Override // ss.h
    public String m() {
        return "MicroMsg.AppMsg.VideoRecordSendApi";
    }
}
