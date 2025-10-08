package al5;

/* loaded from: classes12.dex */
public abstract class g0 {
    public static /* synthetic */ kotlinx.coroutines.flow.j a(h0 h0Var, th5.l lVar, int i16, zk5.u uVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
        }
        if ((i17 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i17 & 2) != 0) {
            i16 = -3;
        }
        if ((i17 & 4) != 0) {
            uVar = zk5.u.SUSPEND;
        }
        return h0Var.b(lVar, i16, uVar);
    }
}
