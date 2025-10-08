package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes4.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f417506a = new t0();

    /* renamed from: b, reason: collision with root package name */
    public static int f417507b;

    public final String a(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            return "";
        }
        String strB = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.b(rVar.pagUrl, rVar.f375013a);
        SnsMethodCalculate.markEndTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
        return strB;
    }

    public final void b(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            return;
        }
        String str = rVar.pagUrl;
        if (str == null || str.length() == 0) {
            m2.j("AdLookbookPagAnimLogic", "downloadPagFile, url is empty", null);
            SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            return;
        }
        m2.j("AdLookbookPagAnimLogic", "downloadPagFile, url=" + rVar.pagUrl, null);
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.a(rVar.pagUrl);
        SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
    }

    public final void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
        m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:" + i16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, i16);
        SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
    }
}
