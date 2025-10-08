package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f154397e;

    public f0(m0 m0Var, String str) {
        this.f154397e = m0Var;
        this.f154396d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$6");
        m0 m0Var = this.f154397e;
        String str = this.f154396d;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onDownLoadFinish", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "onDownLoadFinish by scene %s", str);
        i4 i4VarHb = l4.Hb();
        synchronized (i4VarHb) {
            SnsMethodCalculate.markStartTimeMs("removeDownLoadingS", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            ((HashMap) i4VarHb.f154534e).remove(str);
            SnsMethodCalculate.markEndTimeMs("removeDownLoadingS", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        }
        m0Var.t(str, true);
        m0Var.B();
        SnsMethodCalculate.markEndTimeMs("onDownLoadFinish", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0 m0Var2 = this.f154397e;
        String str2 = this.f154396d;
        m0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0Var2.D(str2, -1, true);
        SnsMethodCalculate.markEndTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$6");
    }
}
