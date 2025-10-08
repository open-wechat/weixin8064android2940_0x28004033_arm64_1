package aw2;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.model.d0;
import com.tencent.mm.plugin.game.model.h0;
import com.tencent.mm.plugin.game.model.r0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.nl;
import dl.te;
import i40.f0;
import i40.g0;
import j11.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import rd5.t0;
import vt2.s1;
import vv2.e1;
import vv2.v0;

/* loaded from: classes9.dex */
public abstract class f {

    /* renamed from: a */
    public static boolean f10092a = true;

    /* renamed from: b */
    public static volatile q3 f10093b = null;

    /* renamed from: c */
    public static final Object f10094c = new Object();

    /* renamed from: d */
    public static String f10095d = "";

    /* renamed from: e */
    public static HashMap f10096e = null;

    /* renamed from: f */
    public static long f10097f = -1;

    /* renamed from: g */
    public static DisplayMetrics f10098g;

    static {
        new Rect();
        com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH);
    }

    public static lf0.g A(Uri uri, lf0.g gVar) {
        String query = uri.getQuery();
        boolean z16 = x8.f182599a;
        if (query == null) {
            query = "";
        }
        String[] strArrSplit = query.split("&");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return null;
        }
        lf0.g gVar2 = gVar;
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split("=");
            if (strArrSplit2 != null && strArrSplit2.length == 2) {
                if (gVar2 == null) {
                    try {
                        gVar2 = new lf0.g();
                    } catch (JSONException e16) {
                        m2.n("MicroMsg.GameCenterUtil", e16, "JSONException", new Object[0]);
                    }
                }
                gVar.h(strArrSplit2[0], strArrSplit2[1]);
            }
        }
        return gVar;
    }

    public static synchronized void B(String str, float f16) {
        if (x8.K0(str)) {
            return;
        }
        GameMsgDownloadImgEvent gameMsgDownloadImgEvent = new GameMsgDownloadImgEvent();
        te teVar = gameMsgDownloadImgEvent.f51712g;
        teVar.f214156a = 1;
        teVar.f214157b = str;
        gameMsgDownloadImgEvent.e();
        if (gameMsgDownloadImgEvent.f51713h.f214240b) {
            String str2 = gameMsgDownloadImgEvent.f51713h.f214239a + rj.k.g(str.getBytes());
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            fVar.f417285f = str2;
            vu0.a.b().k(str, null, fVar.a(), new h(gameMsgDownloadImgEvent), new i(f16, gameMsgDownloadImgEvent));
        }
    }

    public static void C(String str, boolean z16) {
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.GameCenterUtil", "setNotDisturbMsg, msgRelatedId:%s, flag:%b", str, Boolean.valueOf(z16));
        StringBuilder sb6 = new StringBuilder("NotDisturb_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        String string = sb6.toString();
        if (z16) {
            ((p1) ((s1) n0.c(s1.class))).sa().S0(string, "1".getBytes());
        } else {
            ((p1) ((s1) n0.c(s1.class))).sa().G0(string);
        }
    }

    public static void D(Context context, Intent intent) {
        ut2.c.c();
        if (intent.getIntExtra("game_report_from_scene", 0) == 901) {
            d dVar = b.f10079a;
            c cVar = dVar.f10088c;
            cVar.f10081a = 0L;
            cVar.f10082b = 0L;
            cVar.f10083c = 0L;
            cVar.f10084d = 0L;
            cVar.f10081a = System.currentTimeMillis();
            dVar.f10088c.f10084d = System.currentTimeMillis();
        }
        d0.d((Activity) context, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void E(android.content.Intent r4, android.content.Context r5) {
        /*
            java.lang.String r0 = "rawUrl"
            java.lang.String r0 = r4.getStringExtra(r0)
            java.lang.Class<ud0.l> r1 = ud0.l.class
            bv4.m r1 = bv4.n0.c(r1)
            ud0.l r1 = (ud0.l) r1
            iw1.d0 r2 = iw1.d0.game_luggage
            ud0.i r1 = (ud0.i) r1
            r3 = 1
            boolean r1 = r1.fa(r2, r3)
            r2 = 0
            if (r1 != 0) goto L1d
        L1b:
            r3 = r2
            goto L3f
        L1d:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto L24
            goto L1b
        L24:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = r0.getHost()
            if (r1 == 0) goto L1b
            java.lang.String r0 = r0.getHost()
            r1 = 2131769685(0x7f103955, float:1.9170652E38)
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.w9.a(r1)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1b
        L3f:
            if (r3 == 0) goto L45
            F(r4, r5)
            goto L55
        L45:
            com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent r0 = new com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent
            r0.<init>()
            dl.nl r1 = r0.f51888g
            r1.f213676a = r2
            r1.f213677b = r5
            r1.f213678c = r4
            r0.e()
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.f.E(android.content.Intent, android.content.Context):void");
    }

    public static void F(Intent intent, Context context) {
        NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent = new NotifyGameWebviewOperationEvent();
        nl nlVar = notifyGameWebviewOperationEvent.f51888g;
        nlVar.f213676a = 2;
        nlVar.f213677b = context;
        nlVar.f213678c = intent;
        notifyGameWebviewOperationEvent.e();
    }

    public static LinkedList G(String str) {
        String[] strArrSplit = str.substring(1, str.length() - 1).split(",");
        LinkedList linkedList = new LinkedList();
        for (String str2 : strArrSplit) {
            linkedList.add(str2.trim());
        }
        return linkedList;
    }

    public static void H(String str, String str2, String str3) {
        if (x8.K0(str) || x8.K0(str2)) {
            if (x8.K0(str3)) {
                return;
            }
            Uri uri = Uri.parse(str3);
            if (x8.K0(str)) {
                str = uri.getQueryParameter("wechat_pkgid");
            }
            if (x8.K0(str2)) {
                String queryParameter = uri.getQueryParameter("liteapp");
                if (x8.K0(queryParameter)) {
                    return;
                }
                String[] strArrSplit = queryParameter.split("\\?");
                if (strArrSplit.length == 0) {
                    return;
                }
                str2 = strArrSplit[0].replace("liteapp://", "");
                if (x8.K0(str2)) {
                    return;
                }
            }
        }
        WxaLiteAppInfo wxaLiteAppInfoZb = ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zb(str2);
        d(str, str2, wxaLiteAppInfoZb == null ? null : wxaLiteAppInfoZb.patchId);
    }

    public static boolean I(View view, Context context) {
        if (view.getTag() == null || !(view.getTag() instanceof String)) {
            m2.e("MicroMsg.GameCenterUtil", "Invalid Jump URL", null);
            return false;
        }
        String str = (String) view.getTag();
        if (x8.K0(str)) {
            m2.e("MicroMsg.GameCenterUtil", "Invalid Jump URL", null);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("show_bottom", false);
        E(intent, context);
        return true;
    }

    public static String a(String str, Map map) {
        if (x8.K0(str) || map == null || map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str2, (String) map.get(str2));
        }
        return builderBuildUpon.build().toString();
    }

    public static LinkedList b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            String strTrim = jSONArray.optString(i16).trim();
            if (!x8.K0(strTrim)) {
                linkedList.add(strTrim);
            }
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "MicroMsg.GameCenterUtil"
            android.net.Uri r13 = android.net.Uri.parse(r13)
            java.lang.String r1 = "weapp"
            java.lang.String r13 = r13.getQueryParameter(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            r2 = 0
            if (r1 != 0) goto Lae
            r1 = 0
            android.net.Uri r13 = android.net.Uri.parse(r13)     // Catch: java.lang.Exception -> L98
            java.lang.String r6 = r13.getAuthority()     // Catch: java.lang.Exception -> L98
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r6)     // Catch: java.lang.Exception -> L98
            if (r3 == 0) goto L2a
            java.lang.String r12 = "targetAppId is null"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r12, r1)     // Catch: java.lang.Exception -> L98
            return r2
        L2a:
            java.lang.String r3 = "env_version"
            java.lang.String r3 = r13.getQueryParameter(r3)     // Catch: java.lang.Exception -> L98
            java.lang.String r4 = "path"
            java.lang.String r9 = r13.getQueryParameter(r4)     // Catch: java.lang.Exception -> L98
            if (r3 != 0) goto L3b
            java.lang.String r3 = ""
        L3b:
            int r13 = r3.hashCode()     // Catch: java.lang.Exception -> L98
            r4 = 110628630(0x6980f16, float:5.719821E-35)
            r11 = 1
            if (r13 == r4) goto L55
            r4 = 1559690845(0x5cf6fe5d, float:5.5618016E17)
            if (r13 == r4) goto L4b
            goto L60
        L4b:
            java.lang.String r13 = "develop"
            boolean r13 = r3.equals(r13)     // Catch: java.lang.Exception -> L98
            if (r13 == 0) goto L60
            r13 = r2
            goto L61
        L55:
            java.lang.String r13 = "trial"
            boolean r13 = r3.equals(r13)     // Catch: java.lang.Exception -> L98
            if (r13 == 0) goto L60
            r13 = r11
            goto L61
        L60:
            r13 = -1
        L61:
            r3 = 2
            if (r13 == 0) goto L6a
            if (r13 == r11) goto L68
            r7 = r2
            goto L6b
        L68:
            r7 = r3
            goto L6b
        L6a:
            r7 = r11
        L6b:
            java.lang.String r13 = "jumpWeApp, appId: %s, versionType: %d, path: %s"
            r4 = 3
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L98
            r4[r2] = r6     // Catch: java.lang.Exception -> L98
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L98
            r4[r11] = r5     // Catch: java.lang.Exception -> L98
            r4[r3] = r9     // Catch: java.lang.Exception -> L98
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r4)     // Catch: java.lang.Exception -> L98
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r10 = new com.tencent.mm.plugin.appbrand.report.AppBrandStatObject     // Catch: java.lang.Exception -> L98
            r10.<init>()     // Catch: java.lang.Exception -> L98
            r13 = 1079(0x437, float:1.512E-42)
            r10.f82713f = r13     // Catch: java.lang.Exception -> L98
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.b5> r13 = com.tencent.mm.plugin.appbrand.service.b5.class
            bv4.m r13 = bv4.n0.c(r13)     // Catch: java.lang.Exception -> L98
            com.tencent.mm.plugin.appbrand.service.b5 r13 = (com.tencent.mm.plugin.appbrand.service.b5) r13     // Catch: java.lang.Exception -> L98
            r5 = 0
            r8 = 0
            r3 = r13
            com.tencent.mm.plugin.appbrand.launching.oc r3 = (com.tencent.mm.plugin.appbrand.launching.oc) r3     // Catch: java.lang.Exception -> L98
            r4 = r12
            r3.Fa(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L98
            return r11
        L98:
            r12 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r3 = "checkJumpWeApp: "
            r13.<init>(r3)
            java.lang.String r12 = r12.getMessage()
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r1)
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.f.c(android.content.Context, java.lang.String):boolean");
    }

    public static void d(String str, String str2, String str3) {
        if (x8.K0(str) || x8.K0(str2)) {
            m2.j("MicroMsg.GameCenterUtil", "checkPatchExist fail,pkgId or appId is empty", null);
            return;
        }
        ((t0) t0.f344539d).g(new j(str, str2, str3));
    }

    public static Dialog e(Context context) {
        View viewInflate = View.inflate(context, R.layout.bhf, null);
        h2 h2Var = new h2(context, R.style.hh);
        h2Var.setContentView(viewInflate);
        h2Var.setCancelable(true);
        h2Var.setCanceledOnTouchOutside(false);
        h2Var.setOnCancelListener(new g(h2Var));
        return h2Var;
    }

    public static String f(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        if (!it.hasNext()) {
            return "()";
        }
        StringBuilder sb6 = new StringBuilder("(");
        while (true) {
            sb6.append("\"" + ((String) it.next()).trim() + "\"");
            if (!it.hasNext()) {
                sb6.append(')');
                return sb6.toString();
            }
            sb6.append(',');
        }
    }

    public static String g() {
        e1 e1Var;
        e1 e1Var2;
        String strDa = ((ud0.i) ((ud0.l) n0.c(ud0.l.class))).da(iw1.d0.clicfg_game_center_home_url_android, "");
        if (strDa != null && !x8.K0(strDa.trim())) {
            if (strDa.equals("native")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, 11L, 1L, false);
                return null;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, 10L, 1L, false);
            return strDa;
        }
        com.tencent.mm.plugin.game.commlib.i.e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = com.tencent.mm.plugin.game.commlib.i.f130976a;
        if (getGameCenterGlobalSettingResponse != null && (e1Var2 = getGameCenterGlobalSettingResponse.GameIndexSetting) != null && e1Var2.f386357f == 1) {
            return e1Var2.f386358g;
        }
        com.tencent.mm.plugin.game.commlib.i.s();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse2 = com.tencent.mm.plugin.game.commlib.i.f130976a;
        if (getGameCenterGlobalSettingResponse2 == null || (e1Var = getGameCenterGlobalSettingResponse2.GameIndexSetting) == null || e1Var.f386357f != 1) {
            return null;
        }
        return e1Var.f386358g;
    }

    public static int h(Context context) {
        if (context == null) {
            return 0;
        }
        if (f10098g == null) {
            f10098g = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(f10098g);
        }
        return f10098g.widthPixels;
    }

    public static int i(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.GameCenterUtil", "Null or Nil path", null);
            return 0;
        }
        PackageInfo packageArchiveInfo = a3.f181960a.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo == null) {
            return 0;
        }
        return packageArchiveInfo.versionCode;
    }

    public static int j(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = null;
        if (x8.K0(str)) {
            m2.s("MicroMsg.GameCenterUtil", "Null or Nil packageName", null);
            return 0;
        }
        try {
            packageInfo = a3.f181960a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        } catch (Exception e16) {
            m2.s("MicroMsg.GameCenterUtil", "Exception: %s", e16.toString());
        }
        if (packageInfo == null) {
            return 0;
        }
        return packageInfo.versionCode;
    }

    public static String k(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = null;
        if (x8.K0(str)) {
            m2.s("MicroMsg.GameCenterUtil", "Null or Nil packageName", null);
            return "";
        }
        try {
            packageInfo = a3.f181960a.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception e16) {
            m2.s("MicroMsg.GameCenterUtil", "Exception: %s", e16.toString());
        }
        return packageInfo == null ? "" : packageInfo.versionName;
    }

    public static q3 l() {
        if (f10093b == null) {
            synchronized (f10094c) {
                if (f10093b == null) {
                    f10093b = new q3("SubCoreGameCenter#WorkThread");
                    f65.i.c("SubCoreGameCenter#WorkThread", new ss4.g("SubCoreGameCenter#WorkThread"));
                }
            }
        }
        return f10093b;
    }

    public static boolean m(String str) {
        return ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zb(str) != null;
    }

    public static boolean n(String str) {
        if (x8.K0(str)) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("NotDisturb_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return ((p1) ((s1) n0.c(s1.class))).sa().O0(sb6.toString()) != null;
    }

    public static int o(Context context, String str, String str2, Bundle bundle, int i16) {
        if (!x8.K0(str) && bundle == null) {
            bundle = new Bundle();
        }
        if (!x8.K0(str2)) {
            return v(context, str2, "game_center_detail", null);
        }
        v0 v0VarF = com.tencent.mm.plugin.game.commlib.i.f();
        int i17 = v0VarF != null ? v0VarF.f386829d : 0;
        if (i17 == 2) {
            return p(context, str, i16);
        }
        if (i17 == 1) {
            q(context, bundle);
            return 6;
        }
        String strC0 = x8.c0(context);
        if (x8.K0(strC0) || strC0.toLowerCase().equals("cn")) {
            return p(context, str, i16);
        }
        q(context, bundle);
        return 6;
    }

    public static int p(Context context, String str, int i16) {
        String strA;
        if (x8.K0(str)) {
            return 0;
        }
        v0 v0VarF = com.tencent.mm.plugin.game.commlib.i.f();
        String str2 = v0VarF != null ? v0VarF.f386830e : "";
        if (x8.K0(str2)) {
            strA = w9.a(R.string.fxy) + "/cgi-bin/h5/static/gamecenter/detail.html?appid=" + str;
        } else {
            HashMap map = new HashMap();
            map.put("appid", str);
            if (i16 > 0) {
                map.put(TPDownloadProxyEnum.USER_SSID, String.valueOf(i16));
            }
            strA = a(str2, map);
        }
        return v(context, strA, "game_center_detail", null);
    }

    public static void q(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.game.ui.GameDetailUI2");
        intent.putExtras(bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/game/utils/GameCenterUtil", "jumpGameDetailNative", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/game/utils/GameCenterUtil", "jumpGameDetailNative", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void r(Context context, com.tencent.mm.plugin.game.model.e1 e1Var, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", e1Var.f131850i2.f131888a);
        intent.putExtra("finishviewifloadfailed", true);
        h0 h0Var = e1Var.f131850i2;
        intent.putExtra("show_full_screen", h0Var.f131889b);
        intent.putExtra("disable_progress_bar", h0Var.f131889b);
        int i16 = h0Var.f131890c;
        intent.putExtra("screen_orientation", i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? -1 : 1002 : 1001 : 1 : 0);
        intent.putExtra("geta8key_scene", 32);
        intent.putExtra("KPublisherId", str);
        intent.putExtra("open_game_float", true);
        NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent = new NotifyGameWebviewOperationEvent();
        nl nlVar = notifyGameWebviewOperationEvent.f51888g;
        nlVar.f213676a = 1;
        nlVar.f213677b = context;
        nlVar.f213678c = intent;
        notifyGameWebviewOperationEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void s(final android.content.Context r17, final com.tencent.mm.plugin.game.model.r0 r18, java.lang.String r19, java.lang.String r20, final i40.f0 r21) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.f.s(android.content.Context, com.tencent.mm.plugin.game.model.r0, java.lang.String, java.lang.String, i40.f0):void");
    }

    public static void t(Context context, String str, lf0.g gVar, r0 r0Var, f0 f0Var) throws JSONException {
        boolean z16;
        Bundle bundle = new Bundle();
        String str2 = "";
        try {
            bundle.putString("appId", str);
            if (gVar.has(WxaLiteAppInfo.KEY_PAGE)) {
                bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, gVar.getString(WxaLiteAppInfo.KEY_PAGE));
            }
            if (gVar.has("query")) {
                bundle.putString("query", gVar.a("query").toString());
            }
            if (str.contains("?")) {
                bundle.putString("pkgId", str.split("\\?")[1]);
            }
            if (gVar.has("isTransparent")) {
                bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, gVar.getBoolean("isTransparent"));
            }
            if (gVar.has("pageOrientation")) {
                bundle.putString("pageOrientation", "portrait");
            }
            if (gVar.has("isHalfScreen")) {
                z16 = gVar.getBoolean("isHalfScreen");
                if (z16) {
                    bundle.putBoolean("isHalfScreen", true);
                }
            } else {
                z16 = false;
            }
            if (gVar.has("heightPercent")) {
                bundle.putDouble("heightPercent", gVar.getDouble("heightPercent"));
            }
            if (gVar.has("enableDragToCloseInHalfScreen")) {
                Boolean boolValueOf = Boolean.valueOf(gVar.getBoolean("enableDragToCloseInHalfScreen"));
                if (z16) {
                    bundle.putBoolean("enableDragToCloseInHalfScreen", boolValueOf.booleanValue());
                }
            }
            if (gVar.has("isForbidRightGesture")) {
                bundle.putBoolean("forbidRightGesture", gVar.getBoolean("isForbidRightGesture"));
            }
            lf0.g gVarB = gVar.b("keepAlive");
            if (gVarB != null) {
                bundle.putInt("keepAliveSeconds", gVarB.optInt("seconds", 0));
            }
            if (gVar.has("ignoreAlive")) {
                bundle.putInt("ignoreAlive", gVarB.optInt("seconds", 0));
            }
            if (gVar.has("preInjectData")) {
                String string = gVar.getString("preInjectData");
                try {
                    if (!x8.K0(string)) {
                        bundle.putString("preInjectData", string);
                    }
                    str2 = string;
                } catch (JSONException e16) {
                    e = e16;
                    str2 = string;
                    m2.n("MicroMsg.GameCenterUtil", e, "JSONException", new Object[0]);
                    y(context, r0Var, 0, str2, bundle, f0Var);
                }
            }
            if (gVar.has("withDownloadLoading")) {
                bundle.putBoolean("withDownloadLoading", gVar.getBoolean("withDownloadLoading"));
            }
            if (gVar.has("entranceStoreData")) {
                bundle.putString("entranceStoreData", gVar.getString("entranceStoreData"));
            }
            if (gVar.has("fromFindGameEntrance")) {
                bundle.putBoolean("fromFindGameEntrance", gVar.getBoolean("fromFindGameEntrance"));
            }
            if (gVar.has("pkgId")) {
                bundle.putString("pkgId", gVar.getString("pkgId"));
            }
        } catch (JSONException e17) {
            e = e17;
        }
        y(context, r0Var, 0, str2, bundle, f0Var);
    }

    public static int u(Context context, String str) {
        return v(context, str, null, null);
    }

    public static int v(Context context, String str, String str2, String str3) {
        if (x8.K0(str)) {
            return 0;
        }
        if (c(context, str)) {
            return 30;
        }
        Intent intent = new Intent();
        intent.putExtra("game_pre_inject_data", str3);
        intent.putExtra("rawUrl", str);
        intent.putExtra("show_bottom", false);
        intent.putExtra("geta8key_scene", 32);
        intent.putExtra("KPublisherId", str2);
        E(intent, context);
        return 7;
    }

    public static void w(Context context, String str, String str2, int i16) {
        w0 w0Var = new w0();
        w0Var.f275952b = str;
        w0Var.f275960f = str2;
        w0Var.f275954c = i16;
        w0Var.f275967k = 1079;
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
    }

    public static int x(Context context, JumpInfo jumpInfo, int i16, String str) {
        HalfScreen halfScreen = jumpInfo.half_screen;
        if (halfScreen != null) {
            int i17 = halfScreen.type;
            if (i17 == 1) {
                com.tencent.mm.plugin.game.commlib.util.n.a(context, jumpInfo.jump_url, i16, true, halfScreen.screen_height_dp, -1.0f, "", str);
                return 2;
            }
            if (i17 == 2) {
                com.tencent.mm.plugin.game.commlib.util.n.a(context, jumpInfo.jump_url, i16, true, 0, halfScreen.screen_height_percent, "", str);
                return 2;
            }
        }
        return v(context, jumpInfo.jump_url, null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(android.content.Context r13, com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r14, int r15, java.lang.String r16, android.os.Bundle r17, i40.f0 r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.f.y(android.content.Context, com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo, int, java.lang.String, android.os.Bundle, i40.f0):void");
    }

    public static int z(String str) {
        if (!x8.K0(str)) {
            try {
                return Color.parseColor(str);
            } catch (Exception e16) {
                m2.e("MicroMsg.GameCenterUtil", "parseColor: " + e16.getMessage(), null);
            }
        }
        return 0;
    }
}
