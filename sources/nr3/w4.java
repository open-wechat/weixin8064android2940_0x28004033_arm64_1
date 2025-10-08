package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import pp2.r8;

/* loaded from: classes4.dex */
public class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f313907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f313908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f313909f;

    public w4(String str, long j16, FinderObject finderObject) {
        this.f313907d = str;
        this.f313908e = j16;
        this.f313909f = finderObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f313908e;
        String str = this.f313907d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$2");
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("ad_finder_feeds_preload_id_app_related", 0).edit().putLong(str, j16).commit();
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "reqFinderFeedsObjectIds received, encryptedObjectId is " + str + ", objectId is " + j16, null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f313909f);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            r8 r8Var = c5.f313584c;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            ((com.tencent.mm.plugin.finder.service.c2) r8Var).a(42, arrayList, 0);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$2");
    }
}
