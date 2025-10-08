package bi1;

import b94.a5;
import b94.h3;
import b94.i3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.qc0;
import urgen.ur_0025.UR_E533;
import vj.i9;

/* loaded from: classes9.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public static final p0 f16278d = new p0();

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrUR_937E;
        try {
            ((k8) ((i9) bv4.n0.c(i9.class))).getClass();
            int i16 = i3.f13466d;
            h3 h3Var = (h3) UR_E533.UR_1332();
            qc0 qc0Var = (h3Var == null || (bArrUR_937E = UR_E533.UR_937E(((i3) h3Var).getCppPointer())) == null) ? null : (qc0) a5.b(bArrUR_937E, new qc0());
            r0 r0Var = r0.f16282a;
            ah0.v.V(new q0(qc0Var));
        } catch (Exception e16) {
            m2.s("MicroMsg.AudioPanelTaskBarController", "parse ting item error, e:" + e16.getLocalizedMessage(), null);
        }
    }
}
