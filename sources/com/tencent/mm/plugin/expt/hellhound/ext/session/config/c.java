package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import com.tencent.mm.sdk.platformtools.m2;
import cy1.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import wk5.n0;
import wq4.ks4;
import wq4.so5;
import wq4.vo5;

/* loaded from: classes14.dex */
public abstract class c {

    /* renamed from: a */
    public static final b f94238a = new b(null);

    /* renamed from: b */
    public static final List f94239b = c0.i(new h("999", "MainUI", c0.d("ChattingUIFragment", "ChattingUI")), new h("998", "MainUI", c0.d("BizConversationUI")), new h("104", "MainUI", c0.d("BizTimeLineUI")), new h("105", "MainUI", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "MainUI", c0.d("AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "LauncherUI", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "LauncherUI", c0.d("AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "MainUI", c0.d("AppBrandLauncherUI")), new h("105", "LauncherUI", c0.d("AppBrandLauncherUI")), new h("105", "WXShortcutEntryActivity", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "AddressUIFragment", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "MvvmAddressUIFragment", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "FindMoreFriendsUI", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("105", "MoreTabUI", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("113", "MainUI", c0.d("ReaderAppUI")), new h("114", "AddressUIFragment", c0.d("FTSMainUI")), new h("114", "MvvmAddressUIFragment", c0.d("FTSMainUI")), new h("147", "FindMoreFriendsUI", c0.d("FTSMainUI")), new h("115", "AddressUIFragment", c0.d("AddMoreFriendsUI")), new h("115", "MvvmAddressUIFragment", c0.d("AddMoreFriendsUI")), new h("116", "AddressUIFragment", c0.d("FMessageConversationUI")), new h("116", "MvvmAddressUIFragment", c0.d("FMessageConversationUI")), new h("117", "AddressUIFragment", c0.d("ChatroomContactUI")), new h("117", "MvvmAddressUIFragment", c0.d("ChatroomContactUI")), new h("118", "AddressUIFragment", c0.d("ContactLabelManagerUI")), new h("118", "MvvmAddressUIFragment", c0.d("ContactLabelManagerUI")), new h("106", "MainUI", c0.d("FTSMainUI")), new h("107", "MainUI", c0.d("SelectContactUI")), new h("107", "AddressUIFragment", c0.d("SelectContactUI")), new h("107", "MvvmAddressUIFragment", c0.d("SelectContactUI")), new h("107", "FindMoreFriendsUI", c0.d("SelectContactUI")), new h("108", "MainUI", c0.d("AddMoreFriendsUI")), new h("108", "AddressUIFragment", c0.d("AddMoreFriendsUI")), new h("108", "MvvmAddressUIFragment", c0.d("AddMoreFriendsUI")), new h("108", "FindMoreFriendsUI", c0.d("AddMoreFriendsUI")), new h("109", "MainUI", c0.d("BaseScanUI")), new h("109", "AddressUIFragment", c0.d("BaseScanUI")), new h("109", "MvvmAddressUIFragment", c0.d("BaseScanUI")), new h("109", "FindMoreFriendsUI", c0.d("BaseScanUI")), new h("110", "MainUI", c0.d("WalletOfflineEntranceUI")), new h("110", "AddressUIFragment", c0.d("WalletOfflineEntranceUI")), new h("110", "MvvmAddressUIFragment", c0.d("WalletOfflineEntranceUI")), new h("110", "FindMoreFriendsUI", c0.d("WalletOfflineEntranceUI")), new h("119", "AddressUIFragment", c0.d("BrandServiceIndexUI")), new h("119", "MvvmAddressUIFragment", c0.d("BrandServiceIndexUI")), new h("120", "AddressUIFragment", c0.d("EnterpriseBizContactListUI")), new h("120", "MvvmAddressUIFragment", c0.d("EnterpriseBizContactListUI")), new h("121", "AddressUIFragment", c0.d("OpenIMAddressUI")), new h("121", "MvvmAddressUIFragment", c0.d("OpenIMAddressUI")), new h("122", "AddressUIFragment", c0.d("ContactInfoUI")), new h("122", "MvvmAddressUIFragment", c0.d("ContactInfoUI")), new h("123", "FindMoreFriendsUI", c0.d("SnsTimeLineUI", "ImproveSnsTimelineUI")), new h("124", "FindMoreFriendsUI", c0.d("BaseScanUI")), new h("125", "FindMoreFriendsUI", c0.d("ShakeReportUI")), new h("126", "FindMoreFriendsUI", c0.d("TopStoryHomeUI")), new h("126", "FindMoreFriendsUI", c0.d("TopStoryHomeAffinityUI")), new h("127", "FindMoreFriendsUI", c0.d("FTSSOSHomeWebViewUI", "WxaLiteAppLiteUI", "MMFTSSOSHomeWebViewUI")), new h("128", "FindMoreFriendsUI", c0.d("NearbyFriendsIntroUI", "NearbyFriendsUI", "NearbyPersonalInfoUI", "NearbyFriendShowSayHiUI")), new h("129", "FindMoreFriendsUI", c0.d("BottleBeachUI")), new h("130", "FindMoreFriendsUI", c0.d("AppBrandPluginUI")), new h("131", "FindMoreFriendsUI", c0.d("WebViewUI", "1", "jd_store")), new h("131", "FindMoreFriendsUI", c0.d("AppBrandLaunchProxyUI", "AppBrandUI", "AppBrandUI1", "AppBrandUI2", "AppBrandUI3", "AppBrandUI4")), new h("132", "FindMoreFriendsUI", c0.d("GameWebViewUI")), new h("132", "FindMoreFriendsUI", c0.d("GameCenterUI")), new h("132", "FindMoreFriendsUI", c0.d("LuggageGameWebViewUI")), new h("133", "FindMoreFriendsUI", c0.d("AppBrandLauncherUI")), new h("134", "MoreTabUI", c0.d("SettingsPersonalInfoUI")), new h("135", "MoreTabUI", c0.d("MallIndexUI", "MallIndexUIv2")), new h("136", "MoreTabUI", c0.d("FavoriteIndexUI")), new h("137", "MoreTabUI", c0.d("SnsUserUI", "AlbumUI")), new h("138", "MoreTabUI", c0.d("CardHomePageNewUI", "CardHomePageUI", "CardIndexUI", "CardInvalidCardUI", "CardViewUI", "ShareCardListUI", "CardHomePageV3UI")), new h("139", "MoreTabUI", c0.d("EmojiStoreV2UI", "MMFlutterActivity")), new h("140", "MoreTabUI", c0.d("SettingsUI")), new h("141", "MoreTabUI", c0.d("StoryCaptureUI", "MMRecordUI")), new h("142", "MoreTabUI", c0.d("StoryGalleryView", "StoryVideoView")), new h("143", "FindMoreFriendsUI", c0.d("FinderTimelineUI")), new h("143", "FindMoreFriendsUI", c0.d("FinderHomeUI")), new h("143", "FindMoreFriendsUI", c0.d("FinderHomeAffinityUI")), new h("143", "FindMoreFriendsUI", c0.d("FinderConversationUI")), new h("143", "AddressUIFragment", c0.d("FinderTimelineUI")), new h("143", "MvvmAddressUIFragment", c0.d("FinderTimelineUI")), new h("143", "FinderHomeUI", c0.d("FinderSelfUI")), new h("996", "FindMoreFriendsUI", c0.d("FinderMultiTaskRouterUI")), new h("996", "ChattingUIFragment", c0.d("FinderMultiTaskRouterUI")), new h("996", "SnsTimeLineUI", c0.d("FinderMultiTaskRouterUI")), new h("160", "FindMoreFriendsUI", c0.d("TingFlutterActivity")), new h("145", "LauncherUI", c0.d("FloatingBall")), new h("146", "LauncherUI", c0.d("VideoActivity")), new h("149", "AddressUIFragment", c0.d("OnlyChatContactMgrUI")), new h("149", "MvvmAddressUIFragment", c0.d("OnlyChatContactMgrUI")), new h("150", "FindMoreFriendsUI", c0.d("NearbyHomeUI", "OccupyFinderUI11", "NearbyUI")), new h("151", "MoreTabUI", c0.d("FinderProfileUI")), new h("152", "FindMoreFriendsUI", c0.d("FinderLiveFindPageUI", "FinderLiveSquareNewEntranceUI")));

    /* renamed from: c */
    public static String f94240c = "";

    /* renamed from: d */
    public static Boolean f94241d;

    /* renamed from: e */
    public static Boolean f94242e;

    /* renamed from: f */
    public static Boolean f94243f;

    /* renamed from: g */
    public static Boolean f94244g;

    /* renamed from: h */
    public static Boolean f94245h;

    public static final void a(ks4 ks4Var) {
        h65.b bVarM;
        b bVar = f94238a;
        if (ks4Var == null || (bVarM = bVar.m(ks4Var.f403407d)) == null || !o.b("999", bVarM.a(0))) {
            return;
        }
        ks4Var.f403407d = bVar.d(ks4Var.f403411h) + '_' + bVarM.a(1);
    }

    public static final String b(String str) {
        return f94238a.a(str);
    }

    public static final boolean c() {
        return f94238a.b();
    }

    public static final String d(long j16, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('_');
        sb6.append(i16);
        return sb6.toString();
    }

    public static final String e(ks4 ks4Var) {
        b bVar = f94238a;
        if (ks4Var == null) {
            return null;
        }
        h65.b bVarM = bVar.m(ks4Var.f403407d);
        if (bVarM == null) {
            return ks4Var.f403407d;
        }
        if (!o.b("999", bVarM.a(0))) {
            String sessionId = ks4Var.f403407d;
            o.f(sessionId, "sessionId");
            return bVar.a(sessionId);
        }
        m2.j("HABBYGE-MALI.HellKSessionConfig", "getRealChatSessionId: " + ks4Var.f403411h, null);
        return bVar.d(ks4Var.f403411h);
    }

    public static final List f(String str, boolean z16) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return null;
        }
        e.a().getClass();
        so5 so5VarA = cy1.e.a();
        if (so5VarA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = so5VarA.f410053d.iterator();
        while (it.hasNext()) {
            vo5 vo5Var = (vo5) it.next();
            if (vo5Var != null && vo5Var.f412697i == 0 && (o.b(vo5Var.f412692d, str) || o.b(vo5Var.f412692d, "-1"))) {
                if (z16 && !vo5Var.f412696h) {
                    vo5Var = null;
                }
                if (vo5Var != null) {
                    arrayList.add(vo5Var);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:410:0x02eb, code lost:
    
        if (wx1.e.c(r28) != false) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0310, code lost:
    
        if (wx1.e.c(r28) != false) goto L257;
     */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String g(android.app.Activity r26, java.lang.String r27, java.lang.String r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.g(android.app.Activity, java.lang.String, java.lang.String, java.util.List):java.lang.String");
    }

    public static final String h(String str) {
        return f94238a.g(str);
    }

    public static final String i(String str) {
        b bVar = f94238a;
        if (str == null) {
            return null;
        }
        if (!n0.y(str, "_", false)) {
            return str;
        }
        List listB0 = n0.b0(str, new String[]{"_"}, false, 0, 6, null);
        return bVar.g((String) listB0.get(0)) + '_' + ((String) listB0.get(1));
    }

    public static final boolean j(String str) {
        b bVar = f94238a;
        if (str == null) {
            return false;
        }
        return o.b("105", bVar.a(str));
    }

    public static final boolean k(String str) {
        b bVar = f94238a;
        if (str == null) {
            return false;
        }
        String strA = bVar.a(str);
        return o.b("999", strA) || bVar.h(strA);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean l() {
        /*
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.b r0 = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a
            java.lang.String r1 = r0.c()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r2 != 0) goto L2c
            r2 = 1
            if (r1 != 0) goto L11
            goto L26
        L11:
            java.lang.String r0 = r0.a(r1)
            java.lang.String r1 = "104"
            boolean r1 = kotlin.jvm.internal.o.b(r1, r0)
            if (r1 != 0) goto L28
            java.lang.String r1 = "998"
            boolean r0 = kotlin.jvm.internal.o.b(r1, r0)
            if (r0 == 0) goto L26
            goto L28
        L26:
            r0 = r3
            goto L29
        L28:
            r0 = r2
        L29:
            if (r0 == 0) goto L2c
            r3 = r2
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.l():boolean");
    }

    public static final boolean m(String str) {
        b bVar = f94238a;
        if (str == null) {
            return false;
        }
        return o.b("145", bVar.a(str));
    }

    public static final String n(ks4 ks4Var) {
        b bVar = f94238a;
        if (ks4Var == null) {
            return null;
        }
        h65.b bVarM = bVar.m(ks4Var.f403407d);
        if (bVarM == null) {
            return ks4Var.f403407d;
        }
        if (!o.b("999", bVarM.a(0))) {
            Object objA = bVarM.a(0);
            if (!(objA instanceof Integer) || -1 != ((Number) objA).intValue()) {
                return ks4Var.f403407d;
            }
        }
        String str = bVar.d(ks4Var.f403411h) + '_' + bVarM.a(1);
        ks4Var.f403407d = str;
        return str;
    }
}
