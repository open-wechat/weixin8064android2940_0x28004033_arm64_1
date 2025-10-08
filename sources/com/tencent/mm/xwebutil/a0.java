package com.tencent.mm.xwebutil;

import com.tencent.xweb.n1;

/* loaded from: classes6.dex */
public class a0 extends n1 {
    @Override // com.tencent.xweb.n1
    public void a(int i16, int i17, int i18, int i19, int i26, int i27) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.k(i16, i17, i18, i19, i26, i27, true);
    }

    @Override // com.tencent.xweb.n1
    public void b(long j16, long j17, long j18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j16, j17, j18, true);
    }
}
