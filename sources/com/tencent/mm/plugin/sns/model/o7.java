package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class o7 extends com.tencent.mm.pluginsdk.model.x2 {

    /* renamed from: c, reason: collision with root package name */
    public String f154804c = "";

    @Override // com.tencent.mm.pluginsdk.model.x2
    public Object a(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        return bool;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        ExecutorService executorServiceKa = l4.Ka();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        return executorServiceKa;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        ((Boolean) obj).booleanValue();
        m0 m0VarZb = l4.Zb();
        String str = this.f154804c;
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0VarZb.D(str, -1, true);
        SnsMethodCalculate.markEndTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void d(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markStartTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        pw3.s0 s0Var = ((pw3.s0[]) objArr)[0];
        SnsMethodCalculate.markEndTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markEndTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void e(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markStartTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markEndTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
        SnsMethodCalculate.markEndTimeMs("onProgressUpdate", "com.tencent.mm.plugin.sns.model.SnsWriteFileTask");
    }
}
