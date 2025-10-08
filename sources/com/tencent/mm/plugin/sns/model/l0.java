package com.tencent.mm.plugin.sns.model;

import android.os.MessageQueue;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class l0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f154617d;

    public l0(m0 m0Var) {
        this.f154617d = m0Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        SnsMethodCalculate.markStartTimeMs("queueIdle", "com.tencent.mm.plugin.sns.model.DownloadManager$mmIdleHandler");
        long jI1 = x8.i1();
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0 m0Var = this.f154617d;
        m0Var.f154681b = jI1;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean zA = m0.a(m0Var);
        SnsMethodCalculate.markEndTimeMs("queueIdle", "com.tencent.mm.plugin.sns.model.DownloadManager$mmIdleHandler");
        return zA;
    }
}
