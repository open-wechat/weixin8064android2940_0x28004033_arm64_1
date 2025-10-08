package tb4;

/* loaded from: classes13.dex */
public interface b0 extends z {
    static /* synthetic */ void v(b0 b0Var, com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onUpdate");
        }
        if ((i16 & 2) != 0) {
            j16 = -1;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        b0Var.d(h1Var, j16, z16);
    }

    void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16);
}
