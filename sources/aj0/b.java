package aj0;

import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.contact.j;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import e41.t;
import j61.b1;
import x61.a1;
import x61.b0;
import x61.r;
import x61.r0;
import x61.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {
    public static final /* synthetic */ b[] Z4;

    /* renamed from: d, reason: collision with root package name */
    public static final b f3746d = new b("UNKNOWN", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final b f3750e = new b("START_LIVE_VERIFY", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final b f3754f = new b("LIVE_VERIFY_SUCCESS", 2);

    /* renamed from: g, reason: collision with root package name */
    public static final b f3758g = new b("START_FACE_VERIFY", 3);

    /* renamed from: h, reason: collision with root package name */
    public static final b f3762h = new b("LIVE_FACE_VERIFY_NEED_BIND_BANKCARD", 4);

    /* renamed from: i, reason: collision with root package name */
    public static final b f3766i = new b("BEFORE_LIVE", 5);

    /* renamed from: m, reason: collision with root package name */
    public static final b f3780m = new b("READY", 6);

    /* renamed from: n, reason: collision with root package name */
    public static final b f3784n = new b("START_LIVE", 7);

    /* renamed from: o, reason: collision with root package name */
    public static final b f3788o = new b("CLOSE_LIVE", 8);

    /* renamed from: p, reason: collision with root package name */
    public static final b f3792p = new b("QUIT_LIVE", 9);

    /* renamed from: q, reason: collision with root package name */
    public static final b f3798q = new b("SWITCH_CAMERA", 10);

    /* renamed from: r, reason: collision with root package name */
    public static final b f3803r = new b("SHARE_LIVE", 11);

    /* renamed from: s, reason: collision with root package name */
    public static final b f3808s = new b("LIVE_START_MIC_CGI", 12);

    /* renamed from: t, reason: collision with root package name */
    public static final b f3813t = new b("LIVE_START_MIC_SDK", 13);

    /* renamed from: u, reason: collision with root package name */
    public static final b f3818u = new b("LIVE_START_MIC_OTHER", 14);

    /* renamed from: v, reason: collision with root package name */
    public static final b f3823v = new b("LIVE_START_MIC_PERMISSION_CLSOE", 15);

    /* renamed from: w, reason: collision with root package name */
    public static final b f3828w = new b("LIVE_STOP_MIC", 16);

    /* renamed from: x, reason: collision with root package name */
    public static final b f3833x = new b("LIVE_STOP_MIC_CGI", 17);

    /* renamed from: y, reason: collision with root package name */
    public static final b f3839y = new b("LIVE_STOP_MIC_OTHER", 18);

    /* renamed from: z, reason: collision with root package name */
    public static final b f3845z = new b("SHOW_MEMBERS_LIST", 19);
    public static final b A = new b("HIDE_MEMBERS_LIST", 20);
    public static final b B = new b("MINI_WINDOW", 21);
    public static final b C = new b("MAXI_WINDOW", 22);
    public static final b D = new b("MINI_WINDOW_PERMISSION", 23);
    public static final b E = new b("MINI_WINDOW_REFUSE", 24);
    public static final b F = new b("MINI_WINDOW_DISMISS", 25);
    public static final b G = new b("MINI_WINDOW_CANCEL", 26);
    public static final b H = new b("LIVE_HAS_FINISHED", 27);
    public static final b I = new b("LIVE_CHANGE_FINISHED", 28);

    /* renamed from: J, reason: collision with root package name */
    public static final b f3736J = new b("DEBUG_ENTER", 29);
    public static final b K = new b("RENDERING", 30);
    public static final b L = new b("HIDE_SHARE_LIST", 31);
    public static final b M = new b("POST_LIKE", 32);
    public static final b N = new b("POST_MSG", 33);
    public static final b P = new b("POST_BOX_MSG", 34);
    public static final b Q = new b("CLICK_FOLLOW", 35);
    public static final b R = new b("REWARD", 36);
    public static final b S = new b("REWARD_FAILED", 37);
    public static final b T = new b("SHOW_KTV_SELF_SEND_FLOWER", 38);
    public static final b U = new b("NOTIFY_KTV_SEND_FLOWER", 39);
    public static final b V = new b("SHOW_FOLLOW", 40);
    public static final b W = new b("EXPOSE_LIVE", 41);
    public static final b X = new b("ENTERING_COMMENT", 42);
    public static final b Y = new b("LIVE_STATUS_KICK_MEMBER", 43);
    public static final b Z = new b("LIVE_STATUS_EXPOSE_MEMBER", 44);

    /* renamed from: p0, reason: collision with root package name */
    public static final b f3793p0 = new b("LIVE_STATUS_SWITCH_VIDEO_MIC", 45);

    /* renamed from: x0, reason: collision with root package name */
    public static final b f3834x0 = new b("LIVE_STATUS_SWITCH_AUDIO_MIC", 46);

    /* renamed from: y0, reason: collision with root package name */
    public static final b f3840y0 = new b("LIVE_STATUS_VIDEO_MIC", 47);

    /* renamed from: l1, reason: collision with root package name */
    public static final b f3776l1 = new b("LIVE_STATUS_CLOSE_MEMBER_PROFILE", 48);

    /* renamed from: p1, reason: collision with root package name */
    public static final b f3794p1 = new b("LIVE_STATUS_OPEN_MEMBER_PROFILE", 49);

    /* renamed from: q1, reason: collision with root package name */
    public static final b f3799q1 = new b("LIVE_STATUS_VISITOR_KICKED", 50);

    /* renamed from: r1, reason: collision with root package name */
    public static final b f3804r1 = new b("LIVE_STATUS_VISITOR_PRIVATE_PERMISSION", 51);

    /* renamed from: s1, reason: collision with root package name */
    public static final b f3809s1 = new b("LIVE_STATUS_VISITOR_OVERLOAD_LIMITED", 52);

    /* renamed from: t1, reason: collision with root package name */
    public static final b f3814t1 = new b("LIVE_STATUS_RECONNECT", 53);

    /* renamed from: u1, reason: collision with root package name */
    public static final b f3819u1 = new b("LIVE_STATUS_DISCONNECT", 54);

    /* renamed from: v1, reason: collision with root package name */
    public static final b f3824v1 = new b("LIVE_STATUS_CONNECT_SUCC", 55);

    /* renamed from: w1, reason: collision with root package name */
    public static final b f3829w1 = new b("LIVE_STATUS_ANCHOR_EXCEPTION", 56);

    /* renamed from: x1, reason: collision with root package name */
    public static final b f3835x1 = new b("LIVE_START_LIVE_FAILED", 57);

    /* renamed from: y1, reason: collision with root package name */
    public static final b f3841y1 = new b("LIVE_START_LIVE_SUCCESS", 58);

    /* renamed from: z1, reason: collision with root package name */
    public static final b f3846z1 = new b("LIVE_READY_CANCEL_COUNTER", 59);
    public static final b A1 = new b("LIVE_STATUS_ANCHOR_RECOVERY", 60);
    public static final b B1 = new b("LIVE_STATUS_EXCEPTION", 61);
    public static final b C1 = new b("LIVE_STATUS_JOIN_LIVE", 62);
    public static final b D1 = new b("LIVE_STATUS_CREATE_LIVE", 63);
    public static final b E1 = new b("LIVE_STATUS_CREATE_LIVE_SUCCESS", 64);
    public static final b F1 = new b("LIVE_STATUS_FIRST_I_FRAME", 65);
    public static final b G1 = new b("VISITOR_NOT_BIND_MOBILE", 66);
    public static final b H1 = new b("LIVE_HAPPEN_VOIP_EVENT", 67);
    public static final b I1 = new b("LIVE_ORIENTATION_CHANGE", 68);
    public static final b J1 = new b("LIVE_STATUS_COMMENT_LAYOUT_UPDATE", 69);
    public static final b K1 = new b("LIVE_STATUS_RESOLUTION", 70);
    public static final b L1 = new b("LIVE_EVENT_INIT_GIFT_PANEL", 71);
    public static final b M1 = new b("LIVE_EVENT_SHOW_GIFT_PANEL", 72);
    public static final b N1 = new b("LIVE_EVENT_HIDE_GIFT_PANEL", 73);
    public static final b O1 = new b("LIVE_EVENT_SHOW_FULL_SCREEN_GIFT", 74);
    public static final b P1 = new b("LIVE_EVENT_SHOW_FUNDING_TASK_SUC_ANIM", 75);
    public static final b Q1 = new b("LIVE_EVENT_APPEND_FULL_SCREEN_GIFT", 76);
    public static final b R1 = new b("LIVE_EVENT_HIDE_FULL_SCREEN_GIFT", 77);
    public static final b S1 = new b("LIVE_EVENT_GIFT_UPDATE_WECOIN", 78);
    public static final b T1 = new b("LIVE_EVENT_GIFT_SHOW_SEND_BTN", 79);
    public static final b U1 = new b("LIVE_EVENT_GIFT_HIDE_SEND_BTN", 80);
    public static final b V1 = new b("LIVE_EVENT_ANCHOR_STATUS_EXCEPTION", 81);
    public static final b W1 = new b("LIVE_EVENT_ANCHOR_STATUS_RECOVERY", 82);
    public static final b X1 = new b("FINDER_LIVE_MEMBERS_LOADING", 83);
    public static final b Y1 = new b("FINDER_LIVE_MEMBERS_AUTO_REFRESH", 84);
    public static final b Z1 = new b("FINDER_LIVE_SHOPPING_LIST_SHOW", 85);

    /* renamed from: a2, reason: collision with root package name */
    public static final b f3737a2 = new b("FINDER_LIVE_SHOPPING_LIST_HIDE", 86);

    /* renamed from: b2, reason: collision with root package name */
    public static final b f3740b2 = new b("FINDER_LIVE_SHOPPING_REFRESH", 87);

    /* renamed from: c2, reason: collision with root package name */
    public static final b f3743c2 = new b("FINDER_LIVE_SHOPPING_REFRESH_PRODUCT", 88);

    /* renamed from: d2, reason: collision with root package name */
    public static final b f3747d2 = new b("FINDER_LIVE_SHOPPING_SHOW_CAN_USE_COUPON_ITEM_LIST", 89);

    /* renamed from: e2, reason: collision with root package name */
    public static final b f3751e2 = new b("FINDER_LIVE_SHOPPING_LIST_UPDATE", 90);

    /* renamed from: f2, reason: collision with root package name */
    public static final b f3755f2 = new b("FINDER_LIVE_SHOPPING_UPDATE_PROMOTING_COUPON", 91);

    /* renamed from: g2, reason: collision with root package name */
    public static final b f3759g2 = new b("FINDER_LIVE_ANCHOR_MUSIC_SHOW", 92);

    /* renamed from: h2, reason: collision with root package name */
    public static final b f3763h2 = new b("FINDER_LIVE_ANCHOR_MUSIC_UPDATE", 93);

    /* renamed from: i2, reason: collision with root package name */
    public static final b f3767i2 = new b("FINDER_LIVE_ANCHOR_MUSIC_HIDE", 94);

    /* renamed from: j2, reason: collision with root package name */
    public static final b f3770j2 = new b("FINDER_LIVE_ANCHOR_MUSIC_SELECT_SHOW", 95);

    /* renamed from: k2, reason: collision with root package name */
    public static final b f3773k2 = new b("FINDER_LIVE_ANCHOR_MUSIC_SELECT_HIDE", 96);

    /* renamed from: l2, reason: collision with root package name */
    public static final b f3777l2 = new b("FINDER_LIVE_VISITOR_MUSIC_SING_SONG_LIST_SHOW", 97);

    /* renamed from: m2, reason: collision with root package name */
    public static final b f3781m2 = new b("FINDER_LIVE_VISITOR_MUSIC_SING_SONG_LIST_HIDE", 98);

    /* renamed from: n2, reason: collision with root package name */
    public static final b f3785n2 = new b("FINDER_LIVE_VOTING_SHOW", 99);

    /* renamed from: o2, reason: collision with root package name */
    public static final b f3789o2 = new b("FINDER_LIVE_VOTING_HIDE", 100);

    /* renamed from: p2, reason: collision with root package name */
    public static final b f3795p2 = new b("FINDER_LIVE_VOTING_UPDATE", 101);

    /* renamed from: q2, reason: collision with root package name */
    public static final b f3800q2 = new b("FINDER_LIVE_VOTE_BUBBLE_SHOW", 102);

    /* renamed from: r2, reason: collision with root package name */
    public static final b f3805r2 = new b("FINDER_LIVE_VOTE_BUBBLE_HIDE", 103);

    /* renamed from: s2, reason: collision with root package name */
    public static final b f3810s2 = new b("FINDER_LIVE_ANCHOR_GAME_PLAY_TOGETHER_SHOW_HALF", 104);

    /* renamed from: t2, reason: collision with root package name */
    public static final b f3815t2 = new b("FINDER_LIVE_ANCHOR_GAME_PLAY_TOGETHER_HIDE_HALF", 105);

    /* renamed from: u2, reason: collision with root package name */
    public static final b f3820u2 = new b("FINDER_LIVE_ANCHOR_GAME_PLAY_TOGETHER_SHOW_HALF_V2", 106);

    /* renamed from: v2, reason: collision with root package name */
    public static final b f3825v2 = new b("FINDER_LIVE_VISITOR_GAME_PLAY_TOGETHER_SHOW_HALF", 107);

    /* renamed from: w2, reason: collision with root package name */
    public static final b f3830w2 = new b("FINDER_LIVE_VISITOR_GAME_PLAY_TOGETHER_HIDE_HALF", 108);

    /* renamed from: x2, reason: collision with root package name */
    public static final b f3836x2 = new b("FINDER_LIVE_VISITOR_GAME_PLAY_TOGETHER_SHOW_TEAM_HALF", 109);

    /* renamed from: y2, reason: collision with root package name */
    public static final b f3842y2 = new b("FINDER_LIVE_VISITOR_GAME_PLAY_TOGETHER_CHECK_SHOW_TEAM", 110);

    /* renamed from: z2, reason: collision with root package name */
    public static final b f3847z2 = new b("FINDER_LIVE_GAME_PLAY_TOGETHER_BUBBLE_ENV_DEAD", 111);
    public static final b A2 = new b("FINDER_LIVE_ANCHOR_CREATE_NOTICE", 112);
    public static final b B2 = new b("FINDER_LIVE_ANCHOR_PROMOTE_SHOW", 113);
    public static final b C2 = new b("FINDER_LIVE_ANCHOR_PROMOTE_HIDE", 114);
    public static final b D2 = new b("FINDER_LIVE_ANCHOR_MUSIC_PLAY", 115);
    public static final b E2 = new b("FINDER_LIVE_ANCHOR_SEARCH_MUSIC_HIDE", 116);
    public static final b F2 = new b("FINDER_LIVE_PROMTE_ADD", 117);
    public static final b G2 = new b("FINDER_LIVE_PROMTE_REPLACE", 118);
    public static final b H2 = new b("FINDER_LIVE_PROMTE_DEL", 119);
    public static final b I2 = new b("FINDER_LIVE_COMMENT_MOVE", 120);
    public static final b J2 = new b("FINDER_LIVE_FACE_VERIFY", 121);
    public static final b K2 = new b("FINDER_LIVE_FORCE_QUIT", 122);
    public static final b L2 = new b("FINDER_LIVE_UPDATE_LIVE_MSG", 123);
    public static final b M2 = new b("FINDER_LIVE_LIVE_MODE_CHANGE", 124);
    public static final b N2 = new b("FINDER_LIVE_UPDATE_GAME_TEAM_CONDITION_MSG", 125);
    public static final b O2 = new b("FINDER_LIVE_UPDATE_GAME_TIPS_LOCATION_MSG", 126);
    public static final b P2 = new b("FINDER_LIVE_AUTO_INPUT_COMMENT", 127);
    public static final b Q2 = new b("FINDER_LIVE_COMMENT_REAL_NAME", 128);
    public static final b R2 = new b("FINDER_LIVE_COMMENT_BACKOFF", 129);
    public static final b S2 = new b("FINDER_LIVE_CLEAR_SCREEN", 130);
    public static final b T2 = new b("FINDER_LIVE_IDLE", 131);
    public static final b U2 = new b("FINDER_LIVE_MORE_ACTION_SHOW", 132);
    public static final b V2 = new b("FINDER_LIVE_MORE_ACTION_HIDE", 133);
    public static final b W2 = new b("FINDER_LIVE_STATISTC_EVENT", 134);
    public static final b X2 = new b("FINDER_LIVE_TOP_COMMENNT", 135);
    public static final b Y2 = new b("FINDER_LIVE_SHOW_CAMERA_OPT_SHEET", 136);
    public static final b Z2 = new b("FINDER_LIVE_HIDE_CAMERA_OPT_SHEET", 137);

    /* renamed from: a3, reason: collision with root package name */
    public static final b f3738a3 = new b("FINDER_LIVE_SHOW_MIC_CAMERA_OPT_SHEET", 138);

    /* renamed from: b3, reason: collision with root package name */
    public static final b f3741b3 = new b("FINDER_LIVE_HIDE_MIC_CAMERA_OPT_SHEET", 139);

    /* renamed from: c3, reason: collision with root package name */
    public static final b f3744c3 = new b("FINDER_LIVE_CREATE_ERROR_PAGE", 140);

    /* renamed from: d3, reason: collision with root package name */
    public static final b f3748d3 = new b("FINDER_LIVE_CREATE_LOTTERY_SUCCESS", 141);

    /* renamed from: e3, reason: collision with root package name */
    public static final b f3752e3 = new b("FINDER_LIVE_CANCEL_LOTTERY_SUCCESS", TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);

    /* renamed from: f3, reason: collision with root package name */
    public static final b f3756f3 = new b("FINDER_LIVE_LOTTERY_BUBBLE_SHOW", TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER);

    /* renamed from: g3, reason: collision with root package name */
    public static final b f3760g3 = new b("FINDER_LIVE_LOTTERY_BUBBLE_HIDE", 144);

    /* renamed from: h3, reason: collision with root package name */
    public static final b f3764h3 = new b("FINDER_LIVE_LOTTERY_CARD_SHOW", 145);

    /* renamed from: i3, reason: collision with root package name */
    public static final b f3768i3 = new b("FINDER_LIVE_LOTTERY_CARD_HIDE", 146);

    /* renamed from: j3, reason: collision with root package name */
    public static final b f3771j3 = new b("FINDER_LIVE_LOTTERY_UPDATE", 147);

    /* renamed from: k3, reason: collision with root package name */
    public static final b f3774k3 = new b("FINDER_LIVE_LOTTERY_UPDATE_COUNTDOWN", 148);

    /* renamed from: l3, reason: collision with root package name */
    public static final b f3778l3 = new b("FINDER_LIVE_LOTTERY_REQUEST_ATTEND_LOTTERY", u1.CTRL_INDEX);

    /* renamed from: m3, reason: collision with root package name */
    public static final b f3782m3 = new b("FINDER_LIVE_LIKE_SHAKE", 150);

    /* renamed from: n3, reason: collision with root package name */
    public static final b f3786n3 = new b("FINDER_LIVE_LIKE_ENTER_APPLAUD", 151);

    /* renamed from: o3, reason: collision with root package name */
    public static final b f3790o3 = new b("FINDER_LIVE_ANCHOR_CAN_APPLAUD", 152);

    /* renamed from: p3, reason: collision with root package name */
    public static final b f3796p3 = new b("FINDER_LIVE_SHOW_ALERT_DIALOG", ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);

    /* renamed from: q3, reason: collision with root package name */
    public static final b f3801q3 = new b("FINDER_LIVE_POST_HL_LIKE", 154);

    /* renamed from: r3, reason: collision with root package name */
    public static final b f3806r3 = new b("FINDER_LIVE_LINK_MIC_VISITOR_REQUEST", 155);

    /* renamed from: s3, reason: collision with root package name */
    public static final b f3811s3 = new b("FINDER_LIVE_LINK_MIC_SHOW_APPLY_LIST", 156);

    /* renamed from: t3, reason: collision with root package name */
    public static final b f3816t3 = new b("FINDER_LIVE_LINK_MIC_SHOW_TEAM_BATTLE_PANEL_WIDGET", 157);

    /* renamed from: u3, reason: collision with root package name */
    public static final b f3821u3 = new b("FINDER_LIVE_LINK_MIC_SHOW_ANCHOR_BATTLE_PANEL_WIDGET", 158);

    /* renamed from: v3, reason: collision with root package name */
    public static final b f3826v3 = new b("FINDER_LIVE_LINK_MIC_OPEN_VISITOR_PK_PANEL_WIDGET", e0.CTRL_INDEX);

    /* renamed from: w3, reason: collision with root package name */
    public static final b f3831w3 = new b("FINDER_LIVE_LINK_MIC_HIDE_APPLY_LIST", 160);

    /* renamed from: x3, reason: collision with root package name */
    public static final b f3837x3 = new b("FINDER_LIVE_LINK_MIC_ANCHOR_ACCEPT", 161);

    /* renamed from: y3, reason: collision with root package name */
    public static final b f3843y3 = new b("FINDER_LIVE_LINK_MIC_HANGUP_LINK", 162);

    /* renamed from: z3, reason: collision with root package name */
    public static final b f3848z3 = new b("FINDER_LIVE_LINK_MIC_ADD_BOTTOM_BAR", 163);
    public static final b A3 = new b("FINDER_LIVE_LINK_MIC_REMOVE_BOTTOM_BAR", 164);
    public static final b B3 = new b("FINDER_LIVE_LINK_MIC_ANCHOR_SETTING", 165);
    public static final b C3 = new b("FINDER_LIVE_LINK_MIC_ANCHOR_SETTING_DISABLE_MIC", 166);
    public static final b D3 = new b("FINDER_LIVE_LINK_MIC_SHOW_APPLY_LICENSE", TPPixelFormat.TP_PIX_FMT_MEDIACODEC);
    public static final b E3 = new b("FINDER_LIVE_LINK_MIC_LINK_WAIT_CLICK", r0.CTRL_INDEX);
    public static final b F3 = new b("FINDER_LIVE_LINK_MIC_HIDE_APPLY_LICENSE", r.CTRL_INDEX);
    public static final b G3 = new b("FINDER_LIVE_LINK_MIC_CHECKED", 170);
    public static final b H3 = new b("FINDER_LIVE_BATTLE_BAR_SHOW", 171);
    public static final b I3 = new b("FINDER_LIVE_LINK_MIC_APPLY_PK", 172);
    public static final b J3 = new b("FINDER_LIVE_LINK_MIC_ACCEPT_PK", t.CTRL_INDEX);
    public static final b K3 = new b("FINDER_LIVE_LINK_MIC_RANDOM_PK", 174);
    public static final b L3 = new b("FINDER_LIVE_RECEIVE_LUCKY_MONEY", 175);
    public static final b M3 = new b("FINDER_LIVE_SHOW_BOTTOM_TIP_PANEL", 176);
    public static final b N3 = new b("FINDER_LIVE_MIC_OPEN_TRTC_PANEL", 177);
    public static final b O3 = new b("FINDER_LIVE_OPEN_MIC_SEAT_SETTING", 178);
    public static final b P3 = new b("FINDER_LIVE_JOIN_LIVE_SUCCESS", 179);
    public static final b Q3 = new b("FINDER_LIVE_CAST_SCREEN_SHOW", 180);
    public static final b R3 = new b("FINDER_LIVE_CAST_SCREEN_HIDE", 181);
    public static final b S3 = new b("FINDER_LIVE_PLAYER_SETTING_SHOW", 182);
    public static final b T3 = new b("FINDER_LIVE_MODE_SWITCH", 183);
    public static final b U3 = new b("FINDER_LIVE_MODE_SWITCH_COUNT_DOWN", 184);
    public static final b V3 = new b("FINDER_LIVE_VISITOR_ONLY_AUDIO_MODE_SWITCH", 185);
    public static final b W3 = new b("FINDER_LIVE_VISITOR_FIRST_FRAME", 186);
    public static final b X3 = new b("FINDER_LIVE_FIRST_FRAME_ON_VIEW", 187);
    public static final b Y3 = new b("FINDER_LIVE_SHOW_MUSIC_PANEL", 188);
    public static final b Z3 = new b("FINDER_LIVE_RESTORE_POST_UI", 189);

    /* renamed from: a4, reason: collision with root package name */
    public static final b f3739a4 = new b("FINDER_LIVE_MUTE_MIC", 190);

    /* renamed from: b4, reason: collision with root package name */
    public static final b f3742b4 = new b("FINDER_LIVE_ANCHOR_PAUSE", 191);

    /* renamed from: c4, reason: collision with root package name */
    public static final b f3745c4 = new b("FINDER_LIVE_ANCHOR_PAUSE_RECOVERY", 192);

    /* renamed from: d4, reason: collision with root package name */
    public static final b f3749d4 = new b("FINDER_LIVE_ANCHOR_PAUSE_RECOVERY_SHOW", 193);

    /* renamed from: e4, reason: collision with root package name */
    public static final b f3753e4 = new b("FINDER_LIVE_BATTLE_RECEIVE_APPLY", 194);

    /* renamed from: f4, reason: collision with root package name */
    public static final b f3757f4 = new b("FINDER_LIVE_BATTLE_START", 195);

    /* renamed from: g4, reason: collision with root package name */
    public static final b f3761g4 = new b("FINDER_LIVE_BATTLE_END", 196);

    /* renamed from: h4, reason: collision with root package name */
    public static final b f3765h4 = new b("FINDER_LIVE_BATTLE_CLOSE", 197);

    /* renamed from: i4, reason: collision with root package name */
    public static final b f3769i4 = new b("FINDER_LIVE_LIKE_SWITCH", b1.CTRL_INDEX);

    /* renamed from: j4, reason: collision with root package name */
    public static final b f3772j4 = new b("FINDER_LIVE_LINK_MIC_ACCEPT_BATTLE", 199);

    /* renamed from: k4, reason: collision with root package name */
    public static final b f3775k4 = new b("FINDER_LIVE_LINK_MIC_CANCEL_BATTLE", 200);

    /* renamed from: l4, reason: collision with root package name */
    public static final b f3779l4 = new b("FINGER_LIVE_NOTIFY_POST_MSG_RESULT", 201);

    /* renamed from: m4, reason: collision with root package name */
    public static final b f3783m4 = new b("FINDER_LIVE_SHOW_GAME_JOIN_GUIDE", 202);

    /* renamed from: n4, reason: collision with root package name */
    public static final b f3787n4 = new b("FINDER_LIVE_HIDE_GAME_JOIN_GUIDE", 203);

    /* renamed from: o4, reason: collision with root package name */
    public static final b f3791o4 = new b("FINDER_LIVE_SHOW_FOLLOW_GUIDE", 204);

    /* renamed from: p4, reason: collision with root package name */
    public static final b f3797p4 = new b("FINDER_LIVE_CLOSE_LIVE_FROM_FOLLOW_GUIDE", 205);

    /* renamed from: q4, reason: collision with root package name */
    public static final b f3802q4 = new b("FINDER_LIVE_ANCHOR_VERIFICATION_START", 206);

    /* renamed from: r4, reason: collision with root package name */
    public static final b f3807r4 = new b("FINDER_LIVE_ANCHOR_VERIFICATION_END", 207);

    /* renamed from: s4, reason: collision with root package name */
    public static final b f3812s4 = new b("FINDER_LIVE_ANCHOR_VERIFICATION_RECOVERY", 208);

    /* renamed from: t4, reason: collision with root package name */
    public static final b f3817t4 = new b("FINDER_LIVE_TRIGGER_SHOW_FOLLOW_BTN", 209);

    /* renamed from: u4, reason: collision with root package name */
    public static final b f3822u4 = new b("FINDER_LIVE_CLOSE_PROMOTE_BANNER", 210);

    /* renamed from: v4, reason: collision with root package name */
    public static final b f3827v4 = new b("FINDER_LIVE_SHOW_DESC_EDIT", 211);

    /* renamed from: w4, reason: collision with root package name */
    public static final b f3832w4 = new b("FINDER_LIVE_SET_FAST_COMMENT", 212);

    /* renamed from: x4, reason: collision with root package name */
    public static final b f3838x4 = new b("FINDER_LIVE_CLOSE_SWITCH_SUCCESS", 213);

    /* renamed from: y4, reason: collision with root package name */
    public static final b f3844y4 = new b("FINDER_LIVE_PRELOAD_LIVE", com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);

    /* renamed from: z4, reason: collision with root package name */
    public static final b f3849z4 = new b("FINDER_LIVE_ANCHOR_FANS_CLUB", 215);
    public static final b A4 = new b("FINDER_LIVE_RECEIVE_LOGO_RESP", 216);
    public static final b B4 = new b("FINDER_LIVE_MIC_MODE_CHANGED_SELECT", 217);
    public static final b C4 = new b("FINDER_LIVE_UPDATE_CLOUD_MIXTURE_PARAMS", 218);
    public static final b D4 = new b("FINDER_LIVE_ALLOWANCE_BUBBLE_PAY_SUCCESS", 219);
    public static final b E4 = new b("FINDER_LIVE_ALLOWANCE_BUBBLE_OPEN_SUCCESS", 220);
    public static final b F4 = new b("FINDER_LIVE_ALLOWANCE_BUBBLE_OPEN_FAILED", TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
    public static final b G4 = new b("FINDER_LIVE_ALLOWANCE_BUBBLE_OPEN_GUIDE", 222);
    public static final b H4 = new b("FINDER_LIVE_CHARGE_PAY_SUCESS", 223);
    public static final b I4 = new b("FINDER_LIVE_CHARGE_FREE_TIME_OVER", 224);
    public static final b J4 = new b("FINDER_LIVE_TRANSMIT_TO_CHAT_GROUP", 225);
    public static final b K4 = new b("FINDER_LIVE_TRANSMIT_TO_CHAT_GROUP_RESPONSE", j.CTRL_INDEX);
    public static final b L4 = new b("FINDER_LIVE_FANS_CLUB_JOIN_SUCCESSFUL", 227);
    public static final b M4 = new b("FINDER_LIVE_FANS_CLUB_JOIN_FAILED", la.CTRL_INDEX);
    public static final b N4 = new b("FINDER_LIVE_MUTE_PK_ANCHOR_USER", 229);
    public static final b O4 = new b("FINDER_LIVE_UPDATE_LINK_LIST", a1.CTRL_INDEX);
    public static final b P4 = new b("FINDER_LIVE_COMMENT_CHANGE_TO_MIC_INTERCOM", z0.CTRL_INDEX);
    public static final b Q4 = new b("FINDER_LIVE_HANDLE_MIC_INTERCOM_ANCHOR_SEI_INFO", b0.CTRL_INDEX);
    public static final b R4 = new b("FINDER_LIVE_REHEARSAL_BUBBLE_SHOWN", 233);
    public static final b S4 = new b("FINDER_LIVE_REHEARSAL_BUBBLE_CLOSED", 234);
    public static final b T4 = new b("FINDER_LIVE_INIT_BOX_INFO", 235);
    public static final b U4 = new b("FINDER_LIVE_UPDATE_BOX_INFO", i6.CTRL_INDEX);
    public static final b V4 = new b("FINDER_LIVE_SWITCH_BOX", 237);
    public static final b W4 = new b("FINDER_LIVE_INIT_SHOP_BOX_INFO", 238);
    public static final b X4 = new b("FINDER_LIVE_SHOPPING_OPEN_PRICE", 239);
    public static final b Y4 = new b("FINDER_LIVE_SHORT_CUT_WORDING_EXPOSE_UPDATE", 240);

    static {
        b[] bVarArrH = h();
        Z4 = bVarArrH;
        wh5.b.a(bVarArrH);
    }

    public b(String str, int i16) {
    }

    public static final /* synthetic */ b[] h() {
        return new b[]{f3746d, f3750e, f3754f, f3758g, f3762h, f3766i, f3780m, f3784n, f3788o, f3792p, f3798q, f3803r, f3808s, f3813t, f3818u, f3823v, f3828w, f3833x, f3839y, f3845z, A, B, C, D, E, F, G, H, I, f3736J, K, L, M, N, P, Q, R, S, T, U, V, W, X, Y, Z, f3793p0, f3834x0, f3840y0, f3776l1, f3794p1, f3799q1, f3804r1, f3809s1, f3814t1, f3819u1, f3824v1, f3829w1, f3835x1, f3841y1, f3846z1, A1, B1, C1, D1, E1, F1, G1, H1, I1, J1, K1, L1, M1, N1, O1, P1, Q1, R1, S1, T1, U1, V1, W1, X1, Y1, Z1, f3737a2, f3740b2, f3743c2, f3747d2, f3751e2, f3755f2, f3759g2, f3763h2, f3767i2, f3770j2, f3773k2, f3777l2, f3781m2, f3785n2, f3789o2, f3795p2, f3800q2, f3805r2, f3810s2, f3815t2, f3820u2, f3825v2, f3830w2, f3836x2, f3842y2, f3847z2, A2, B2, C2, D2, E2, F2, G2, H2, I2, J2, K2, L2, M2, N2, O2, P2, Q2, R2, S2, T2, U2, V2, W2, X2, Y2, Z2, f3738a3, f3741b3, f3744c3, f3748d3, f3752e3, f3756f3, f3760g3, f3764h3, f3768i3, f3771j3, f3774k3, f3778l3, f3782m3, f3786n3, f3790o3, f3796p3, f3801q3, f3806r3, f3811s3, f3816t3, f3821u3, f3826v3, f3831w3, f3837x3, f3843y3, f3848z3, A3, B3, C3, D3, E3, F3, G3, H3, I3, J3, K3, L3, M3, N3, O3, P3, Q3, R3, S3, T3, U3, V3, W3, X3, Y3, Z3, f3739a4, f3742b4, f3745c4, f3749d4, f3753e4, f3757f4, f3761g4, f3765h4, f3769i4, f3772j4, f3775k4, f3779l4, f3783m4, f3787n4, f3791o4, f3797p4, f3802q4, f3807r4, f3812s4, f3817t4, f3822u4, f3827v4, f3832w4, f3838x4, f3844y4, f3849z4, A4, B4, C4, D4, E4, F4, G4, H4, I4, J4, K4, L4, M4, N4, O4, P4, Q4, R4, S4, T4, U4, V4, W4, X4, Y4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) Z4.clone();
    }
}
