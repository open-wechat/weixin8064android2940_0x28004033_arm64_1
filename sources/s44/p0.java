package s44;

/* loaded from: classes10.dex */
public interface p0 extends s0 {
    static /* synthetic */ void g3(p0 p0Var, String str, b64.f fVar, e64.u0 u0Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i16 & 4) != 0) {
            u0Var = new e64.u0();
        }
        p0Var.j(str, fVar, u0Var);
    }

    void j(String str, b64.f fVar, e64.u0 u0Var);
}
