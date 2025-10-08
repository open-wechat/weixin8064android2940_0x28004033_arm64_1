package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f156408d;

    public u1(String... paths) {
        kotlin.jvm.internal.o.g(paths, "paths");
        this.f156408d = paths;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$SnsCoverClearTask");
        for (String str : this.f156408d) {
            t1 t1Var = v1.f156413g;
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "delete path:" + str + " size:" + w6.l(str), null);
            w6.h(str);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$SnsCoverClearTask");
    }
}
