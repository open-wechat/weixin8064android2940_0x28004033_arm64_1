package a90;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class b0 implements h3 {
    public b0(p0 p0Var) {
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.SecInfoReporterImpl", "cgireport succ, stack: %s", c4.b(true));
            ql3.f.INSTANCE.idkeyStat(416L, 4L, 1L, false);
            return 0;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        boolean z17 = x8.f182599a;
        m2.s("MicroMsg.SecInfoReporterImpl", "cgireport failed, err: %d:%d %s, stack: %s", numValueOf, numValueOf2, str, c4.b(true));
        ql3.f.INSTANCE.idkeyStat(416L, 5L, 1L, false);
        return 0;
    }
}
