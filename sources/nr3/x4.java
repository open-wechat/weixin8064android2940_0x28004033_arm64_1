package nr3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f313918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f313919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ADInfo f313920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ADXml f313921g;

    public x4(SnsInfo snsInfo, int i16, ADInfo aDInfo, ADXml aDXml) {
        this.f313918d = snsInfo;
        this.f313919e = i16;
        this.f313920f = aDInfo;
        this.f313921g = aDXml;
    }

    @Override // java.lang.Runnable
    public void run() {
        ADInfo aDInfo = this.f313920f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$3");
        try {
            String strT0 = pw3.x0.t0(this.f313918d.field_snsId);
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "reqFinderFeedsObjectId, source=" + this.f313919e + ", snsId=" + strT0, null);
            String strL = u4.l(aDInfo.uxInfo, strT0, 3);
            c5.a(this.f313921g, strL);
            c5.b(aDInfo, strL);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "reqFinderFeedsObjectId, exp=" + th6.toString(), null);
            pw3.p.c("reqFinderFeedsObjectId", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$3");
    }
}
