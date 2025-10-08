package qo4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import nt0.l8;
import org.json.JSONObject;
import tq4.rf;
import wq4.d7;
import wq4.ej5;
import wq4.nc6;
import wq4.qt0;

/* loaded from: classes9.dex */
public abstract class x {

    /* renamed from: a */
    public static final String f338566a = "https://" + w9.a(R.string.fyn) + "/deeplink/noaccess#wechat_redirect";

    /* renamed from: b */
    public static boolean f338567b = false;

    /* renamed from: c */
    public static String f338568c = "";

    /* renamed from: d */
    public static final Map f338569d;

    static {
        HashMap map = new HashMap();
        f338569d = map;
        map.put("weixin://", 0L);
        map.put("weixin://dl/stickers", 1L);
        map.put("weixin://dl/games", 2L);
        map.put("weixin://dl/moments", 4L);
        map.put("weixin://dl/add", 8L);
        map.put("weixin://dl/shopping", 16L);
        map.put("weixin://dl/groupchat", 32L);
        map.put("weixin://dl/scan", 64L);
        map.put("weixin://dl/profile", 128L);
        map.put("weixin://dl/settings", 256L);
        map.put("weixin://dl/general", 512L);
        map.put("weixin://dl/help", 1024L);
        map.put("weixin://dl/notifications", 2048L);
        map.put("weixin://dl/terms", 4096L);
        map.put("weixin://dl/chat", 8192L);
        map.put("weixin://dl/features", 16384L);
        map.put("weixin://dl/clear", 32768L);
        map.put("weixin://dl/feedback", 65536L);
        map.put("weixin://dl/faq", 131072L);
        map.put("weixin://dl/recommendation", 262144L);
        map.put("weixin://dl/groups", 524288L);
        map.put("weixin://dl/tags", 1048576L);
        map.put("weixin://dl/officialaccounts", 2097152L);
        map.put("weixin://dl/posts", 4194304L);
        map.put("weixin://dl/favorites", 8388608L);
        map.put("weixin://dl/privacy", 16777216L);
        map.put("weixin://dl/security", 33554432L);
        map.put("weixin://dl/wallet", 67108864L);
        map.put("weixin://dl/businessPay", 134217728L);
        map.put("weixin://dl/businessPay/", 134217728L);
        map.put("weixin://dl/wechatout", 268435456L);
        map.put("weixin://dl/protection", 1073741824L);
        map.put("weixin://dl/card", 2147483648L);
        map.put("weixin://dl/about", 1125899906842624L);
        map.put("weixin://dl/blacklist", 4294967296L);
        map.put("weixin://dl/textsize", 8589934592L);
        map.put("weixin://dl/sight", 17179869184L);
        map.put("weixin://dl/languages", 34359738368L);
        map.put("weixin://dl/chathistory", 68719476736L);
        map.put("weixin://dl/bindqq", 137438953472L);
        map.put("weixin://dl/bindmobile", 274877906944L);
        map.put("weixin://dl/bindemail", 549755813888L);
        map.put("weixin://dl/securityassistant", 1099511627776L);
        map.put("weixin://dl/broadcastmessage", 2199023255552L);
        map.put("weixin://dl/setname", 4398046511104L);
        map.put("weixin://dl/myQRcode", 8796093022208L);
        map.put("weixin://dl/myaddress", 17592186044416L);
        map.put("weixin://dl/hidemoments", 35184372088832L);
        map.put("weixin://dl/blockmoments", 70368744177664L);
        map.put("weixin://dl/stickersetting", 140737488355328L);
        map.put("weixin://dl/log", 281474976710656L);
        map.put("weixin://dl/wechatoutcoupon", 562949953421312L);
        map.put("weixin://dl/wechatoutshare", 18014398509481984L);
        map.put("weixin://dl/personalemoticon", 4503599627370496L);
        map.put("weixin://dl/designeremoji", 9007199254740992L);
        map.put("weixin://dl/jumpWxa/", 576460752303423489L);
        map.put("weixin://dl/offlinepay/", 576460752303423490L);
        map.put("weixin://dl/channels/shareVideo/", 576460752303423492L);
        map.put("weixin://dl/channels/profile/", 576460752303423496L);
        map.put("weixin://dl/channels/live/", 576460752303423504L);
        map.put("weixin://dl/channels/feed/", 576460752303423520L);
        map.put("weixin://dl/customerService/", 576460752303423552L);
        map.put("weixin://dl/channels/openEvent/", 576460752303423744L);
        map.put("weixin://dl/channels/startLive/", 576460752303423616L);
        map.put("weixin://dl/channels/bind/", 576460752303423745L);
        map.put("weixin://dl/finder_home", 576460752303427584L);
        map.put("weixin://dl/teenmode_intro", 1152921504606846976L);
        map.put("weixin://dl/opensdkGeta8Key/", 2305843009213693952L);
    }

    public static j11.z0 a(Context context, i0 i0Var) {
        if (i0Var instanceof j0) {
            return new g0(context, new f0((j0) i0Var));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.String r5) {
        /*
            java.lang.String r0 = "weixin://dl/wechatout"
            boolean r0 = r5.equals(r0)
            r1 = 0
            if (r0 != 0) goto L1c
            java.lang.String r0 = "weixin://dl/wechatoutcoupon"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L1c
            java.lang.String r0 = "weixin://dl/wechatoutshare"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L81
        L1c:
            boolean r5 = rg0.j1.a()
            r0 = 1
            if (r5 == 0) goto L59
            java.lang.Class<eo4.e> r5 = eo4.e.class
            wg0.a r5 = rg0.j1.s(r5)
            eo4.e r5 = (eo4.e) r5
            com.tencent.mm.plugin.zero.a r5 = (com.tencent.mm.plugin.zero.a) r5
            ho.j r5 = r5.b()
            java.lang.String r2 = "WCOEntranceSwitch"
            int r5 = r5.b(r2, r1)
            if (r5 <= 0) goto L4a
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r5.x(r2, r3)
            r5 = r0
            goto L5a
        L4a:
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r5.x(r2, r3)
        L59:
            r5 = r1
        L5a:
            if (r5 != 0) goto L81
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r5.setFlags(r1)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r2 = "com.tencent.mm.plugin.webview.ui.tools.WebViewUI"
            r5.setClassName(r1, r2)
            java.lang.String r1 = "rawUrl"
            java.lang.String r2 = qo4.x.f338566a
            r5.putExtra(r1, r2)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2 = 0
            java.lang.String r3 = "webview"
            java.lang.String r4 = ".ui.tools.WebViewUI"
            oq4.l.j(r1, r3, r4, r5, r2)
            return r0
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qo4.x.b(java.lang.String):boolean");
    }

    public static boolean c(String str) {
        String strU = u(v(str));
        if (((HashMap) f338569d).containsKey(strU)) {
            return true;
        }
        if (!x8.K0(strU) && strU.startsWith("weixin://dl/business")) {
            return true;
        }
        if ((!x8.K0(strU) && strU.startsWith("weixin://dl/openbusinesswebview")) || r(strU)) {
            return true;
        }
        if (!x8.K0(strU) && strU.startsWith("weixin://biz/")) {
            return true;
        }
        return !x8.K0(strU) && strU.startsWith("weixin://dl/liteapp");
    }

    public static void d(Context context, String str, String str2, int i16, String str3, i0 i0Var) {
        String str4;
        String str5;
        if (x8.K0(str)) {
            str5 = str2;
            str4 = str3;
        } else {
            str4 = str;
            str5 = str2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "doDeepLink url: %s, username: %s", str4, str5);
        if (b(str4)) {
            return;
        }
        if (!str4.isEmpty()) {
            if (str4.equals("weixin://dl/SettingsNotifyRemindSwitch")) {
                Intent intent = new Intent();
                intent.putExtra("HighLightCheckBoxPreference", "settings_new_msg_notification_switch");
                intent.setClassName(a3.f181960a, "com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI");
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29634, 1, 0);
                return;
            }
            if (str4.equals("weixin://dl/SettingsVoIPNotifyRemindSwitch")) {
                Intent intent2 = new Intent();
                intent2.putExtra("HighLightCheckBoxPreference", "settings_new_voip_msg_invite_notification");
                intent2.setClassName(a3.f181960a, "com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29634, 2, 0);
                return;
            }
            if (str4.equals("weixin://dl/RtosWatchLoginUI")) {
                String string = a3.f181960a.getSharedPreferences(a3.e() + "_rtos_account", 0).getString(TPDownloadProxyEnum.USER_MAC, "");
                String strA = l8.f314322c.a("last_avatar_path", "");
                Intent intent3 = new Intent();
                intent3.setFlags(268435456);
                intent3.setClassName(a3.f181960a, "com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI");
                intent3.putExtra(TPDownloadProxyEnum.USER_MAC, string);
                intent3.putExtra("avatar", strA);
                intent3.putExtra("reconnect", true);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/DeepLinkHelper", "doDeepLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/tencent/mm/pluginsdk/DeepLinkHelper$DeepLinkCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
        }
        Object objDa = ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).da(str4, str2, i16, 0, rf.a(), new byte[0]);
        rg0.j1.d().a(233, new y(context, i16, str2, str4, i0Var));
        rg0.j1.d().g((com.tencent.mm.modelbase.n1) objDa);
    }

    public static void e(lf0.g gVar) {
        if (gVar == null) {
            return;
        }
        String strOptString = gVar.optString("package_info");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "package_info is null in invokeData", null);
            return;
        }
        try {
            lf0.e eVar = new lf0.e(strOptString);
            if (eVar.length() <= 0) {
                return;
            }
            String str = rg0.j1.u().h() + "TempMiniProgram/";
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < eVar.length(); i16++) {
                lf0.g gVar2 = new lf0.g(eVar.getString(i16));
                String strOptString2 = gVar2.optString("downloadUrl");
                long jOptLong = gVar2.optLong("expireTime");
                String strOptString3 = gVar2.optString("extraBytes");
                String strOptString4 = gVar2.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                String strOptString5 = gVar2.optString("fileMd5");
                if (!x8.K0(strOptString5) && !x8.K0(strOptString2) && !x8.K0(strOptString4) && !x8.K0(strOptString3) && jOptLong > 0) {
                    if (strOptString4.startsWith("content") && w6.k(strOptString4)) {
                        if (!w6.k(str)) {
                            w6.v(str);
                        }
                        String str2 = str + x8.z1("%s.%s", strOptString5, w6.o(strOptString4));
                        if (w6.d(strOptString4, str2, false) <= 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkHelper", "file copy failed", null);
                        } else {
                            byte[] bArrH = x8.h(strOptString3);
                            g91.e eVar2 = new g91.e();
                            eVar2.b(bArrH);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", eVar2.toString(), null);
                            eVar2.f236845m = jOptLong;
                            eVar2.f236843h = strOptString5;
                            eVar2.f236844i = strOptString2;
                            arrayList.add(new Pair(eVar2, str2));
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "file not Exists, path = %s", strOptString4);
                    }
                }
            }
            ((f91.h) ((g91.f) bv4.n0.c(g91.f.class))).da(arrayList);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkHelper", e16.getMessage(), null);
        }
    }

    public static void f(Context context, String str, int i16, Bundle bundle, i0 i0Var, String str2, String str3) {
        g(context, str, i16, bundle, i0Var, str2, str3, false);
    }

    public static void g(Context context, String str, int i16, Bundle bundle, i0 i0Var, String str2, String str3, boolean z16) {
        LinkedList linkedList = new LinkedList();
        d7 d7Var = new d7();
        if (!x8.K0(str2) && !x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "package name = %s, package signature = %s", str2, str3);
            d7Var.f397205e = str2;
            d7Var.f397204d = str3;
            linkedList.add(d7Var);
        }
        if (b(str)) {
            return;
        }
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.i1 i1Var = new com.tencent.mm.modelsimple.i1(str, i16, linkedList);
        if (str.startsWith("weixin://dl/channels/shareVideo/") && bundle != null) {
            String string = bundle.getString("key_finder_share_video_jump_info_string", "");
            if (!x8.K0(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    int iOptInt = jSONObject.optInt("jumpType");
                    jSONObject.remove("jumpType");
                    JSONObject jSONObjectK = i1Var.K(iOptInt, jSONObject);
                    if (jSONObjectK == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneTranslateLink", "setFinderJumpInfo jumpInfo invalid", null);
                    } else {
                        i1Var.f67206f = jSONObjectK.toString();
                        jSONObjectK.remove("jumpType");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTranslateLink", "setFinderJumpInfo finderJumpInfo: %s, jumpInfo: %s", string, jSONObjectK);
                        ej5 ej5Var = new ej5();
                        qt0 qt0Var = new qt0();
                        ej5Var.f398237d = qt0Var;
                        qt0Var.f408484d = iOptInt;
                        qt0Var.f408485e = jSONObjectK.toString();
                        ((nc6) i1Var.f67205e.f66620a.f66594a).f405590m = ej5Var;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneTranslateLink", e16, "setFinderComponentInfo exception", new Object[0]);
                }
            }
        }
        rg0.j1.d().a(1200, new b0(i1Var, z16, i0Var, str, bundle, context, i16));
        rg0.j1.d().g(i1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(android.content.Context r9, java.lang.String r10, java.lang.String r11) {
        /*
            boolean r0 = b(r11)
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.String r2 = ""
            r0 = 2131756169(0x7f100489, float:1.9143238E38)
            java.lang.String r3 = r9.getString(r0)
            r4 = 1
            r5 = 1
            r6 = 0
            r1 = r9
            com.tencent.mm.ui.widget.dialog.r3 r0 = tw4.e1.P(r1, r2, r3, r4, r5, r6)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r1 != 0) goto L2f
            boolean r1 = com.tencent.mm.storage.d3.E4(r10)
            if (r1 == 0) goto L26
            r10 = 7
            goto L30
        L26:
            boolean r10 = nt0.b2.E(r10)
            if (r10 == 0) goto L2f
            r10 = 9
            goto L30
        L2f:
            r10 = 6
        L30:
            r3 = r10
            qo4.h0 r5 = new qo4.h0
            r5.<init>(r0, r9)
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r9
            r2 = r11
            g(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qo4.x.h(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public static Intent i(String str, Context context) {
        if (context != null && !x8.K0(str) && str.startsWith("weixin://dl/businessPay")) {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("reqkey");
                String queryParameter2 = uri.getQueryParameter("appid");
                if (!x8.K0(queryParameter)) {
                    PayInfo payInfo = new PayInfo();
                    payInfo.f181654m = queryParameter;
                    payInfo.f181656o = queryParameter2;
                    payInfo.f181649e = 36;
                    payInfo.f181652h = false;
                    Intent intent = new Intent();
                    intent.putExtra("key_pay_info", payInfo);
                    if (context instanceof Activity) {
                        intent.putExtra("key_context_hashcode", context.hashCode());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "startPay context %s %s", context, Integer.valueOf(context.hashCode()));
                    }
                    if (nt0.w1.J()) {
                        oq4.l.n(context, "wallet_payu", ".pay.ui.WalletPayUPayUI", intent, 1);
                    } else {
                        oq4.l.n(context, "wallet", ".pay.ui.WalletPayUI", intent, 1);
                    }
                    return intent;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DeepLinkHelper", "reqkey null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DeepLinkHelper", "payUri null", null);
            }
        }
        return null;
    }

    public static void j(Context context, int i16) {
        String string = (com.tencent.mm.sdk.platformtools.a0.f181956k || !com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN")) ? com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK") ? context.getString(R.string.la1) : com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") ? context.getString(R.string.la2) : context.getString(R.string.la3) : context.getString(R.string.la0);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("show_feedback", false);
        intent.putExtra("KShowFixToolsBtn", true);
        intent.putExtra("geta8key_session_id", i16);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void k(Context context, int i16) {
        String string = (com.tencent.mm.sdk.platformtools.a0.f181956k || !(com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW"))) ? context.getString(R.string.l8h) : context.getString(R.string.l8g);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("show_feedback", false);
        intent.putExtra("KShowFixToolsBtn", true);
        intent.putExtra("geta8key_session_id", i16);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void l(Context context, String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkHelper", "cpan gotoLoginUI url is null. finish", null);
            return;
        }
        if (!str.startsWith("weixin://dl/login/phone_view")) {
            if (!str.startsWith("weixin://dl/login/common_view")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkHelper", "cpan gotoLoginUI url not Correct:%s", str);
                return;
            }
            String queryParameter = Uri.parse(str).getQueryParameter(d4.COL_USERNAME);
            Intent intent = new Intent();
            intent.putExtra("login_username", queryParameter);
            intent.putExtra("from_deep_link", true);
            intent.addFlags(268435456);
            oq4.l.j(context, "account", ".ui.LoginUI", intent, null);
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter2 = uri.getQueryParameter("cc");
        String queryParameter3 = uri.getQueryParameter("num");
        Intent intent2 = new Intent();
        intent2.putExtra("couttry_code", queryParameter2);
        intent2.putExtra("input_mobile_number", queryParameter3);
        intent2.putExtra("from_deep_link", true);
        intent2.putExtra("mobile_input_purpose", 1);
        intent2.addFlags(268435456);
        oq4.l.j(context, "account", ".ui.MobileInputUI", intent2, null);
    }

    public static boolean m(Context context, String str) {
        return n(context, str, null, 0, null, rf.a(), new byte[0], null);
    }

    public static boolean n(Context context, String str, Intent intent, int i16, Bundle bundle, int i17, byte[] bArr, String str2) {
        return o(context, str, intent, i16, bundle, i17, bArr, str2, 0, "", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:1149:0x0ce7 A[Catch: Exception -> 0x0cf6, TRY_LEAVE, TryCatch #5 {Exception -> 0x0cf6, blocks: (B:1142:0x0cbf, B:1144:0x0cc9, B:1147:0x0cdb, B:1149:0x0ce7, B:1146:0x0cd8), top: B:1457:0x0cbf }] */
    /* JADX WARN: Removed duplicated region for block: B:1151:0x0cf3  */
    /* JADX WARN: Removed duplicated region for block: B:1162:0x0d08  */
    /* JADX WARN: Removed duplicated region for block: B:1177:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:1178:0x0da9  */
    /* JADX WARN: Removed duplicated region for block: B:1181:0x0db5  */
    /* JADX WARN: Removed duplicated region for block: B:1182:0x0dc2  */
    /* JADX WARN: Removed duplicated region for block: B:1227:0x0f80  */
    /* JADX WARN: Removed duplicated region for block: B:1249:0x10a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:832:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x07aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(android.content.Context r39, java.lang.String r40, android.content.Intent r41, int r42, android.os.Bundle r43, int r44, byte[] r45, java.lang.String r46, int r47, java.lang.String r48, qo4.i0 r49) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 6200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qo4.x.o(android.content.Context, java.lang.String, android.content.Intent, int, android.os.Bundle, int, byte[], java.lang.String, int, java.lang.String, qo4.i0):boolean");
    }

    public static boolean p(Context context, String str, Intent intent, int i16, Bundle bundle, int i17, byte[] bArr, String str2, int i18, String str3, i0 i0Var) {
        String string;
        p70.e deepLinkSource = p70.e.f325554d;
        if (bundle != null && (string = bundle.getString("IDeepLinkService.DeepLinkSource")) != null && string.length() > 0) {
            try {
                deepLinkSource = p70.e.valueOf(string);
            } catch (Exception unused) {
            }
        }
        p70.g gVar = new p70.g();
        gVar.f325556a = i16;
        gVar.f325557b = i17;
        gVar.f325558c = bArr;
        gVar.f325559d = intent;
        gVar.f325560e = str2;
        gVar.f325561f = i18;
        gVar.f325562g = str3;
        gVar.f325563h = bundle;
        x$$a x__a = i0Var != null ? new x$$a(i0Var) : null;
        xt.c0 c0Var = (xt.c0) ((p70.i) bv4.n0.c(p70.i.class));
        c0Var.getClass();
        kotlin.jvm.internal.o.g(deepLinkSource, "deepLinkSource");
        kotlin.jvm.internal.o.g(context, "context");
        Uri uri = str != null ? Uri.parse(str) : null;
        if (uri == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkService", "handleDeepLink, uri parse failed, uriStr: " + str, null);
            return false;
        }
        String strFa = c0Var.Fa(uri);
        if (strFa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkService", "handleDeepLink, uriPrefix decode failed, uriStr: " + str + ", uri: " + uri, null);
            return false;
        }
        to4.i iVar = (to4.i) ((HashMap) xt.c0.f427520m).get(strFa);
        if (iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkService", "handleDeepLink, handler not found, uriStr: " + str + ", uri: " + uri + ", uriPrefix: " + strFa, null);
            return false;
        }
        boolean zA = iVar.a(deepLinkSource, context, uri, gVar, x__a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkService", "handleDeepLink, uriStr: " + str + ", handler: " + iVar + ", result: " + zA, null);
        return zA;
    }

    public static boolean q(String str, long j16) {
        if (!x8.K0(str)) {
            String strU = u(str);
            HashMap map = (HashMap) f338569d;
            long jLongValue = map.containsKey(strU) ? ((Long) map.get(strU)).longValue() : -1L;
            if (jLongValue != -1 && (jLongValue == 0 || (jLongValue & j16) == jLongValue)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(String str) {
        return !x8.K0(str) && (str.startsWith("weixin://dl/jumpFakeWxa/") || str.startsWith("weixin://dl/openNativeView/") || str.startsWith("weixin://dl/openLiteApp/"));
    }

    public static boolean s(Uri uri) {
        if (uri == null) {
            return false;
        }
        return uri.toString().startsWith("weixin://dl/business/tempsession/") || uri.toString().startsWith("weixin://dl/businessTempSession/");
    }

    public static boolean t(Uri uri) {
        if (uri == null || !ue.a0.d(uri.toString(), "weixin://dl/")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("ticket");
        if (x8.K0(queryParameter)) {
            queryParameter = uri.getQueryParameter("t");
        }
        if (x8.K0(queryParameter)) {
            return s(uri);
        }
        return true;
    }

    public static String u(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() + "://" + uri.getHost() + uri.getPath();
    }

    public static String v(String str) {
        String str2 = d9.f182035a;
        if (!ga5.a.f236988a.a() && str.startsWith("wechat://")) {
            str.replace("wechat://", "weixin://");
        }
        return str;
    }
}
