package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum r1 {
    Samll(1),
    Full(2),
    /* JADX INFO: Fake field, exist only in values array */
    Complete(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f306812d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
    }

    r1(int i16) {
        this.f306812d = 0;
        this.f306812d = i16;
    }

    public static r1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
        r1 r1Var = (r1) Enum.valueOf(r1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
        return r1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static r1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
        r1[] r1VarArr = (r1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
        return r1VarArr;
    }
}
