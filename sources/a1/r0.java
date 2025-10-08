package a1;

/* loaded from: classes12.dex */
public abstract class r0 {
    public static /* synthetic */ void a(u0 u0Var, Object obj, Object obj2, di5.q qVar, int i16, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i16 & 1) != 0) {
            obj = null;
        }
        if ((i16 & 2) != 0) {
            obj2 = null;
        }
        ((y0) u0Var).a(obj, obj2, qVar);
    }

    public static /* synthetic */ void b(u0 u0Var, int i16, di5.l lVar, di5.l lVar2, di5.r rVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i17 & 2) != 0) {
            lVar = null;
        }
        if ((i17 & 4) != 0) {
            lVar2 = s0.f314d;
        }
        ((y0) u0Var).b(i16, lVar, lVar2, rVar);
    }
}
