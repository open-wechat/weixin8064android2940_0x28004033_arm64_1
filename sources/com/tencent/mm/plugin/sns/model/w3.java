package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.e74;
import wq4.t84;

/* loaded from: classes4.dex */
public class w3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e74 f154983d;

    /* renamed from: e */
    public final /* synthetic */ z3 f154984e;

    public w3(z3 z3Var, e74 e74Var) {
        this.f154984e = z3Var;
        this.f154983d = e74Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z3 z3Var = this.f154984e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SightCdnUpload$3");
        e74 e74Var = this.f154983d;
        int i16 = e74Var.f397993f + 1;
        e74Var.f397993f = i16;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "add try count %d", Integer.valueOf(i16));
            t84 t84Var = (t84) new t84().parseFrom(z3.b(z3Var).h());
            t84Var.B = e74Var;
            z3.b(z3Var).m(t84Var.toByteArray());
            l4.mc().X3(z3.b(z3Var).c(), z3.b(z3Var));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "parseFrom MediaUploadInfo error in checkUploadaddCount %s", e16.getMessage());
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SightCdnUpload$3");
    }
}
