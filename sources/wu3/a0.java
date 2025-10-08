package wu3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes4.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f417345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f417346e;

    public a0(k0 k0Var, View view) {
        this.f417345d = k0Var;
        this.f417346e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsInfo snsInfo;
        au3.n nVar;
        mt3.a1 a1Var;
        ADXml adXml;
        ADXml adXml2;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnOverScrollActionListener$1$onActionUp$1");
        SnsMethodCalculate.markStartTimeMs("access$handleSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0 k0Var = this.f417345d;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("handleSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        m2.j("AdLookbookLogic", "handleSlideJump", null);
        SnsInfo snsInfo2 = k0Var.f417424d;
        m mVar = (snsInfo2 == null || (adXml2 = snsInfo2.getAdXml()) == null) ? null : adXml2.adLookbookInfo;
        if ((mVar != null ? mVar.d() : null) == null || (snsInfo = k0Var.f417424d) == null) {
            m2.e("AdLookbookLogic", "slideActionInfo==null or snsInfo==null", null);
        } else {
            ADXml adXml3 = snsInfo.getAdXml();
            uq3.w wVar = adXml3 != null ? adXml3.adEggAnimationInfo : null;
            View view = this.f417346e;
            if (wVar != null) {
                m2.j("AdLookbookLogic", "slideJump with animation", null);
                vq3.g gVar = new vq3.g();
                gVar.f(k0Var.f417421a);
                gVar.e(k0Var.f417424d);
                gVar.c(mVar != null ? mVar.d() : null);
                SnsInfo snsInfo3 = k0Var.f417424d;
                gVar.a((snsInfo3 == null || (adXml = snsInfo3.getAdXml()) == null) ? null : adXml.adEggAnimationInfo);
                gVar.b(new v(view));
                t tVar = k0Var.f417438r;
                if (tVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                    SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                    a1Var = tVar.f417499b;
                } else {
                    a1Var = null;
                }
                gVar.d(a1Var);
                gVar.g(k0Var.f417423c);
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:1", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 1);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            } else {
                m2.j("AdLookbookLogic", "slideJump normal", null);
                SnsMethodCalculate.markStartTimeMs("doSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
                if (mVar.d() != null && k0Var.f417424d != null && (nVar = k0Var.f417425e) != null) {
                    m2.j("AdLookbookLogic", "doSlideJump", null);
                    SnsMethodCalculate.markStartTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
                    nVar.f9344l = null;
                    SnsMethodCalculate.markEndTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
                    nVar.n(new au3.c(mVar.d(), k0Var.f417424d, 0, null, false, pw3.l0.R(k0Var.f417424d) ? 1 : 2, false, null, 220, null));
                    nVar.k(view);
                }
                SnsMethodCalculate.markEndTimeMs("doSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
                SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
                m2.j("AdLookbookPagAnimLogic", "adIdKeyReport:2", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_DECODE_FIRST_VIDEO_FRAME, 2);
                SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagFileHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markEndTimeMs("access$handleSlideJump", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnOverScrollActionListener$1$onActionUp$1");
    }
}
