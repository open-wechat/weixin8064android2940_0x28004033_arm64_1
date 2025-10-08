package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f159022d;

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f159023e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h0[] f159024f;

    static {
        h0 h0Var = new h0("MAIN_NORMAL_MODE", 0, 1);
        f159022d = h0Var;
        h0 h0Var2 = new h0("MAIN_UNREAD_MODE", 1, 2);
        f159023e = h0Var2;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        h0[] h0VarArr = {h0Var, h0Var2};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        f159024f = h0VarArr;
        wh5.b.a(h0VarArr);
    }

    public h0(String str, int i16, int i17) {
    }

    public static h0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        h0 h0Var = (h0) Enum.valueOf(h0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        return h0Var;
    }

    public static h0[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        h0[] h0VarArr = (h0[]) f159024f.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$Companion$SnsTimelineMode");
        return h0VarArr;
    }
}
