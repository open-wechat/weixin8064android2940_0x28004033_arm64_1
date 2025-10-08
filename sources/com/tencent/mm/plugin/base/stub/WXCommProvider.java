package com.tencent.mm.plugin.base.stub;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Looper;
import android.os.Process;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.plugin.account.ui.LoginUI;
import com.tencent.mm.pluginsdk.model.app.p5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import rg0.j1;

/* loaded from: classes9.dex */
public class WXCommProvider extends ContentProvider {

    /* renamed from: g */
    public static final String f88249g = a3.f181961b + "_comm_preferences";

    /* renamed from: h */
    public static final String[] f88250h;

    /* renamed from: i */
    public static final UriMatcher f88251i;

    /* renamed from: m */
    public static boolean f88252m;

    /* renamed from: d */
    public final MatrixCursor f88253d = new MatrixCursor(new String[0]);

    /* renamed from: e */
    public SharedPreferences f88254e;

    /* renamed from: f */
    public q3 f88255f;

    static {
        String str = a3.f181961b + ".sdk.comm.provider";
        f88250h = new String[]{AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "data"};
        UriMatcher uriMatcher = new UriMatcher(-1);
        f88251i = uriMatcher;
        uriMatcher.addURI(str, "pref", 1);
        uriMatcher.addURI(str, "openQRCodeScan", 18);
        uriMatcher.addURI(str, "batchAddShortcut", 19);
        uriMatcher.addURI(str, "getUnreadCount", 20);
        uriMatcher.addURI(str, "jumpToBizProfile", 21);
        uriMatcher.addURI(str, "jumpToBizTempSession", 27);
        uriMatcher.addURI(str, "registerMsgListener", 22);
        uriMatcher.addURI(str, "getAvatar", 23);
        uriMatcher.addURI(str, "regWatchAppId", 24);
        uriMatcher.addURI(str, "decodeVoice", 25);
        uriMatcher.addURI(str, "addCardToWX", 26);
        uriMatcher.addURI(str, "unReadMsgs", 9);
        uriMatcher.addURI(str, "to_chatting", 3);
        uriMatcher.addURI(str, "setReaded", 13);
        uriMatcher.addURI(str, "voiceControl", 29);
        uriMatcher.addURI(str, "openRankList", 28);
        uriMatcher.addURI(str, "openWebview", 30);
        uriMatcher.addURI(str, "openBusiLuckyMoney", 31);
        uriMatcher.addURI(str, "createChatroom", 32);
        uriMatcher.addURI(str, "joinChatroom", 33);
        uriMatcher.addURI(str, "sendSight", 34);
        uriMatcher.addURI(str, "redirectToChattingByPhoneNumber", 35);
        uriMatcher.addURI(str, "redirectToWechatOutByPhoneNumber", 36);
        uriMatcher.addURI(str, e81.j.NAME, 37);
        uriMatcher.addURI(str, e81.e.NAME, 38);
        uriMatcher.addURI(str, "chooseCardFromWX", 39);
        uriMatcher.addURI(str, "openOfflinePay", 42);
        uriMatcher.addURI(str, "setWechatSportStep", 40);
        uriMatcher.addURI(str, "getWechatSportConfig", 41);
        uriMatcher.addURI(str, "handleScanResult", 44);
        uriMatcher.addURI(str, "openTypeWebview", 45);
        uriMatcher.addURI(str, "openCleanUI", 46);
        uriMatcher.addURI(str, "launchWXMiniprogram", 47);
        uriMatcher.addURI(str, "preloadWXMiniprogram", 57);
        uriMatcher.addURI(str, "preloadWXMiniprogramEnvironment", 62);
        uriMatcher.addURI(str, com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.NAME, 53);
        uriMatcher.addURI(str, "genTokenForOpenSdk", 43);
        uriMatcher.addURI(str, "qrcodeEvent", 48);
        uriMatcher.addURI(str, "jumpToOfflinePay", 49);
        uriMatcher.addURI(str, "openBusinessWebview", 50);
        uriMatcher.addURI(str, "getWxaInfo", 51);
        uriMatcher.addURI(str, "openWxaDesktopOrWxaMyFavorite", 52);
        uriMatcher.addURI(str, "openWxaListPage", 56);
        uriMatcher.addURI(str, "getSimpleWxaInfo", 54);
        uriMatcher.addURI(str, "launchWXMiniprogramWithToken", 55);
        uriMatcher.addURI(str, WXLaunchWxaRedirectingPage.URI_PATH, 58);
        uriMatcher.addURI(str, "checkSupportWxaOpenAPI", 59);
        uriMatcher.addURI(str, "getWCProbeWaid", 60);
        uriMatcher.addURI(str, "checkIfSupportWxaSDKFeature", 61);
        uriMatcher.addURI(str, "finderShareVideo", 63);
        uriMatcher.addURI(str, "finderOpenProfile", 64);
        uriMatcher.addURI(str, "finderOpenLive", 65);
        uriMatcher.addURI(str, "finderOpenFeed", 66);
        uriMatcher.addURI(str, "checkFacialRecognitionVerifyCapability", 67);
        uriMatcher.addURI(str, "openCustomerServiceChat", 68);
        uriMatcher.addURI(str, "QRCodePay", 69);
        uriMatcher.addURI(str, "finderOpenEvent", 70);
        uriMatcher.addURI(str, "finderStartLive", 71);
        uriMatcher.addURI(str, "finderBind", 72);
        uriMatcher.addURI(str, "getA8Key", 73);
        f88252m = false;
    }

    public boolean a(boolean z16) {
        try {
            m2.j("MicroMsg.WXCommProvider", "checkIsLogin()", null);
            if (!f88252m && !((Boolean) new k0(this, 4000L, Boolean.FALSE, true).a(this.f88255f)).booleanValue()) {
                m2.j("MicroMsg.WXCommProvider", "checkIsLogin !syncTaskRet", null);
                f88252m = false;
                return false;
            }
            if (j1.a() && n8.h() && !rg0.m.s()) {
                f88252m = true;
            } else {
                f88252m = false;
            }
            m2.j("MicroMsg.WXCommProvider", "hasLogin = " + f88252m, null);
            return f88252m;
        } catch (Exception e16) {
            m2.s("MicroMsg.WXCommProvider", e16.getMessage(), null);
            m2.n("MicroMsg.WXCommProvider", e16, "", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:782:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x068e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor b(android.net.Uri r30, java.lang.String[] r31, java.lang.String r32, java.lang.String[] r33, java.lang.String r34, int r35, java.lang.String[] r36) throws java.security.NoSuchAlgorithmException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 3194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXCommProvider.b(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String, int, java.lang.String[]):android.database.Cursor");
    }

    public final String[] c(Uri uri, String[] strArr) {
        try {
            e0.w();
            if (e0.f88320i) {
                String callingPackage = getCallingPackage();
                m2.j("MicroMsg.WXCommProvider", "getCallingPackage %s", callingPackage);
                if (!x8.K0(callingPackage)) {
                    return new String[]{callingPackage};
                }
                m2.j("MicroMsg.WXBizLogic", "reportGetCallingPackageNull", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1194L, 50L, 1L);
            }
            int callingUid = Binder.getCallingUid();
            String[] packagesForUid = getContext().getPackageManager().getPackagesForUid(Binder.getCallingUid());
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(callingUid);
            objArr[1] = Integer.valueOf(packagesForUid == null ? 0 : packagesForUid.length);
            m2.j("MicroMsg.WXCommProvider", "getCallingPackages, callingUid = %d, packages size = %d", objArr);
            if (packagesForUid != null && packagesForUid.length > 1) {
                m2.j("MicroMsg.WXBizLogic", "reportGetPackagesForUidMoreThanOne", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1194L, 51L, 1L);
            }
            if (packagesForUid == null) {
                m2.s("MicroMsg.WXCommProvider", "getCallingPackages fail, packages is null", null);
                return new String[0];
            }
            for (String str : packagesForUid) {
                m2.j("MicroMsg.WXCommProvider", "getCallingPackages = %s", str);
            }
            if (packagesForUid.length <= 1 || strArr == null || strArr.length <= 0) {
                return packagesForUid;
            }
            try {
                return d(f(uri, strArr), packagesForUid);
            } catch (Exception e16) {
                e = e16;
                m2.e("MicroMsg.WXCommProvider", "getCallingPackages, ex = %s", e.getMessage());
                return new String[0];
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String[] d(java.lang.String r11, java.lang.String[] r12) {
        /*
            r10 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            r1 = 0
            java.lang.String r2 = "MicroMsg.WXCommProvider"
            if (r0 == 0) goto Lf
            java.lang.String r11 = "getTargetPackageByAppId appId invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r1)
            return r12
        Lf:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 == 0) goto L1c
            java.lang.String r11 = "getPackageNameByAppId appId invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r1)
        L1a:
            r11 = r1
            goto L37
        L1c:
            java.lang.Class<ds.i0> r0 = ds.i0.class
            bv4.m r0 = bv4.n0.c(r0)
            ds.i0 r0 = (ds.i0) r0
            cs.c r0 = (cs.c) r0
            r0.getClass()
            com.tencent.mm.pluginsdk.model.app.m r11 = com.tencent.mm.pluginsdk.model.app.w.g(r11)
            if (r11 != 0) goto L35
            java.lang.String r11 = "getPackageNameByAppId appInfo is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r1)
            goto L1a
        L35:
            java.lang.String r11 = r11.field_packageName
        L37:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 != 0) goto L7f
            int r0 = r12.length
            r1 = 0
            r3 = r1
        L40:
            if (r3 >= r0) goto L4f
            r4 = r12[r3]
            boolean r4 = r11.equals(r4)
            if (r4 == 0) goto L4c
            r1 = 1
            goto L4f
        L4c:
            int r3 = r3 + 1
            goto L40
        L4f:
            if (r1 == 0) goto L6a
            java.lang.String r12 = "getTargetPackageByAppId match: %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r11}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r0)
            com.tencent.mm.plugin.report.service.g0 r3 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 1194(0x4aa, double:5.9E-321)
            r6 = 55
            r8 = 1
            r3.B(r4, r6, r8)
            java.lang.String[] r11 = new java.lang.String[]{r11}
            return r11
        L6a:
            java.lang.String r0 = "getTargetPackageByAppId not match: %s"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r11)
            com.tencent.mm.plugin.report.service.g0 r3 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 1194(0x4aa, double:5.9E-321)
            r6 = 54
            r8 = 1
            r3.B(r4, r6, r8)
            goto L8f
        L7f:
            java.lang.String r11 = "getCallingPackages, getPackageNameByAppId return null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r1)
            com.tencent.mm.plugin.report.service.g0 r3 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 1194(0x4aa, double:5.9E-321)
            r6 = 52
            r8 = 1
            r3.B(r4, r6, r8)
        L8f:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXCommProvider.d(java.lang.String, java.lang.String[]):java.lang.String[]");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (uri != null) {
            return ((Integer) new i0(this, 2000L, 0, uri, f88251i.match(uri), c(uri, strArr)).a(this.f88255f)).intValue();
        }
        m2.e("MicroMsg.WXCommProvider", "delete fail, uri is null", null);
        return 0;
    }

    public final void e(p5 p5Var) {
        if (p5Var == null) {
            m2.e("MicroMsg.WXCommProvider", "hy: try to start to login failed: null model", null);
            return;
        }
        ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).getClass();
        p5.f178798h = p5Var;
        p5.f178799i = System.currentTimeMillis();
        Intent intent = new Intent(getContext(), (Class<?>) LoginUI.class);
        intent.addFlags(268435456);
        Context context = getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/WXCommProvider", "startToLoginWithQueryAction", "(Lcom/tencent/mm/pluginsdk/model/app/WxProviderQueryStubModel;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/base/stub/WXCommProvider", "startToLoginWithQueryAction", "(Lcom/tencent/mm/pluginsdk/model/app/WxProviderQueryStubModel;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final String f(Uri uri, String[] strArr) {
        String queryParameter = uri.getQueryParameter("appid");
        if (x8.K0(queryParameter)) {
            queryParameter = uri.getQueryParameter("appId");
        }
        if (x8.K0(queryParameter) && strArr != null && strArr.length > 1) {
            queryParameter = strArr[0];
        }
        if (x8.K0(queryParameter) || !queryParameter.startsWith("wx")) {
            return null;
        }
        return queryParameter;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f88255f = new q3();
        m2.j("MicroMsg.WXCommProvider", "pid = " + Process.myPid() + ", tid : = " + Process.myTid(), null);
        this.f88254e = getContext().getSharedPreferences(f88249g, 0);
        u4.d.a(a3.f181960a).b(new f0(this), new IntentFilter(ConstantsAPI.ACTION_REFRESH_WXAPP));
        return this.f88254e != null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        m2.j("MicroMsg.WXCommProvider", "uri:%s", uri);
        if (uri == null) {
            m2.e("MicroMsg.WXCommProvider", "query fail, uri is null return null", null);
            return null;
        }
        int iMatch = f88251i.match(uri);
        if (!j1.i().f345513a.f345603d) {
            o0 o0Var = new o0(null);
            new e4(Looper.getMainLooper(), (d4) new n0(o0Var), true).c(50L, 50L);
            try {
                synchronized (o0Var.f88360a) {
                    m2.j("MicroMsg.WXCommProvider", "Lock to wait for the first initialize of the Application.", null);
                    while (!o0Var.f88361b) {
                        o0Var.f88360a.wait();
                    }
                    o0Var.f88361b = false;
                }
            } catch (InterruptedException e16) {
                m2.e("MicroMsg.WXCommProvider", "the lock may have some problem," + e16.getMessage(), null);
                m2.n("MicroMsg.WXCommProvider", e16, "", new Object[0]);
            }
        }
        String[] strArrC = c(uri, strArr2);
        if (strArrC != null && strArrC.length > 0) {
            return b(uri, strArr, str, strArr2, str2, iMatch, strArrC);
        }
        m2.e("MicroMsg.WXCommProvider", "CallingPackages is null return null", null);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
