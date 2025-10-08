package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum o1 {
    Sight(1),
    AdUrl(2),
    Chat(3),
    TalkChat(4),
    Fav(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f306781d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
    }

    o1(int i16) {
        this.f306781d = 0;
        this.f306781d = i16;
    }

    public static o1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
        o1 o1Var = (o1) Enum.valueOf(o1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
        return o1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static o1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
        o1[] o1VarArr = (o1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionScene");
        return o1VarArr;
    }
}
