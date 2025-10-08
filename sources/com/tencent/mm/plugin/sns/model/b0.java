package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes4.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f154274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f154275e;

    public b0(m0 m0Var, h0 h0Var) {
        this.f154275e = m0Var;
        this.f154274d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$2");
        m0 m0Var = this.f154275e;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("addDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ((CopyOnWriteArraySet) m0Var.f154689j).add(this.f154274d);
        SnsMethodCalculate.markEndTimeMs("addDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$2");
    }
}
