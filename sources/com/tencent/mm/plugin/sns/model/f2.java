package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public abstract class f2 {

    /* renamed from: a */
    public boolean f154398a = false;

    /* renamed from: b */
    public final com.tencent.mm.sdk.platformtools.q3 f154399b = l4.sd();

    public abstract Object a(Object... objArr);

    public abstract ExecutorService b();

    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
    }

    public boolean d(Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        if (this.f154398a) {
            nh5.a.g("MicroMsg.MMAsyncTask Should construct a new Task", false);
        }
        this.f154398a = true;
        SnsMethodCalculate.markStartTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        SnsMethodCalculate.markEndTimeMs("onPreExecute", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        ExecutorService executorServiceB = b();
        if (executorServiceB == null) {
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
            return false;
        }
        executorServiceB.execute(new e2(this, objArr));
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        return true;
    }
}
