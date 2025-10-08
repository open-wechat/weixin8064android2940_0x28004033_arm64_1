package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum q1 {
    Sight(1),
    AdUrl(2),
    /* JADX INFO: Fake field, exist only in values array */
    Chat(3),
    /* JADX INFO: Fake field, exist only in values array */
    TalkChat(4),
    /* JADX INFO: Fake field, exist only in values array */
    Fav(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f306800d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
    }

    q1(int i16) {
        this.f306800d = 0;
        this.f306800d = i16;
    }

    public static q1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
        q1 q1Var = (q1) Enum.valueOf(q1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
        return q1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static q1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
        q1[] q1VarArr = (q1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadScene");
        return q1VarArr;
    }
}
