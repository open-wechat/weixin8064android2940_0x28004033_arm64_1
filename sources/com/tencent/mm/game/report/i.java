package com.tencent.mm.game.report;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i implements h3 {
    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.ReportService", "tryDoScene, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        k.f64205b = false;
        k.b();
        return 0;
    }
}
