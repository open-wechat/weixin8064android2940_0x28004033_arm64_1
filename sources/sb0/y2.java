package sb0;

import com.tencent.mm.modelbase.h3;

/* loaded from: classes.dex */
public class y2 implements h3 {
    public y2(a3 a3Var) {
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return 0;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(457L, 1L, 1L, false);
        return 0;
    }
}
