package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class vt implements com.tencent.mm.ui.tools.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160873a;

    public vt(SnsUIAction snsUIAction) {
        this.f160873a = snsUIAction;
    }

    @Override // com.tencent.mm.ui.tools.o0
    public String a(String str) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.SnsUIAction$8");
        String str2 = com.tencent.mm.plugin.sns.model.l4.ma() + rj.k.g((this.f160873a.f157764n + System.currentTimeMillis()).getBytes());
        SnsMethodCalculate.markEndTimeMs("genOutputPath", "com.tencent.mm.plugin.sns.ui.SnsUIAction$8");
        return str2;
    }
}
