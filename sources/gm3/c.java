package gm3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import jk.g;
import jt.s0;
import kotlin.jvm.internal.o;
import nt0.w1;
import tl3.f0;
import tl3.i;
import tl3.i0;
import tl3.u;

/* loaded from: classes9.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(u helper) {
        super(helper);
        o.g(helper, "helper");
        this.f254577b = i.MULTITALK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gm3.a
    public boolean a(String str, int i16, boolean z16, long j16, Boolean bool) throws IllegalAccessException, IllegalArgumentException {
        boolean zC;
        boolean zI;
        int i17;
        boolean z17;
        if (h.c(29)) {
            zC = ho.b.f(i0.h(""));
            zI = ho.b.g(i0.h(""));
        } else {
            zC = ho.b.c();
            zI = ho.b.i();
        }
        if (z16) {
            zC = true;
        }
        int i18 = 0;
        if (!zC && !zI) {
            return false;
        }
        String strS = w1.s();
        u uVar = this.f254576a;
        uVar.Ia(strS, z16, 0L);
        if (zC) {
            boolean zBa = ((g) ((s0) n0.c(s0.class))).Ba();
            boolean zIa = ((g) ((s0) n0.c(s0.class))).Ia();
            m2.j("MicroMsg.MultitalkSceneSetting", "isBluetoothOn: %b, isHeadsetPlugged: %b", Boolean.valueOf(zBa), Boolean.valueOf(zIa));
            if (f0.f365501a.k()) {
                if (!zBa && !z16 && !zIa) {
                    i17 = 1;
                    i18 = 2;
                    z17 = i17;
                }
            } else if (z16) {
                z17 = (zBa || zIa) ? 0 : 1;
            } else {
                if (!zBa && !zIa) {
                    i18 = 1;
                }
                i17 = i18;
                i18 = 2;
                z17 = i17;
            }
            uVar.ya(cm3.d.f25265d, i18, true);
            uVar.Ia(w1.s(), z16, 0L);
            if (zI && !z16 && !zIa && !zBa) {
                uVar.Ca(true);
            }
            uVar.Ba(z17);
        } else {
            String strS2 = w1.s();
            o.f(strS2, "getUsernameFromUserInfo(...)");
            uVar.Fa(strS2, false);
        }
        return true;
    }
}
