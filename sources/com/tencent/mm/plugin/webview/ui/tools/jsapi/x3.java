package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.jsapi.le;
import com.tencent.mm.plugin.appbrand.jsapi.m9;
import com.tencent.mm.plugin.appbrand.jsapi.zb;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class x3 extends p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175406b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JsapiPermissionWrapper f175407c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tq4.m f175408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175409e;

    public x3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper, tq4.m mVar) {
        this.f175409e = y0Var;
        this.f175406b = y2Var;
        this.f175407c = jsapiPermissionWrapper;
        this.f175408d = mVar;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.n
    public void b(m mVar, String str, LinkedList linkedList, int i16, int i17) throws Throwable {
        m mVar2;
        gj4.y2 y2Var = this.f175406b;
        ((HashMap) y2Var.c()).put("baseErrorCode", Integer.valueOf(i16));
        ((HashMap) y2Var.c()).put("jsapiErrorCode", Integer.valueOf(i17));
        String str2 = y2Var.f247564i;
        y0 y0Var = this.f175409e;
        boolean zO6 = y0Var.O6(str2);
        m mVar3 = m.RET_OK;
        if (zO6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "current jsapi(%s) invoked is came from menu event.(original retCode : %s)", y2Var.f247564i, mVar);
            mVar2 = mVar3;
        } else {
            mVar2 = mVar;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onJSVerifyEnd, put webviewID = %d, %s, %d", Integer.valueOf(y0Var.A), y2Var.f247564i, Integer.valueOf(mVar2.h()));
        ((HashMap) y2Var.f247333a).put("webview_instance_id", Integer.valueOf(y0Var.A));
        boolean z16 = false;
        if (mVar2 != mVar3) {
            m mVar4 = m.RET_ACCESS_DENIED;
            tq4.m mVar5 = this.f175408d;
            if (mVar2 == mVar4) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "handleMsg access denied %s", mVar5.b());
                if (y2Var.f247564i.equalsIgnoreCase("getBrandWCPayRequest")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(157L, 1L, 1L, false);
                }
                y0.B3(y0Var, y2Var);
                y0Var.j5(y2Var, "system:access_denied", null);
                c(true);
            } else if (mVar2 == m.RET_REJECT) {
                y0Var.j5(y2Var, mVar5.a() + ":" + str, null);
                c(true);
            } else {
                if (com.tencent.mm.sdk.platformtools.x8.K0(mVar5.a())) {
                    y0Var.f175452u = false;
                    c(false);
                    y0Var.Q6(y2Var, false);
                    return;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    y0Var.j5(y2Var, mVar5.a() + ":fail", null);
                } else {
                    y0Var.j5(y2Var, mVar5.a() + ":fail_" + str, null);
                }
                c(true);
            }
        } else {
            if (qj4.a.a(y2Var, y0Var)) {
                c(true);
                return;
            }
            boolean zEquals = y2Var.f247564i.equals("sendAppMessage");
            JsapiPermissionWrapper jsapiPermissionWrapper = this.f175407c;
            if (zEquals) {
                y0.n3(y0Var, y2Var, jsapiPermissionWrapper, false);
                c(true);
            } else if (y2Var.f247564i.equals("sendAppMessagePrivate")) {
                y0.n3(y0Var, y2Var, jsapiPermissionWrapper, true);
                c(true);
            } else if (y2Var.f247564i.equals(Scopes.PROFILE)) {
                c(y0.S3(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equals("shareWeibo")) {
                y0.d4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME)) {
                y0.o4(y0Var, y2Var, jsapiPermissionWrapper, false);
                c(true);
            } else if (y2Var.f247564i.equals("shareTimelinePrivate")) {
                y0.o4(y0Var, y2Var, jsapiPermissionWrapper, true);
                c(true);
            } else if (y2Var.f247564i.equals("updateTimelineShareData")) {
                y0.z4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("updateAppMessageShareData")) {
                y0.K4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.y1.NAME)) {
                y0.V4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("streamingVideoPlay")) {
                y0.a(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("addContact")) {
                y0.l(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("getWidgetCaptureImgUrl")) {
                y0.w(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equals("imagePreview")) {
                y0.H(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equals("hideOptionMenu")) {
                y0.S(y0Var);
                c(false);
            } else if (y2Var.f247564i.equals("showOptionMenu")) {
                y0.d0(y0Var);
                c(false);
            } else if (y2Var.f247564i.equals("closeWindow")) {
                y0.o0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.NAME)) {
                y0.z0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("scanQRCode")) {
                y0.K0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("jumpToInstallUrl")) {
                y0.V0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getBrandWCPayRequest")) {
                y0.h1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(u51.f0.NAME)) {
                y0.s1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("wcpaySecurityCrosscutBack")) {
                y0.D1(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("editAddress")) {
                y0.O1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getLatestAddress")) {
                y0.Z1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getHeadingAndPitch")) {
                y0.k2(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendEmail")) {
                y0.v2(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME)) {
                y0.G2(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("addDownloadApp")) {
                y0.R2(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.NAME)) {
                y0.c3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME)) {
                y0.o3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(zb.NAME)) {
                y0.z3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.NAME)) {
                y0.E3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.NAME)) {
                y0.G3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openSpecificView")) {
                y0.H3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("launch3rdApp")) {
                y0.K3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("jumpWCMall")) {
                y0.M3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(le.NAME)) {
                y0.P3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openProductView")) {
                y0.Q3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openProductViewWithPid")) {
                y0.R3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getBrandWCPayBindCardRequest")) {
                y0.T3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("geoLocation")) {
                y0.U3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("jumpToBizProfile")) {
                y0.V3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.lbs.g0.NAME)) {
                y0.W3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("timelineCheckIn")) {
                c(y0.X3(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equalsIgnoreCase("getBrandWCPayCreateCreditCardRequest")) {
                y0.Y3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendServiceAppMessage")) {
                y0.Z3(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("mmsf0001")) {
                y0.a4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("musicPlay")) {
                y0.b4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getTransferMoneyRequest")) {
                y0.c4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openWCPaySpecificView")) {
                y0.e4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("chooseCard")) {
                c(y0.f4(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.r4.NAME)) {
                y0.g4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("batchAddCard")) {
                y0.h4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setCloseWindowConfirmDialogInfo")) {
                y0.i4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("preVerifyJSAPI")) {
                y0.j4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.b3.NAME)) {
                y0.k4(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.j3.NAME)) {
                y0.l4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.t2.NAME)) {
                y0.m4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.x1.NAME)) {
                y0.n4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.f3.NAME)) {
                y0.p4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("uploadVoice")) {
                y0.q4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("downloadVoice")) {
                y0.r4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME)) {
                y0.s4(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("uploadImage")) {
                y0.t4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("downloadImage")) {
                y0.u4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("hideMenuItems")) {
                y0.v4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("showMenuItems")) {
                y0.w4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("hideAllNonBaseMenuItem")) {
                y0.x4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("showAllNonBaseMenuItem")) {
                y0.y4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("checkJsApi")) {
                y0.A4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("translateVoice")) {
                y0.B4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("shareQQ")) {
                y0.C4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("shareWeiboApp")) {
                y0.D4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("configWXDeviceWiFi")) {
                y0.E4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getCurrentSSID")) {
                y0.F4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getPaymentOrderRequest")) {
                y0.G4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("verifyWCPayPassword")) {
                y0.H4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("startMonitoringBeacons")) {
                y0.I4(y0Var, y2Var, jsapiPermissionWrapper, new int[0]);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("stopMonitoringBeacons")) {
                y0.J4(y0Var, y2Var, jsapiPermissionWrapper, new int[0]);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSendC2CMessageRequest")) {
                y0.L4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("batchViewCard")) {
                y0.M4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setPageOwner")) {
                y0.N4(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getWechatVerifyTicket")) {
                y0.O4(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openWXDeviceLib")) {
                y0.P4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("closeWXDeviceLib")) {
                y0.Q4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("startScanWXDevice")) {
                y0.R4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("stopScanWXDevice")) {
                y0.S4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("connectWXDevice")) {
                y0.T4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("disconnectWXDevice")) {
                y0.U4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getWXDeviceTicket")) {
                y0.W4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getWXDeviceInfos")) {
                y0.X4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendDataToWXDevice")) {
                y0.Y4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setSendDataDirection")) {
                y0.Z4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openGameDetail")) {
                y0.a5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openGameCenter")) {
                y0.b5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setGameDebugConfig")) {
                y0.c5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("shareQZone")) {
                y0.C4(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("startTempSession")) {
                y0.d5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getRecevieBizHongBaoRequest")) {
                y0.e5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openMyDeviceProfile")) {
                y0.f5(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("selectPedometerSource")) {
                y0Var.Q5(y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getH5PrepayRequest")) {
                y0.b(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getH5TransactionRequest")) {
                y0.c(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("jumpToWXWallet")) {
                y0.d(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcIsConnect")) {
                y0.e(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcConnect")) {
                y0.f(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcTransceive")) {
                y0.g(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcBatchTransceive")) {
                y0.h(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcGetId")) {
                y0.i(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcGetInfo")) {
                y0.j(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("nfcCheckState")) {
                y0.k(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchData")) {
                y0.m(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("enterWeappContact")) {
                y0.n(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getFestivalLiveInfo")) {
                y0.o(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("showWeDrawHomeView")) {
                y0.p(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getChatSearchData")) {
                y0.q(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getPoiInfo")) {
                y0.r(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("updateReddotTimeStamps")) {
                y0.s(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("reloadSearchWAWidgetData")) {
                y0.t(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("gotoEmoticonPad")) {
                y0.u(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("querySimilarEmotion")) {
                y0.v(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openFinderFeed")) {
                y0.x(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getCurrentLocation")) {
                y0.y(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("navControl")) {
                y0.z(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("setInteractivePopGestureEnabled")) {
                y0.A(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("showNavBarShadow")) {
                y0.B(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("hideNavBarShadow")) {
                y0.C(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME)) {
                y0.D(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("playMusic")) {
                y0Var.N6(y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openMusicPage")) {
                y0Var.L6(y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getTeachSearchData")) {
                y0.E(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchGuideData")) {
                y0.F(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchAvatarList")) {
                y0.G(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchSnsImageList")) {
                y0.I(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchImageList")) {
                y0.J(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchDisplayNameList")) {
                y0.K(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("startSearchItemDetailPage")) {
                c(y0.L(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equalsIgnoreCase("startCommonSearchItemDetailPage")) {
                c(y0.M(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equalsIgnoreCase("reportSearchStatistics")) {
                y0.N(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("reportSearchRealTimeStatistics")) {
                y0.O(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("searchDataHasResult")) {
                y0.P(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchSuggestionData")) {
                y0.Q(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openEmotionPage")) {
                c(y0.R(y0Var, y2Var, jsapiPermissionWrapper));
            } else if (y2Var.f247564i.equalsIgnoreCase("setSearchInputWord")) {
                y0.T(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("querySearchWeb")) {
                y0.U(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openWeAppPage")) {
                y0.V(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("reportWeAppSearchRealtime")) {
                y0.W(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("doSearchOperation")) {
                y0.X(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("operateGameCenterMsg")) {
                y0.Y(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getWebPayCheckoutCounterRequst")) {
                y0.Z(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setSnsObjectXmlDescList")) {
                y0.a0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("clickSnsMusicPlayButton")) {
                y0.b0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("addCustomMenuItems")) {
                y0.c0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openEnterpriseChat")) {
                c(y0.e0(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase("openEnterpriseContact")) {
                y0.f0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("selectEnterpriseContact")) {
                y0.g0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendEnterpriseChat")) {
                y0.h0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("enterEnterpriseChat")) {
                y0.i0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getEnterpriseChat")) {
                y0.j0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("reportActionInfo")) {
                y0.k0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("showSearchOfBizHistory")) {
                y0.l0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("changePayActivityView")) {
                c(y0.m0(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase("scanLicence")) {
                y0.n0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openWeApp")) {
                y0.p0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openECard")) {
                y0.q0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendDataToMiniProgram")) {
                y0.r0(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("preloadMiniProgramContacts")) {
                y0.s0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getFinderLivePreviewUrl")) {
                y0.t0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("getFinderLivePreviewMicCover")) {
                y0.u0(y0Var, y2Var, jsapiPermissionWrapper);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("enablePullDownRefresh")) {
                y0Var.E5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(j61.d2.NAME)) {
                y0Var.X5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(j61.e2.NAME)) {
                y0Var.Z5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("disablePullDownRefresh")) {
                y0Var.D5();
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("disableBounceScroll")) {
                y0Var.C5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("clearBounceBackground")) {
                y0Var.A5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(d51.i.NAME)) {
                y0Var.W5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openMapNavigateMenu")) {
                y0Var.M5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("enableFullScreen")) {
                y0.v0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setStatusBarStyle")) {
                y0.w0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("forceUpdateWxaAttr")) {
                y0.x0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME)) {
                y0.y0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openFinderProduct")) {
                y0.A0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.NAME)) {
                y0.B0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("reportIDKey")) {
                y0.C0(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("quicklyAddBrandContact")) {
                c(y0.D0(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase("consumedShareCard")) {
                c(y0.E0(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase(r61.h.NAME)) {
                y0Var.I5(y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("realtimeReport")) {
                y0Var.O5(y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getLocalData")) {
                y0.F0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("setLocalData")) {
                y0.G0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("clearLocalData")) {
                y0.H0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("selectSingleContact")) {
                y0.I0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("sendAppMessageToSpecifiedContact")) {
                y0.J0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("deleteAccountSuccess")) {
                y0.L0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("chooseVideo")) {
                y0.M0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("uploadVideo")) {
                y0.N0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openDesignerEmojiView")) {
                y0.O0(y0Var, y2Var, false);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openDesignerProfile")) {
                c(y0.P0(y0Var, y2Var, false));
            } else if (y2Var.f247564i.equalsIgnoreCase("openEmoticonTopicList")) {
                y0.Q0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openDesignerEmojiViewLocal")) {
                y0.O0(y0Var, y2Var, true);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("openDesignerProfileLocal")) {
                c(y0.P0(y0Var, y2Var, true));
            } else if (y2Var.f247564i.equalsIgnoreCase("openEmotionDetailViewLocal")) {
                c(y0.R0(y0Var, y2Var, true));
            } else if (y2Var.f247564i.equalsIgnoreCase("openNewPage")) {
                c(y0.S0(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase("getSearchEmotionData")) {
                y0.T0(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equalsIgnoreCase("openEmotionUrl")) {
                y0.U0(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("getWCPayRealnameVerify")) {
                y0Var.c6(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("selectWalletCurrency")) {
                y0Var.a6(y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.e1.NAME)) {
                y0.W0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.audio.g0.NAME)) {
                y0.X0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("clearWebviewCache")) {
                y0.Y0(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requireSoterBiometricAuthentication")) {
                y0.Z0(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("getSupportSoter")) {
                y0.a1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("unbindBankCard")) {
                y0.b1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("setBounceBackground")) {
                y0Var.T5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("doExposePreparation")) {
                y0.c1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getMsgProofItems")) {
                y0.d1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("uploadMediaFile")) {
                y0.e1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openSecurityView")) {
                y0.f1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("startVoipCall")) {
                y0.i1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getOpenDeviceId")) {
                y0.j1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase("getRouteUrl")) {
                y0.k1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("idCardRealnameVerify")) {
                y0Var.H5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("uploadIdCardSuccess")) {
                y0Var.b6(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openCamera")) {
                c(y0Var.K5(y2Var));
            } else if (y2Var.f247564i.equals("getGameCommInfo")) {
                y0Var.G5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openGameRegion")) {
                y0Var.L5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("chooseIdCard")) {
                y0Var.v5(y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openLuckyMoneyDetailView")) {
                y0.l1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("resendRemittanceMsg")) {
                y0.m1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("recordVideo")) {
                y0.n1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("previewVideo")) {
                y0.o1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("uploadEncryptMediaFile")) {
                y0.p1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openCustomWebview")) {
                y0.q1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.media.x3.NAME)) {
                y0.r1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openLuckyMoneyHistory")) {
                y0.t1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requestWxFacePictureVerify")) {
                y0.u1(y0Var, y2Var, false);
                c(true);
            } else if (y2Var.f247564i.equals("getWePkgAuthResult")) {
                y0.v1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getLocalWePkgInfo")) {
                y0.w1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openGameWebView")) {
                y0.x1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("launchApplication")) {
                y0.y1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("login") || y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.auth.o1.NAME)) {
                y0.z1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requestWxFacePictureVerifyUnionVideo")) {
                y0.u1(y0Var, y2Var, true);
                c(true);
            } else if (y2Var.f247564i.equals("checkIsSupportFaceDetect")) {
                y0.A1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.audio.p0.NAME)) {
                y0.B1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.audio.d2.NAME)) {
                y0.C1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.NAME)) {
                y0.E1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("setBackgroundAudioStateMV")) {
                y0.F1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.audio.i0.NAME)) {
                c(y0.G1(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("setTingAudioState")) {
                c(y0.H1(y0Var, y2Var));
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.audio.t1.NAME)) {
                y0.I1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.NAME)) {
                y0.J1(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals("setScreenOrientation")) {
                y0.K1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("addToEmoticon")) {
                c(y0.L1(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("shareEmoticon")) {
                c(y0.M1(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("requestWxFaceRegisterInternal")) {
                y0.N1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requestWxFaceVerifyInternal")) {
                y0.P1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.advertise.e.NAME)) {
                c(y0.Q1(y0Var, y2Var, 0));
            } else if (y2Var.f247564i.equals("openSearchCanvas")) {
                c(y0.Q1(y0Var, y2Var, 1));
            } else if (y2Var.f247564i.equals("opVoteAdData")) {
                y0.R1(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("opJumpView")) {
                y0.S1(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("opAdH5Func")) {
                y0.T1(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("selectContact")) {
                y0.U1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.w7.NAME)) {
                y0.V1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("setWCPayPassword")) {
                y0.W1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.t4.NAME)) {
                y0.X1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("showSearchActionSheet")) {
                y0.Y1(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("cancelSearchActionSheet")) {
                y0.a2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("showSearchToast")) {
                y0.b2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("showSearchLoading")) {
                y0.c2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("hideSearchLoading")) {
                y0.d2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("updateWASearchTemplate")) {
                y0.e2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("preloadSearchWeapp")) {
                y0.f2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("uxSearchOpLog")) {
                y0.g2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openSearchWAWidgetLogView")) {
                y0.h2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openBizChat")) {
                y0.i2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("tapSearchWAWidgetView")) {
                y0.j2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getMatchContactList")) {
                y0.l2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("openSearchWebView")) {
                c(y0.m2(y0Var, y2Var));
            } else if (y2Var.f247564i.equalsIgnoreCase("openWXSearchPage")) {
                y0.n2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("viewTypeChange")) {
                y0.o2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("openGameUrlWithExtraWebView")) {
                y0.p2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requestWxVoicePrintVerifyInternal")) {
                y0.q2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("closeWindowAndGoNext")) {
                y0.r2(y0Var, y2Var, jsapiPermissionWrapper);
                c(true);
            } else if (y2Var.f247564i.equals(d81.c.NAME)) {
                y0.s2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("setGameData")) {
                y0.t2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getGameData")) {
                y0.u2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("clearGameData")) {
                y0.w2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("handleWCPayWalletBuffer")) {
                y0.x2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("reportGamePageTime")) {
                y0.y2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("insertVideoPlayer")) {
                y0.z2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.m.NAME)) {
                y0.A2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.l.NAME)) {
                y0.B2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.h.NAME)) {
                y0.C2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getSearchHistory")) {
                y0.D2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("deleteSearchHistory")) {
                y0.E2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("doGoToRecVideoList") || y2Var.f247564i.equals("jumpWSRecVideoList")) {
                y0.F2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("recordHistory")) {
                y0.H2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(m9.NAME)) {
                y0.I2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openWCPayCardList")) {
                y0.J2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("bindEmail")) {
                y0.K2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getSystemInfo")) {
                y0.L2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("serviceClick")) {
                y0.M2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals(y31.o0.NAME)) {
                c(y0.N2(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("sendSingleAppMessage")) {
                c(y0.O2(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("openWebSearchOutLinkItem")) {
                y0.P2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("wcPrivacyPolicyResult")) {
                y0.Q2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("currentMpInfo")) {
                y0.S2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.NAME)) {
                y0.T2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("jumpDownloaderWidget")) {
                y0.U2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("batchUpdateWepkg")) {
                c(y0.V2(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("privateOpenWeappFunctionalPage")) {
                y0.W2(y0Var, y2Var);
                c(false);
            } else if (y2Var.f247564i.equals("privateCommonApi")) {
                c(y0.X2(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("internelWxFaceVerify")) {
                y0.Y2(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("openWebViewUseFastLoad")) {
                c(y0.Z2(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("handleHaokanAction")) {
                c(y0.a3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("handleMPPageAction")) {
                c(y0.b3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.pay.j1.NAME)) {
                y0.d3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.pay.g0.NAME)) {
                y0.e3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.pay.b1.NAME)) {
                y0.f3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(x61.a1.NAME)) {
                y0.g3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.wccoin.q.NAME)) {
                c(y0.h3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.wccoin.s.NAME)) {
                c(y0.i3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.wccoin.y.NAME)) {
                y0.j3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.wccoin.u.NAME)) {
                c(y0.k3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("getCCData")) {
                c(y0.l3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("calRqt")) {
                c(y0.m3(y0Var, y2Var));
            } else if (y2Var.f247564i.equals("addGameDownloadTask")) {
                y0.p3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("reportGameWeb")) {
                y0.q3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("getDownloadWidgetTaskInfos")) {
                y0.r3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("chooseHaowanMedia")) {
                y0.s3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("queryHaowanPublish")) {
                y0.t3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("publishHaowanEdition")) {
                y0.u3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("cancelHaowanPublish")) {
                y0.v3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("launchGameVideoEditor")) {
                y0.w3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.b6.NAME)) {
                y0.x3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("qqMailLoginResult")) {
                y0.y3(y0Var, y2Var);
                c(true);
            } else if (y2Var.f247564i.equals("requestOverlayPermission")) {
                y0.A3(y0Var, y2Var);
                c(true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.MsgHandler", "unknown function = " + y2Var.f247564i);
                y0Var.j5(y2Var, "system:function_not_exist", null);
                c(true);
            }
            z16 = true;
        }
        Object obj = ((HashMap) y2Var.c()).get("Internal@AsyncReport");
        if (obj == null || !(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
            y0Var.Q6(y2Var, z16);
        }
        if (z16) {
            return;
        }
        y0Var.Z6(y2Var, 1, mVar2.h());
    }
}
