package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class s7 implements com.tencent.mm.ui.tools.o0 {
    public s7(o7 o7Var) {
    }

    @Override // com.tencent.mm.ui.tools.o0
    public String a(String str) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.PicWidget$4");
        String str2 = com.tencent.mm.plugin.sns.model.l4.ma() + rj.k.g((str + System.currentTimeMillis()).getBytes());
        SnsMethodCalculate.markEndTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.PicWidget$4");
        return str2;
    }
}
