package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f154323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f154324e;

    public c0(m0 m0Var, h0 h0Var) {
        this.f154324e = m0Var;
        this.f154323d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$3");
        m0 m0Var = this.f154324e;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("removeDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ((CopyOnWriteArraySet) m0Var.f154689j).remove(this.f154323d);
        SnsMethodCalculate.markEndTimeMs("removeDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$3");
    }
}
