package tu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f367055d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f367056e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f367057f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f367058g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f367059h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l[] f367060i;

    static {
        l lVar = new l("Playing", 0);
        f367055d = lVar;
        l lVar2 = new l("Loading", 1);
        f367056e = lVar2;
        l lVar3 = new l("Error", 2);
        f367057f = lVar3;
        l lVar4 = new l("Pause", 3);
        f367058g = lVar4;
        l lVar5 = new l("PauseAndErrorTv", 4);
        f367059h = lVar5;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        f367060i = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        l lVar = (l) Enum.valueOf(l.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        return lVar;
    }

    public static l[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        l[] lVarArr = (l[]) f367060i.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic$PlayModel");
        return lVarArr;
    }
}
