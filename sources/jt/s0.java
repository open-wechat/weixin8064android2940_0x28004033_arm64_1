package jt;

/* loaded from: classes10.dex */
public interface s0 extends bv4.m {
    static void kg(s0 s0Var, int i16, di5.a aVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAudioMode");
        }
        if ((i17 & 2) != 0) {
            aVar = null;
        }
        jk.g gVar = (jk.g) s0Var;
        gVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new jk.e(i16, gVar, aVar), "requestAudioMode");
    }
}
