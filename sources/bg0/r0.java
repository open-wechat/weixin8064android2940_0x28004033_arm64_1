package bg0;

import wq4.fy5;

/* loaded from: classes9.dex */
public class r0 implements uf0.b {
    public r0(b1 b1Var) {
    }

    @Override // uf0.b
    public Object getData() {
        fy5 fy5Var = new fy5();
        int i16 = fy5Var.f399504h;
        int i17 = fy5Var.f399503g;
        return i16 == 4320 && (i17 & 4096) > 0 ? new int[]{0, 0, 1, 0} : i16 == 720 && (i17 & 4096) > 0 ? new int[]{0, 1, 0, 0} : i16 == 72 && (i17 & 4096) > 0 ? new int[]{1, 0, 0, 0} : new int[]{0, 0, 0, 1};
    }
}
