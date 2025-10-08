package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class a1 {

    /* renamed from: a */
    public static final a1 f156194a = new a1();

    /* renamed from: b */
    public static final oh5.g f156195b = oh5.h.a(z0.f156451d);

    public final q3 a() {
        SnsMethodCalculate.markStartTimeMs("getHandler", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        q3 q3Var = (q3) ((oh5.n) f156195b).getValue();
        SnsMethodCalculate.markEndTimeMs("getHandler", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        return q3Var;
    }
}
