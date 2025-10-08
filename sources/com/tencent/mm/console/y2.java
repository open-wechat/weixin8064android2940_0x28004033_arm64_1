package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.repairer.config.matrix.RepairerConfigProcLife;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class y2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        int intExtra = intent.getIntExtra("minute", -1);
        if (intExtra != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "#MATRIX_PROC_RECYCLE_BG, minute=" + intExtra, null);
            if (new RepairerConfigProcLife().n().contains(String.valueOf(intExtra))) {
                v55.c1.f378898a.o("RepairerConfig_Matrix_Proc_Recycle_Bg_Int_Int", Integer.valueOf(intExtra));
            }
        }
    }
}
