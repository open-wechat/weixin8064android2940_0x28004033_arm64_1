package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f154962d;

    public v6(b7 b7Var) {
        this.f154962d = b7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsInfo snsInfoE1;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$2");
        b7 b7Var = this.f154962d;
        if (b7Var.f154313u != null && (snsInfoE1 = l4.ic().e1(b7Var.f154313u.f284561e)) != null) {
            long j16 = snsInfoE1.field_createTime + 1;
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            b7Var.B = j16;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$2");
    }
}
