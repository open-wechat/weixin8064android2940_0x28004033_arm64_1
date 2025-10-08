package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f340399d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f340400e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f340401f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f340402g;

    static {
        y yVar = new y("RESULT_STATE_DOWNLOADING", 0);
        f340399d = yVar;
        y yVar2 = new y("RESULT_STATE_ERROR", 1);
        f340400e = yVar2;
        y yVar3 = new y("RESULT_STATE_COMPLETE", 2);
        f340401f = yVar3;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        y[] yVarArr = {yVar, yVar2, yVar3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        f340402g = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        y yVar = (y) Enum.valueOf(y.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        return yVar;
    }

    public static y[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        y[] yVarArr = (y[]) f340402g.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$ResultState");
        return yVarArr;
    }
}
