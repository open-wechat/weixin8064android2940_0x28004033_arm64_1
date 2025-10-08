package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l0 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f156314d;

    static {
        ht4.e0 e0Var = k0.D;
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        SnsMethodCalculate.markEndTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        ht4.e0 e0Var2 = k0.D;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo$Companion");
        String createSQLs = ht4.l0.getCreateSQLs(e0Var2, "AdDynamicCanvasInfo");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f156314d = new String[]{createSQLs};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l0(ht4.i0 i0Var) {
        ht4.e0 e0Var = k0.D;
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        SnsMethodCalculate.markEndTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        ht4.e0 e0Var2 = k0.D;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo$Companion");
        super(i0Var, e0Var2, "AdDynamicCanvasInfo", null);
    }
}
