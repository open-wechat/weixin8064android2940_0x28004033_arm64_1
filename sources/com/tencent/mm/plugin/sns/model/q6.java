package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q6 {

    /* renamed from: a, reason: collision with root package name */
    public String f154853a;

    /* renamed from: b, reason: collision with root package name */
    public String f154854b;

    /* renamed from: c, reason: collision with root package name */
    public String f154855c;

    /* renamed from: d, reason: collision with root package name */
    public int f154856d;

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.model.SnsTranslateManager$SnsTranslateInfo");
        if (!(obj instanceof q6)) {
            boolean zEquals = super.equals(obj);
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.SnsTranslateManager$SnsTranslateInfo");
            return zEquals;
        }
        q6 q6Var = (q6) obj;
        if (this.f154853a.equals(q6Var.f154853a) && this.f154856d == q6Var.f154856d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.SnsTranslateManager$SnsTranslateInfo");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.SnsTranslateManager$SnsTranslateInfo");
        return false;
    }
}
