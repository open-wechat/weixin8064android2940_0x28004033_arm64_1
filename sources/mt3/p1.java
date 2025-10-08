package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum p1 {
    Fav(1),
    Chat(2),
    Chatroom(3),
    Sns(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f306788d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
    }

    p1(int i16) {
        this.f306788d = 0;
        this.f306788d = i16;
    }

    public static p1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
        p1 p1Var = (p1) Enum.valueOf(p1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
        return p1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static p1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
        p1[] p1VarArr = (p1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadAction");
        return p1VarArr;
    }
}
