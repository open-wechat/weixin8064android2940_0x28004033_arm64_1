package az;

import bz.c;
import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsIsAllowUnReadNotifyExpireWithinSpecifiedTime;
import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsUnReadNotifyExpireWithinSpecifiedTime;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.u;
import v55.c1;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: k, reason: collision with root package name */
    public static final c f10369k;

    /* renamed from: l, reason: collision with root package name */
    public static final c f10370l;

    /* renamed from: m, reason: collision with root package name */
    public static final c f10371m;

    /* renamed from: n, reason: collision with root package name */
    public static final c f10372n;

    /* renamed from: o, reason: collision with root package name */
    public static final c f10373o;

    /* renamed from: p, reason: collision with root package name */
    public static final c f10374p;

    /* renamed from: q, reason: collision with root package name */
    public static final c f10375q;

    /* renamed from: r, reason: collision with root package name */
    public static final c f10376r;

    /* renamed from: s, reason: collision with root package name */
    public static final c f10377s;

    /* renamed from: t, reason: collision with root package name */
    public static final c f10378t;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f10379u;

    /* renamed from: v, reason: collision with root package name */
    public static final c f10380v;

    /* renamed from: w, reason: collision with root package name */
    public static final c f10381w;

    /* renamed from: x, reason: collision with root package name */
    public static final c f10382x;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ v[] f10360b = {i0.d(new u(a.class, "abstractType", "getAbstractType()I", 0)), i0.d(new u(a.class, "productEvaluationCardJumpType", "getProductEvaluationCardJumpType()I", 0)), i0.d(new u(a.class, "followBarType", "getFollowBarType()I", 0)), i0.d(new u(a.class, "remainArticleType", "getRemainArticleType()I", 0)), i0.d(new u(a.class, "notifyTimelineType", "getNotifyTimelineType()I", 0)), i0.d(new u(a.class, "notifyTimelineShowNum", "getNotifyTimelineShowNum()I", 0)), i0.d(new u(a.class, "ecsTimelineSubLowerLimit", "getEcsTimelineSubLowerLimit()I", 0)), i0.d(new u(a.class, "ecsGroupMsgRequestFrequencyTime", "getEcsGroupMsgRequestFrequencyTime()I", 0)), i0.d(new u(a.class, "ecsOpenAutoPlayLive", "getEcsOpenAutoPlayLive()Z", 0)), i0.d(new u(a.class, "ecsNotifyKeepTime", "getEcsNotifyKeepTime()I", 0)), i0.d(new u(a.class, "notifyRequestFrequencyTime", "getNotifyRequestFrequencyTime()I", 0)), i0.d(new u(a.class, "requestMassMsgCount", "getRequestMassMsgCount()I", 0)), i0.d(new u(a.class, "notifyMsgRequestFrequencyTime", "getNotifyMsgRequestFrequencyTime()I", 0)), i0.d(new u(a.class, "mainTabRequestFrequencyTime", "getMainTabRequestFrequencyTime()I", 0)), i0.d(new u(a.class, "poiReportFrequencyTime", "getPoiReportFrequencyTime()I", 0)), i0.d(new u(a.class, "localUiStrategyJsonString", "getLocalUiStrategyJsonString()Ljava/lang/String;", 0)), i0.d(new u(a.class, "_isAllowUnReadNotifyExpireWithinSpecifiedTime", "get_isAllowUnReadNotifyExpireWithinSpecifiedTime()Z", 0)), i0.d(new u(a.class, "_unReadNotifyExpireSpecifiedTime", "get_unReadNotifyExpireSpecifiedTime()I", 0)), i0.d(new u(a.class, "uiStrategyBuffer", "getUiStrategyBuffer()Ljava/lang/String;", 0)), i0.d(new u(a.class, "currentVersion", "getCurrentVersion()I", 0)), i0.d(new u(a.class, "reliableNotifyFrequencyTime", "getReliableNotifyFrequencyTime()I", 0))};

    /* renamed from: a, reason: collision with root package name */
    public static final a f10359a = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final c f10361c = new c(1, "key_ecs_notify_strategy_abstract_type");

    /* renamed from: d, reason: collision with root package name */
    public static final c f10362d = new c(1, "key_ecs_strategy_product_evaluation_card_jump_type");

    /* renamed from: e, reason: collision with root package name */
    public static final c f10363e = new c(1, "key_ecs_follow_bar_strategy_type");

    /* renamed from: f, reason: collision with root package name */
    public static final c f10364f = new c(1, "key_ecs_remain_acticle_strategy_type");

    /* renamed from: g, reason: collision with root package name */
    public static final c f10365g = new c(3, "key_ecs_notify_timeline_strategy_type");

    /* renamed from: h, reason: collision with root package name */
    public static final c f10366h = new c(10, "key_ecs_notify_timeline_show_num");

    /* renamed from: i, reason: collision with root package name */
    public static final c f10367i = new c(10, "key_ecs_timeline_sub_lower_limit");

    /* renamed from: j, reason: collision with root package name */
    public static final c f10368j = new c(60, "key_ecs_timeline_group_msg_request_frequency_time");

    static {
        Boolean bool = Boolean.FALSE;
        f10369k = new c(bool, "key_ecs_timeline_live_auto_play");
        f10370l = new c(3, "key_ecs_timeline_notify_keep_time");
        f10371m = new c(60, "key_ecs_timeline_notify_request_frequency_time_v1");
        f10372n = new c(200, "key_ecs_timeline_request_mass_msg_count");
        f10373o = new c(60, "key_ecs_timeline_notify_msg_request_frequency_time_v1");
        f10374p = new c(60, "key_ecs_timeline_main_tab_request_frequency_time_v1");
        f10375q = new c(0, "key_ecs_timeline_main_tab_poi_report_frequency_time");
        f10376r = new c("", "key_ecs_timeline_ui_strategy_json_string");
        f10377s = new c(bool, "key_ecs_timeline_ui_is_allow_unread_notify_expire_in_specified_time");
        f10378t = new c(10800, "key_ecs_timeline_ui_unread_notify_expire_specified_time");
        f10380v = new c("", "key_ecs_timeline_ui_strategy_buffer");
        f10381w = new c(0, "key_ecs_timeline_current_version");
        f10382x = new c(1, "key_ecs_timeline_reliable_notify_frequency_time");
    }

    public final int a() {
        return ((Number) f10367i.b(this, f10360b[6])).intValue();
    }

    public final int b() {
        int iIntValue = ((Number) f10378t.b(this, f10360b[17])).intValue();
        int iG = c1.f378898a.g(new RepairerConfigEcsUnReadNotifyExpireWithinSpecifiedTime());
        if (iG == 1) {
            return 60;
        }
        if (iG == 2) {
            return 300;
        }
        if (iG != 3) {
            return iIntValue;
        }
        return 1800;
    }

    public final boolean c() {
        boolean zBooleanValue = ((Boolean) f10377s.b(this, f10360b[16])).booleanValue();
        int iG = c1.f378898a.g(new RepairerConfigEcsIsAllowUnReadNotifyExpireWithinSpecifiedTime());
        if (iG == 1) {
            return false;
        }
        if (iG != 2) {
            return zBooleanValue;
        }
        return true;
    }
}
