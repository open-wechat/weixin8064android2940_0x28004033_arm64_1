package bi1;

import b94.h3;
import b94.i3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import urgen.ur_0025.UR_E533;
import vj.i9;

/* loaded from: classes9.dex */
public final class n0 implements Runnable {

    /* renamed from: d */
    public static final n0 f16272d = new n0();

    @Override // java.lang.Runnable
    public final void run() {
        ((k8) ((i9) bv4.n0.c(i9.class))).getClass();
        int i16 = i3.f13466d;
        h3 h3Var = (h3) UR_E533.UR_1332();
        if (h3Var == null) {
            m2.s("MicroMsg.AudioPanelTaskBarController", "register RedDotService  Listener fail", null);
        } else {
            UR_E533.UR_ABD8(((i3) h3Var).getCppPointer(), (g0) ((oh5.n) r0.f16292k).getValue());
        }
    }
}
