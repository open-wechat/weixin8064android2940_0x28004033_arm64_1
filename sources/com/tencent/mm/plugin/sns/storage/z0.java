package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f156451d = new z0();

    public z0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2");
        a1 a1Var = a1.f156194a;
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        q3 q3Var = new q3("FinderSnsLiveStatusSyncSaver", y0.f156443d);
        q3Var.setLogging(false);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver$handler$2");
        return q3Var;
    }
}
