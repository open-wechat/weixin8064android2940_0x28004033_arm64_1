package bk1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.m1;
import cv.w0;
import java.io.IOException;
import java.util.Iterator;
import nt0.v0;
import nt0.x0;
import wq4.al;
import wq4.b35;
import wq4.bj;
import wq4.c35;
import wq4.cl;
import wq4.cv2;
import wq4.dk;
import wq4.fa5;
import wq4.l50;
import wq4.lq0;
import wq4.mk;
import wq4.nl;
import wq4.o8;
import wq4.pf1;
import wq4.tj;
import wq4.u86;
import wq4.uj;
import wq4.wa;
import wq4.y85;
import wq4.yj6;

/* loaded from: classes12.dex */
public final class b implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f16590d = new b();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        v0 v0Var;
        cl clVar;
        m2.j("MicroMsg.BizStrategyManager", "doBizStrategy callback %d/%d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        e eVar = e.f16607a;
        eVar.a().putLong("biz_time_line_strategy_last_time", System.currentTimeMillis());
        if (i16 != 0 || i17 != 0) {
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizStrategyResp");
        cl clVar2 = (cl) fVar;
        al alVar = clVar2.f396513f;
        if (alVar != null) {
            m2.j("MicroMsg.BizStrategyManager", "updateBizStrategyControlInfo RefreshInterval = %d", Integer.valueOf(alVar.f394858d));
            if (alVar.f394858d > 0) {
                eVar.a().putLong("biz_time_line_fetch_interval", alVar.f394858d);
            }
        }
        cv2 cv2Var = clVar2.f396526v;
        if (cv2Var != null && cv2Var.f396825e > 0.0f && cv2Var.f396824d > 0.0f) {
            eVar.a().putFloat("key_biz_flutter_fling_friction", clVar2.f396526v.f396825e);
            eVar.a().putFloat("key_biz_flutter_min_fling_velocity_factor", clVar2.f396526v.f396824d);
        }
        w0 w0Var = w0.f206343a;
        fa5 fa5Var = clVar2.f396529y;
        if (fa5Var != null) {
            w0Var.i().C("BizTimeLineShowRedPacketCover", fa5Var.f398925d);
            m2.j("MicroMsg.BizFlutterHelper", "saveRedPackageCoverConfig BizTimeLineShowRedPacketCover=" + fa5Var.f398925d, null);
        }
        qo4.o oVar2 = qo4.o.f338546a;
        o8 o8Var = clVar2.f396512e;
        if (o8Var != null) {
            oVar2.c().putBoolean("biz_time_line_has_fetch_strategy", true);
            oVar2.c().putBoolean("biz_time_line_need_preload", o8Var.f406360e);
            oVar2.c().putBoolean("biz_time_preload_at_foreground", o8Var.f406366n);
            oVar2.c().putBoolean("biz_time_preload_at_chat_list", o8Var.f406367o);
            oVar2.c().putBoolean("biz_time_preload_at_biz_box_expose", o8Var.f406368p);
            if (o8Var.f406362g > 0) {
                oVar2.c().putInt("biz_time_line_need_preload_interval", o8Var.f406362g);
            }
            if (o8Var.f406361f > 0) {
                oVar2.c().putInt("biz_time_line_need_preload_top_num", o8Var.f406361f);
            }
            if (o8Var.f406363h > 0) {
                oVar2.c().putInt("biz_time_line_msg_sync_gap", o8Var.f406363h);
            }
            if (o8Var.f406364i > 0) {
                oVar2.c().putInt("biz_time_line_pic_download_gap", o8Var.f406364i);
            }
            if (o8Var.f406365m > 0) {
                oVar2.c().putInt("biz_time_line_pic_limit_minute", o8Var.f406365m);
            }
            m2.j("MicroMsg.BizImagePreloadStrategy", "CoverPreloadInfo: NeedPreload = " + o8Var.f406360e + ", NeedPreloadFold = " + o8Var.f406359d + ", PreloadInterval = " + o8Var.f406362g + ", PreloadTopNum = " + o8Var.f406362g + ", PreloadSyncGap = " + o8Var.f406363h + ", PreloadPicGap = " + o8Var.f406364i + ", NeedPreloadAtForeground = " + o8Var.f406366n + ", NeedPreloadAtChatList = " + o8Var.f406367o + ", NeedPreloadAtAppMsgExpose = " + o8Var.f406368p, null);
        }
        v0 v0Var2 = x0.f314531a;
        y85 y85Var = clVar2.f396517m;
        if (y85Var != null) {
            m2.j("Micromsg.BizTLRecFeedsDataUtil", "updateSvrSwitch = " + y85Var.f414993d, null);
            int i18 = y85Var.f414993d;
            nt0.w0[] w0VarArr = nt0.w0.f314515d;
            if (i18 == 1) {
                v0Var2.a().C("BizTLRecommendFeedsSvrOpen", false);
            } else if (i18 == 2) {
                v0Var2.a().C("BizTLRecommendFeedsSvrOpen", true);
            }
            v0Var2.a().x("BizTLRecommendFeedsRefreshFreq", y85Var.f414994e);
            v0Var2.a().x("BizTLRecommendFeedsTimingPreload", y85Var.f414995f);
            v0Var2.a().C("BizTLRecommendFeedsShowRecReplaceButton", y85Var.f414996g);
            v0Var2.a().x("BizTLRecommendFeedsTimeGapOfRecDataRequest", y85Var.f414997h);
            v0Var2.a().x("BizTLRecommendFeedsBatchWithBizMsgResort", y85Var.f414998i.f399333d);
            v0Var2.a().x("BizTLRecommendFeedsOutBoxPullFeedsNeedUplineCard", y85Var.f414998i.f399334e);
            v0Var2.a().x("BizTLRecommendFeedsEnterBoxFilter", y85Var.f414998i.f399335f);
            v0Var2.a().x("BizTLRecommendFeedsOutBoxPullFeedsControlSwitch", y85Var.f414998i.f399336g);
            m2.j("Micromsg.BizTLRecFeedsDataUtil", "BizTLRecommendFeedsTimingPreload = " + y85Var.f414995f + ", BizTLRecommendFeedsShowReplaceButton = " + y85Var.f414996g + ", BizTLRecommendFeedsTimeGapOfRecDataRequest = " + y85Var.f414997h + ", BizTLRecommendFeedsBatchWithBizMsgResort = " + y85Var.f414998i.f399333d + ", BizTLRecommendFeedsOutBoxPullFeedsNeedUplineCard = " + y85Var.f414998i.f399334e + ", BizTLRecommendFeedsEnterBoxFilter = " + y85Var.f414998i.f399335f + ", BizTLRecommendFeedsOutBoxPullFeedsControlSwitch = " + y85Var.f414998i.f399336g, null);
        }
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        bj bjVar = clVar2.f396519o;
        zVar.g().x("SvrOpenFlag", bjVar != null ? bjVar.f395604d : 0);
        m1 m1Var = m1.f183617a;
        tj tjVar = clVar2.f396521q;
        if (tjVar != null) {
            m1Var.a().C("ReSortBizMsgRetrieveInvalidExposureCard", tjVar.f410798d);
            m1Var.a().x("ReSortBizMsgValidExposureAreaRatio", tjVar.f410799e);
            m1Var.a().x("ReSortBizMsgValidExposurePeriod", tjVar.f410800f);
            m1Var.a().C("ReSortBizMsgRedDotSample", tjVar.f410801g);
            m1Var.a().C("ReSortBizMsgRecMsgReportSample", tjVar.f410802h);
            m1Var.a().x("ReSortBizMsgRecMsgReportMaxCount", tjVar.f410803i);
            m1Var.a().x("ReSortBizMsgRecommendReasonMode", tjVar.f410804m);
            m1Var.a().x("AndroidValidExposureMode", tjVar.f410805n);
            m2.j("MicroMsg.BizTimeLineResortLogic", "saveConfig RetrieveInvalidExposureCard=" + tjVar.f410798d + ", ValidExposureAreaRatio=" + tjVar.f410799e + ", ValidExposurePeriod=" + tjVar.f410800f + ", RedDotSample=" + tjVar.f410801g + ", RecMsgReportSample=" + tjVar.f410802h + "\uff0c RecMsgReportMaxCount=" + tjVar.f410803i + ", RecommendReasonMode=" + tjVar.f410804m, null);
        }
        uj ujVar = clVar2.f396523s;
        if (ujVar == null) {
            v0Var = v0Var2;
            clVar = clVar2;
        } else {
            w0Var.i().x("BizResortV2ControlFlag", ujVar.f411652d);
            w0Var.i().x("lift_read_area_size", ujVar.f411653e);
            w0Var.i().A("history_box_wording", ujVar.f411654f);
            v0Var = v0Var2;
            w0Var.i().y("resort_scene_bit_switch", ujVar.f411656h);
            w0Var.i().x("hide_box_when_delete", ujVar.f411657i);
            w0Var.i().x("resort_blocked_when_client_running_back", ujVar.f411658m);
            w0Var.i().x("reddot_expose_end_report", ujVar.f411660o);
            StringBuilder sb6 = new StringBuilder("saveConfig controlFlag=");
            sb6.append(ujVar.f411652d);
            sb6.append(" lift_read_area_size=");
            sb6.append(ujVar.f411653e);
            sb6.append(" resort_scene_bit_switch=");
            clVar = clVar2;
            sb6.append(ujVar.f411656h);
            sb6.append("  hide_box_when_delete=");
            sb6.append(ujVar.f411657i);
            sb6.append(" resort_blocked_when_client_running_back: ");
            sb6.append(ujVar.f411658m);
            sb6.append(" reddot_expose_end_report=");
            sb6.append(ujVar.f411660o);
            sb6.append(' ');
            m2.j("MicroMsg.BizFlutterHelper", sb6.toString(), null);
        }
        if5.l lVar = new if5.l();
        lVar.f269858d = w0Var.g();
        lVar.f269859e = w0Var.i().n("lift_read_area_size", 0);
        String strT = w0Var.i().t("history_box_wording", "");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        lVar.f269860f = strT;
        lVar.f269861g = w0Var.i().p("resort_scene_bit_switch", 0L);
        lVar.f269862h = w0Var.i().n("resort_blocked_when_client_running_back", 0);
        lVar.f269863i = v0Var.a().n("BizTLRecommendFeedsBatchWithBizMsgResort", 0);
        lVar.f269864m = v0Var.a().n("BizTLRecommendFeedsOutBoxPullFeedsNeedUplineCard", 0);
        com.tencent.wechat.mm.biz.c0.f203086b.G(2, lVar, d.f16598a);
        gk1.n nVar = gk1.n.f247871a;
        cl clVar3 = clVar;
        dk dkVar = clVar3.f396522r;
        if (dkVar != null) {
            ((r4) ((oh5.n) gk1.n.f247872b).getValue()).D("personal_center_main_table", dkVar.toByteArray());
        }
        lq0 lq0Var = clVar3.f396524t;
        if (lq0Var != null) {
            yk1.b bVar = yk1.c.f437486a;
            m2.j("MicroMsg.TimelineAutoPlayConfig", "updateVideoAutoPlayConfig= " + lq0Var, null);
            bVar.a().putInt("auto_play_trigger_threshold_in_ms", lq0Var.f404313d);
            bVar.a().putInt("config_key_video_lar_card_auto_play_enable", lq0Var.f404314e);
            bVar.a().putInt("config_key_video_scroll_card_auto_play_enable", lq0Var.f404315f);
            bVar.a().putInt("config_key_often_read_video_scroll_card_auto_play_enabled", lq0Var.f404316g);
        }
        com.tencent.mm.pluginsdk.model.c.f178957a.g(clVar3.f396520p);
        w0Var.i().x("key_biz_expt_report_list_rank_wait_cnt", clVar3.H);
        w0Var.i().x("key_biz_prod_report_list_rank_wait_cnt", clVar3.I);
        nl nlVar = clVar3.f396527w;
        if (nlVar != null) {
            try {
                r4.M("brandService").D("k_TimelinePersonalCenterSettingInfo", nlVar.toByteArray());
            } catch (IOException e16) {
                m2.s("MicroMsg.BizCommUtil", "encode BizWxaPersonalCenter ex %s", e16.getMessage());
            }
        }
        pf1 pf1Var = clVar3.f396525u;
        if (pf1Var != null) {
            yk1.b bVar2 = yk1.c.f437486a;
            m2.j("MicroMsg.TimelineAutoPlayConfig", "updateLiveAutoPlayConfig= " + pf1Var, null);
            bVar2.a().putInt("config_key_live_card_auto_play_enable", pf1Var.f407338d);
            bVar2.a().putInt("config_key_rec_flow_live_dual_card_auto_play_enable", pf1Var.f407339e);
            bVar2.a().putInt("config_key_often_read_live_scroll_card_auto_play_enabled", pf1Var.f407340f);
        }
        com.tencent.mm.pluginsdk.model.c cVar = com.tencent.mm.pluginsdk.model.c.f178957a;
        c35 c35Var = clVar3.f396530z;
        if (c35Var != null) {
            Iterator it = c35Var.f396112d.iterator();
            while (it.hasNext()) {
                b35 b35Var = (b35) it.next();
                m2.j("MicroMsg.BizCommUtil", "setPublisherNewMsgInfo msg_version:" + b35Var.f395277d + " msg_open:" + b35Var.f395278e, null);
                r4.M("brandService").putBoolean("k_personalCenterMessageListUseStyleV2_V" + b35Var.f395277d, b35Var.f395278e == 1);
            }
        }
        mk mkVar = clVar3.A;
        if (mkVar != null) {
            w0 w0Var2 = w0.f206343a;
            w0Var2.i().x("BizHoldSecAfterUserLeaveForReport", mkVar.f404954d);
            w0Var2.i().x("BizTimeLineReportArticleJumpPathDepth", mkVar.f404955e);
            m2.j("MicroMsg.BizFlutterHelper", "saveBizReportConfig BizRecReqReportWaitSec=" + mkVar.f404954d + " & BizTimeLineReportArticleJumpPathDepth=" + mkVar.f404955e, null);
        }
        u86 u86Var = clVar3.D;
        if (u86Var != null) {
            w0 w0Var3 = w0.f206343a;
            w0Var3.i().x("BizTimeLineFinderInfo", u86Var.f411413d);
            w0Var3.i().C("biz_time_line_finder_display_breathing_light", u86Var.f411414e);
            w0Var3.i().x("biz_time_line_finder_get_live_info_interval", u86Var.f411415f);
            m2.j("MicroMsg.BizFlutterHelper", "saveBizTimelineFinderInfo BizTimeLineFinderInfo=" + u86Var.f411413d + ", display_breathing_light: " + u86Var.f411414e + ", get_live_info_interval: " + u86Var.f411415f, null);
        }
        wa waVar = clVar3.E;
        if (waVar != null) {
            w0 w0Var4 = w0.f206343a;
            if (waVar.f413225d > 0) {
                w0Var4.i().D("BizAudioFeedsInfo", waVar.toByteArray());
                m2.j("MicroMsg.BizFlutterHelper", "saveAudioFeedsInfo " + waVar, null);
            }
        }
        yj6 yj6Var = clVar3.F;
        if (yj6Var != null) {
            w0 w0Var5 = w0.f206343a;
            w0Var5.i().x("biz_time_line_valid_expose_area_ratio", yj6Var.f415280d);
            w0Var5.i().x("biz_time_line_valid_expose_time_ms", yj6Var.f415281e);
            w0Var5.i().x("biz_time_line_extra_calc_expose_time_ms", yj6Var.f415282f);
            w0Var5.i().x("biz_time_line_new_valid_expose_time_ms", yj6Var.f415283g);
            m2.j("MicroMsg.BizFlutterHelper", "saveValidExposeConfig ValidExposeAreaRatio=" + yj6Var.f415280d + ", ValidExposeTimeMs: " + yj6Var.f415281e + ", ExtraCalcExposeTimeMs: " + yj6Var.f415282f + "  NewValidExposeTimeMs: " + yj6Var.f415283g, null);
        }
        l50 l50Var = clVar3.G;
        if (l50Var != null) {
            w0.f206343a.i().x("key_biz_fetch_contact_create_time_interval_in_second", l50Var.f403749d);
            m2.j("MicroMsg.BizFlutterHelper", "saveContactListConfig intervalSec=" + l50Var.f403749d, null);
        }
        return 0;
    }
}
