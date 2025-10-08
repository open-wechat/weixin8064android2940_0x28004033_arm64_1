package com.tencent.mm.sdk.platformtools;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;

/* loaded from: classes9.dex */
public enum i9 {
    GlobalScan("pay", 0),
    GlobalAppbrand("mp", 1),
    GlobalWeCom("wecom", 1),
    Global3rdSrv(2),
    HomeMorePayment("pay", 1),
    HomeMoreFeedback(2),
    HomeAppbrandDrawer("mp", 1),
    HomeNotifyMessage("oa", 1),
    HomeServiceOa("oa", 1),
    /* JADX INFO: Fake field, exist only in values array */
    HomeServiceMp("oa", 1),
    HomePluginQQMail("third_party", 2),
    HomePluginSports("cross_data", 1),
    HomePluginWePay("pay", 1),
    HomePluginWeGame("oa", 1),
    ContactNewFriendOa("oa", 1),
    ContactNewFriendWeWeCom("wecom", 1),
    ContactOa("oa", 1),
    ContactWeCom("wecom", 1),
    DiscoveryScanPayCode("pay", 1),
    DiscoveryScanPayReward("pay", 1),
    /* JADX INFO: Fake field, exist only in values array */
    DiscoveryScanSecondary("mp", 1),
    DiscoveryScanFace2Face("pay", 1),
    DiscoveryScanRecognize("cross_data", 1),
    DiscoveryScanTranslate("cross_data", 1),
    /* JADX INFO: Fake field, exist only in values array */
    DiscoveryScanSecondary("secondary", 1),
    DiscoveryScanExtDevice(2),
    DiscoveryChannels("channels", 2),
    DiscoveryChannelsLive("channels", 2),
    DiscoveryShake("cross_data", 1),
    DiscoveryLooks(oa.a.SEARCH, 1),
    DiscoverySearch(oa.a.SEARCH, 1),
    DiscoveryNearby("cross_data", 1),
    DiscoveryNearbyLiveFriends_GP("channels", 2),
    DiscoveryNearbyLiveFriends("cross_data", 1),
    DiscoveryShop("third_party", 1),
    DiscoveryGame("third_party", 1),
    DiscoveryAppbrand("mp", 1),
    DiscoveryWeChatOut("wechat_out", 1),
    DiscoveryTing(oa.a.SEARCH, 1),
    MePayment("pay", 1),
    MeCouponCard("pay", 1),
    MeAvatarAddress("pay", 1),
    MeAvatarInvoiceTitle("pay", 1),
    MeAvatarWeChatId(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    MeSetSecurityVoicePrint(2),
    MeSetSecurityQQ(2),
    MeSetSecurityFacebook(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    MeSetNewMsgChannels("channels", 2),
    MeSetPrivacyAddByQQ(2),
    MeSetPrivacyPermissions("open", 1),
    MeSetAboutIntros(2),
    MeSetPlugin(2),
    MeSetDiscoveryChannels(0),
    MeSetDiscoveryFinderLive(0),
    MeSetDiscoveryShake(0),
    MeSetDiscoveryLooks(0),
    MeSetDiscoverySearch(0),
    MeSetDiscoveryNearby(0),
    MeSetDiscoveryNearbyLiveFriends(0),
    MeSetDiscoveryNearbyLiveFriendsPerson(0),
    MeSetDiscoveryShop(0),
    MeSetDiscoveryGame(0),
    MeSetDiscoveryAppbrand(0),
    MeSetDiscoveryWeChatOut(0),
    MeSetDiscoveryTing(0),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv(2),
    LoginPasswordReset(0),
    ContextTranslate("cross_data", 1),
    ContextSearch(oa.a.SEARCH, 1),
    SessionSpeech2TextSnd("cross_data", 1),
    /* JADX INFO: Fake field, exist only in values array */
    SessionSpeech2TextRcv("cross_data", 1),
    SessionMusic("cross_data", 1),
    SessionLocation("cross_data", 1),
    SessionAppbrand("mp", 1),
    SessionOa("oa", 1),
    SessionLuckyMoney("pay", 1),
    SessionPayment("pay", 1),
    SessionCouponCard("pay", 1),
    SessionGroupTools("mp", 1),
    SessionGroupSolitaire("mp", 0),
    SessionGroupLive("live", 1),
    SessionChannels("channels", 2),
    SessionVoiceMsg("cross_data", 1),
    PaymentH5Jsb("pay", 1),
    PaymentAppbrandJsb("pay", 1),
    PaymentOpenSdk("pay", 1),
    MomentChannels("channels", 2),
    MomentAds("ads", 1),
    /* JADX INFO: Fake field, exist only in values array */
    MomentApprand("mp", 1),
    /* JADX INFO: Fake field, exist only in values array */
    Unknown("unknownKey", "unknownGroup", 2);


    /* renamed from: d */
    public final int f182287d;

    /* renamed from: e */
    public final String f182288e;

    /* renamed from: EF10 */
    i9 HomeServiceMp;

    /* renamed from: EF3 */
    i9 DiscoveryScanSecondary;

    /* renamed from: EF3 */
    i9 DiscoveryScanSecondary;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF0 */
    i9 SessionSpeech2TextRcv;

    /* renamed from: EF1288 */
    i9 MomentApprand;

    /* renamed from: EF1307 */
    i9 Unknown;

    i9(int i16) {
        this.f182288e = "";
        this.f182287d = i16;
    }

    public static boolean i(int i16) {
        String str = d9.f182035a;
        if (ga5.a.f236988a.a()) {
            return false;
        }
        boolean z16 = i16 == 2;
        m2.j("MicroMsg.WeChatBrands", "Business.Entry#isBanned = " + z16, null);
        return z16;
    }

    public static boolean m(i9 i9Var) {
        if (i9Var == SessionLocation) {
            return eo.q.b("xmap");
        }
        if (i9Var == MomentAds) {
            return eo.q.b("pag");
        }
        if (i9Var.f182288e.equals("channels") || i9Var.f182288e.equals("live")) {
            return eo.q.b("live_sdk");
        }
        return true;
    }

    public static boolean o(int i16) {
        String str = d9.f182035a;
        if (ga5.a.f236988a.a()) {
            return false;
        }
        boolean z16 = i16 != 0;
        m2.j("MicroMsg.WeChatBrands", "Business.Entry#isRestricted = " + z16, null);
        return z16;
    }

    public static boolean p(int i16) {
        String str = d9.f182035a;
        if (ga5.a.f236988a.a()) {
            return false;
        }
        boolean z16 = i16 == 1;
        m2.j("MicroMsg.WeChatBrands", "Business.Entry#signRequsted = " + z16, null);
        return z16;
    }

    public boolean h() {
        return !m(this) || i(this.f182287d);
    }

    public boolean j(Context context) {
        return k(context, null);
    }

    public boolean k(Context context, f4.a aVar) {
        if (m(this)) {
            String str = d9.f182035a;
            if (ga5.a.f236988a.a() || !((Boolean) j9.f182303a.apply(this)).booleanValue()) {
                return true;
            }
            if (!((Boolean) j9.f182304b.apply(this)).booleanValue()) {
                return false;
            }
        }
        h9 h9Var = new h9(context, aVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            h9Var.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(h9Var);
        }
        return false;
    }

    public boolean l(Context context, f4.a aVar) {
        if (!m(this)) {
            return false;
        }
        String str = d9.f182035a;
        if (ga5.a.f236988a.a() || !((Boolean) j9.f182303a.apply(this)).booleanValue()) {
            return true;
        }
        if (!(context instanceof Activity) || !((Boolean) j9.f182304b.apply(this)).booleanValue() || aVar == null) {
            return false;
        }
        aVar.accept(j9.f182305c);
        return false;
    }

    public boolean n() {
        return !m(this) || o(this.f182287d);
    }

    i9(String str, int i16) {
        this.f182288e = str;
        this.f182287d = i16;
    }

    i9(String str, String str2, int i16) {
        this.f182288e = str2;
        this.f182287d = i16;
    }
}
