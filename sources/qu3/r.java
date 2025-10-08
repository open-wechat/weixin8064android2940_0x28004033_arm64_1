package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;
import wq4.q84;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f340370a = new r();

    public final Object a(String str, long j16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("downloadImg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("downloadImg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
            return null;
        }
        if (j16 > 0) {
            Object objC = y3.c(j16, new h(str, null), continuation);
            SnsMethodCalculate.markEndTimeMs("downloadImg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
            return objC;
        }
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        j jVar = new j(rVar);
        SnsMethodCalculate.markStartTimeMs("downloadImgForAdLandingPages$default", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        SnsMethodCalculate.markStartTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        bv3.m.d(str, jVar);
        SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages$default", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("downloadImg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        return objI;
    }

    public final void b(String str, boolean z16, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("downloadVideoForAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        if (str == null || wk5.n0.K(str)) {
            m2.e("AdLandingPagesDownloadResourceHelper2", "downloadVideoForAdResource error!, url=" + str, null);
            SnsMethodCalculate.markEndTimeMs("downloadVideoForAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
            return;
        }
        m2.j("AdLandingPagesDownloadResourceHelper2", "downloadVideoForAdResource, url=" + str, null);
        String strC = c();
        String strD = d("advideo", str);
        String str2 = strC + strD;
        if (w6.k(str2)) {
            m2.j("AdLandingPagesDownloadResourceHelper2", "cdn file %s is already exists", str2);
            ((rd5.t0) rd5.t0.f344539d).B(new l(pVar, str2));
            SnsMethodCalculate.markEndTimeMs("downloadVideoForAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
            return;
        }
        w6.v(strC);
        q84 q84VarG = tv0.y.g(strD, 6, str, str, 1, 1, "");
        q84VarG.N = true;
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).B(new m(new p(new WeakReference(pVar), str2), q84VarG, strC, strD));
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new o(q84VarG, strC, strD, pVar, str2));
        }
        SnsMethodCalculate.markEndTimeMs("downloadVideoForAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getAdDownloadResDir", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        String str = vj0.b.D() + "sns_ad_landingpages/";
        SnsMethodCalculate.markEndTimeMs("getAdDownloadResDir", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        return str;
    }

    public final String d(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getFileName", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        char[] cArr = z2.f182641a;
        String str3 = "adId_" + str + '_' + z2.b(str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getFileName", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper");
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r18, android.widget.ImageView r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.r.e(java.lang.String, android.widget.ImageView, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
