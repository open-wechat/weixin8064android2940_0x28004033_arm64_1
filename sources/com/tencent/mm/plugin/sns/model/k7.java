package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class k7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f154605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f154606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n7 f154607f;

    public k7(n7 n7Var, i8 i8Var, boolean z16) {
        this.f154607f = n7Var;
        this.f154605d = i8Var;
        this.f154606e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f154605d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$7");
        try {
            SnsInfo snsInfoJ1 = l4.ic().J1(pw3.l0.j(i8Var.f154547f, i8Var.f154545d.f408099d + "_"));
            i8Var.f154542a = snsInfoJ1 != null ? snsInfoJ1.getUserName() : "";
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoService", e16.toString(), null);
        }
        boolean z16 = this.f154606e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "offer [%b] video task[%s] to queue ", Boolean.valueOf(z16), i8Var);
        n7 n7Var = this.f154607f;
        if (z16) {
            n7.c(n7Var).offerFirst(i8Var);
        } else {
            n7.c(n7Var).offerLast(i8Var);
        }
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        Map map = n7Var.f154760c;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        ((ConcurrentHashMap) map).put(i8Var.f154543b, i8Var);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$7");
    }
}
