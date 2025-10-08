package bu3;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public class k implements fr3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18128b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f18129c;

    public k(l lVar, long j16, Context context) {
        this.f18129c = lVar;
        this.f18127a = j16;
        this.f18128b = context;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick$1");
        m2.j("SnsAd.AdFinderLiveRoomClick.AdFinderLiveClick", "showLivingRoom, snsId=" + str + ", errCode=" + i17 + ", actionType=" + i16 + ", adFinderLivingProductId=" + this.f18127a, null);
        if (i17 != 0) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            Context context = this.f18128b;
            this.f18129c.getClass();
            SnsMethodCalculate.markStartTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            try {
                u7.g(context, "\u8fdb\u5165\u76f4\u64ad\u95f4\u5931\u8d25");
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick");
            g0.INSTANCE.y(1837, 5);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderLiveRoomClick$1");
    }
}
