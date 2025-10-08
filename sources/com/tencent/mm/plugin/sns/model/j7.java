package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class j7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f154570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n7 f154571f;

    public j7(n7 n7Var, String str, Object[] objArr) {
        this.f154571f = n7Var;
        this.f154569d = str;
        this.f154570e = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$6");
        aw0.m2.ga().f(this.f154569d, this.f154570e);
        if (this.f154571f.f154758a != null && x8.D0(this.f154571f.f154758a.f154543b, this.f154569d)) {
            n7 n7Var = this.f154571f;
            n7Var.getClass();
            SnsMethodCalculate.markStartTimeMs("downloadVideoFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            bo.e.b("SnsVideoService", new m7(n7Var));
            SnsMethodCalculate.markEndTimeMs("downloadVideoFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        }
        n7 n7Var2 = this.f154571f;
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        Map map = n7Var2.f154760c;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7.c(this.f154571f).remove((i8) ((ConcurrentHashMap) map).get(this.f154569d));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$6");
    }
}
