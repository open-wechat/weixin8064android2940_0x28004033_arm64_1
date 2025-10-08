package qu3;

import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public abstract class l0 {
    public static boolean a(SnsInfo snsInfo) {
        uq3.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        if (snsInfo == null) {
            m2.s("SnsAd.OnlinePlayerSwitchHelper", "enableOnlineVideoPreload: the snsInfo is null!!", null);
            SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            return false;
        }
        if (!snsInfo.isAd()) {
            m2.s("SnsAd.OnlinePlayerSwitchHelper", "enableOnlineVideoPreload: the snsInfo is not ad!!", null);
            SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            return false;
        }
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfo)) {
            m2.j("SnsAd.OnlinePlayerSwitchHelper", "enableOnlineVideoPreload: the snsInfo is ad living stream", null);
            SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            return false;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        ADXml adXml = snsInfo.getAdXml();
        boolean zB = b(timeLine, adXml);
        if (zB) {
            try {
                mt3.q qVarA = mt3.q.a(snsInfo);
                if (adXml.isSlideFullCard() && (x0Var = adXml.adSliderFullCardInfo) != null) {
                    List<uq3.u0> list = x0Var.resInfoList;
                    if (!bv3.b0.b(list)) {
                        for (uq3.u0 u0Var : list) {
                            if (u0Var != null && u0Var.a()) {
                                m2.j("SnsAd.OnlinePlayerSwitchHelper", "AdH265Helper, the isSlideFullCard ad exists video item, start H.265", null);
                                nr3.e0.c(qVarA, u0Var.f375038e, timeLine.Id);
                            }
                        }
                    }
                } else if (adXml.isLookbookCardAd()) {
                    wu3.m.a(qVarA, adXml.adLookbookInfo, timeLine.Id);
                } else {
                    r50 r50Var = timeLine.ContentObj;
                    if (r50Var != null && r50Var.f408750h.size() >= 1) {
                        q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(0);
                        m2.j("SnsAd.OnlinePlayerSwitchHelper", "AdH265Helper, enableAdOnlineVideoPreload, snsId=" + timeLine.Id, null);
                        nr3.e0.c(qVarA, q84Var, timeLine.Id);
                    }
                }
            } catch (Throwable th6) {
                m2.e("SnsAd.OnlinePlayerSwitchHelper", "AdH265Helper, enableAdOnlineVideoPreload exp=" + th6.toString(), null);
            }
            if (snsInfo.isAdForbidAutoPlay()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "forbidAutoPlay, disable AdOnlineVideoPreload", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        return zB;
    }

    public static boolean b(TimeLineObject timeLineObject, ADXml aDXml) {
        boolean z16;
        uq3.x0 x0Var;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        SnsMethodCalculate.markStartTimeMs("isVideoSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        if (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) {
            SnsMethodCalculate.markEndTimeMs("isVideoSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            z16 = false;
        } else {
            z16 = r50Var.f408747e == 15;
            SnsMethodCalculate.markEndTimeMs("isVideoSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        }
        if (aDXml != null && aDXml.isFullCardAd()) {
            if (aDXml.isLongPressGestureAd()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "fullcard useOnlineVideoView preload false, longpressgesture offline", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return false;
            }
            if (aDXml.isAdBreakFrameVideo() || aDXml.isAdIpInteractVideo() || aDXml.isAdSolidBreakFrameVideo()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "fullcard adBreakFrameVideo is offline", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return false;
            }
            int i16 = rq3.v.f348647a;
            if (i16 == 1) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "fullcard useOnlineVideoView preload false, force offline", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return false;
            }
            if (i16 == 2) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "fullcard useOnlineVideoView preload true,  force online", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
        }
        if (!d() && aDXml != null && aDXml.isSlideFullCard() && (x0Var = aDXml.adSliderFullCardInfo) != null) {
            List<uq3.u0> list = x0Var.resInfoList;
            if (!bv3.b0.b(list)) {
                for (uq3.u0 u0Var : list) {
                    if (u0Var != null && u0Var.a()) {
                        m2.j("SnsAd.OnlinePlayerSwitchHelper", "slideFullCard ad exists video item, so preload is enable!", null);
                        SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                        return true;
                    }
                }
            }
        }
        if (aDXml != null && aDXml.isLookbookCardAd()) {
            wu3.m mVar = aDXml.adLookbookInfo;
            mVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getHasVideoItem", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
            boolean z17 = mVar.f417453c;
            SnsMethodCalculate.markEndTimeMs("getHasVideoItem", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
            if (z17) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "lookbook ad has video item, preload enable", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
        }
        if (z16 && aDXml != null && (aDXml.isNormalAd() || aDXml.isCardAd())) {
            m2.j("SnsAd.OnlinePlayerSwitchHelper", "normal video ad or card video ad, so preload is enable!", null);
            SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            return true;
        }
        if (z16 && c(aDXml)) {
            SnsMethodCalculate.markStartTimeMs("useOnlineVideoInNormalTimeline", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoInNormalTimeline", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            if (aDXml.isNormalAd()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "the normal video preload is disable, because the online normal video preload is enable!", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
            SnsMethodCalculate.markStartTimeMs("useOnlineVideoInBaseCardTimeline", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            SnsMethodCalculate.markEndTimeMs("useOnlineVideoInBaseCardTimeline", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            if (aDXml.isCardAd()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "the base card ad video preload is disable, because the online base card prload is enable!", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
            SnsMethodCalculate.markStartTimeMs("isExptUseOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            SnsMethodCalculate.markEndTimeMs("isExptUseOnlineVideoView", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
            if (aDXml.isFullCardAd() && !aDXml.isLongPressGestureAd() && !aDXml.isAdBreakFrameVideo() && !aDXml.isAdIpInteractVideo() && !aDXml.isAdSolidBreakFrameVideo()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "fullcard useOnlineVideoView preload true", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
            if (aDXml.isCombinedGridAD()) {
                m2.j("SnsAd.OnlinePlayerSwitchHelper", "combinedGridAD useOnlineVideoView preload true", null);
                SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
                return true;
            }
            m2.j("SnsAd.OnlinePlayerSwitchHelper", "the ad video preload is not disable!", null);
        }
        SnsMethodCalculate.markEndTimeMs("enableAdOnlineVideoPreload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        return false;
    }

    public static boolean c(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("enableOnlineVideoFeatureInAdXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("enableOnlineVideoFeatureInAdXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
            return false;
        }
        boolean z16 = aDXml.videoPlayInStreamingMode > 0;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1579, 20);
            if (aDXml.isCardAd()) {
                g0Var.y(1579, 22);
            }
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.y(1579, 19);
            if (aDXml.isCardAd()) {
                g0Var2.y(1579, 21);
            }
        }
        SnsMethodCalculate.markEndTimeMs("enableOnlineVideoFeatureInAdXml", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        return z16;
    }

    public static boolean d() {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("useOfflineVideoAdSlideFullCard", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        try {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_timeline_slide_full_card_video_online, 0);
        } catch (Throwable unused) {
            iSa = 0;
        }
        boolean z16 = iSa > 0;
        SnsMethodCalculate.markEndTimeMs("useOfflineVideoAdSlideFullCard", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlinePlayerSwitchHelper");
        return z16;
    }
}
