package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f313639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f313640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f313641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j16, kotlin.jvm.internal.f0 f0Var, int i16) {
        super(1);
        this.f313639d = j16;
        this.f313640e = f0Var;
        this.f313641f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$3");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$3");
        if (System.currentTimeMillis() % 10 == 0) {
            pw3.d0.b("auto_clean_ad_record_info", "" + iIntValue, this.f313640e.f292775d, this.f313641f, String.valueOf(System.currentTimeMillis() - this.f313639d));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$3");
        return f0Var;
    }
}
