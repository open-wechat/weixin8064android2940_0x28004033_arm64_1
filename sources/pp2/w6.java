package pp2;

/* loaded from: classes9.dex */
public interface w6 {
    static /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra a(w6 w6Var, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRightRedDot");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        return ((m42.c0) w6Var).l(z16, z17);
    }
}
