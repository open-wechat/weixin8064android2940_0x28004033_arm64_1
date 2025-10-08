package xf3;

import ig3.f;
import rd5.t0;
import wq4.d5;
import wq4.h5;
import wq4.n5;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f423001a = new b();

    public static void b(b bVar, Long l16, Long l17, long j16, long j17, long j18, String str, int i16, Object obj) {
        long j19 = (i16 & 16) != 0 ? 0L : j18;
        String str2 = (i16 & 32) != 0 ? "" : str;
        bVar.getClass();
        ((t0) t0.f344539d).j(new a(j19, str2, j17, l16, l17, j16), 100L);
    }

    public final long a(f fVar) {
        if (fVar == f.f269928h) {
            return 2L;
        }
        if (fVar == f.f269927g) {
            return 3L;
        }
        return (fVar == f.f269926f || fVar == f.f269929i) ? 1L : 0L;
    }

    public final void c(kg3.f fVar, long j16) {
        d5 d5Var;
        d5 d5Var2;
        h5 h5Var;
        n5 n5Var;
        String str = null;
        Long lValueOf = (fVar == null || (h5Var = fVar.f289229a) == null || (n5Var = h5Var.f400529d) == null) ? null : Long.valueOf(n5Var.f405388d);
        Long lValueOf2 = (fVar == null || (d5Var2 = fVar.f289230b) == null) ? null : Long.valueOf(d5Var2.f397104g);
        long jA = a(fVar != null ? fVar.f289231c : null);
        if (fVar != null && (d5Var = fVar.f289230b) != null) {
            str = d5Var.f397105h;
        }
        ((t0) t0.f344539d).j(new a(0L, str, jA, lValueOf, lValueOf2, j16), 100L);
    }
}
