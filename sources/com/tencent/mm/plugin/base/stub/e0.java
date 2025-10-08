package com.tencent.mm.plugin.base.stub;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.app.k2;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import rg0.j1;
import wq4.d7;
import wq4.nc6;
import wq4.oc6;

/* loaded from: classes9.dex */
public abstract class e0 {

    /* renamed from: b */
    public static Intent f88313b;

    /* renamed from: a */
    public static final Map f88312a = new HashMap();

    /* renamed from: c */
    public static final Set f88314c = new HashSet();

    /* renamed from: d */
    public static int f88315d = -1;

    /* renamed from: e */
    public static final int[] f88316e = {-1};

    /* renamed from: f */
    public static k2 f88317f = null;

    /* renamed from: g */
    public static boolean f88318g = false;

    /* renamed from: h */
    public static long f88319h = 0;

    /* renamed from: i */
    public static boolean f88320i = true;

    /* renamed from: j */
    public static final String[] f88321j = {"sdk_openAppProfile", "sdk_openFeedback", "sdk_openGrowthCare", com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.p.NAME};

    /* renamed from: k */
    public static final rj.j f88322k = new rj.l(50);

    public static void a(Activity activity) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClassName(a3.f181960a, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        intent.putExtra("rawUrl", qo4.x.f338566a);
        intent.putExtra("showShare", false);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        if (activity != null) {
            activity.finish();
        }
    }

    public static void b(boolean z16, int i16) {
        if (i16 == 1 || i16 == 2) {
            p(z16 ? 11 : 12);
        } else if (i16 == 3) {
            p(z16 ? 14 : 15);
        }
    }

    public static boolean c(String str, String str2, String str3, String str4, long j16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(str2);
        sb6.append(str3);
        if (!x8.K0(str4)) {
            String[] strArrSplit = str4.split("\\?");
            if (strArrSplit.length > 0) {
                sb6.append(strArrSplit[0]);
            }
        }
        String string = sb6.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = f88322k;
        if (((u2) obj).m(string)) {
            long jLongValue = jCurrentTimeMillis - ((Long) ((u2) obj).get(string)).longValue();
            if (jLongValue < j16) {
                m2.s("MicroMsg.WXBizLogic", "checkIfCanPreloadMiniProgram cannot preload, key:%s, interval duration:%d , intervalDuration:%d", string, Long.valueOf(jLongValue), Long.valueOf(j16));
                return false;
            }
        }
        m2.j("MicroMsg.WXBizLogic", "checkIfCanPreloadMiniProgram can preload, key:%s, currentTimeMillis:%d , intervalDuration:%d", string, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
        ((u2) obj).put(string, Long.valueOf(jCurrentTimeMillis));
        return true;
    }

    public static void d() {
        if (f88317f == null) {
            c0 c0Var = new c0();
            f88317f = c0Var;
            c0Var.alive();
        }
        if (f88313b != null && j1.a() && k()) {
            x3.i(new d0(), 50L);
        }
    }

    public static MatrixCursor e(Context context, String str, int i16, String str2, String str3, int i17, int i18, boolean z16) throws InterruptedException {
        if (x8.K0(str2) || x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "doMiniProgramTranslateLink:packageName or signature null", null);
            return null;
        }
        LinkedList linkedList = new LinkedList();
        d7 d7Var = new d7();
        m2.j("MicroMsg.WXBizLogic", "doMiniProgramTranslateLink package name = %s, cgiType=%d", str2, Integer.valueOf(i18));
        d7Var.f397205e = str2;
        d7Var.f397204d = str3;
        linkedList.add(d7Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nc6();
        lVar.f66575b = new oc6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/translatelink";
        lVar.f66577d = 1200;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        nc6 nc6Var = (nc6) oVarA.f66620a.f66594a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(1 == i18 ? "&preload=1" : "");
        nc6Var.f405584d = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(nc6Var.f405584d);
        sb7.append(2 == i18 ? "&jsForReport=1" : "");
        nc6Var.f405584d = sb7.toString();
        nc6Var.f405585e = i16;
        nc6Var.f405587g = linkedList;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"downloadUrl", "fileMd5", "expireTime", "extraBytes"});
        c3.d(oVarA, new w(i18, str, i16, str2, str3, i17, z16, matrixCursor, countDownLatch), false);
        if (z16) {
            try {
                countDownLatch.await(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e16) {
                m2.e("MicroMsg.WXBizLogic", e16.getMessage(), null);
            }
        }
        if (z16) {
            return matrixCursor;
        }
        return null;
    }

    public static boolean f() {
        int[] iArr = f88316e;
        if (-1 == iArr[0]) {
            synchronized (iArr) {
                if (-1 == iArr[0]) {
                    iArr[0] = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_opensdk_start_wxbizentry_after_launcher_ui, 0);
                }
            }
        }
        m2.j("MicroMsg.WXBizLogic", "ensureStartLauncherUIBeforeWXBizEntry %d", Integer.valueOf(iArr[0]));
        return iArr[0] == 1;
    }

    public static boolean g(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "finderBind context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "finderBind packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 1) {
            m2.e("MicroMsg.WXBizLogic", "findBind args is null or params num is not enough", null);
            return false;
        }
        String strU = ym5.l.u(strArr[0]);
        if (x8.K0(strU)) {
            m2.e("MicroMsg.WXBizLogic", "finderBind appId is null", null);
            return false;
        }
        String str2 = String.format(Locale.ENGLISH, "weixin://dl/channels/bind/?appid=%s", strU);
        m2.j("MicroMsg.WXBizLogic", "finderBind uri:%s", str2);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.setData(Uri.parse(str2));
        intent.addFlags(268435456);
        intent.putExtra("key_app_id", strU);
        intent.putExtra("key_package_name", str);
        intent.putExtra("translate_link_scene", 1);
        intent.putExtra("key_package_signature", strG);
        intent.putExtra("key_command_id", 42);
        s(intent, context);
        return true;
    }

    public static boolean h(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        String strEncode;
        String strEncode2 = "";
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "finderOpenFeed packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 2) {
            m2.e("MicroMsg.WXBizLogic", "args is null", null);
            return false;
        }
        String str2 = strArr[0];
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WXBizLogic", "appId is null", null);
            return false;
        }
        String str3 = strArr[1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "username isEmpty", null);
            return false;
        }
        String str4 = strArr[2];
        if (x8.K0(str4)) {
            m2.e("MicroMsg.WXBizLogic", "eventId isEmpty", null);
            return false;
        }
        if (strArr.length > 3) {
            String str5 = strArr[3];
        }
        try {
            strEncode = URLEncoder.encode(str3, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            e = e16;
            strEncode = "";
        }
        try {
            strEncode2 = URLEncoder.encode(str4, rv.f32703b);
        } catch (UnsupportedEncodingException e17) {
            e = e17;
            m2.e("MicroMsg.WXBizLogic", e.getMessage(), null);
            String str6 = String.format("%s?appid=%s&username=%s&eventId=%s", "weixin://dl/channels/openEvent/", str2, strEncode, strEncode2);
            m2.j("MicroMsg.WXBizLogic", "finderOpenFeed: appid = %s, username = %s, eventId = %s", str2, str3, str4);
            Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
            intent.setData(Uri.parse(str6));
            intent.addFlags(268435456);
            intent.putExtra("key_app_id", str2);
            intent.putExtra("key_package_name", str);
            intent.putExtra("translate_link_scene", 1);
            intent.putExtra("key_package_signature", strG);
            intent.putExtra("key_command_id", 41);
            s(intent, context);
            return true;
        }
        String str62 = String.format("%s?appid=%s&username=%s&eventId=%s", "weixin://dl/channels/openEvent/", str2, strEncode, strEncode2);
        m2.j("MicroMsg.WXBizLogic", "finderOpenFeed: appid = %s, username = %s, eventId = %s", str2, str3, str4);
        Intent intent2 = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent2.setData(Uri.parse(str62));
        intent2.addFlags(268435456);
        intent2.putExtra("key_app_id", str2);
        intent2.putExtra("key_package_name", str);
        intent2.putExtra("translate_link_scene", 1);
        intent2.putExtra("key_package_signature", strG);
        intent2.putExtra("key_command_id", 41);
        s(intent2, context);
        return true;
    }

    public static boolean i(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        String strEncode;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "finderOpenFeed packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 3) {
            m2.e("MicroMsg.WXBizLogic", "args is null", null);
            return false;
        }
        String str2 = strArr[0];
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WXBizLogic", "appId is null", null);
            return false;
        }
        String str3 = strArr[1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "feedID isEmpty", null);
            return false;
        }
        String str4 = strArr[2];
        if (x8.K0(str4)) {
            m2.e("MicroMsg.WXBizLogic", "nonceID isEmpty", null);
            return false;
        }
        String strEncode2 = "";
        String str5 = strArr.length > 3 ? strArr[3] : "";
        boolean zEquals = str5.equals("true");
        try {
            strEncode = URLEncoder.encode(str3, rv.f32703b);
            try {
                strEncode2 = URLEncoder.encode(str4, rv.f32703b);
            } catch (UnsupportedEncodingException e16) {
                e = e16;
                m2.n("MicroMsg.WXBizLogic", e, "", new Object[0]);
                String str6 = String.format("weixin://dl/channels/feed/?appid=%s&feedID=%s&nonceID=%s&nonGetRelatedList=%d", str2, strEncode, strEncode2, Integer.valueOf(zEquals ? 1 : 0));
                m2.j("MicroMsg.WXBizLogic", "finderOpenFeed: appid = %s, feedID = %s, nonceID = %s, nonGetRelatedList", str2, str3, str4, str5);
                Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
                intent.setData(Uri.parse(str6));
                intent.addFlags(268435456);
                intent.putExtra("key_app_id", str2);
                intent.putExtra("key_package_name", str);
                intent.putExtra("translate_link_scene", 1);
                intent.putExtra("key_package_signature", strG);
                intent.putExtra("key_command_id", 36);
                s(intent, context);
                return true;
            }
        } catch (UnsupportedEncodingException e17) {
            e = e17;
            strEncode = "";
        }
        String str62 = String.format("weixin://dl/channels/feed/?appid=%s&feedID=%s&nonceID=%s&nonGetRelatedList=%d", str2, strEncode, strEncode2, Integer.valueOf(zEquals ? 1 : 0));
        m2.j("MicroMsg.WXBizLogic", "finderOpenFeed: appid = %s, feedID = %s, nonceID = %s, nonGetRelatedList", str2, str3, str4, str5);
        Intent intent2 = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent2.setData(Uri.parse(str62));
        intent2.addFlags(268435456);
        intent2.putExtra("key_app_id", str2);
        intent2.putExtra("key_package_name", str);
        intent2.putExtra("translate_link_scene", 1);
        intent2.putExtra("key_package_signature", strG);
        intent2.putExtra("key_command_id", 36);
        s(intent2, context);
        return true;
    }

    public static boolean j(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        String str2;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "finderStartLive packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 2) {
            m2.e("MicroMsg.WXBizLogic", "args is null or params num is not enough", null);
            return false;
        }
        String str3 = strArr[0];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "appId is null", null);
            return false;
        }
        String str4 = strArr[1];
        if (x8.K0(str4)) {
            m2.e("MicroMsg.WXBizLogic", "liveJsonInfo isEmpty", null);
            return false;
        }
        String strEncode = "";
        if (strArr.length > 2) {
            str2 = strArr[2];
            if (j1.a()) {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.w.i(str3, true, false);
            }
            m2.j("MicroMsg.WXBizLogic", "openid = %s", str2);
        } else {
            str2 = "";
        }
        try {
            strEncode = URLEncoder.encode(str4, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            m2.e("MicroMsg.WXBizLogic", e16.getMessage(), null);
        }
        String str5 = String.format("weixin://dl/channels/startLive/?appid=%s&liveInfoData=%s&openId=%s", str3, strEncode, str2);
        m2.j("MicroMsg.WXBizLogic", "finderOpenFeed: appid = %s, encodeLiveInfo = %s, openId = %s", str3, strEncode, str2);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.setData(Uri.parse(str5));
        intent.addFlags(268435456);
        intent.putExtra("key_app_id", str3);
        intent.putExtra("key_package_name", str);
        intent.putExtra("translate_link_scene", 1);
        intent.putExtra("key_package_signature", strG);
        intent.putExtra("key_command_id", 39);
        s(intent, context);
        return true;
    }

    public static boolean k() {
        int i16 = f88315d;
        if (i16 != -1) {
            return i16 == 1;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_jump_biz_entry_retry, 1);
        f88315d = iSa;
        m2.j("MicroMsg.WXBizLogic", "reTryOpenWXBizEntry open %d", Integer.valueOf(iSa));
        return f88315d == 1;
    }

    public static synchronized boolean l(Intent intent) {
        boolean zContains;
        long longExtra = intent.getLongExtra("__BIZ_ENTRY_ENTER_ID", 0L);
        zContains = ((HashSet) f88314c).contains(Long.valueOf(longExtra));
        m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry isInConsumedSet %d, ret:%b", Long.valueOf(longExtra), Boolean.valueOf(zContains));
        return zContains;
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.database.MatrixCursor m(android.content.Context r22, java.lang.String[] r23, java.lang.String[] r24, boolean r25, boolean r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.e0.m(android.content.Context, java.lang.String[], java.lang.String[], boolean, boolean, boolean, boolean):android.database.MatrixCursor");
    }

    public static boolean n(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "openCustomerServiceChat packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 2) {
            m2.e("MicroMsg.WXBizLogic", "args is null", null);
            return false;
        }
        String str2 = strArr[0];
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WXBizLogic", "appId is null", null);
            return false;
        }
        String str3 = strArr[1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "corpId is null", null);
            return false;
        }
        String str4 = strArr[2];
        if (x8.K0(str4)) {
            m2.e("MicroMsg.WXBizLogic", "url is null", null);
            return false;
        }
        String str5 = String.format("weixin://dl/customerService/?appid=%s&corpid=%s&kfurl=%s", str2, str3, URLEncoder.encode(str4));
        m2.j("MicroMsg.WXBizLogic", "openCustomerServiceChat uri: %s", str5);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.setData(Uri.parse(str5));
        intent.addFlags(268435456);
        intent.putExtra("key_app_id", str2);
        intent.putExtra("key_package_name", str);
        intent.putExtra("translate_link_scene", 1);
        intent.putExtra("key_package_signature", strG);
        intent.putExtra("key_command_id", 37);
        s(intent, context);
        return true;
    }

    public static boolean o(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "openQRCodePay context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "openQRCodePay packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 2) {
            m2.e("MicroMsg.WXBizLogic", "args is null", null);
            return false;
        }
        String str2 = strArr[0];
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WXBizLogic", "openQRCodePay appId is null", null);
            return false;
        }
        String str3 = strArr[1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "openQRCodePay codeContent is null", null);
            return false;
        }
        String str4 = strArr[2];
        if (x8.K0(str4)) {
            m2.e("MicroMsg.WXBizLogic", "extraMsg is null", null);
        }
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("key_app_id", str2);
        intent.putExtra("key_package_name", str);
        intent.putExtra("key_package_signature", strG);
        intent.putExtra("key_command_id", 38);
        intent.putExtra("key_qr_code_pay_code_centent", str3);
        intent.putExtra("key_qr_code_pay_extra_msg", str4);
        s(intent, context);
        return true;
    }

    public static void p(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1194L, i16, 1L, false);
    }

    public static void q(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1674L, i16, 1L, false);
    }

    public static void r(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1405, i16);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0065: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:79:0x0065 */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0068 A[Catch: Exception -> 0x00c1, all -> 0x0151, TRY_ENTER, TryCatch #5 {Exception -> 0x00c1, blocks: (B:58:0x000e, B:60:0x0014, B:70:0x004a, B:81:0x0068, B:82:0x006f, B:83:0x0070, B:85:0x008e, B:86:0x00ab), top: B:100:0x000e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x008e A[Catch: Exception -> 0x00c1, all -> 0x0151, TryCatch #5 {Exception -> 0x00c1, blocks: (B:58:0x000e, B:60:0x0014, B:70:0x004a, B:81:0x0068, B:82:0x006f, B:83:0x0070, B:85:0x008e, B:86:0x00ab), top: B:100:0x000e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ab A[Catch: Exception -> 0x00c1, all -> 0x0151, TRY_LEAVE, TryCatch #5 {Exception -> 0x00c1, blocks: (B:58:0x000e, B:60:0x0014, B:70:0x004a, B:81:0x0068, B:82:0x006f, B:83:0x0070, B:85:0x008e, B:86:0x00ab), top: B:100:0x000e, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void s(android.content.Intent r11, android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.e0.s(android.content.Intent, android.content.Context):void");
    }

    public static synchronized void t(Intent intent) {
        if (k()) {
            p(31);
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry saveWXBizEntryIntent enterId=%d", Long.valueOf(jCurrentTimeMillis));
            intent.putExtra("__BIZ_ENTRY_ENTER_ID", jCurrentTimeMillis);
            f88313b = intent;
            if (f88317f == null) {
                c0 c0Var = new c0();
                f88317f = c0Var;
                c0Var.alive();
            }
        }
    }

    public static void u(Context context, WXLaunchWxaRedirectingPage.Req req, String str, int i16, String str2) {
        WXLaunchWxaRedirectingPage.Resp resp = new WXLaunchWxaRedirectingPage.Resp(Bundle.EMPTY);
        resp.invokeTicket = req.invokeTicket;
        resp.callbackActivity = req.callbackActivity;
        resp.errCode = i16;
        resp.errStr = str2;
        Bundle bundle = new Bundle();
        resp.toBundle(bundle);
        k1.g(bundle);
        k1.h(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str;
        args.bundle = bundle;
        args.flags = 268435456;
        MMessageActV2.send(context, args);
        if (context instanceof WXBizEntryActivity) {
            ((WXBizEntryActivity) context).finish();
        }
    }

    public static boolean v(Context context, String[] strArr, String[] strArr2) {
        String str;
        String strG;
        if (context == null) {
            m2.e("MicroMsg.WXBizLogic", "stateGetA8Key, context is null", null);
            return false;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            str = null;
            strG = null;
        } else {
            str = strArr2[0];
            Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, str, false);
            strG = signatureArrA != null ? rj.k.g(signatureArrA[0].toByteArray()) : null;
        }
        m2.j("MicroMsg.WXBizLogic", "stateGetA8Key, packageName = %s, sig = %s", str, strG);
        if (strArr == null || strArr.length < 2) {
            m2.e("MicroMsg.WXBizLogic", "stateGetA8Key, args is null", null);
            return false;
        }
        String str2 = strArr[0];
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WXBizLogic", "stateGetA8Key, appId is null", null);
            return false;
        }
        String str3 = strArr[1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.WXBizLogic", "stateGetA8Key, url is null", null);
            return false;
        }
        String str4 = String.format(Locale.ENGLISH, "weixin://dl/opensdkGeta8Key/?appid=%s&authUrl=%s", str2, URLEncoder.encode(str3));
        m2.j("MicroMsg.WXBizLogic", "stateGetA8Key, uri = %s", str4);
        Intent intent = new Intent(context, (Class<?>) WXBizEntryActivity.class);
        intent.addFlags(268435456);
        intent.setData(Uri.parse(str4));
        intent.putExtra("key_package_name", str);
        intent.putExtra("key_package_signature", strG);
        intent.putExtra("key_app_id", str2);
        intent.putExtra("key_command_id", 43);
        intent.putExtra("key_url", str3);
        s(intent, context);
        return true;
    }

    public static void w() {
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_opensdk_content_provider_use_getcallingpackage, 1);
            f88320i = iSa != 0;
            m2.j("MicroMsg.WXBizLogic", "updateGetCallingPackageStatus config: %d, %b", Integer.valueOf(iSa), Boolean.valueOf(f88320i));
        } catch (Exception e16) {
            m2.n("MicroMsg.WXBizLogic", e16, "updateGetCallingPackageStatus exception", new Object[0]);
            f88320i = true;
        }
    }
}
