package fu3;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public class b implements fr3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f233655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f233656b;

    public b(c cVar, Context context) {
        this.f233656b = cVar;
        this.f233655a = context;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick$1");
        m2.j("SnsAd.FinderLiveClick.AdFinderLiveClick", "showLivingRoom, the FinderLiveClick is called, snsId " + str + ", errorCode=" + i17 + ", actType=" + i16, null);
        if (i17 != 0) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            Context context = this.f233655a;
            this.f233656b.getClass();
            SnsMethodCalculate.markStartTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            try {
                u7.g(context, "\u8fdb\u5165\u76f4\u64ad\u95f4\u5931\u8d25");
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("showErrorToast", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick");
            g0.INSTANCE.y(1837, 5);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdMaterialFinderLiveClick$1");
    }
}
