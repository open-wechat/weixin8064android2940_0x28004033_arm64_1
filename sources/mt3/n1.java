package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum n1 {
    PlayIcon(1),
    EnterFullScreen(2),
    EnterCompleteVideo(3),
    DetailInVideo(4),
    LeavelFullScreen(5),
    LeaveCompleteVideo(6),
    /* JADX INFO: Fake field, exist only in values array */
    SightLoaded(7),
    DetailTimeline(8);


    /* renamed from: d, reason: collision with root package name */
    public final int f306760d;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
    }

    n1(int i16) {
        this.f306760d = 0;
        this.f306760d = i16;
    }

    public static n1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        n1 n1Var = (n1) Enum.valueOf(n1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        return n1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static n1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        n1[] n1VarArr = (n1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        return n1VarArr;
    }
}
