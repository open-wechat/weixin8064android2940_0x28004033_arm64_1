package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.vfs.w6;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import wq4.q07;

/* loaded from: classes8.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final long f83317a = TimeUnit.SECONDS.toMillis(30);

    public static String a() {
        return b() + "WxaAppRecord";
    }

    public static String b() {
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        String strH = rg0.j1.u().h();
        if (!strH.endsWith("/")) {
            strH = strH.concat("/");
        }
        String str = strH + "appbrand/report/";
        w6.v(str);
        return str;
    }

    public static void c(String str, int i16) {
        AppBrandIDKeyBatchReport$IDKeyBatchReportTask appBrandIDKeyBatchReport$IDKeyBatchReportTask = new AppBrandIDKeyBatchReport$IDKeyBatchReportTask();
        appBrandIDKeyBatchReport$IDKeyBatchReportTask.f82691f = 1;
        appBrandIDKeyBatchReport$IDKeyBatchReportTask.f82693h = str;
        appBrandIDKeyBatchReport$IDKeyBatchReportTask.f82694i = i16;
        appBrandIDKeyBatchReport$IDKeyBatchReportTask.d();
    }

    public static void d(q07 q07Var) {
        if (q07Var == null) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            ReentrantReadWriteLock reentrantReadWriteLock = t.f83306a;
            ((rd5.t0) rd5.t0.f344539d).h(new s(q07Var), "MicroMsg.AppBrandIDKeyBatchReport");
            return;
        }
        synchronized (n.f83027a) {
            AppBrandIDKeyBatchReport$IDKeyBatchReportTask appBrandIDKeyBatchReport$IDKeyBatchReportTask = new AppBrandIDKeyBatchReport$IDKeyBatchReportTask();
            appBrandIDKeyBatchReport$IDKeyBatchReportTask.f82695m = q07Var;
            appBrandIDKeyBatchReport$IDKeyBatchReportTask.f82691f = 3;
            appBrandIDKeyBatchReport$IDKeyBatchReportTask.d();
        }
    }
}
