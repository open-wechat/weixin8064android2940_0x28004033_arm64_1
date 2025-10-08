package a90;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1692d;

    public a0(p0 p0Var, int i16) {
        this.f1692d = i16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        int i18 = this.f1692d;
        if (i16 == 0 && i17 == 0) {
            Integer numValueOf = Integer.valueOf(i18);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.SecInfoReporterImpl", "cgireport succ, ctx: %d, stack: %s", numValueOf, c4.b(true));
            ql3.f.INSTANCE.idkeyStat(416L, 1L, 1L, false);
            return 0;
        }
        Integer numValueOf2 = Integer.valueOf(i18);
        Integer numValueOf3 = Integer.valueOf(i16);
        Integer numValueOf4 = Integer.valueOf(i17);
        boolean z17 = x8.f182599a;
        m2.s("MicroMsg.SecInfoReporterImpl", "cgireport failed, ctx: %d, err: %d:%d %s, stack: %s", numValueOf2, numValueOf3, numValueOf4, str, c4.b(true));
        ql3.f.INSTANCE.idkeyStat(416L, 2L, 1L, false);
        return 0;
    }
}
