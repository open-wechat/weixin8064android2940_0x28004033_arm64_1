package com.tencent.mm.modelstat;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum m0 {
    Chat(1),
    TalkChat(2),
    Sns(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f67408d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
    }

    m0(int i16) {
        this.f67408d = 0;
        this.f67408d = i16;
    }

    public static m0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
        m0 m0Var = (m0) Enum.valueOf(m0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
        return m0Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static m0[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
        m0[] m0VarArr = (m0[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.modelstat.SnsStatExtUtil$EScene");
        return m0VarArr;
    }
}
