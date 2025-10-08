package nr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f313954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f313955e;

    public z4(SnsInfo snsInfo, int i16) {
        this.f313954d = snsInfo;
        this.f313955e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f313955e;
        SnsInfo snsInfo = this.f313954d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$5");
        try {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            c5.c(context, snsInfo.getAdXml(), snsInfo, i16);
            c5.d(context, snsInfo.getAdInfo(i16), snsInfo, i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$5");
    }
}
