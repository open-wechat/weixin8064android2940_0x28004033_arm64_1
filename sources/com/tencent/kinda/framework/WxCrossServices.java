package com.tencent.kinda.framework;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.lifecycle.y;
import b32.a1;
import bv4.n0;
import bv4.w;
import com.google.android.gms.common.internal.Constants;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.kindalite.KindaLiteMgr;
import com.tencent.kinda.framework.kindalite.KindaLiteUseCase;
import com.tencent.kinda.framework.kindalite.PayLiteAppNotify;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.framework.module.impl.KindaSessionIdListenerManager;
import com.tencent.kinda.framework.sns_cross.ISnsSceneService;
import com.tencent.kinda.framework.sns_cross.ISnsUseCaseCallback;
import com.tencent.kinda.framework.sns_cross.SnsSceneServiceFactory;
import com.tencent.kinda.framework.widget.tools.ActivityController;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KJSEvent;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.UseCase;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mars.Mars;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.autogen.events.JsApiOfflineUserBindQueryResultCallBackEvent;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.events.WebViewWillCloseWindowEvent;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.jniinterface.AesEcb;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.network.r0;
import com.tencent.mm.network.s0;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.plugin.appbrand.jsapi.k8;
import com.tencent.mm.plugin.appbrand.jsapi.m8;
import com.tencent.mm.plugin.offline.c0;
import com.tencent.mm.plugin.remittance.model.h;
import com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI;
import com.tencent.mm.plugin.remittance.ui.WalletMerchantPayUI;
import com.tencent.mm.plugin.remittance.ui.v8;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain;
import com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain$$b;
import com.tencent.mm.plugin.wallet.balance.model.lqt.g1;
import com.tencent.mm.plugin.wallet.balance.model.lqt.k1;
import com.tencent.mm.plugin.wallet.balance.model.lqt.v2;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchUI;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletKnowLqtFullScreenVideoUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBalanceAutoTransferUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtPlanBeforeHomeUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.ui.WalletMixOrderInfoUI;
import com.tencent.mm.plugin.wallet_core.ui.ibg.WalletIbgOrderInfoUI;
import com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI;
import com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI;
import com.tencent.mm.plugin.wallet_index.ui.WalletIapUI;
import com.tencent.mm.plugin.wxpay.g;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.wallet_core.model.f1;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tenpay.ndk.Encrypt;
import cv4.b;
import dl.ei;
import dl.r10;
import dl.vh;
import ie0.a;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jf4.d;
import mq4.i;
import mq4.j;
import mq4.k;
import mq4.m;
import mq4.n;
import mq4.o;
import mq4.p;
import nd3.a0;
import nd3.s;
import nd3.u;
import nt0.b2;
import o20.e;
import oq4.l;
import org.json.JSONObject;
import pp2.f5;
import qm4.f;
import rd5.t0;
import rf4.l0;
import rg0.j1;
import ru0.c;
import tw4.e1;
import vn.w0;
import wq4.et6;
import wq4.r1;

@b
/* loaded from: classes10.dex */
public class WxCrossServices extends w implements p, s {
    public static final int REPORT_IDKEY = 1004;
    private static final String SINGLE_BYTE_CHARSET_FOR_SAVE = "ISO-8859-1";
    public static final String TAG = "MicroMsg.WxCrossServices";
    private static final String TAG_SCAN_QR_CODE_PAY = "tag_scan_qrcode_pay";
    private IListener<AppActiveEvent> appListener;
    JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryEvent;
    private IListener<JsApiOfflineUserBindQueryResultCallBackEvent> jsApiOfflineUserBindQueryListener;
    private float lastLat;
    private float lastLng;
    private r3 mDialogForScanPay;
    private s0 netListener;
    private c onLocationGet;
    private e upAddr;
    private IListener<WalletLockProtectEvent> walletLockListener;
    public static MaybeCrashReport report = new MaybeCrashReport();
    public static String currentSessionUserName = "";
    private boolean hasUpdateNfc = false;
    public HashMap<String, String> overseaWalletRequestInfo = new HashMap<>();
    private KindaLiteMgr kindaLiteMgr = new KindaLiteMgr();
    private boolean mInitFlag = false;

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ ITransmitKvData val$data;
        final /* synthetic */ String val$url;

        /* renamed from: com.tencent.kinda.framework.WxCrossServices$1$1 */
        public class C00021 implements UseCaseCallback {
            public C00021() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Context context = context;
                if (context instanceof OrderHandlerUI) {
                    ((OrderHandlerUI) context).finish();
                }
            }
        }

        public AnonymousClass1(String str, ITransmitKvData iTransmitKvData, Context context) {
            str = str;
            iTransmitKvData = iTransmitKvData;
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z16 = ((g) ((f) n0.c(f.class))).f178354e;
            WxCrossServices.this.startUseCase(str, iTransmitKvData, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.1.1
                public C00021() {
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData) {
                    Context context = context;
                    if (context instanceof OrderHandlerUI) {
                        ((OrderHandlerUI) context).finish();
                    }
                }
            });
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$10 */
    public class AnonymousClass10 implements UseCaseCallback {
        public AnonymousClass10() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            boolean bool = iTransmitKvData.getBool("pay_result");
            m2.j(WxCrossServices.TAG, "startOfflinePay UseCaseCallback pay_result: " + bool, null);
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213971c = 0;
            if (bool) {
                j1.u().d().x(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.TRUE);
                r10Var.f213971c = -1;
                r10Var.f213969a = new Intent();
                Bundle bundle = new Bundle();
                bundle.putInt("payScene", 8);
                bundle.putString("pay_bind_serial", iTransmitKvData.getString("pay_bind_serial"));
                bundle.putInt("isFromKinda", 1);
                r10Var.f213969a.putExtras(bundle);
            } else {
                r10Var.f213971c = 0;
                r10Var.f213969a = new Intent();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("payScene", 8);
                bundle2.putInt("isFromKinda", 1);
                r10Var.f213969a.putExtras(bundle2);
            }
            walletPayResultEvent.e();
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$11 */
    public class AnonymousClass11 implements UseCaseCallback {
        public AnonymousClass11() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            WxCrossServices.this.walletLockListener.dead();
            WxCrossServices.this.jsApiOfflineUserBindQueryListener.dead();
            c0.da().sa().k(WxCrossServices.this);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$12 */
    public class AnonymousClass12 extends IListener<AppActiveEvent> {

        /* renamed from: com.tencent.kinda.framework.WxCrossServices$12$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ AppActiveEvent val$event;

            public AnonymousClass1(AppActiveEvent appActiveEvent) {
                appActiveEvent = appActiveEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (appActiveEvent.f51323g.f213887a) {
                    KindaApp.appKinda().applicationEnterForeground();
                } else {
                    KindaApp.appKinda().applicationEnterBackground();
                    WxCrossServices.report.reset();
                }
            }
        }

        public AnonymousClass12(y yVar) {
            super(yVar);
            this.__eventId = 2123042947;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(AppActiveEvent appActiveEvent) {
            if (appActiveEvent == null || appActiveEvent.f51323g == null) {
                return false;
            }
            x3.h(new Runnable() { // from class: com.tencent.kinda.framework.WxCrossServices.12.1
                final /* synthetic */ AppActiveEvent val$event;

                public AnonymousClass1(AppActiveEvent appActiveEvent2) {
                    appActiveEvent = appActiveEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (appActiveEvent.f51323g.f213887a) {
                        KindaApp.appKinda().applicationEnterForeground();
                    } else {
                        KindaApp.appKinda().applicationEnterBackground();
                        WxCrossServices.report.reset();
                    }
                }
            });
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$13 */
    public class AnonymousClass13 extends r0 {
        public AnonymousClass13() {
        }

        @Override // com.tencent.mm.network.s0
        public void onNetworkChange(int i16) {
            LinkedList linkedList;
            com.tencent.mm.wallet_core.b.a().getClass();
            if (WxCrossServices.this.mInitFlag && KindaApp.appKinda().isInAnyUseCase()) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                Context context = a3.f181960a;
                if (!w4.s(context)) {
                    iTransmitKvDataCreate.putString("type", "NON_NETWORK");
                } else if (w4.i(context) == 0) {
                    iTransmitKvDataCreate.putString("type", "WIFI");
                    i0 i0Var = v0.f182545a;
                    String strJ = i0Var.j(false);
                    String strF = i0Var.f(false);
                    if (strJ != null && strF != null) {
                        HashMap map = new HashMap();
                        map.put(TPDownloadProxyEnum.USER_SSID, strJ);
                        map.put(TPDownloadProxyEnum.USER_BSSID, strF);
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : map.entrySet()) {
                            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                        }
                        String strJoin = TextUtils.join("&", arrayList);
                        byte[] bArr = new byte[16];
                        byte[] bytes = f1.a().getBytes();
                        if (bytes == null || bytes.length <= 0) {
                            bytes = ("" + System.currentTimeMillis()).getBytes();
                        }
                        int i17 = 0;
                        int i18 = 0;
                        do {
                            bArr[i18] = bytes[i17];
                            i18++;
                            i17++;
                            if (i17 >= bytes.length) {
                                i17 = 0;
                            }
                        } while (i18 < 16);
                        r1 r1Var = new r1();
                        byte[] bArrEncode = Base64.encode(bArr, 0);
                        if (l0.f345065b == null) {
                            l0.f345065b = new l0();
                        }
                        r1Var.f408635o = l0.f345065b.a(bArrEncode);
                        String str = new String(Base64.encode(AesEcb.aesCryptEcb(strJoin.getBytes(), bArr, true, true), 0));
                        r1Var.f408634n = str;
                        iTransmitKvDataCreate.putString("info", str);
                        iTransmitKvDataCreate.putString("info_key", r1Var.f408635o);
                    }
                } else {
                    if (w4.q(context)) {
                        iTransmitKvDataCreate.putString("type", "4G");
                    } else if (w4.p(context)) {
                        iTransmitKvDataCreate.putString("type", "3G");
                    } else if (w4.o(context)) {
                        iTransmitKvDataCreate.putString("type", "2G");
                    } else {
                        iTransmitKvDataCreate.putString("type", "UNKNOW");
                    }
                    synchronized (w4.class) {
                        m2.e("MicroMsg.NetStatusUtil", "getCellInfoList() here will always return empty list, and mostly you should not read cell info list any more", null);
                        linkedList = new LinkedList();
                    }
                    if (linkedList.size() > 0) {
                        s.e.a(linkedList.get(0));
                        throw null;
                    }
                }
                KindaApp.appKinda().networkChange(iTransmitKvDataCreate);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$14 */
    public class AnonymousClass14 extends IListener<WalletLockProtectEvent> {
        public AnonymousClass14(y yVar) {
            super(yVar);
            this.__eventId = 1842411039;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(WalletLockProtectEvent walletLockProtectEvent) {
            if (walletLockProtectEvent.f52301g.f213567a != 5) {
                return false;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBool("check_wallet_lock_cancel", true);
            WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$15 */
    public class AnonymousClass15 extends IListener<JsApiOfflineUserBindQueryResultCallBackEvent> {

        /* renamed from: com.tencent.kinda.framework.WxCrossServices$15$1 */
        public class AnonymousClass1 implements u0 {

            /* renamed from: com.tencent.kinda.framework.WxCrossServices$15$1$1 */
            public class C00031 implements KJSEvent {
                public C00031() {
                }

                @Override // com.tencent.kinda.gen.KJSEvent
                public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
                }

                @Override // com.tencent.kinda.gen.KJSEvent
                public void kindaEndWithResult(String str, HashMap<String, String> map) {
                    JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                    if (jsApiOfflineUserBindQueryResultCallBackEvent != null) {
                        jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a = str;
                        ((k8) jsApiOfflineUserBindQueryResultCallBackEvent.f51792g.f214370l).run();
                        WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                    }
                }

                @Override // com.tencent.kinda.gen.KJSEvent
                public KindaJSEventType kindaGetType() {
                    return KindaJSEventType.TINYAPP;
                }
            }

            public AnonymousClass1() {
            }

            @Override // com.tencent.mm.modelbase.u0
            public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
                if (n1Var instanceof d) {
                    if (i16 == 0 && i17 == 0) {
                        m2.j(WxCrossServices.TAG, "onScene end NetSceneCheckPayJsapi ok", null);
                        if (WxCrossServices.this.jsApiOfflineUserBindQueryEvent != null) {
                            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                            iTransmitKvDataCreate.putString("package", WxCrossServices.this.jsApiOfflineUserBindQueryEvent.f51792g.f214364f);
                            iTransmitKvDataCreate.putString("func_name", "offline_request_bindquery");
                            iTransmitKvDataCreate.putJSEvent("JSEvent", new KJSEvent() { // from class: com.tencent.kinda.framework.WxCrossServices.15.1.1
                                public C00031() {
                                }

                                @Override // com.tencent.kinda.gen.KJSEvent
                                public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
                                }

                                @Override // com.tencent.kinda.gen.KJSEvent
                                public void kindaEndWithResult(String str2, HashMap<String, String> map) {
                                    JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                                    if (jsApiOfflineUserBindQueryResultCallBackEvent != null) {
                                        jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a = str2;
                                        ((k8) jsApiOfflineUserBindQueryResultCallBackEvent.f51792g.f214370l).run();
                                        WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                                    }
                                }

                                @Override // com.tencent.kinda.gen.KJSEvent
                                public KindaJSEventType kindaGetType() {
                                    return KindaJSEventType.TINYAPP;
                                }
                            });
                            WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                        }
                    } else {
                        m2.j(WxCrossServices.TAG, "onScene end NetSceneCheckPayJsapi fail", null);
                        JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                        if (jsApiOfflineUserBindQueryResultCallBackEvent != null) {
                            jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a = "fail:NetSceneCheckPayJsapi";
                            ((k8) jsApiOfflineUserBindQueryResultCallBackEvent.f51792g.f214370l).run();
                            WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                        }
                    }
                    j1.i();
                    j1.n().f345592b.s(580, this);
                }
            }
        }

        public AnonymousClass15(y yVar) {
            super(yVar);
            this.__eventId = 1878810586;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent) {
            if (!WxCrossServices.this.isUseCaseAlive("offline")) {
                return false;
            }
            WxCrossServices.this.jsApiOfflineUserBindQueryEvent = jsApiOfflineUserBindQueryResultCallBackEvent;
            vh vhVar = jsApiOfflineUserBindQueryResultCallBackEvent.f51792g;
            m2.j(WxCrossServices.TAG, "on JsApiOfflineUserBindQueryResultCallBackEvent callback\uff0cappid: %s, package: %s", vhVar.f214359a, vhVar.f214364f);
            vh vhVar2 = jsApiOfflineUserBindQueryResultCallBackEvent.f51792g;
            d dVar = new d(vhVar2.f214359a, vhVar2.f214363e, vhVar2.f214362d, vhVar2.f214364f, vhVar2.f214366h, vhVar2.f214365g, 23, vhVar2.f214360b, vhVar2.f214361c, m8.NAME, 1137);
            j1.i();
            j1.n().f345592b.a(580, new u0() { // from class: com.tencent.kinda.framework.WxCrossServices.15.1

                /* renamed from: com.tencent.kinda.framework.WxCrossServices$15$1$1 */
                public class C00031 implements KJSEvent {
                    public C00031() {
                    }

                    @Override // com.tencent.kinda.gen.KJSEvent
                    public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
                    }

                    @Override // com.tencent.kinda.gen.KJSEvent
                    public void kindaEndWithResult(String str2, HashMap<String, String> map) {
                        JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                        if (jsApiOfflineUserBindQueryResultCallBackEvent != null) {
                            jsApiOfflineUserBindQueryResultCallBackEvent.f51793h.f214468a = str2;
                            ((k8) jsApiOfflineUserBindQueryResultCallBackEvent.f51792g.f214370l).run();
                            WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                        }
                    }

                    @Override // com.tencent.kinda.gen.KJSEvent
                    public KindaJSEventType kindaGetType() {
                        return KindaJSEventType.TINYAPP;
                    }
                }

                public AnonymousClass1() {
                }

                @Override // com.tencent.mm.modelbase.u0
                public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
                    if (n1Var instanceof d) {
                        if (i16 == 0 && i17 == 0) {
                            m2.j(WxCrossServices.TAG, "onScene end NetSceneCheckPayJsapi ok", null);
                            if (WxCrossServices.this.jsApiOfflineUserBindQueryEvent != null) {
                                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                                iTransmitKvDataCreate.putString("package", WxCrossServices.this.jsApiOfflineUserBindQueryEvent.f51792g.f214364f);
                                iTransmitKvDataCreate.putString("func_name", "offline_request_bindquery");
                                iTransmitKvDataCreate.putJSEvent("JSEvent", new KJSEvent() { // from class: com.tencent.kinda.framework.WxCrossServices.15.1.1
                                    public C00031() {
                                    }

                                    @Override // com.tencent.kinda.gen.KJSEvent
                                    public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
                                    }

                                    @Override // com.tencent.kinda.gen.KJSEvent
                                    public void kindaEndWithResult(String str2, HashMap<String, String> map) {
                                        JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent2 = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                                        if (jsApiOfflineUserBindQueryResultCallBackEvent2 != null) {
                                            jsApiOfflineUserBindQueryResultCallBackEvent2.f51793h.f214468a = str2;
                                            ((k8) jsApiOfflineUserBindQueryResultCallBackEvent2.f51792g.f214370l).run();
                                            WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                                        }
                                    }

                                    @Override // com.tencent.kinda.gen.KJSEvent
                                    public KindaJSEventType kindaGetType() {
                                        return KindaJSEventType.TINYAPP;
                                    }
                                });
                                WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                            }
                        } else {
                            m2.j(WxCrossServices.TAG, "onScene end NetSceneCheckPayJsapi fail", null);
                            JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent2 = WxCrossServices.this.jsApiOfflineUserBindQueryEvent;
                            if (jsApiOfflineUserBindQueryResultCallBackEvent2 != null) {
                                jsApiOfflineUserBindQueryResultCallBackEvent2.f51793h.f214468a = "fail:NetSceneCheckPayJsapi";
                                ((k8) jsApiOfflineUserBindQueryResultCallBackEvent2.f51792g.f214370l).run();
                                WxCrossServices.this.jsApiOfflineUserBindQueryEvent = null;
                            }
                        }
                        j1.i();
                        j1.n().f345592b.s(580, this);
                    }
                }
            });
            j1.i();
            j1.n().f345592b.g(dVar);
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$16 */
    public class AnonymousClass16 implements UseCaseCallback {
        final /* synthetic */ Bundle val$bundle;

        public AnonymousClass16(Bundle bundle) {
            bundle = bundle;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            m2.j(WxCrossServices.TAG, "startBindCardUseCase callback", null);
            KindaBindCardEvent kindaBindCardEvent = new KindaBindCardEvent();
            int i16 = iTransmitKvData.getInt("retcode");
            ei eiVar = kindaBindCardEvent.f51801g;
            if (i16 == 1) {
                eiVar.f212703a = true;
                eiVar.f212705c = iTransmitKvData.getString("bind_serial");
                eiVar.f212706d = iTransmitKvData.getString("password");
                eiVar.f212707e = iTransmitKvData.getString("bank_type");
                eiVar.f212708f = iTransmitKvData.getString("mobile_no");
                eiVar.f212709g = iTransmitKvData.getString("realname_title");
                eiVar.f212710h = iTransmitKvData.getString("realname_desc");
                eiVar.f212711i = iTransmitKvData.getString("realname_btn_title");
                eiVar.f212712j = iTransmitKvData.getString("realname_err_jump_page");
                eiVar.f212714l = iTransmitKvData.getInt("passport_page_style");
                eiVar.f212715m = iTransmitKvData.getString("confirm_btn_title");
                eiVar.f212716n = iTransmitKvData.getString("confirm_btn_url");
                eiVar.f212717o = iTransmitKvData.getString("cancel_btn_title");
                eiVar.f212718p = iTransmitKvData.getString("bottom_wording");
                eiVar.f212719q = iTransmitKvData.getString("bottom_url");
                eiVar.f212720r = iTransmitKvData.getString("bottom_username");
            } else if (iTransmitKvData.getInt("retcode") == -1) {
                eiVar.f212703a = false;
            }
            eiVar.f212704b = bundle.getBoolean("key_need_bind_response", false);
            kindaBindCardEvent.e();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$17 */
    public class AnonymousClass17 implements KJSEvent {
        final /* synthetic */ v9 val$onActivityResult;
        final /* synthetic */ int val$requestCode;

        public AnonymousClass17(v9 v9Var, int i16) {
            v9Var = v9Var;
            i = i16;
        }

        @Override // com.tencent.kinda.gen.KJSEvent
        public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
        }

        @Override // com.tencent.kinda.gen.KJSEvent
        public void kindaEndWithResult(String str, HashMap<String, String> map) {
            if (v9Var != null) {
                int i16 = str.endsWith("ok") ? -1 : str.endsWith("fail") ? 5 : 0;
                Intent intent = new Intent();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
                v9Var.mmOnActivityResult(i, i16, intent);
            }
        }

        @Override // com.tencent.kinda.gen.KJSEvent
        public KindaJSEventType kindaGetType() {
            return KindaJSEventType.WEB;
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$18 */
    public class AnonymousClass18 implements UseCaseCallback {
        private byte _hellAccFlag_;
        final /* synthetic */ Bundle val$bundle;
        final /* synthetic */ Context val$context;

        public AnonymousClass18(Context context, Bundle bundle) {
            context = context;
            bundle = bundle;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (context instanceof WalletBalanceFetchUI) {
                int i16 = iTransmitKvData.getInt("result");
                m2.j(WxCrossServices.TAG, "startWalletBalanceFetchUseCase result\uff1a%s", Integer.valueOf(i16));
                if (i16 != 1) {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            m2.j(WxCrossServices.TAG, "startWalletBalanceFetch unknown result\uff1a%s", Integer.valueOf(i16));
                            return;
                        } else {
                            g0.INSTANCE.c(16398, bundle.getString("reportSessionId"), 8, "", "");
                            return;
                        }
                    }
                    return;
                }
                Intent intent = new Intent(context, (Class<?>) WalletBalanceManagerUI.class);
                intent.addFlags(67108864);
                Context context = context;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                a.d(context, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$18", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                a.f(context, "com/tencent/kinda/framework/WxCrossServices$18", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$19 */
    public class AnonymousClass19 implements UseCaseCallback {
        public AnonymousClass19() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$2 */
    public class AnonymousClass2 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Context context = context;
            if (context instanceof OrderHandlerUI) {
                ((OrderHandlerUI) context).finish();
                WxCrossServices.report.reset();
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$20 */
    public class AnonymousClass20 implements UseCaseCallback {
        final /* synthetic */ Bundle val$bundle;
        final /* synthetic */ Context val$context;

        public AnonymousClass20(Context context, Bundle bundle) {
            context = context;
            bundle = bundle;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (context instanceof WalletBalanceSaveUI) {
                int i16 = iTransmitKvData.getInt("result");
                m2.j(WxCrossServices.TAG, "startWalletBalanceSaveUseCase result\uff1a%s", Integer.valueOf(i16));
                if (i16 == 1) {
                    Context context = context;
                    ((WalletBalanceSaveUI) context).f167818w = false;
                    ((WalletBalanceSaveUI) context).finish();
                } else if (i16 == 2) {
                    ((WalletBalanceSaveUI) context).f167818w = false;
                } else if (i16 != 3) {
                    m2.j(WxCrossServices.TAG, "startWalletBalanceSave unknown result\uff1a%s", Integer.valueOf(i16));
                } else {
                    ((WalletBalanceSaveUI) context).f167818w = false;
                    g0.INSTANCE.c(16398, bundle.getString("reportSessionId"), 8, "", "");
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$21 */
    public class AnonymousClass21 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        /* renamed from: com.tencent.kinda.framework.WxCrossServices$21$1 */
        public class AnonymousClass1 implements od0.f {
            final /* synthetic */ int val$requestCode;
            final /* synthetic */ g1 val$scene;

            public AnonymousClass1(int i16, g1 g1Var) {
                i = i16;
                g1Var = g1Var;
            }

            @Override // od0.f
            public void handle(int i16, Intent intent) {
                if (i != 32770) {
                    return;
                }
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                if (g1Var == g1.f167612e) {
                    iTransmitKvDataCreate.putInt("balance:entry:refresh", 1);
                } else if (i16 == -1) {
                    iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                }
                WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
            }
        }

        public AnonymousClass21(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            String string = iTransmitKvData.getString("jumpToNativeUrl");
            String string2 = iTransmitKvData.getString("fromScene");
            Activity crossActivity = WxCrossServices.this.getCrossActivity();
            if (x8.K0(string) || crossActivity == null) {
                return;
            }
            m2.j(WxCrossServices.TAG, "balance open nativeUrl: %s, fromScene: %s", string, string2);
            g1 g1Var = string2.equals("recharge") ? g1.f167613f : g1.f167612e;
            Bundle bundle = new Bundle();
            bundle.putInt("fromScene", g1Var.ordinal());
            bundle.putString("bindSerial", iTransmitKvData.getString("lqtsave:bindSerial"));
            bundle.putString("amountString", iTransmitKvData.getString("lqtsave:amountString"));
            int iA = k1.f167641a.a(crossActivity, string, bundle);
            if (iA > 0) {
                if (crossActivity instanceof UIPageFragmentActivity) {
                    ((UIPageFragmentActivity) crossActivity).f64166t.put(Integer.valueOf(iA), new od0.f() { // from class: com.tencent.kinda.framework.WxCrossServices.21.1
                        final /* synthetic */ int val$requestCode;
                        final /* synthetic */ g1 val$scene;

                        public AnonymousClass1(int iA2, g1 g1Var2) {
                            i = iA2;
                            g1Var = g1Var2;
                        }

                        @Override // od0.f
                        public void handle(int i16, Intent intent) {
                            if (i != 32770) {
                                return;
                            }
                            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                            if (g1Var == g1.f167612e) {
                                iTransmitKvDataCreate.putInt("balance:entry:refresh", 1);
                            } else if (i16 == -1) {
                                iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                            }
                            WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                        }
                    });
                }
            } else if (string.startsWith("wxpay://lqp/balanceQuotaState")) {
                l.j(context, "wallet_ecard", ".ui.WalletECardLogoutUI", new Intent(), null);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$22 */
    public class AnonymousClass22 implements UseCaseCallback {

        /* renamed from: com.tencent.kinda.framework.WxCrossServices$22$1 */
        public class AnonymousClass1 implements od0.f {
            final /* synthetic */ int val$requestCode;

            public AnonymousClass1(int i16) {
                i = i16;
            }

            @Override // od0.f
            public void handle(int i16, Intent intent) {
                if (i != 32770) {
                    return;
                }
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
            }
        }

        public AnonymousClass22() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            String string = iTransmitKvData.getString("jumpToNativeUrl");
            Activity crossActivity = WxCrossServices.this.getCrossActivity();
            if (x8.K0(string) || crossActivity == null) {
                return;
            }
            Bundle bundle = new Bundle();
            com.tencent.mm.plugin.wallet.balance.model.lqt.f1 f1Var = g1.f167611d;
            bundle.putInt("fromScene", 1);
            bundle.putString("bindSerial", iTransmitKvData.getString("lqtsave:bindSerial"));
            bundle.putString("amountString", iTransmitKvData.getString("lqtsave:amountString"));
            int iA = k1.f167641a.a(crossActivity, string, bundle);
            if (iA <= 0 || !(crossActivity instanceof UIPageFragmentActivity)) {
                return;
            }
            ((UIPageFragmentActivity) crossActivity).f64166t.put(Integer.valueOf(iA), new od0.f() { // from class: com.tencent.kinda.framework.WxCrossServices.22.1
                final /* synthetic */ int val$requestCode;

                public AnonymousClass1(int iA2) {
                    i = iA2;
                }

                @Override // od0.f
                public void handle(int i16, Intent intent) {
                    if (i != 32770) {
                        return;
                    }
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                    WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                }
            });
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$23 */
    public class AnonymousClass23 implements UseCaseCallback {
        private byte _hellAccFlag_;

        public AnonymousClass23() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            String string = iTransmitKvData.getString("dataSource");
            String string2 = iTransmitKvData.getString("cmdWord");
            if (x8.K0(string) || x8.K0(string2)) {
                m2.j(WxCrossServices.TAG, "datasource or cmdword is null!", null);
                return;
            }
            WeakReference weakReferenceK = x.k();
            if (weakReferenceK.get() == null) {
                m2.j(WxCrossServices.TAG, "top activity null", null);
                return;
            }
            Activity activity = (Activity) weakReferenceK.get();
            if (string.equals("lqt")) {
                if (string2.equals("startAutoChargeSetting")) {
                    Intent intent = new Intent(activity, (Class<?>) WalletLqtBalanceAutoTransferUI.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    a.d(activity, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("startPlainIndex")) {
                    Intent intent2 = new Intent(activity, (Class<?>) WalletLqtPlanBeforeHomeUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    a.d(activity, arrayList2.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList2.get(0));
                    a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("jumpStaticVideo")) {
                    String string3 = iTransmitKvData.getString("video_url");
                    Intent intent3 = new Intent(activity, (Class<?>) WalletKnowLqtFullScreenVideoUI.class);
                    intent3.putExtra("videoUrl", string3);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent3);
                    Collections.reverse(arrayList3);
                    a.d(activity, arrayList3.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList3.get(0));
                    a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("jumpVideoFeed")) {
                    String string4 = iTransmitKvData.getString("feed_id");
                    String string5 = iTransmitKvData.getString("nonce_id");
                    Intent intent4 = new Intent();
                    intent4.putExtra("feed_object_id", v.Y(string4));
                    intent4.putExtra("feed_object_nonceId", string5);
                    intent4.putExtra("key_comment_scene", 1);
                    intent4.putExtra("tab_type", 1001);
                    ((f5) n0.c(f5.class)).getClass();
                    a1.f11528a.w(activity, intent4, false);
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$24 */
    public class AnonymousClass24 implements UseCaseCallback {
        private byte _hellAccFlag_;
        final /* synthetic */ Context val$context;

        public AnonymousClass24(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            String string = iTransmitKvData.getString("dataSource");
            String string2 = iTransmitKvData.getString("cmdWord");
            if (x8.K0(string) || x8.K0(string2)) {
                m2.j(WxCrossServices.TAG, "datasource or cmdword is null!", null);
                return;
            }
            if (!(context instanceof MMActivity)) {
                m2.j(WxCrossServices.TAG, "context is not instance of mmactivity", null);
            }
            MMActivity mMActivity = (MMActivity) context;
            if (string.equals("lqt")) {
                if (string2.equals("startAutoChargeSetting")) {
                    Intent intent = new Intent(mMActivity, (Class<?>) WalletLqtBalanceAutoTransferUI.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    a.d(mMActivity, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity.startActivity((Intent) arrayList.get(0));
                    a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("startPlainIndex")) {
                    Intent intent2 = new Intent(mMActivity, (Class<?>) WalletLqtPlanBeforeHomeUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    a.d(mMActivity, arrayList2.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity.startActivity((Intent) arrayList2.get(0));
                    a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("jumpStaticVideo")) {
                    String string3 = iTransmitKvData.getString("video_url");
                    Intent intent3 = new Intent(mMActivity, (Class<?>) WalletKnowLqtFullScreenVideoUI.class);
                    intent3.putExtra("videoUrl", string3);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent3);
                    Collections.reverse(arrayList3);
                    a.d(mMActivity, arrayList3.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity.startActivity((Intent) arrayList3.get(0));
                    a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (string2.equals("jumpVideoFeed")) {
                    String string4 = iTransmitKvData.getString("feed_id");
                    String string5 = iTransmitKvData.getString("nonce_id");
                    Intent intent4 = new Intent();
                    intent4.putExtra("feed_object_id", v.Y(string4));
                    intent4.putExtra("feed_object_nonceId", string5);
                    intent4.putExtra("key_comment_scene", 1);
                    intent4.putExtra("tab_type", 1001);
                    ((f5) n0.c(f5.class)).getClass();
                    a1.f11528a.w(mMActivity, intent4, false);
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$25 */
    public class AnonymousClass25 implements UseCaseCallback {
        final /* synthetic */ i val$callback;
        final /* synthetic */ Intent val$intent;

        public AnonymousClass25(i iVar, Intent intent) {
            iVar = iVar;
            intent = intent;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null) {
                Iterator<String> it = iTransmitKvData.allKeys().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    intent.putExtra(next, iTransmitKvData.getString(next));
                }
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$26 */
    public class AnonymousClass26 implements UseCaseCallback {
        final /* synthetic */ i val$callback;
        final /* synthetic */ Intent val$intent;

        public AnonymousClass26(i iVar, Intent intent) {
            iVar = iVar;
            intent = intent;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null) {
                Iterator<String> it = iTransmitKvData.allKeys().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    intent.putExtra(next, iTransmitKvData.getString(next));
                }
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$27 */
    public class AnonymousClass27 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass27(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                ((WalletLqtDetailUI) context).Q6(0, true);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$28 */
    public class AnonymousClass28 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass28(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                ((WalletLqtDetailUI) context).Q6(0, true);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$29 */
    public class AnonymousClass29 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass29(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                ((WalletLqtDetailUI) context).Q6(0, true);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$3 */
    public class AnonymousClass3 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass3(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iTransmitKvData == null || !(context instanceof WalletBrandUI)) {
                return;
            }
            String string = iTransmitKvData.getString("result");
            WxCrossServices.report.reset();
            if (string == null) {
                m2.e(WxCrossServices.TAG, "JsApiPay UseCaseCallback get result null! ", null);
                string = "";
            }
            int i16 = string.endsWith("ok") ? -1 : string.endsWith("fail") ? 5 : 0;
            String string2 = iTransmitKvData.getString("total_fee_str");
            WalletBrandUI walletBrandUI = (WalletBrandUI) context;
            m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback receive data, result: %s, resultCode:%d, total_fee_str: ", string, Integer.valueOf(i16), string2);
            if (!si.f.f(string2)) {
                String strReplaceAll = string2.replaceAll("[^0-9\\.]", "");
                m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback totalFee after format is: " + strReplaceAll, null);
                Intent intent = new Intent();
                intent.putExtra("key_total_fee", strReplaceAll);
                if (!x8.K0(walletBrandUI.f171052o) && walletBrandUI.f171052o.equalsIgnoreCase("key_from_scene_appbrandgame")) {
                    walletBrandUI.L6(i16, intent);
                }
            }
            if (!string.equals("pre_ok")) {
                m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback finish WalletBrandUI.", null);
                walletBrandUI.finish();
                return;
            }
            m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback preSuccess!", null);
            Intent intent2 = new Intent();
            String string3 = iTransmitKvData.getString("pay_completed_data");
            intent2.putExtra("key_is_clear_failure", -1);
            if (!si.f.f(string3)) {
                intent2.putExtra("key_pay_completed_data", string3);
            }
            walletBrandUI.M6(i16, intent2);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$30 */
    public class AnonymousClass30 implements UseCaseCallback {
        public AnonymousClass30() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$31 */
    public class AnonymousClass31 implements UseCaseCallback {
        final /* synthetic */ Runnable val$runnable;

        public AnonymousClass31(Runnable runnable) {
            runnable = runnable;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$32 */
    public class AnonymousClass32 implements UseCaseCallback {
        final /* synthetic */ i val$callback;
        final /* synthetic */ String val$usecaseUrl;

        public AnonymousClass32(String str, i iVar) {
            str = str;
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Intent intent = new Intent();
            Iterator<String> it = iTransmitKvData.allKeys().iterator();
            while (it.hasNext()) {
                String next = it.next();
                intent.putExtra(next, iTransmitKvData.getString(next));
            }
            if (Objects.equals(str, "addPayCard")) {
                intent.putExtra("retcode", iTransmitKvData.getInt("retcode"));
                intent.putExtra("passport_page_style", iTransmitKvData.getInt("passport_page_style"));
            }
            iVar.onKindaBusinessCallback(intent);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$33 */
    public class AnonymousClass33 implements UseCaseCallback {
        final /* synthetic */ k val$callback;

        public AnonymousClass33(k kVar) {
            kVar = kVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (kVar != null) {
                HashMap map = new HashMap();
                String string = iTransmitKvData.getString("result");
                String string2 = iTransmitKvData.getString(oa.b.TRANSACTION_ID);
                String string3 = iTransmitKvData.getString("prepay_id");
                map.put("result", string);
                map.put("transactionId", string2);
                boolean z16 = x8.f182599a;
                if (string3 == null) {
                    string3 = "";
                }
                map.put("prepayId", string3);
                hu1.x xVar = (hu1.x) kVar;
                xVar.getClass();
                Object obj = map.get("result");
                boolean z17 = obj instanceof String;
                hu1.a aVar = xVar.f265231d;
                if (z17) {
                    String str = (String) obj;
                    if (wk5.i0.n(str, "ok", true)) {
                        g0 g0Var = g0.INSTANCE;
                        g0Var.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 1);
                        g0Var.idkeyStat(408L, 9L, 1L, false);
                        xVar.a(true, 0);
                    } else if (wk5.i0.n(str, "cancel", true)) {
                        g0 g0Var2 = g0.INSTANCE;
                        g0Var2.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 3);
                        g0Var2.idkeyStat(408L, 3L, 1L, false);
                        xVar.a(true, 1);
                    } else if (wk5.i0.n(str, "fail", true)) {
                        if (!xVar.f265235h) {
                            xVar.f265235h = true;
                            g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
                        }
                        g0.INSTANCE.idkeyStat(408L, 4L, 1L, false);
                        xVar.a(false, -1);
                    }
                } else {
                    if (!xVar.f265235h) {
                        xVar.f265235h = true;
                        g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
                    }
                    g0.INSTANCE.idkeyStat(408L, 4L, 1L, false);
                }
            }
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$34 */
    public class AnonymousClass34 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass34(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            String string = iTransmitKvData.getString(oa.b.TRANSACTION_ID);
            boolean z16 = x8.f182599a;
            if (string == null) {
                string = "";
            }
            String string2 = iTransmitKvData.getString("prepay_id");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = iTransmitKvData.getString("result");
            if (string3 == null) {
                string3 = "";
            }
            Context context = context;
            if (context instanceof RemittanceNewBaseUI) {
                RemittanceNewBaseUI remittanceNewBaseUI = (RemittanceNewBaseUI) context;
                remittanceNewBaseUI.getClass();
                m2.j("MicroMsg.RemittanceNewBaseUI", "onKindaInWxAppPayCallback result:%s prepayId:%s transactionId:%s", string3, string2, string);
                if ("query:ok".equals(string3)) {
                    remittanceNewBaseUI.hideLoading();
                } else if ("pre_ok".equals(string3)) {
                    remittanceNewBaseUI.P6(string2, string);
                    if (x8.K0(remittanceNewBaseUI.X)) {
                        rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148127h, "");
                    } else {
                        rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.X, remittanceNewBaseUI.f148127h);
                    }
                    if (remittanceNewBaseUI.f148156x1 > 0) {
                        if (x8.K0(remittanceNewBaseUI.X)) {
                            h.f147537b.a(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                        } else {
                            h.f147537b.a(remittanceNewBaseUI.X, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                        }
                    }
                } else if ("ok".equals(string3)) {
                    if (remittanceNewBaseUI.A1) {
                        j1.u().d().x(y2.USERINFO_WALLET_UNION_TRANSFER_KEYBOARD_TIPS_DISABLE_BOOLEAN_SYNC, Boolean.TRUE);
                    }
                    remittanceNewBaseUI.finish();
                } else {
                    remittanceNewBaseUI.hideLoading();
                }
            } else if (context instanceof WalletLqtSaveFetchUI) {
                WalletLqtSaveFetchUI walletLqtSaveFetchUI = (WalletLqtSaveFetchUI) context;
                walletLqtSaveFetchUI.getClass();
                m2.j("MicroMsg.WalletLqtSaveFetchUI", "onKindaInWxAppPayCallback result:%s transactionId:%s", string3, string);
                v2 v2Var = walletLqtSaveFetchUI.f168029f;
                if (v2Var != null) {
                    String str = walletLqtSaveFetchUI.X;
                    if (string3.equalsIgnoreCase("ok")) {
                        m2.j("MicroMsg.LqtSaveFetchLogic", "%s onKindaInWxAppPayCallback, doQueryPurchaseResult, accountType: %s, reqkey: %s", Integer.valueOf(v2Var.hashCode()), Integer.valueOf(v2Var.f167709h), string2);
                        v2Var.f167705d = string;
                        String str2 = (String) ((HashMap) v2Var.f167714m).get(string2);
                        if (!x8.K0(str2)) {
                            v2Var.f167704c = str2;
                        }
                        WalletBaseUI walletBaseUI = v2Var.f167703b;
                        if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
                            WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = (WalletLqtSaveFetchUI) walletBaseUI;
                            walletLqtSaveFetchUI2.f168043r1 = true;
                            walletLqtSaveFetchUI2.a7();
                        }
                        v2Var.b(str, 0);
                    }
                }
            } else if (context instanceof WalletIapUI) {
                WalletIapUI walletIapUI = (WalletIapUI) context;
                com.tencent.mm.plugin.wallet_index.ui.f fVar = walletIapUI.f171073q;
                if (fVar == null) {
                    m2.j("MicroMsg.WalletIapUI", "onKindaInWxAppPayCallback mPurchaseFinishedListener is null", null);
                } else {
                    eg4.f fVarA = string3.equalsIgnoreCase("ok") ? eg4.f.a(0) : string3.equalsIgnoreCase("cancel") ? eg4.f.a(1) : eg4.f.a(6);
                    com.tencent.mm.plugin.wallet_index.ui.e eVar = walletIapUI.f171070n;
                    ((com.tencent.mm.plugin.wallet_index.ui.y) fVar).a(fVarA, new dg4.e(eVar.f171126l, eVar.f171124j, eVar.f171123i, eVar.f171122h));
                    m2.j("MicroMsg.WalletIapUI", "onKindaInWxAppPayCallback result:%s iapResult:%s", string3, fVarA);
                }
            } else if (context instanceof WalletMerchantPayUI) {
                WalletMerchantPayUI walletMerchantPayUI = (WalletMerchantPayUI) context;
                walletMerchantPayUI.getClass();
                if (string3.equalsIgnoreCase("ok")) {
                    m2.j("MicroMsg.MerchantPayUI", "in wx app pay succ", null);
                    walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 0);
                    rd5.u0 u0Var = t0.f344539d;
                    v8 v8Var = new v8(walletMerchantPayUI);
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(v8Var, 200L, false);
                } else if (string3.equalsIgnoreCase("cancel")) {
                    m2.j("MicroMsg.MerchantPayUI", "in wx app pay cancel", null);
                    walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
                } else if (string3.equalsIgnoreCase("fail")) {
                    m2.j("MicroMsg.MerchantPayUI", "in wx app pay fail", null);
                    walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
                }
            }
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$35 */
    public class AnonymousClass35 implements UseCaseCallback {
        public AnonymousClass35() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iTransmitKvData.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) == 1) {
                throw null;
            }
            if ("WalletDemoUI".equals(iTransmitKvData.getString("url"))) {
                l.h(KindaContext.get(), "repairer", ".ui.RepairerPayDebugUI");
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$36 */
    public class AnonymousClass36 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass36(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (context instanceof WalletMixOrderInfoUI) {
                String string = iTransmitKvData.getString("result");
                boolean bool = iTransmitKvData.getBool("is_pending");
                boolean bool2 = iTransmitKvData.getBool("is_jsapi_close_page");
                WalletMixOrderInfoUI walletMixOrderInfoUI = (WalletMixOrderInfoUI) context;
                walletMixOrderInfoUI.getClass();
                m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack begin, result=%s is_pending=%b is_jsapi_close_page=%b", string, Boolean.valueOf(bool), Boolean.valueOf(bool2));
                walletMixOrderInfoUI.f169971f = bool;
                if (string.equalsIgnoreCase("pre_succ")) {
                    m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack not handle pre_succ", null);
                } else if (string.equalsIgnoreCase("after_show_succ_page")) {
                    m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle after_show_succ_page, payScene=%d", Integer.valueOf(walletMixOrderInfoUI.f169980r));
                    if (walletMixOrderInfoUI.f169980r == 1) {
                        WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = new WebViewWillCloseWindowEvent();
                        webViewWillCloseWindowEvent.f52335g.f214203a = -1;
                        webViewWillCloseWindowEvent.e();
                        walletMixOrderInfoUI.setResult(-1);
                        walletMixOrderInfoUI.finish();
                    }
                } else if (string.equalsIgnoreCase("ok")) {
                    m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle ok, payScene=%d prepayId=%s", Integer.valueOf(walletMixOrderInfoUI.f169980r), walletMixOrderInfoUI.f169974i);
                    if (walletMixOrderInfoUI.f169980r == 2) {
                        WebViewWillCloseWindowEvent webViewWillCloseWindowEvent2 = new WebViewWillCloseWindowEvent();
                        webViewWillCloseWindowEvent2.f52335g.f214203a = -1;
                        webViewWillCloseWindowEvent2.e();
                        if (!x8.K0(walletMixOrderInfoUI.f169974i)) {
                            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                            Intent intent = new Intent();
                            intent.putExtra("intent_pay_end", true);
                            intent.putExtra("is_jsapi_close_page", bool2 ? 1 : 0);
                            r10 r10Var = walletPayResultEvent.f52306g;
                            r10Var.f213969a = intent;
                            r10Var.f213972d = walletMixOrderInfoUI.f169974i;
                            r10Var.f213971c = -1;
                            r10Var.f213974f = 1;
                            walletPayResultEvent.e();
                        }
                        walletMixOrderInfoUI.setResult(-1);
                        walletMixOrderInfoUI.finish();
                    }
                } else {
                    m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle else, payScene=%d prepayId=%s", Integer.valueOf(walletMixOrderInfoUI.f169980r), walletMixOrderInfoUI.f169974i);
                    WebViewWillCloseWindowEvent webViewWillCloseWindowEvent3 = new WebViewWillCloseWindowEvent();
                    webViewWillCloseWindowEvent3.f52335g.f214203a = 0;
                    webViewWillCloseWindowEvent3.e();
                    WalletPayResultEvent walletPayResultEvent2 = new WalletPayResultEvent();
                    String str = walletMixOrderInfoUI.f169974i;
                    r10 r10Var2 = walletPayResultEvent2.f52306g;
                    r10Var2.f213972d = str;
                    r10Var2.f213971c = 0;
                    walletPayResultEvent2.e();
                    walletMixOrderInfoUI.setResult(0);
                    walletMixOrderInfoUI.finish();
                }
                if (iTransmitKvData.getString("result").equals("ok")) {
                    m2.j(WxCrossServices.TAG, "startOverseaWalletSuccPageUseCase, publish ok WalletPayResultEvent", null);
                    WalletPayResultEvent walletPayResultEvent3 = new WalletPayResultEvent();
                    r10 r10Var3 = walletPayResultEvent3.f52306g;
                    r10Var3.f213971c = -1;
                    r10Var3.f213974f = 2;
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_is_clear_failure", -1);
                    r10Var3.f213969a = intent2;
                    walletPayResultEvent3.e();
                    return;
                }
                if (iTransmitKvData.getString("result").equals("fail")) {
                    m2.j(WxCrossServices.TAG, "startOverseaWalletSuccPageUseCase, publish canceled WalletPayResultEvent", null);
                    WalletPayResultEvent walletPayResultEvent4 = new WalletPayResultEvent();
                    r10 r10Var4 = walletPayResultEvent4.f52306g;
                    r10Var4.f213971c = 0;
                    r10Var4.f213974f = 2;
                    Intent intent3 = new Intent();
                    intent3.putExtra("key_is_clear_failure", -1);
                    r10Var4.f213969a = intent3;
                    walletPayResultEvent4.e();
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$37 */
    public class AnonymousClass37 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass37(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (context instanceof WalletIbgOrderInfoUI) {
                String string = iTransmitKvData.getString("result");
                String string2 = iTransmitKvData.getString("subscribe_username");
                WalletIbgOrderInfoUI walletIbgOrderInfoUI = (WalletIbgOrderInfoUI) context;
                walletIbgOrderInfoUI.getClass();
                m2.j("MicroMsg.WalletIbgOrderInfoUI", "onKindaPayIBGGetSuccPageBack, result: %s", string);
                if (string.equalsIgnoreCase("fail")) {
                    walletIbgOrderInfoUI.setResult(0);
                } else if (string.equalsIgnoreCase("ok")) {
                    if (!x8.K0(string2)) {
                        m2.j("MicroMsg.WalletIbgOrderInfoUI", "hy: doing netscene subscribe...subscribe_username: %s", string2);
                        j1.i();
                        j1.n().f345592b.g(new com.tencent.mm.wallet_core.model.a1(string2));
                    }
                    walletIbgOrderInfoUI.setResult(-1);
                }
                walletIbgOrderInfoUI.finish();
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$38 */
    public class AnonymousClass38 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass38(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null) {
                Intent intent = new Intent();
                intent.putExtra("pay_success", iTransmitKvData.getInt("pay_success"));
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$39 */
    public class AnonymousClass39 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass39(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null) {
                Intent intent = new Intent();
                intent.putExtra("finished", iTransmitKvData.getInt("finished"));
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$4 */
    public class AnonymousClass4 implements UseCaseCallback {
        final /* synthetic */ Context val$context;

        public AnonymousClass4(Context context) {
            context = context;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Context context = context;
            if (context instanceof OrderHandlerUI) {
                ((OrderHandlerUI) context).finish();
                WxCrossServices.report.reset();
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$40 */
    public class AnonymousClass40 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass40(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null) {
                Intent intent = new Intent();
                intent.putExtra("finished", iTransmitKvData.getInt("finished"));
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$41 */
    public class AnonymousClass41 implements UseCaseCallback {
        public AnonymousClass41() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$42 */
    public class AnonymousClass42 implements UseCaseCallback {
        public AnonymousClass42() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$43 */
    public class AnonymousClass43 implements UseCaseCallback {
        final /* synthetic */ j val$callback;

        public AnonymousClass43(j jVar) {
            jVar = jVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            int i16 = iTransmitKvData.getInt("retcode");
            j jVar = jVar;
            if (jVar != null) {
                jVar.a(i16);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$44 */
    /* loaded from: classes.dex */
    public class AnonymousClass44 implements UseCaseCallback {
        final /* synthetic */ n val$callback;

        public AnonymousClass44(n nVar) {
            nVar = nVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            final String string = iTransmitKvData.getString("status");
            final byte[] binary = iTransmitKvData.getBinary("respData");
            SettingsTeenModeMain$$b settingsTeenModeMain$$b = (SettingsTeenModeMain$$b) nVar;
            settingsTeenModeMain$$b.getClass();
            int i16 = SettingsTeenModeMain.H;
            final SettingsTeenModeMain settingsTeenModeMain = settingsTeenModeMain$$b.f162970a;
            settingsTeenModeMain.getClass();
            x3.h(new Runnable() { // from class: com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain$$c
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsTeenModeMain settingsTeenModeMain2 = settingsTeenModeMain;
                    View view = settingsTeenModeMain2.f162958p;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "lambda$updateWCPayLimit$1", "(Ljava/lang/String;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "lambda$updateWCPayLimit$1", "(Ljava/lang/String;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    settingsTeenModeMain2.f162957o.setText(string);
                    settingsTeenModeMain2.f162957o.setVisibility(0);
                    settingsTeenModeMain2.f162959q = binary;
                }
            });
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$45 */
    public class AnonymousClass45 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass45(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Intent intent = new Intent();
            intent.putExtra("event", iTransmitKvData.getString("event"));
            iVar.onKindaBusinessCallback(intent);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$46 */
    public class AnonymousClass46 implements c {
        public AnonymousClass46() {
        }

        @Override // ru0.c
        public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
            m2.j(WxCrossServices.TAG, "onGetLocation isOk: %b, %s, %s", Boolean.valueOf(z16), Float.valueOf(f17), Float.valueOf(f16));
            if (z16) {
                if (f17 == WxCrossServices.this.lastLat && f16 == WxCrossServices.this.lastLng) {
                    m2.j(WxCrossServices.TAG, "lat and lng is same, ignore update address", null);
                } else {
                    m2.j(WxCrossServices.TAG, "update four address data", null);
                    ((ru0.g) ((n20.e) ((o20.g) n0.c(o20.g.class))).aa()).b(new o20.h(f17, f16, true), WxCrossServices.this.upAddr);
                }
            }
            ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
            ru0.p.d().k(this);
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$47 */
    public class AnonymousClass47 implements e {
        public AnonymousClass47() {
        }

        @Override // o20.e
        public void onLocationAddr(Addr addr) {
            String str;
            m2.j(WxCrossServices.TAG, "on location addr get, prov is %s, city is %s, disc is %s", addr.f66775f, addr.f66776g, addr.f66778i);
            ((ru0.g) ((n20.e) ((o20.g) n0.c(o20.g.class))).aa()).c(WxCrossServices.this.upAddr);
            et6 et6Var = new et6();
            et6Var.f398508d = addr.f66786t;
            et6Var.f398509e = addr.f66787u;
            et6Var.f398510f = addr.f66775f;
            et6Var.f398511g = addr.f66776g;
            et6Var.f398512h = addr.f66778i;
            et6Var.f398513i = addr.A;
            try {
                str = new String(et6Var.toByteArray(), "ISO-8859-1");
            } catch (IOException e16) {
                m2.e(WxCrossServices.TAG, "save config exp, " + e16.getLocalizedMessage(), null);
                str = "";
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_WCPAY_LOCATION_CACHE_CONFIG_STRING_SYNC, str);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$48 */
    public class AnonymousClass48 implements UseCaseCallback {
        final /* synthetic */ o val$callback;

        public AnonymousClass48(o oVar) {
            oVar = oVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iTransmitKvData.getInt("pay_success") != 1) {
                ((com.tencent.mm.plugin.wallet.pay.ui.n) oVar).a(null, null);
                return;
            }
            ((com.tencent.mm.plugin.wallet.pay.ui.n) oVar).a(iTransmitKvData.getString("result_token"), iTransmitKvData.getString("bind_serial"));
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$49 */
    public class AnonymousClass49 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass49(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Intent intent = new Intent();
            intent.putExtra(StateEvent.Name.ERROR_CODE, iTransmitKvData.getInt(StateEvent.Name.ERROR_CODE));
            intent.putExtra("error_msg", iTransmitKvData.getString("error_msg"));
            intent.putExtra("need_show_protocal", iTransmitKvData.getInt("need_show_protocal"));
            iVar.onKindaBusinessCallback(intent);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$5 */
    public class AnonymousClass5 implements UseCaseCallback {
        public AnonymousClass5() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            walletPayResultEvent.f52306g.f213971c = iTransmitKvData.getString("result").equals("ok") ? -1 : 0;
            walletPayResultEvent.e();
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$50 */
    public class AnonymousClass50 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass50(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Intent intent = new Intent();
            intent.putExtra("error_msg", iTransmitKvData.getString("error_msg"));
            intent.putExtra("other_verify_title_state", iTransmitKvData.getString("other_verify_title_state"));
            iVar.onKindaBusinessCallback(intent);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$51 */
    public class AnonymousClass51 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass51(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            Intent intent = new Intent();
            intent.putExtra("key_error_msg", iTransmitKvData.getString("key_error_msg"));
            intent.putExtra("ftf_pay_url", iTransmitKvData.getString("key_collect_pay_url"));
            intent.putExtra("ftf_fixed_fee", (int) iTransmitKvData.getLong("key_collect_fee"));
            intent.putExtra("ftf_fixed_fee_type", iTransmitKvData.getString("key_collect_fee_type"));
            intent.putExtra("ftf_fixed_desc", iTransmitKvData.getString("key_collect_fee_desc"));
            intent.putExtra("key_error_level", iTransmitKvData.getInt("key_collect_error_level"));
            intent.putExtra("key_currency_unit", iTransmitKvData.getString("key_collect_currenct_unit"));
            intent.putExtra("key_save_notify_info", new String(iTransmitKvData.getBinary("key_collect_save_notify_info")));
            intent.putExtra("ftf_fixed_desc_required", iTransmitKvData.getBool("key_collect_desc_required"));
            intent.putExtra("ftf_fixed_desc_placeholder", iTransmitKvData.getString("key_collect_fee_desc_placeholder"));
            iVar.onKindaBusinessCallback(intent);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$52 */
    public class AnonymousClass52 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass52(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            m2.j(WxCrossServices.TAG, "wallet lock setting kinda callback, action_code is %d", Integer.valueOf(iTransmitKvData.getInt("action_code")));
            Intent intent = new Intent();
            intent.putExtra("result", true);
            i iVar = iVar;
            if (iVar != null) {
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$53 */
    public class AnonymousClass53 implements UseCaseCallback {
        final /* synthetic */ i val$callback;
        final /* synthetic */ Intent val$pageIntent;

        public AnonymousClass53(Intent intent, i iVar) {
            intent = intent;
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            int i16 = iTransmitKvData.getInt("retCode");
            m2.j(WxCrossServices.TAG, "touchLockUseCase kinda callback, retcode is %s", Integer.valueOf(i16));
            if (i16 == 1) {
                String string = iTransmitKvData.getString("auth_fid");
                if (!x8.K0(string)) {
                    wg4.a.a(string);
                }
                if (!iTransmitKvData.getBool("verifyByPwd")) {
                    wg4.a.f391910a = SystemClock.elapsedRealtime();
                }
            }
            WxCrossServices.this.handleWalletLockKindaCallBack(i16, intent, iVar);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$54 */
    public class AnonymousClass54 implements UseCaseCallback {
        final /* synthetic */ i val$callback;
        final /* synthetic */ Intent val$pageIntent;

        public AnonymousClass54(Intent intent, i iVar) {
            intent = intent;
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            int i16 = iTransmitKvData.getInt("retCode");
            m2.j(WxCrossServices.TAG, "patternLockUseCase kinda callback, retcode is %s", Integer.valueOf(i16));
            if (i16 == 1) {
                yg4.i.f436637a = SystemClock.elapsedRealtime();
                yg4.i.e();
                yg4.i.g();
                yg4.i.f();
            }
            WxCrossServices.this.handleWalletLockKindaCallBack(i16, intent, iVar);
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$55 */
    public class AnonymousClass55 implements UseCaseCallback {
        public AnonymousClass55() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$56 */
    public class AnonymousClass56 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass56(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            int i16 = iTransmitKvData.getInt("result_code");
            m2.j(WxCrossServices.TAG, "retcode is %s", Integer.valueOf(i16));
            Intent intent = new Intent();
            intent.putExtra("retcode", i16);
            if (i16 == 1) {
                String string = iTransmitKvData.getString("encrypt_pwd");
                if (!x8.K0(string)) {
                    intent.putExtra("encryptPasswd", string);
                }
                String string2 = iTransmitKvData.getString("signature");
                if (!x8.K0(string2)) {
                    intent.putExtra("signature", string2);
                }
            }
            i iVar = iVar;
            if (iVar != null) {
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$57 */
    public class AnonymousClass57 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass57(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            int i16 = iTransmitKvData.getInt("scan_continue");
            m2.j(WxCrossServices.TAG, "WPHK hkScanCodeRouteUseCase call back, scan_contiune is : %s", Integer.valueOf(i16));
            Intent intent = new Intent();
            intent.putExtra("scan_continue", i16);
            i iVar = iVar;
            if (iVar != null) {
                iVar.onKindaBusinessCallback(intent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$6 */
    public class AnonymousClass6 implements DialogInterface.OnCancelListener {
        public AnonymousClass6() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$7 */
    public class AnonymousClass7 implements UseCaseCallback {
        public AnonymousClass7() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            m2.j(WxCrossServices.TAG, "startScanQRCodePay call()", null);
            if (WxCrossServices.this.mDialogForScanPay != null) {
                WxCrossServices.this.mDialogForScanPay.dismiss();
                WxCrossServices.this.mDialogForScanPay = null;
            }
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            int i16 = iTransmitKvData.getInt("scanQRCodeState");
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213971c = i16;
            r10Var.f213973e = true;
            iTransmitKvData.getString("failReason");
            r10Var.getClass();
            walletPayResultEvent.e();
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$8 */
    public class AnonymousClass8 implements UseCaseCallback {
        final /* synthetic */ i val$callback;

        public AnonymousClass8(i iVar) {
            iVar = iVar;
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            if (iVar != null && iTransmitKvData != null) {
                Intent intent = new Intent();
                intent.putExtra(StateEvent.Name.ERROR_CODE, iTransmitKvData.getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE));
                iVar.onKindaBusinessCallback(intent);
            }
            WxCrossServices.report.reset();
        }
    }

    /* renamed from: com.tencent.kinda.framework.WxCrossServices$9 */
    public class AnonymousClass9 implements DialogInterface.OnClickListener {
        final /* synthetic */ Context val$context;

        public AnonymousClass9(Context context) {
            context = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Context context = context;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    public static class MaybeCrashReport {
        public void judgeReport() {
            long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_WALLET_ENTER_PAY_TIME_LONG_SYNC, 0L)).longValue();
            if (jLongValue > 0) {
                g0.INSTANCE.c(20560, Integer.valueOf(((Integer) j1.u().d().m(y2.USERINFO_WALLET_ENTER_PAY_SCENE_INT_SYNC, 0)).intValue()), Long.valueOf(jLongValue));
            }
            reset();
        }

        public void markEnterPay(int i16) {
            ((cc.y) n0.c(cc.y.class)).requireAccountInitialized();
            j1.u().d().x(y2.USERINFO_WALLET_ENTER_PAY_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
            j1.u().d().x(y2.USERINFO_WALLET_ENTER_PAY_SCENE_INT_SYNC, Integer.valueOf(i16));
        }

        public void reset() {
            ((cc.y) n0.c(cc.y.class)).requireAccountInitialized();
            j1.u().d().x(y2.USERINFO_WALLET_ENTER_PAY_TIME_LONG_SYNC, 0L);
            j1.u().d().x(y2.USERINFO_WALLET_ENTER_PAY_SCENE_INT_SYNC, 0);
        }
    }

    static {
        KindaContext.initStack();
    }

    public WxCrossServices() {
        b0 b0Var = b0.f50648d;
        this.appListener = new IListener<AppActiveEvent>(b0Var) { // from class: com.tencent.kinda.framework.WxCrossServices.12

            /* renamed from: com.tencent.kinda.framework.WxCrossServices$12$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ AppActiveEvent val$event;

                public AnonymousClass1(AppActiveEvent appActiveEvent2) {
                    appActiveEvent = appActiveEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (appActiveEvent.f51323g.f213887a) {
                        KindaApp.appKinda().applicationEnterForeground();
                    } else {
                        KindaApp.appKinda().applicationEnterBackground();
                        WxCrossServices.report.reset();
                    }
                }
            }

            public AnonymousClass12(y b0Var2) {
                super(b0Var2);
                this.__eventId = 2123042947;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(AppActiveEvent appActiveEvent2) {
                if (appActiveEvent2 == null || appActiveEvent2.f51323g == null) {
                    return false;
                }
                x3.h(new Runnable() { // from class: com.tencent.kinda.framework.WxCrossServices.12.1
                    final /* synthetic */ AppActiveEvent val$event;

                    public AnonymousClass1(AppActiveEvent appActiveEvent22) {
                        appActiveEvent = appActiveEvent22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (appActiveEvent.f51323g.f213887a) {
                            KindaApp.appKinda().applicationEnterForeground();
                        } else {
                            KindaApp.appKinda().applicationEnterBackground();
                            WxCrossServices.report.reset();
                        }
                    }
                });
                return false;
            }
        };
        this.netListener = new r0() { // from class: com.tencent.kinda.framework.WxCrossServices.13
            public AnonymousClass13() {
            }

            @Override // com.tencent.mm.network.s0
            public void onNetworkChange(int i16) {
                LinkedList linkedList;
                com.tencent.mm.wallet_core.b.a().getClass();
                if (WxCrossServices.this.mInitFlag && KindaApp.appKinda().isInAnyUseCase()) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    Context context = a3.f181960a;
                    if (!w4.s(context)) {
                        iTransmitKvDataCreate.putString("type", "NON_NETWORK");
                    } else if (w4.i(context) == 0) {
                        iTransmitKvDataCreate.putString("type", "WIFI");
                        i0 i0Var = v0.f182545a;
                        String strJ = i0Var.j(false);
                        String strF = i0Var.f(false);
                        if (strJ != null && strF != null) {
                            HashMap map = new HashMap();
                            map.put(TPDownloadProxyEnum.USER_SSID, strJ);
                            map.put(TPDownloadProxyEnum.USER_BSSID, strF);
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry entry : map.entrySet()) {
                                arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                            }
                            String strJoin = TextUtils.join("&", arrayList);
                            byte[] bArr = new byte[16];
                            byte[] bytes = f1.a().getBytes();
                            if (bytes == null || bytes.length <= 0) {
                                bytes = ("" + System.currentTimeMillis()).getBytes();
                            }
                            int i17 = 0;
                            int i18 = 0;
                            do {
                                bArr[i18] = bytes[i17];
                                i18++;
                                i17++;
                                if (i17 >= bytes.length) {
                                    i17 = 0;
                                }
                            } while (i18 < 16);
                            r1 r1Var = new r1();
                            byte[] bArrEncode = Base64.encode(bArr, 0);
                            if (l0.f345065b == null) {
                                l0.f345065b = new l0();
                            }
                            r1Var.f408635o = l0.f345065b.a(bArrEncode);
                            String str = new String(Base64.encode(AesEcb.aesCryptEcb(strJoin.getBytes(), bArr, true, true), 0));
                            r1Var.f408634n = str;
                            iTransmitKvDataCreate.putString("info", str);
                            iTransmitKvDataCreate.putString("info_key", r1Var.f408635o);
                        }
                    } else {
                        if (w4.q(context)) {
                            iTransmitKvDataCreate.putString("type", "4G");
                        } else if (w4.p(context)) {
                            iTransmitKvDataCreate.putString("type", "3G");
                        } else if (w4.o(context)) {
                            iTransmitKvDataCreate.putString("type", "2G");
                        } else {
                            iTransmitKvDataCreate.putString("type", "UNKNOW");
                        }
                        synchronized (w4.class) {
                            m2.e("MicroMsg.NetStatusUtil", "getCellInfoList() here will always return empty list, and mostly you should not read cell info list any more", null);
                            linkedList = new LinkedList();
                        }
                        if (linkedList.size() > 0) {
                            s.e.a(linkedList.get(0));
                            throw null;
                        }
                    }
                    KindaApp.appKinda().networkChange(iTransmitKvDataCreate);
                }
            }
        };
        this.walletLockListener = new IListener<WalletLockProtectEvent>(b0Var2) { // from class: com.tencent.kinda.framework.WxCrossServices.14
            public AnonymousClass14(y b0Var2) {
                super(b0Var2);
                this.__eventId = 1842411039;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(WalletLockProtectEvent walletLockProtectEvent) {
                if (walletLockProtectEvent.f52301g.f213567a != 5) {
                    return false;
                }
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putBool("check_wallet_lock_cancel", true);
                WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                return false;
            }
        };
        this.jsApiOfflineUserBindQueryEvent = null;
        this.jsApiOfflineUserBindQueryListener = new AnonymousClass15(b0Var2);
        this.upAddr = new e() { // from class: com.tencent.kinda.framework.WxCrossServices.47
            public AnonymousClass47() {
            }

            @Override // o20.e
            public void onLocationAddr(Addr addr) {
                String str;
                m2.j(WxCrossServices.TAG, "on location addr get, prov is %s, city is %s, disc is %s", addr.f66775f, addr.f66776g, addr.f66778i);
                ((ru0.g) ((n20.e) ((o20.g) n0.c(o20.g.class))).aa()).c(WxCrossServices.this.upAddr);
                et6 et6Var = new et6();
                et6Var.f398508d = addr.f66786t;
                et6Var.f398509e = addr.f66787u;
                et6Var.f398510f = addr.f66775f;
                et6Var.f398511g = addr.f66776g;
                et6Var.f398512h = addr.f66778i;
                et6Var.f398513i = addr.A;
                try {
                    str = new String(et6Var.toByteArray(), "ISO-8859-1");
                } catch (IOException e16) {
                    m2.e(WxCrossServices.TAG, "save config exp, " + e16.getLocalizedMessage(), null);
                    str = "";
                }
                j1.i();
                j1.u().d().x(y2.USERINFO_WCPAY_LOCATION_CACHE_CONFIG_STRING_SYNC, str);
            }
        };
    }

    private void fillOpeimId(ITransmitKvData iTransmitKvData) {
        if (d3.d4(currentSessionUserName) || d3.g4(currentSessionUserName)) {
            iTransmitKvData.putString("ww_user_name", currentSessionUserName);
        } else if (b2.P(currentSessionUserName)) {
            iTransmitKvData.putString("imunion_chat_room_name", currentSessionUserName);
        }
    }

    private String getPrepayIdFromPackage(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty() || (iIndexOf = str.indexOf("prepay_id=")) == -1) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf + 10);
        if (strSubstring.isEmpty()) {
            return null;
        }
        int iIndexOf2 = strSubstring.indexOf("&");
        return iIndexOf2 == -1 ? strSubstring : strSubstring.substring(0, iIndexOf2);
    }

    public void handleWalletLockKindaCallBack(int i16, Intent intent, i iVar) {
        Intent intent2 = new Intent();
        intent2.putExtra("retCode", i16);
        if (intent != null) {
            intent2.putExtra("page_intent", intent);
        }
        if (iVar != null) {
            iVar.onKindaBusinessCallback(intent2);
        }
    }

    private void initIfNeed() {
        tryLoadLibrary();
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar != null) {
            m2.j(TAG, "IFingerPrintMgr is not null", null);
            aVar.N7();
        }
        if (!this.mInitFlag) {
            this.appListener.alive();
            j1.n().a(this.netListener);
            KindaApp.instance().onCreate();
            this.mInitFlag = true;
        }
        ActivityController.resetFlag();
    }

    private boolean isCloseAllLiteAppUseCase() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_close_all_android, false);
    }

    private boolean isEnableLiteAppUseCase(String str) {
        if ("jsapiPay".equals(str)) {
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_jsapipay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase jsapiPay result: " + zNa, null);
            return zNa;
        }
        if ("appPay".equals(str)) {
            boolean zNa2 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_apppay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase appPay result: " + zNa2, null);
            return zNa2;
        }
        if ("scanQRCodePay".equals(str)) {
            boolean zNa3 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_scan_qrcode_pay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase scanQRCodePay result: " + zNa3, null);
            return zNa3;
        }
        if ("h5Pay".equals(str)) {
            boolean zNa4 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_h5pay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase h5Pay result: " + zNa4, null);
            return zNa4;
        }
        if ("snsPay".equals(str)) {
            boolean zNa5 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_snspay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase snsPay result: " + zNa5, null);
            return zNa5;
        }
        if ("offlinePay".equals(str)) {
            boolean zNa6 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_offlinepay_android, false);
            m2.j(TAG, "isEnableLiteAppUseCase offlinePay result: " + zNa6, null);
            return zNa6;
        }
        if (!"balanceRechargeUseCase".equals(str)) {
            m2.j(TAG, "isEnableLiteAppUseCase url: " + str + ", not matched any lite app use case", null);
            return false;
        }
        boolean zNa7 = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_usecases_balance_recharge_pay_android, false);
        m2.j(TAG, "isEnableLiteAppUseCase balanceRechargeUseCase result: " + zNa7, null);
        return zNa7;
    }

    private boolean isPrepayIdIndicatesLiteApp(String str) {
        if (str != null && str.length() >= 2) {
            if (!str.startsWith("wx") && !str.startsWith("up")) {
                m2.j(TAG, "prepay_id does not start with wx or up, not enable lite app use case", null);
                return false;
            }
            if (Character.getNumericValue(str.charAt(str.length() - 2)) == 1) {
                m2.j(TAG, "prepay_id indicates liteapp, enable lite app use case", null);
                return true;
            }
            m2.j(TAG, "prepay_id indicates non-liteapp, not enable lite app use case", null);
        }
        return false;
    }

    private boolean isQrCodeUrlIndicatesLiteApp(String str) {
        if (str != null && !str.isEmpty()) {
            if (!(str.startsWith("weixin://wxpay/bizpayurl") || str.startsWith("weixin://wxpay/bizpayurl/up") || str.startsWith("weixin://wxpay/pcpayurl/up"))) {
                m2.j(TAG, "qrCodeUrl does not have valid prefix, not enable lite app use case", null);
                return false;
            }
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("pr");
                if (queryParameter != null && queryParameter.length() > 18) {
                    if (Character.getNumericValue(queryParameter.charAt(queryParameter.length() - 1)) == 1) {
                        m2.j(TAG, "qrCodeUrl pr parameter indicates liteapp, enable lite app use case", null);
                        return true;
                    }
                    m2.j(TAG, "qrCodeUrl pr parameter indicates non-liteapp, not enable lite app use case", null);
                    return false;
                }
                m2.j(TAG, "qrCodeUrl pr parameter not found or length <= 18, not enable lite app use case", null);
                return false;
            } catch (Exception e16) {
                m2.e(TAG, "Error parsing qrCodeUrl: " + e16.getMessage(), null);
            }
        }
        return false;
    }

    public static void judgeReprot() {
        report.judgeReport();
    }

    private ITransmitKvData prepareInWxAppPayUseCase(Bundle bundle) {
        g0.INSTANCE.idkeyStat(1004L, 19L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startInWxAppPayUseCase %s", new c4());
        initIfNeed();
        preparePayDesk();
        report.markEnterPay(bundle.getInt("payScene"));
        String string = bundle.getString("prepayId", "");
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("prepay_id", string);
        iTransmitKvDataCreate.putString("bank_type", bundle.getString("bankType", ""));
        iTransmitKvDataCreate.putString("bind_serial", bundle.getString("bindSerial", ""));
        iTransmitKvDataCreate.putInt("payScene", bundle.getInt("payScene"));
        iTransmitKvDataCreate.putInt("payChannel", bundle.getInt("payChannel"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        iTransmitKvDataCreate.putString("qrcode_url", bundle.getString("qrCodeUrl", ""));
        iTransmitKvDataCreate.putInt("qrcode_session_type", bundle.getInt("qrCodeSessionType"));
        iTransmitKvDataCreate.putString("qrcode_session_name", bundle.getString("qrCodeSessionName", ""));
        iTransmitKvDataCreate.putString("qrcode_timeline_objid", bundle.getString("qrCodeTimelineObjId", ""));
        iTransmitKvDataCreate.putBool("enableDuplicate", bundle.getInt("enableDuplicate") == 1);
        iTransmitKvDataCreate.putInt("chat_type", bundle.getInt("chatType"));
        iTransmitKvDataCreate.putInt("send_type", bundle.getInt("sendType"));
        iTransmitKvDataCreate.putString("qrcodeSenderName", bundle.getString("qrcodeSenderName"));
        iTransmitKvDataCreate.putString("qrcodeSenderMsgId", bundle.getString("qrcodeSenderMsgId"));
        String string2 = bundle.getString("customSucTip");
        if (!x8.K0(string2)) {
            iTransmitKvDataCreate.putString("succ_tip", string2);
        }
        return iTransmitKvDataCreate;
    }

    private void preparePayDesk() {
        rf4.g0.d(5);
    }

    private ITransmitKvData processBindCardBundle(Bundle bundle) {
        boolean z16 = bundle.getInt("key_bind_scene", -1) == 1;
        int i16 = bundle.getInt("reg_flag", -1);
        if (i16 == -1) {
            i16 = ((pb0.a3) n0.c(pb0.a3.class)).Ka().x0().field_is_reg;
        }
        boolean z17 = bundle.getInt("key_bind_scene") == 8;
        int i17 = ((pb0.a3) n0.c(pb0.a3.class)).Ma().t() ? 2 : 1;
        String strQ = ((pb0.a3) n0.c(pb0.a3.class)).Ma().q();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putBool("bPresent", z16);
        iTransmitKvDataCreate.putInt("regFlag", i16);
        iTransmitKvDataCreate.putInt("cardUserFlag", i17);
        iTransmitKvDataCreate.putString("trueName", strQ);
        iTransmitKvDataCreate.putInt("addPayCardScene", bundle.getInt("key_bind_scene", -1));
        iTransmitKvDataCreate.putInt("bindScene", bundle.getInt("key_bind_scene", -1));
        iTransmitKvDataCreate.putInt("realnameScene", bundle.getInt("entry_scene", -1));
        iTransmitKvDataCreate.putBool("isWebankLoadScene", z17);
        iTransmitKvDataCreate.putString("password", bundle.getString("key_pwd1"));
        if (!bundle.getString("kreq_token", "").isEmpty()) {
            iTransmitKvDataCreate.putString("token", bundle.getString("kreq_token"));
        }
        if (!bundle.getString("usertoken", "").isEmpty()) {
            iTransmitKvDataCreate.putString("usertoken", bundle.getString("usertoken"));
        }
        iTransmitKvDataCreate.putBool("canChangeRealname", bundle.getBoolean("key_bind_show_change_card", false));
        iTransmitKvDataCreate.putBool("canPassPwd", bundle.getBoolean("key_bind_card_can_pass_pwd", false));
        iTransmitKvDataCreate.putString("usertoken", bundle.getString("key_bind_card_user_token", ""));
        RealNameBundle realNameBundle = bundle.containsKey("realname_verify_process_bundle") ? (RealNameBundle) bundle.getParcelable("realname_verify_process_bundle") : null;
        if (realNameBundle != null) {
            iTransmitKvDataCreate.putBool("isNewRealname", true);
            iTransmitKvDataCreate.putString("rn_realname_scene", bundle.getString("key_realname_scene", ""));
            iTransmitKvDataCreate.putString("rn_true_name", realNameBundle.f169404d);
            iTransmitKvDataCreate.putString("rn_cre_type", "" + realNameBundle.f169407g);
            iTransmitKvDataCreate.putString("rn_cre_name", realNameBundle.f169408h);
            iTransmitKvDataCreate.putString("rn_identify_card_origin", realNameBundle.f169405e);
            iTransmitKvDataCreate.putString("rn_encry_identity_card", realNameBundle.f169406f);
            iTransmitKvDataCreate.putInt("rn_creid_renewal_origin", realNameBundle.f169414q);
            iTransmitKvDataCreate.putInt("rn_cre_expire_date_origin_year", realNameBundle.f169416s);
            iTransmitKvDataCreate.putInt("rn_cre_expire_date_origin_month", realNameBundle.f169417t);
            iTransmitKvDataCreate.putInt("rn_cre_expire_date_origin_day", realNameBundle.f169418u);
            if (!x8.K0(realNameBundle.f169415r)) {
                iTransmitKvDataCreate.putString("rn_cre_expire_date_encrypt", new Encrypt().desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(realNameBundle.f169416s), Integer.valueOf(realNameBundle.f169417t), Integer.valueOf(realNameBundle.f169418u))));
            }
            iTransmitKvDataCreate.putInt("rn_cre_effect_date_origin_year", realNameBundle.E);
            iTransmitKvDataCreate.putInt("rn_cre_effect_date_origin_month", realNameBundle.F);
            iTransmitKvDataCreate.putInt("rn_cre_effect_date_origin_day", realNameBundle.G);
            if (!x8.K0(realNameBundle.D)) {
                iTransmitKvDataCreate.putString("rn_cre_effect_date_encrypt", new Encrypt().desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(realNameBundle.E), Integer.valueOf(realNameBundle.F), Integer.valueOf(realNameBundle.G))));
            }
            iTransmitKvDataCreate.putInt("rn_birth_date_origin_year", realNameBundle.f169420w);
            iTransmitKvDataCreate.putInt("rn_birth_date_origin_month", realNameBundle.f169421x);
            iTransmitKvDataCreate.putInt("rn_birth_date_origin_day", realNameBundle.f169422y);
            iTransmitKvDataCreate.putString("rn_country", realNameBundle.f169410m);
            iTransmitKvDataCreate.putString("rn_province", realNameBundle.f169411n);
            iTransmitKvDataCreate.putString("rn_city", realNameBundle.f169412o);
            iTransmitKvDataCreate.putString("rn_areaStr", realNameBundle.f169413p);
            iTransmitKvDataCreate.putString("rn_profession_type", "" + realNameBundle.f169409i.f169403e);
            iTransmitKvDataCreate.putString("rn_profession_name", realNameBundle.f169409i.f169402d);
            iTransmitKvDataCreate.putString("rn_iso_country_code", realNameBundle.f169423z);
            iTransmitKvDataCreate.putInt("rn_sex", realNameBundle.I);
            iTransmitKvDataCreate.putString("rn_detail_address", realNameBundle.C);
            boolean z18 = bundle.getBoolean("realname_verify_process_need_face", false);
            iTransmitKvDataCreate.putBool("rn_is_need_face", z18);
            if (z18) {
                iTransmitKvDataCreate.putInt("rn_scene", (int) bundle.getLong("realname_verify_process_face_scene"));
                iTransmitKvDataCreate.putString("rn_package", bundle.getString("realname_verify_process_face_package"));
                iTransmitKvDataCreate.putString("rn_package_sign", bundle.getString("realname_verify_process_face_package_sign"));
            }
            iTransmitKvDataCreate.putString("rn_session_id", bundle.getString("key_realname_sessionid", ""));
        }
        iTransmitKvDataCreate.putInt("bindCardScene", bundle.getInt("key_bind_scene"));
        iTransmitKvDataCreate.putString("bindCardUuid", i1.f200559c);
        iTransmitKvDataCreate.putString("deviceName", w0.m());
        iTransmitKvDataCreate.putString("deviceType", "");
        iTransmitKvDataCreate.putBool("BindCardV2", true);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        iTransmitKvDataCreate.putBool("marketingSwitchClosed", bundle.getBoolean("key_marketing_switch_closed", false));
        iTransmitKvDataCreate.putBool("realname_is_minor_bindcard", bundle.getBoolean("realname_is_minor_bindcard", false));
        iTransmitKvDataCreate.putBool("should_block_usecase_stop_when_add_card_success", bundle.getBoolean("should_block_usecase_stop_when_add_card_success", false));
        iTransmitKvDataCreate.putString("notifyType", bundle.getString("notifyType"));
        iTransmitKvDataCreate.putBool("stopUseCase", bundle.getBoolean("stopUseCase"));
        return iTransmitKvDataCreate;
    }

    private boolean shouldStartLiteAppUseCase(String str, ITransmitKvData iTransmitKvData) {
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        if (iIntValue != 0 && iIntValue != 1) {
            m2.j(TAG, "shouldStartLiteAppUseCase, walletRegion %s is not CN, return false", Integer.valueOf(iIntValue));
            return false;
        }
        if (isCloseAllLiteAppUseCase()) {
            m2.j(TAG, "isCloseAllLiteAppUseCase, not enable lite app use case", null);
            return false;
        }
        if (iTransmitKvData != null) {
            String string = iTransmitKvData.getString("prepay_id");
            if (string.startsWith("sns")) {
                m2.j(TAG, "sns not support", null);
                return false;
            }
            if (isPrepayIdIndicatesLiteApp(string)) {
                return true;
            }
            String string2 = iTransmitKvData.getString("package");
            if ((string2 != null && isPrepayIdIndicatesLiteApp(getPrepayIdFromPackage(string2))) || isQrCodeUrlIndicatesLiteApp(iTransmitKvData.getString("qrCodeUrl"))) {
                return true;
            }
        }
        if (this.kindaLiteMgr.enableLiteAppUseCase(str) || isEnableLiteAppUseCase(str)) {
            return true;
        }
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_kinda_lite_usecases_android", "");
        String strIa2 = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_kinda_lite_usecases_internal_android", "");
        List listAsList = Arrays.asList(strIa.split(","));
        List listAsList2 = Arrays.asList(strIa2.split(","));
        ArrayList arrayList = new ArrayList(listAsList);
        arrayList.addAll(listAsList2);
        m2.j(TAG, "mergedKindaLiteUseCases: %s", arrayList);
        if (!arrayList.contains(str)) {
            return false;
        }
        m2.j(TAG, "shouldStartLiteAppUseCase, url: %s, return true", str);
        return true;
    }

    private boolean startLqtDetailUseCase(Context context, ITransmitKvData iTransmitKvData) {
        m2.j(TAG, "start LqtDetailUseCase", null);
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_wcpay_lqt_detail_kinda_enable_android, false)) {
            return false;
        }
        startUseCase("lqt", iTransmitKvData, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.24
            private byte _hellAccFlag_;
            final /* synthetic */ Context val$context;

            public AnonymousClass24(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData2) {
                String string = iTransmitKvData2.getString("dataSource");
                String string2 = iTransmitKvData2.getString("cmdWord");
                if (x8.K0(string) || x8.K0(string2)) {
                    m2.j(WxCrossServices.TAG, "datasource or cmdword is null!", null);
                    return;
                }
                if (!(context instanceof MMActivity)) {
                    m2.j(WxCrossServices.TAG, "context is not instance of mmactivity", null);
                }
                MMActivity mMActivity = (MMActivity) context;
                if (string.equals("lqt")) {
                    if (string2.equals("startAutoChargeSetting")) {
                        Intent intent = new Intent(mMActivity, (Class<?>) WalletLqtBalanceAutoTransferUI.class);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        a.d(mMActivity, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        mMActivity.startActivity((Intent) arrayList.get(0));
                        a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("startPlainIndex")) {
                        Intent intent2 = new Intent(mMActivity, (Class<?>) WalletLqtPlanBeforeHomeUI.class);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent2);
                        Collections.reverse(arrayList2);
                        a.d(mMActivity, arrayList2.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        mMActivity.startActivity((Intent) arrayList2.get(0));
                        a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("jumpStaticVideo")) {
                        String string3 = iTransmitKvData2.getString("video_url");
                        Intent intent3 = new Intent(mMActivity, (Class<?>) WalletKnowLqtFullScreenVideoUI.class);
                        intent3.putExtra("videoUrl", string3);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent3);
                        Collections.reverse(arrayList3);
                        a.d(mMActivity, arrayList3.toArray(), "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        mMActivity.startActivity((Intent) arrayList3.get(0));
                        a.f(mMActivity, "com/tencent/kinda/framework/WxCrossServices$24", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("jumpVideoFeed")) {
                        String string4 = iTransmitKvData2.getString("feed_id");
                        String string5 = iTransmitKvData2.getString("nonce_id");
                        Intent intent4 = new Intent();
                        intent4.putExtra("feed_object_id", v.Y(string4));
                        intent4.putExtra("feed_object_nonceId", string5);
                        intent4.putExtra("key_comment_scene", 1);
                        intent4.putExtra("tab_type", 1001);
                        ((f5) n0.c(f5.class)).getClass();
                        a1.f11528a.w(mMActivity, intent4, false);
                    }
                }
            }
        });
        return true;
    }

    public static void tryLoadLibrary() {
        if (((p) n0.c(p.class)).isKindaEnabled()) {
            eo.d0.o(Mars.libMarsXlog);
            eo.d0.o("kinda_android");
        }
    }

    @Override // mq4.p
    public boolean TenPaySDKABTestKindaEnable() {
        com.tencent.mm.wallet_core.b.a().getClass();
        return true;
    }

    @Override // mq4.p
    public boolean canOpenKindaCashier(Context context) {
        initIfNeed();
        com.tencent.mm.wallet_core.b.a().getClass();
        if (KindaApp.appKinda().getIsPaying() || this.kindaLiteMgr.isPaying()) {
            m2.j("canOpenKindaCashier", "is paying", null);
            return false;
        }
        m2.j("canOpenKindaCashier", "not paying", null);
        KindaApp.appKinda().stopUseCase("rootUseCase");
        return true;
    }

    @Override // mq4.p
    public void checkIfNeedRequestUserBindqueryWhenUnBindCard(String str) {
        KindaApp.appKinda().checkIfNeedRequestUserBindqueryWhenUnBindCard(str);
    }

    @Override // mq4.p
    public void checkIfNeedUpdateOfflinePayToken() {
        KindaApp.appKinda().checkIfNeedUpdateOfflinePayToken();
    }

    @Override // mq4.p
    public void ensureLibraryLoaded() {
        tryLoadLibrary();
    }

    @Override // mq4.p
    public long getColorByMode(long j16, long j17) {
        DynamicColor dynamicColor = new DynamicColor();
        dynamicColor.mNormalColor = j16;
        dynamicColor.mDarkmodeColor = j17;
        return ColorUtil.getColorByMode(dynamicColor, false);
    }

    @Override // mq4.p
    public Activity getCrossActivity() {
        return KindaContext.getTopOrUIPageFragmentActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0034  */
    @Override // mq4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getOverseaFunctionUrlWithToken(java.lang.String r14) throws java.net.MalformedURLException, java.net.URISyntaxException {
        /*
            r13 = this;
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r13.overseaWalletRequestInfo
            java.lang.String r1 = ""
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Throwable -> L18
            r3.<init>(r14)     // Catch: java.lang.Throwable -> L18
            java.net.URI r3 = r3.toURI()     // Catch: java.lang.Throwable -> L18
            if (r3 == 0) goto L15
            java.lang.String r3 = r3.getHost()     // Catch: java.lang.Throwable -> L18
            goto L16
        L15:
            r3 = r2
        L16:
            if (r3 != 0) goto L19
        L18:
            r3 = r1
        L19:
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L25
            boolean r6 = r0.containsKey(r3)
            if (r6 != r4) goto L25
            r6 = r4
            goto L26
        L25:
            r6 = r5
        L26:
            if (r6 == 0) goto L34
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 != 0) goto L35
        L34:
            r0 = r1
        L35:
            int r3 = r0.length()
            if (r3 != 0) goto L3c
            goto L3d
        L3c:
            r4 = r5
        L3d:
            if (r4 == 0) goto L41
            goto Lc8
        L41:
            java.lang.String r3 = "_stk"
            java.lang.String r4 = "New URL: "
            java.net.URL r5 = new java.net.URL     // Catch: java.lang.Throwable -> Lc7
            r5.<init>(r14)     // Catch: java.lang.Throwable -> Lc7
            java.net.URI r5 = r5.toURI()     // Catch: java.lang.Throwable -> Lc7
            if (r5 != 0) goto L54
            if (r14 != 0) goto Lc8
            goto Lc7
        L54:
            java.lang.String r14 = r5.getQuery()     // Catch: java.lang.Throwable -> Lc7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc7
            r6.<init>()     // Catch: java.lang.Throwable -> Lc7
            if (r14 == 0) goto L67
            r6.append(r14)     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r14 = "&"
            r6.append(r14)     // Catch: java.lang.Throwable -> Lc7
        L67:
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lc7
            if (r14 == 0) goto L70
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lc7
            goto L71
        L70:
            r14 = r2
        L71:
            java.lang.String r14 = java.net.URLEncoder.encode(r3, r14)     // Catch: java.lang.Throwable -> Lc7
            r6.append(r14)     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r14 = "="
            r6.append(r14)     // Catch: java.lang.Throwable -> Lc7
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lc7
            if (r14 == 0) goto L86
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lc7
            goto L87
        L86:
            r14 = r2
        L87:
            java.lang.String r14 = java.net.URLEncoder.encode(r0, r14)     // Catch: java.lang.Throwable -> Lc7
            r6.append(r14)     // Catch: java.lang.Throwable -> Lc7
            java.net.URI r14 = new java.net.URI     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r8 = r5.getScheme()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r9 = r5.getAuthority()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r10 = r5.getPath()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r11 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r12 = r5.getFragment()     // Catch: java.lang.Throwable -> Lc7
            r7 = r14
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lc7
            java.net.URL r14 = r14.toURL()     // Catch: java.lang.Throwable -> Lc7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc7
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lc7
            r0.append(r14)     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lc7
            java.io.PrintStream r3 = java.lang.System.out     // Catch: java.lang.Throwable -> Lc7
            r3.println(r0)     // Catch: java.lang.Throwable -> Lc7
            if (r14 == 0) goto Lc3
            java.lang.String r2 = r14.toString()     // Catch: java.lang.Throwable -> Lc7
        Lc3:
            if (r2 != 0) goto Lc6
            goto Lc7
        Lc6:
            r1 = r2
        Lc7:
            r14 = r1
        Lc8:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.WxCrossServices.getOverseaFunctionUrlWithToken(java.lang.String):java.lang.String");
    }

    @Override // mq4.p
    public void handleHKNativeCashier(Context context, Bundle bundle, j jVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        String string = bundle.getString("attach");
        if (!x8.K0(string)) {
            iTransmitKvDataCreate.putString("attach", string);
        }
        String string2 = bundle.getString("ff_attach");
        if (!x8.K0(string2)) {
            iTransmitKvDataCreate.putString("ff_attach", string2);
        }
        String string3 = bundle.getString("req_key");
        if (!x8.K0(string3)) {
            iTransmitKvDataCreate.putString("req_key", string3);
        }
        iTransmitKvDataCreate.putInt("cashierType", bundle.getInt("cashierType", 0));
        startUseCase("hkcashier", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.43
            final /* synthetic */ j val$callback;

            public AnonymousClass43(j jVar2) {
                jVar = jVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                int i16 = iTransmitKvData.getInt("retcode");
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.a(i16);
                }
            }
        });
    }

    @Override // mq4.p
    public void handleHKOfflineNewXmlMsg(String str) {
        int iO;
        Map mapC = da.c(str, "sysmsg", null);
        if (mapC != null && (iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1)) == 51) {
            int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.HKOfflineMsgType"), 0);
            String str2 = (String) mapC.get(".sysmsg.paymsg.HKOfflineMsgInfo");
            String str3 = (String) mapC.get(".sysmsg.paymsg.HKOfflineMsgExtInfo");
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("PayMsgType", iO);
            iTransmitKvDataCreate.putInt("hk_msg_type", iO2);
            iTransmitKvDataCreate.putString("hk_msg_info", str2);
            iTransmitKvDataCreate.putString("hk_msg_extInfo", str3);
            iTransmitKvDataCreate.putString("func_name", "hkoffline_push_newxml");
            KindaApp.appKinda().notifyHKOfflineNewXml(iTransmitKvDataCreate);
        }
    }

    @Override // mq4.p
    public void handleHKWalletScanCodeRoute(String str, int i16, i iVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("scan_url", str);
        }
        int i17 = 1;
        if (i16 == 1) {
            i17 = 3;
        } else if (i16 != 0) {
            i17 = 2;
        }
        iTransmitKvDataCreate.putInt("scan_scene", i17);
        m2.j(TAG, "WPHK handle url route, url: %s, scene : %d", str, Integer.valueOf(i17));
        startUseCase("hkScanCodeRouteUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.57
            final /* synthetic */ i val$callback;

            public AnonymousClass57(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                int i162 = iTransmitKvData.getInt("scan_continue");
                m2.j(WxCrossServices.TAG, "WPHK hkScanCodeRouteUseCase call back, scan_contiune is : %s", Integer.valueOf(i162));
                Intent intent = new Intent();
                intent.putExtra("scan_continue", i162);
                i iVar2 = iVar;
                if (iVar2 != null) {
                    iVar2.onKindaBusinessCallback(intent);
                }
            }
        });
    }

    @Override // mq4.p
    public boolean isDeviceSupportNFC() {
        int iR = j1.u().d().r(y2.USERINFO_WALLET_SUPPORT_NFC_TYPE_INT_SYNC, 0);
        if (!this.hasUpdateNfc) {
            this.hasUpdateNfc = true;
            WxCrossHelper.INSTANCE.updateNfcStatus();
        }
        m2.j(TAG, "isDeviceSupportNFC, isSupport: %s", Integer.valueOf(iR));
        return iR == 1;
    }

    @Override // mq4.p
    public boolean isKindaActivity(Activity activity) {
        return activity != null && (activity instanceof UIPageFragmentActivity);
    }

    @Override // mq4.p
    public boolean isKindaEnabled() {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("kinda");
        return true;
    }

    @Override // mq4.p
    public boolean isKindaLitePaying() {
        KindaLiteMgr kindaLiteMgr = this.kindaLiteMgr;
        if (kindaLiteMgr != null) {
            return kindaLiteMgr.isInProcess();
        }
        return false;
    }

    @Override // mq4.p
    public boolean isOfflineReady() {
        return KindaApp.appKinda().checkOfflineReady();
    }

    @Override // mq4.p
    public boolean isSwitch2InWxAppPay(String str) {
        if (str != null) {
            return !str.startsWith("ts_");
        }
        m2.j(TAG, "isSwitch2InWxAppPay prepayId is null", null);
        return false;
    }

    @Override // mq4.p
    public boolean isUseCaseAlive(String str) {
        com.tencent.mm.wallet_core.b.a().getClass();
        return KindaApp.appKinda().isUseCaseAlive(str);
    }

    @Override // mq4.p
    public void notifyAddPaycardUsecase(Bundle bundle, String str, i iVar) {
        notifySpecificUseCase("addPayCard", processBindCardBundle(bundle), str, iVar);
    }

    @Override // mq4.p
    public void notifyAllLiteAppForPay(String str, Map<String, Object> map) {
        map.put("businessEventName", str);
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        JSONObject jSONObject = new JSONObject(map);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        com.tencent.mm.plugin.lite.w.k("", "pay.notifyAll", jSONObject);
    }

    @Override // mq4.p
    public void notifyAllUseCase(Object obj) {
        m2.j(TAG, "start common notifyAllUseCase", null);
        if (obj instanceof ITransmitKvData) {
            ITransmitKvData iTransmitKvData = (ITransmitKvData) obj;
            m2.j(TAG, "start common notifyAllUseCase: %s", iTransmitKvData.toJson());
            KindaApp.appKinda().notifyAllUseCases(iTransmitKvData);
            PayLiteAppNotify.INSTANCE.getInstance().notifyAllUseCase(obj);
        }
    }

    @Override // mq4.p
    public void notifyKindaOnManualAuthOk() {
        m2.j(TAG, "notifyKindaOnManualAuthOk", null);
        KindaApp.appKinda().notifyOnManualAuthOK();
    }

    @Override // mq4.p
    public void notifyRealnameCancel() {
        m2.j(TAG, "notifyRealnameCancel", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("func_name", "realnameCancel");
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // mq4.p
    public void notifyRealnameEnd() {
        m2.j(TAG, "notifyRealnameEnd", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("func_name", "realnameEnd");
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    public void notifySpecificUseCase(String str, Object obj, String str2, i iVar) {
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = Boolean.valueOf(iVar == null);
        m2.j(TAG, "notify specific usecase, url: %s, callbackkey: %s, whether callback is null: %s", objArr);
        if (obj instanceof ITransmitKvData) {
            ITransmitKvData iTransmitKvData = (ITransmitKvData) obj;
            if (iVar != null) {
                iTransmitKvData.putPlatformCallback(str2, new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.32
                    final /* synthetic */ i val$callback;
                    final /* synthetic */ String val$usecaseUrl;

                    public AnonymousClass32(String str3, i iVar2) {
                        str = str3;
                        iVar = iVar2;
                    }

                    @Override // com.tencent.kinda.gen.UseCaseCallback
                    public void call(ITransmitKvData iTransmitKvData2) {
                        Intent intent = new Intent();
                        Iterator<String> it = iTransmitKvData2.allKeys().iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            intent.putExtra(next, iTransmitKvData2.getString(next));
                        }
                        if (Objects.equals(str, "addPayCard")) {
                            intent.putExtra("retcode", iTransmitKvData2.getInt("retcode"));
                            intent.putExtra("passport_page_style", iTransmitKvData2.getInt("passport_page_style"));
                        }
                        iVar.onKindaBusinessCallback(intent);
                    }
                });
            }
            UseCase useCaseInStack = KindaApp.appKinda().getUseCaseInStack(str3);
            if (useCaseInStack != null) {
                useCaseInStack.notify(iTransmitKvData);
            } else {
                m2.j(TAG, "usecase is null, do not notify", null);
            }
        }
    }

    @Override // mq4.p
    public void notifyUploadCardSuccess() {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("upload_id_success_notifycation", "1");
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // mq4.p
    public void notifyWalletPageRefresh() {
        m2.j(TAG, "notifyAllUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("notifyType", "walletusecaserefresh");
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        KindaLiteUseCase.INSTANCE.preload(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.overseaWalletRequestInfo = null;
    }

    @Override // nd3.s
    public boolean onNotify(nd3.v vVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("PayMsgType", vVar.f310348a);
        iTransmitKvDataCreate.putString("ack_key", vVar.f310350c);
        iTransmitKvDataCreate.putString("req_key", vVar.f310349b);
        iTransmitKvDataCreate.putString("func_name", "offline_push_xml");
        int i16 = vVar.f310348a;
        if (i16 == 20) {
            nd3.b0 b0Var = (nd3.b0) vVar;
            iTransmitKvDataCreate.putInt("guide_block", b0Var.f310275d.f310272f ? 1 : 0);
            a0 a0Var = b0Var.f310275d;
            iTransmitKvDataCreate.putInt("guide_flag", Integer.parseInt(a0Var.f310267a));
            iTransmitKvDataCreate.putString("guide_wording", a0Var.f310268b);
            iTransmitKvDataCreate.putString("left_button_wording", a0Var.f310269c);
            iTransmitKvDataCreate.putString("right_button_wording", a0Var.f310270d);
            iTransmitKvDataCreate.putString("upload_credit_url", a0Var.f310271e);
            notifyAllUseCase(iTransmitKvDataCreate);
        } else if (i16 == 5) {
            nd3.x xVar = (nd3.x) vVar;
            iTransmitKvDataCreate.putInt("pay_cmd", xVar.f310357i);
            iTransmitKvDataCreate.putInt("cftretcode", x8.D1(xVar.f310352d, 0));
            iTransmitKvDataCreate.putInt("wxretcode", x8.D1(xVar.f310354f, 0));
            iTransmitKvDataCreate.putString("cftretmsg", xVar.f310353e);
            iTransmitKvDataCreate.putString("wxretmsg", xVar.f310355g);
            iTransmitKvDataCreate.putString("error_detail_url", xVar.f310356h);
            iTransmitKvDataCreate.putString("error_icon_url", xVar.f310358j);
            iTransmitKvDataCreate.putLong("error_icon_lcolor", xVar.f310359k);
            iTransmitKvDataCreate.putLong("error_icon_dcolor", xVar.f310360l);
            iTransmitKvDataCreate.putString("dialog_viewid", xVar.f310361m);
            iTransmitKvDataCreate.putString("right_btn_title", xVar.f310362n);
            iTransmitKvDataCreate.putString("tinyapp_username", xVar.f310363o);
            iTransmitKvDataCreate.putString("tinyapp_path", xVar.f310364p);
            notifyAllUseCase(iTransmitKvDataCreate);
        } else if (i16 == 6 || i16 == 8 || i16 == 4 || i16 == 23 || i16 == 24) {
            notifyAllUseCase(iTransmitKvDataCreate);
        } else if (i16 == 42) {
            iTransmitKvDataCreate.putString("PayMsgInfo", ((u) vVar).f310347d);
            notifyAllUseCase(iTransmitKvDataCreate);
        }
        return false;
    }

    @Override // mq4.p
    public int registerLiteAppModuleEventForPay(String str, mq4.l lVar) {
        m2.j(TAG, "registerLiteAppModuleEventForPay, businessEventName: %s", str);
        return pc.d.f326507c.a().b(str, lVar);
    }

    @Override // mq4.p
    public void requestHKCashierNotify(Context context, String str) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("jsapi_package", str);
        }
        iTransmitKvDataCreate.putString("func_name", "requestHKCashier");
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // mq4.p
    public void setCurrentSeesionUserName(String str) {
        currentSessionUserName = str;
    }

    @Override // mq4.p
    public void setOverseaUrlTokens(String str, String str2) {
        if (this.overseaWalletRequestInfo == null) {
            this.overseaWalletRequestInfo = new HashMap<>();
        }
        if (x8.K0(str) || str2 == null) {
            return;
        }
        this.overseaWalletRequestInfo.put(str, str2);
    }

    @Override // mq4.p
    public boolean shouldHandleHKWalletCGPUrl(String str) {
        return WxCrossHelper.INSTANCE.checkShouldHandleHKWalletCGPUrl(str);
    }

    @Override // mq4.p
    public void startBindCardUseCase(Context context, Bundle bundle) {
        g0.INSTANCE.idkeyStat(1004L, 16L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startBindCardUseCase %s", new c4());
        initIfNeed();
        startUseCase("addPayCard", processBindCardBundle(bundle), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.16
            final /* synthetic */ Bundle val$bundle;

            public AnonymousClass16(Bundle bundle2) {
                bundle = bundle2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                m2.j(WxCrossServices.TAG, "startBindCardUseCase callback", null);
                KindaBindCardEvent kindaBindCardEvent = new KindaBindCardEvent();
                int i16 = iTransmitKvData.getInt("retcode");
                ei eiVar = kindaBindCardEvent.f51801g;
                if (i16 == 1) {
                    eiVar.f212703a = true;
                    eiVar.f212705c = iTransmitKvData.getString("bind_serial");
                    eiVar.f212706d = iTransmitKvData.getString("password");
                    eiVar.f212707e = iTransmitKvData.getString("bank_type");
                    eiVar.f212708f = iTransmitKvData.getString("mobile_no");
                    eiVar.f212709g = iTransmitKvData.getString("realname_title");
                    eiVar.f212710h = iTransmitKvData.getString("realname_desc");
                    eiVar.f212711i = iTransmitKvData.getString("realname_btn_title");
                    eiVar.f212712j = iTransmitKvData.getString("realname_err_jump_page");
                    eiVar.f212714l = iTransmitKvData.getInt("passport_page_style");
                    eiVar.f212715m = iTransmitKvData.getString("confirm_btn_title");
                    eiVar.f212716n = iTransmitKvData.getString("confirm_btn_url");
                    eiVar.f212717o = iTransmitKvData.getString("cancel_btn_title");
                    eiVar.f212718p = iTransmitKvData.getString("bottom_wording");
                    eiVar.f212719q = iTransmitKvData.getString("bottom_url");
                    eiVar.f212720r = iTransmitKvData.getString("bottom_username");
                } else if (iTransmitKvData.getInt("retcode") == -1) {
                    eiVar.f212703a = false;
                }
                eiVar.f212704b = bundle.getBoolean("key_need_bind_response", false);
                kindaBindCardEvent.e();
            }
        });
    }

    @Override // mq4.p
    public void startFaceCheckUseCase(String str, Intent intent, i iVar) {
        m2.j(TAG, "startFaceCheckUseCase\uff0c url\uff1a%s", str);
        if (x8.K0(str)) {
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        str.getClass();
        if (str.equals("faceCheckFrontUseCase")) {
            iTransmitKvDataCreate.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
            iTransmitKvDataCreate.putString("package", intent.getStringExtra("package"));
            iTransmitKvDataCreate.putString("package_sign", intent.getStringExtra("package_sign"));
            iTransmitKvDataCreate.putString("other_verify_title_front", intent.getStringExtra("other_verify_title_front"));
            startUseCase("faceCheckFrontUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.49
                final /* synthetic */ i val$callback;

                public AnonymousClass49(i iVar2) {
                    iVar = iVar2;
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData) {
                    Intent intent2 = new Intent();
                    intent2.putExtra(StateEvent.Name.ERROR_CODE, iTransmitKvData.getInt(StateEvent.Name.ERROR_CODE));
                    intent2.putExtra("error_msg", iTransmitKvData.getString("error_msg"));
                    intent2.putExtra("need_show_protocal", iTransmitKvData.getInt("need_show_protocal"));
                    iVar.onKindaBusinessCallback(intent2);
                }
            });
            return;
        }
        if (!str.equals("faceCheckResultUseCase")) {
            m2.j(TAG, "unknown type", null);
            return;
        }
        iTransmitKvDataCreate.putString("error_msg", intent.getStringExtra("error_msg"));
        iTransmitKvDataCreate.putString("error_tips", intent.getStringExtra("error_tips"));
        iTransmitKvDataCreate.putBool("can_retry", intent.getBooleanExtra("can_retry", true));
        iTransmitKvDataCreate.putString("other_verify_title", intent.getStringExtra("other_verify_title"));
        startUseCase("faceCheckResultUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.50
            final /* synthetic */ i val$callback;

            public AnonymousClass50(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Intent intent2 = new Intent();
                intent2.putExtra("error_msg", iTransmitKvData.getString("error_msg"));
                intent2.putExtra("other_verify_title_state", iTransmitKvData.getString("other_verify_title_state"));
                iVar.onKindaBusinessCallback(intent2);
            }
        });
    }

    @Override // mq4.p
    public void startFastBindUseCase(String str, int i16, Runnable runnable) {
        m2.j(TAG, "start startFastBindUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("qr_code", str);
        iTransmitKvDataCreate.putInt("channel", i16);
        iTransmitKvDataCreate.putInt("bind_card_entrance_scene", 2);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("fastbindcard", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.31
            final /* synthetic */ Runnable val$runnable;

            public AnonymousClass31(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    @Override // mq4.p
    public void startGetEncryptHKPasswd(String str, i iVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("jsapi_package", str);
        }
        startUseCase("hkGetEncryptPwd", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.56
            final /* synthetic */ i val$callback;

            public AnonymousClass56(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                int i16 = iTransmitKvData.getInt("result_code");
                m2.j(WxCrossServices.TAG, "retcode is %s", Integer.valueOf(i16));
                Intent intent = new Intent();
                intent.putExtra("retcode", i16);
                if (i16 == 1) {
                    String string = iTransmitKvData.getString("encrypt_pwd");
                    if (!x8.K0(string)) {
                        intent.putExtra("encryptPasswd", string);
                    }
                    String string2 = iTransmitKvData.getString("signature");
                    if (!x8.K0(string2)) {
                        intent.putExtra("signature", string2);
                    }
                }
                i iVar2 = iVar;
                if (iVar2 != null) {
                    iVar2.onKindaBusinessCallback(intent);
                }
            }
        });
    }

    @Override // mq4.p
    public void startHKOfflinePrePay(Context context, int i16) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entry_scene", i16);
        startUseCase("hkoffline", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.41
            public AnonymousClass41() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // mq4.p
    public void startHKOfflinePrePayFromJsApi(Context context, String str) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entry_scene", 3);
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("jsapi_package", str);
        }
        startUseCase("hkoffline", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.42
            public AnonymousClass42() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // mq4.p
    public void startInWxAppPayUseCase(k kVar, Bundle bundle) {
        startUseCase("inWxAppPay", prepareInWxAppPayUseCase(bundle), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.33
            final /* synthetic */ k val$callback;

            public AnonymousClass33(k kVar2) {
                kVar = kVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (kVar != null) {
                    HashMap map = new HashMap();
                    String string = iTransmitKvData.getString("result");
                    String string2 = iTransmitKvData.getString(oa.b.TRANSACTION_ID);
                    String string3 = iTransmitKvData.getString("prepay_id");
                    map.put("result", string);
                    map.put("transactionId", string2);
                    boolean z16 = x8.f182599a;
                    if (string3 == null) {
                        string3 = "";
                    }
                    map.put("prepayId", string3);
                    hu1.x xVar = (hu1.x) kVar;
                    xVar.getClass();
                    Object obj = map.get("result");
                    boolean z17 = obj instanceof String;
                    hu1.a aVar = xVar.f265231d;
                    if (z17) {
                        String str = (String) obj;
                        if (wk5.i0.n(str, "ok", true)) {
                            g0 g0Var = g0.INSTANCE;
                            g0Var.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 1);
                            g0Var.idkeyStat(408L, 9L, 1L, false);
                            xVar.a(true, 0);
                        } else if (wk5.i0.n(str, "cancel", true)) {
                            g0 g0Var2 = g0.INSTANCE;
                            g0Var2.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 3);
                            g0Var2.idkeyStat(408L, 3L, 1L, false);
                            xVar.a(true, 1);
                        } else if (wk5.i0.n(str, "fail", true)) {
                            if (!xVar.f265235h) {
                                xVar.f265235h = true;
                                g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
                            }
                            g0.INSTANCE.idkeyStat(408L, 4L, 1L, false);
                            xVar.a(false, -1);
                        }
                    } else {
                        if (!xVar.f265235h) {
                            xVar.f265235h = true;
                            g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
                        }
                        g0.INSTANCE.idkeyStat(408L, 4L, 1L, false);
                    }
                }
                WxCrossServices.report.reset();
            }
        });
    }

    @Override // mq4.p
    public void startJSApiWCPaySecurityCrosscut(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("secure_crosscut", "1");
        iTransmitKvDataCreate.putString("appId", (String) map.get("appId"));
        iTransmitKvDataCreate.putString("timeStamp", (String) map.get("timeStamp"));
        iTransmitKvDataCreate.putString("nonceStr", (String) map.get("nonceStr"));
        iTransmitKvDataCreate.putString("package", (String) map.get("package"));
        iTransmitKvDataCreate.putString("signType", (String) map.get("signType"));
        iTransmitKvDataCreate.putString("paySign", (String) map.get("paySign"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // mq4.p
    public void startJsApiComponentUseCase(Context context, WalletJsapiData walletJsapiData, v9 v9Var, int i16) {
        initIfNeed();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        Map map = walletJsapiData.T;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                iTransmitKvDataCreate.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        iTransmitKvDataCreate.putJSEvent("JSEvent", new KJSEvent() { // from class: com.tencent.kinda.framework.WxCrossServices.17
            final /* synthetic */ v9 val$onActivityResult;
            final /* synthetic */ int val$requestCode;

            public AnonymousClass17(v9 v9Var2, int i162) {
                v9Var = v9Var2;
                i = i162;
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaEndWithResult(String str, HashMap<String, String> map2) {
                if (v9Var != null) {
                    int i162 = str.endsWith("ok") ? -1 : str.endsWith("fail") ? 5 : 0;
                    Intent intent = new Intent();
                    for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                        intent.putExtra(entry2.getKey(), entry2.getValue());
                    }
                    v9Var.mmOnActivityResult(i, i162, intent);
                }
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public KindaJSEventType kindaGetType() {
                return KindaJSEventType.WEB;
            }
        });
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase(walletJsapiData.U, iTransmitKvDataCreate, (UseCaseCallback) null);
    }

    @Override // mq4.p
    public void startListen(String str, m mVar) {
        KindaSessionIdListenerManager.INSTANCE.startListen(str, mVar);
    }

    @Override // mq4.p
    public boolean startLqtDetailUseCaseInMMProcess(Context context) {
        return startLqtDetailUseCase(context, ITransmitKvData.create());
    }

    @Override // mq4.p
    public boolean startLqtDetailUseCaseInOtherProcess() {
        m2.j(TAG, "start LqtDetailUseCase", null);
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_wcpay_lqt_detail_kinda_enable_android, false)) {
            return false;
        }
        if (x3.e()) {
            m2.j(TAG, "is main thread", null);
        } else {
            m2.j(TAG, "is not main thread", null);
        }
        startUseCase("lqt", ITransmitKvData.create(), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.23
            private byte _hellAccFlag_;

            public AnonymousClass23() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                String string = iTransmitKvData.getString("dataSource");
                String string2 = iTransmitKvData.getString("cmdWord");
                if (x8.K0(string) || x8.K0(string2)) {
                    m2.j(WxCrossServices.TAG, "datasource or cmdword is null!", null);
                    return;
                }
                WeakReference weakReferenceK = x.k();
                if (weakReferenceK.get() == null) {
                    m2.j(WxCrossServices.TAG, "top activity null", null);
                    return;
                }
                Activity activity = (Activity) weakReferenceK.get();
                if (string.equals("lqt")) {
                    if (string2.equals("startAutoChargeSetting")) {
                        Intent intent = new Intent(activity, (Class<?>) WalletLqtBalanceAutoTransferUI.class);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        a.d(activity, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        activity.startActivity((Intent) arrayList.get(0));
                        a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("startPlainIndex")) {
                        Intent intent2 = new Intent(activity, (Class<?>) WalletLqtPlanBeforeHomeUI.class);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent2);
                        Collections.reverse(arrayList2);
                        a.d(activity, arrayList2.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        activity.startActivity((Intent) arrayList2.get(0));
                        a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("jumpStaticVideo")) {
                        String string3 = iTransmitKvData.getString("video_url");
                        Intent intent3 = new Intent(activity, (Class<?>) WalletKnowLqtFullScreenVideoUI.class);
                        intent3.putExtra("videoUrl", string3);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent3);
                        Collections.reverse(arrayList3);
                        a.d(activity, arrayList3.toArray(), "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        activity.startActivity((Intent) arrayList3.get(0));
                        a.f(activity, "com/tencent/kinda/framework/WxCrossServices$23", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (string2.equals("jumpVideoFeed")) {
                        String string4 = iTransmitKvData.getString("feed_id");
                        String string5 = iTransmitKvData.getString("nonce_id");
                        Intent intent4 = new Intent();
                        intent4.putExtra("feed_object_id", v.Y(string4));
                        intent4.putExtra("feed_object_nonceId", string5);
                        intent4.putExtra("key_comment_scene", 1);
                        intent4.putExtra("tab_type", 1001);
                        ((f5) n0.c(f5.class)).getClass();
                        a1.f11528a.w(activity, intent4, false);
                    }
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public boolean startLqtDetailUseCaseWithBalanceInMMProcess(Context context, long j16) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putLong("lqtWalletBalance", j16);
        return startLqtDetailUseCase(context, iTransmitKvDataCreate);
    }

    @Override // mq4.p
    public boolean startLqtFetchUseCase(Context context, Intent intent, i iVar) {
        m2.j(TAG, "start LqtSaveFetchUseCase", null);
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_wcpay_lqt_transfer_kinda_enable_android, false)) {
            return false;
        }
        initIfNeed();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entrance_type", intent.getIntExtra("entrance_type", 0));
        iTransmitKvDataCreate.putString("bind_serial", intent.getStringExtra("card_serial"));
        iTransmitKvDataCreate.putString("amount", intent.getStringExtra("fill_money"));
        startUseCase("LQTRedeemUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.26
            final /* synthetic */ i val$callback;
            final /* synthetic */ Intent val$intent;

            public AnonymousClass26(i iVar2, Intent intent2) {
                iVar = iVar2;
                intent = intent2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null) {
                    Iterator<String> it = iTransmitKvData.allKeys().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        intent.putExtra(next, iTransmitKvData.getString(next));
                    }
                    iVar.onKindaBusinessCallback(intent);
                }
            }
        });
        return true;
    }

    public void startLqtFixedDepositEntranceUseCase(Context context, Bundle bundle) {
        m2.j(TAG, "start LqtFixedDepositEntranceUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("LQTFixedDepositEntranceUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.27
            final /* synthetic */ Context val$context;

            public AnonymousClass27(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                    ((WalletLqtDetailUI) context).Q6(0, true);
                }
            }
        });
    }

    @Override // mq4.p
    public void startLqtFixedDepositMakePlanUseCase(Context context, Bundle bundle) {
        m2.j(TAG, "start LqtFixedDepositMakePlanUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        iTransmitKvDataCreate.putInt("entry_scene", bundle.getInt("entry_scene"));
        startUseCase("LQTFixedDepositMakePlanUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.28
            final /* synthetic */ Context val$context;

            public AnonymousClass28(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                    ((WalletLqtDetailUI) context).Q6(0, true);
                }
            }
        });
    }

    @Override // mq4.p
    public void startLqtFixedDepositPlanListUseCase(Context context, Bundle bundle) {
        m2.j(TAG, "start LqtFixedDepositPlanListUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("LQTFixedDepositPlanListUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.29
            final /* synthetic */ Context val$context;

            public AnonymousClass29(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if ((context instanceof WalletLqtDetailUI) && iTransmitKvData != null && iTransmitKvData.getInt("LQTMainPageShouldRefresh") == 1) {
                    ((WalletLqtDetailUI) context).Q6(0, true);
                }
            }
        });
    }

    @Override // mq4.p
    public boolean startLqtSaveUseCase(Context context, Intent intent, i iVar) {
        m2.j(TAG, "start LqtSaveUseCase", null);
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_wcpay_lqt_transfer_kinda_enable_android, false)) {
            return false;
        }
        initIfNeed();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entrance_type", intent.getIntExtra("entrance_type", 0));
        iTransmitKvDataCreate.putString("bind_serial", intent.getStringExtra("card_serial"));
        iTransmitKvDataCreate.putString("outer_trans_money", intent.getStringExtra("fill_money"));
        if (intent.getIntExtra("entrance_type", 0) == 14) {
            iTransmitKvDataCreate.putLong("limit_cashier_amount", (long) x8.F(intent.getStringExtra("fill_money"), 0.0d));
        }
        startUseCase("LQTPurchaseUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.25
            final /* synthetic */ i val$callback;
            final /* synthetic */ Intent val$intent;

            public AnonymousClass25(i iVar2, Intent intent2) {
                iVar = iVar2;
                intent = intent2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null) {
                    Iterator<String> it = iTransmitKvData.allKeys().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        intent.putExtra(next, iTransmitKvData.getString(next));
                    }
                    iVar.onKindaBusinessCallback(intent);
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public void startModifyPwdUseCase(Context context, Bundle bundle) {
        m2.j(TAG, "start startModifyPwdUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("sessionId", j1.b().j() + "_" + com.tencent.mm.wallet_core.ui.r1.D());
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("modifyPwdUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.30
            public AnonymousClass30() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // mq4.p
    public void startOfflinePay(Context context, String str, String str2, int i16) {
        g0.INSTANCE.idkeyStat(1004L, 18L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startOfflinePay %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(8);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("req_key", str);
        iTransmitKvDataCreate.putString("prefer_bind_serial", str2);
        iTransmitKvDataCreate.putInt("payScene", 8);
        iTransmitKvDataCreate.putInt("payChannel", i16);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("offlinePay", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.10
            public AnonymousClass10() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                boolean bool = iTransmitKvData.getBool("pay_result");
                m2.j(WxCrossServices.TAG, "startOfflinePay UseCaseCallback pay_result: " + bool, null);
                WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                r10 r10Var = walletPayResultEvent.f52306g;
                r10Var.f213971c = 0;
                if (bool) {
                    j1.u().d().x(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.TRUE);
                    r10Var.f213971c = -1;
                    r10Var.f213969a = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putInt("payScene", 8);
                    bundle.putString("pay_bind_serial", iTransmitKvData.getString("pay_bind_serial"));
                    bundle.putInt("isFromKinda", 1);
                    r10Var.f213969a.putExtras(bundle);
                } else {
                    r10Var.f213971c = 0;
                    r10Var.f213969a = new Intent();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("payScene", 8);
                    bundle2.putInt("isFromKinda", 1);
                    r10Var.f213969a.putExtras(bundle2);
                }
                walletPayResultEvent.e();
                WxCrossServices.report.reset();
            }
        });
    }

    @Override // mq4.p
    public void startOfflinePrePay(Context context, int i16, int i17, int i18, Map<String, String> map) {
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startOfflinePrePay %s", new c4());
        initIfNeed();
        this.walletLockListener.alive();
        this.jsApiOfflineUserBindQueryListener.alive();
        c0.da().sa().j(this);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entry_scene", i16);
        iTransmitKvDataCreate.putInt("payScene", 8);
        iTransmitKvDataCreate.putInt("payChannel", i17);
        iTransmitKvDataCreate.putInt("pay_receipt_scene", i18);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        if (map != null) {
            ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
            iTransmitKvDataCreate2.putString("card_id", map.get("card_id"));
            iTransmitKvDataCreate2.putString("user_card_id", map.get("user_card_id"));
            iTransmitKvDataCreate2.putString("card_code", map.get("card_code"));
            iTransmitKvDataCreate.putKvData("member_card", iTransmitKvDataCreate2);
        }
        g0.INSTANCE.idkeyStat(1105L, 105L, 1L, false);
        startUseCase("offline", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.11
            public AnonymousClass11() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                WxCrossServices.this.walletLockListener.dead();
                WxCrossServices.this.jsApiOfflineUserBindQueryListener.dead();
                c0.da().sa().k(WxCrossServices.this);
            }
        });
    }

    @Override // mq4.p
    public boolean startOverseaWalletSuccPageUseCase(Context context, Bundle bundle) {
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_kinda_hk_wallet_succ_page_android, true)) {
            m2.j(TAG, "startOverseaWalletSuccPageUseCase, isKindaOverseaWalletSuccPageEnable is false", null);
            return false;
        }
        g0.INSTANCE.idkeyStat(1004L, 20L, 1L, false);
        m2.j(TAG, "startOverseaWalletSuccPageUseCase, isKindaOverseaWalletSuccPageEnable is true", null);
        initIfNeed();
        preparePayDesk();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("appid", bundle.getString("appid"));
        iTransmitKvDataCreate.putString(AppMeasurement.Param.TIMESTAMP, bundle.getString(AppMeasurement.Param.TIMESTAMP));
        iTransmitKvDataCreate.putString("nonce_str", bundle.getString("nonce_str"));
        iTransmitKvDataCreate.putString("package", bundle.getString("package"));
        iTransmitKvDataCreate.putInt("input_pay_scene", bundle.getInt("input_pay_scene"));
        iTransmitKvDataCreate.putString("sign_type", bundle.getString("sign_type"));
        iTransmitKvDataCreate.putString("pay_sign", bundle.getString("pay_sign"));
        iTransmitKvDataCreate.putString("req_key", bundle.getString("req_key"));
        iTransmitKvDataCreate.putInt("origin_pay_scene", bundle.getInt("origin_pay_scene"));
        iTransmitKvDataCreate.putString("order_id", bundle.getString("order_id"));
        iTransmitKvDataCreate.putInt("retry_max_count", bundle.getInt("retry_max_count"));
        iTransmitKvDataCreate.putInt("retry_interval_seconds", bundle.getInt("retry_interval_seconds"));
        iTransmitKvDataCreate.putString("retry_default_wording", bundle.getString("retry_default_wording"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("overseaWalletSuccPage", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.36
            final /* synthetic */ Context val$context;

            public AnonymousClass36(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (context instanceof WalletMixOrderInfoUI) {
                    String string = iTransmitKvData.getString("result");
                    boolean bool = iTransmitKvData.getBool("is_pending");
                    boolean bool2 = iTransmitKvData.getBool("is_jsapi_close_page");
                    WalletMixOrderInfoUI walletMixOrderInfoUI = (WalletMixOrderInfoUI) context;
                    walletMixOrderInfoUI.getClass();
                    m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack begin, result=%s is_pending=%b is_jsapi_close_page=%b", string, Boolean.valueOf(bool), Boolean.valueOf(bool2));
                    walletMixOrderInfoUI.f169971f = bool;
                    if (string.equalsIgnoreCase("pre_succ")) {
                        m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack not handle pre_succ", null);
                    } else if (string.equalsIgnoreCase("after_show_succ_page")) {
                        m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle after_show_succ_page, payScene=%d", Integer.valueOf(walletMixOrderInfoUI.f169980r));
                        if (walletMixOrderInfoUI.f169980r == 1) {
                            WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = new WebViewWillCloseWindowEvent();
                            webViewWillCloseWindowEvent.f52335g.f214203a = -1;
                            webViewWillCloseWindowEvent.e();
                            walletMixOrderInfoUI.setResult(-1);
                            walletMixOrderInfoUI.finish();
                        }
                    } else if (string.equalsIgnoreCase("ok")) {
                        m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle ok, payScene=%d prepayId=%s", Integer.valueOf(walletMixOrderInfoUI.f169980r), walletMixOrderInfoUI.f169974i);
                        if (walletMixOrderInfoUI.f169980r == 2) {
                            WebViewWillCloseWindowEvent webViewWillCloseWindowEvent2 = new WebViewWillCloseWindowEvent();
                            webViewWillCloseWindowEvent2.f52335g.f214203a = -1;
                            webViewWillCloseWindowEvent2.e();
                            if (!x8.K0(walletMixOrderInfoUI.f169974i)) {
                                WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                                Intent intent = new Intent();
                                intent.putExtra("intent_pay_end", true);
                                intent.putExtra("is_jsapi_close_page", bool2 ? 1 : 0);
                                r10 r10Var = walletPayResultEvent.f52306g;
                                r10Var.f213969a = intent;
                                r10Var.f213972d = walletMixOrderInfoUI.f169974i;
                                r10Var.f213971c = -1;
                                r10Var.f213974f = 1;
                                walletPayResultEvent.e();
                            }
                            walletMixOrderInfoUI.setResult(-1);
                            walletMixOrderInfoUI.finish();
                        }
                    } else {
                        m2.j("MicroMsg.WalletMixOrderInfoUI", "onKindaOverseaWalletSuccPageBack handle else, payScene=%d prepayId=%s", Integer.valueOf(walletMixOrderInfoUI.f169980r), walletMixOrderInfoUI.f169974i);
                        WebViewWillCloseWindowEvent webViewWillCloseWindowEvent3 = new WebViewWillCloseWindowEvent();
                        webViewWillCloseWindowEvent3.f52335g.f214203a = 0;
                        webViewWillCloseWindowEvent3.e();
                        WalletPayResultEvent walletPayResultEvent2 = new WalletPayResultEvent();
                        String str = walletMixOrderInfoUI.f169974i;
                        r10 r10Var2 = walletPayResultEvent2.f52306g;
                        r10Var2.f213972d = str;
                        r10Var2.f213971c = 0;
                        walletPayResultEvent2.e();
                        walletMixOrderInfoUI.setResult(0);
                        walletMixOrderInfoUI.finish();
                    }
                    if (iTransmitKvData.getString("result").equals("ok")) {
                        m2.j(WxCrossServices.TAG, "startOverseaWalletSuccPageUseCase, publish ok WalletPayResultEvent", null);
                        WalletPayResultEvent walletPayResultEvent3 = new WalletPayResultEvent();
                        r10 r10Var3 = walletPayResultEvent3.f52306g;
                        r10Var3.f213971c = -1;
                        r10Var3.f213974f = 2;
                        Intent intent2 = new Intent();
                        intent2.putExtra("key_is_clear_failure", -1);
                        r10Var3.f213969a = intent2;
                        walletPayResultEvent3.e();
                        return;
                    }
                    if (iTransmitKvData.getString("result").equals("fail")) {
                        m2.j(WxCrossServices.TAG, "startOverseaWalletSuccPageUseCase, publish canceled WalletPayResultEvent", null);
                        WalletPayResultEvent walletPayResultEvent4 = new WalletPayResultEvent();
                        r10 r10Var4 = walletPayResultEvent4.f52306g;
                        r10Var4.f213971c = 0;
                        r10Var4.f213974f = 2;
                        Intent intent3 = new Intent();
                        intent3.putExtra("key_is_clear_failure", -1);
                        r10Var4.f213969a = intent3;
                        walletPayResultEvent4.e();
                    }
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public void startPatternLockUseCase(Intent intent, boolean z16, i iVar) {
        m2.j(TAG, "startPatternLockUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("lock_scene", 1);
        if (intent != null) {
            iTransmitKvDataCreate.putBool("need_block_back", intent.getBooleanExtra("need_block_back", false));
        }
        iTransmitKvDataCreate.putBool("need_remove_same", z16);
        startUseCase("patternLockUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.54
            final /* synthetic */ i val$callback;
            final /* synthetic */ Intent val$pageIntent;

            public AnonymousClass54(Intent intent2, i iVar2) {
                intent = intent2;
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                int i16 = iTransmitKvData.getInt("retCode");
                m2.j(WxCrossServices.TAG, "patternLockUseCase kinda callback, retcode is %s", Integer.valueOf(i16));
                if (i16 == 1) {
                    yg4.i.f436637a = SystemClock.elapsedRealtime();
                    yg4.i.e();
                    yg4.i.g();
                    yg4.i.f();
                }
                WxCrossServices.this.handleWalletLockKindaCallBack(i16, intent, iVar);
            }
        });
    }

    @Override // mq4.p
    public boolean startPayIBGJsGetSuccPageUseCase(Context context, Bundle bundle) {
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_kinda_hk_wallet_succ_page_android, true)) {
            m2.j(TAG, "startPayIBGJsGetSuccPageUseCase, isKindaOverseaWalletSuccPageEnable is false", null);
            return false;
        }
        g0.INSTANCE.idkeyStat(1004L, 21L, 1L, false);
        m2.j(TAG, "startPayIBGJsGetSuccPageUseCase, isKindaOverseaWalletSuccPageEnable is true", null);
        initIfNeed();
        preparePayDesk();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("appid", bundle.getString("appid"));
        iTransmitKvDataCreate.putString(AppMeasurement.Param.TIMESTAMP, bundle.getString(AppMeasurement.Param.TIMESTAMP));
        iTransmitKvDataCreate.putString("nonce_str", bundle.getString("nonce_str"));
        iTransmitKvDataCreate.putString("package", bundle.getString("package"));
        iTransmitKvDataCreate.putString("sign_type", bundle.getString("sign_type"));
        iTransmitKvDataCreate.putString("pay_sign", bundle.getString("pay_sign"));
        iTransmitKvDataCreate.putString("webview_url", bundle.getString("webview_url"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("payIbgGetSuccPage", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.37
            final /* synthetic */ Context val$context;

            public AnonymousClass37(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (context instanceof WalletIbgOrderInfoUI) {
                    String string = iTransmitKvData.getString("result");
                    String string2 = iTransmitKvData.getString("subscribe_username");
                    WalletIbgOrderInfoUI walletIbgOrderInfoUI = (WalletIbgOrderInfoUI) context;
                    walletIbgOrderInfoUI.getClass();
                    m2.j("MicroMsg.WalletIbgOrderInfoUI", "onKindaPayIBGGetSuccPageBack, result: %s", string);
                    if (string.equalsIgnoreCase("fail")) {
                        walletIbgOrderInfoUI.setResult(0);
                    } else if (string.equalsIgnoreCase("ok")) {
                        if (!x8.K0(string2)) {
                            m2.j("MicroMsg.WalletIbgOrderInfoUI", "hy: doing netscene subscribe...subscribe_username: %s", string2);
                            j1.i();
                            j1.n().f345592b.g(new com.tencent.mm.wallet_core.model.a1(string2));
                        }
                        walletIbgOrderInfoUI.setResult(-1);
                    }
                    walletIbgOrderInfoUI.finish();
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public void startPaySecurityUseCase(int i16, i iVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("entryScene", i16);
        int i17 = ((pb0.a3) n0.c(pb0.a3.class)).Ka().x0().field_cre_type;
        String str = ((pb0.a3) n0.c(pb0.a3.class)).Ka().x0().field_cre_name;
        String str2 = ((pb0.a3) n0.c(pb0.a3.class)).Ka().x0().field_true_name;
        iTransmitKvDataCreate.putString("payUseInfo:credInfo.credType", String.valueOf(i17));
        iTransmitKvDataCreate.putString("payUseInfo:credInfo.credName", str);
        iTransmitKvDataCreate.putString("payUseInfo:usrName", str2);
        startUseCase("paySecurity", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.40
            final /* synthetic */ i val$callback;

            public AnonymousClass40(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null) {
                    Intent intent = new Intent();
                    intent.putExtra("finished", iTransmitKvData.getInt("finished"));
                    iVar.onKindaBusinessCallback(intent);
                }
            }
        });
    }

    @Override // mq4.p
    public void startQrcodeCollectionSettingUseCase(Intent intent, i iVar) {
        m2.j(TAG, "startQrcodeCollectionSettingUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("key_collect_type", intent.getIntExtra("key_type", 1));
        iTransmitKvDataCreate.putString("key_collect_currency_unit", intent.getStringExtra("key_currency_unit"));
        iTransmitKvDataCreate.putInt("key_collect_fixed_fee", intent.getIntExtra("ftf_fixed_fee", 0));
        iTransmitKvDataCreate.putString("key_collect_fixed_desc", intent.getStringExtra("ftf_fixed_desc"));
        iTransmitKvDataCreate.putBool("key_collect_fixed_desc_required", intent.getBooleanExtra("ftf_fixed_desc_required", false));
        iTransmitKvDataCreate.putString("key_collect_fixed_desc_placeholder", intent.getStringExtra("ftf_fixed_desc_placeholder"));
        iTransmitKvDataCreate.putString("key_collect_payer_desc_switch_title", intent.getStringExtra("key_payer_desc_switch_title"));
        iTransmitKvDataCreate.putString("key_collect_payer_desc_switch_sub_title", intent.getStringExtra("key_payer_desc_switch_sub_title"));
        iTransmitKvDataCreate.putString("key_collect_payer_desc_fill_title", intent.getStringExtra("key_payer_desc_fill_title"));
        iTransmitKvDataCreate.putString("key_collect_payer_desc_fill_hint", intent.getStringExtra("key_payer_desc_fill_hint"));
        long longExtra = intent.getLongExtra("ftf_fixed_current_shop_id", 0L);
        if (longExtra != 0) {
            iTransmitKvDataCreate.putLong("key_collect_current_shop_id", longExtra);
        }
        startUseCase("qrcodeCollectionSettingsUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.51
            final /* synthetic */ i val$callback;

            public AnonymousClass51(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_error_msg", iTransmitKvData.getString("key_error_msg"));
                intent2.putExtra("ftf_pay_url", iTransmitKvData.getString("key_collect_pay_url"));
                intent2.putExtra("ftf_fixed_fee", (int) iTransmitKvData.getLong("key_collect_fee"));
                intent2.putExtra("ftf_fixed_fee_type", iTransmitKvData.getString("key_collect_fee_type"));
                intent2.putExtra("ftf_fixed_desc", iTransmitKvData.getString("key_collect_fee_desc"));
                intent2.putExtra("key_error_level", iTransmitKvData.getInt("key_collect_error_level"));
                intent2.putExtra("key_currency_unit", iTransmitKvData.getString("key_collect_currenct_unit"));
                intent2.putExtra("key_save_notify_info", new String(iTransmitKvData.getBinary("key_collect_save_notify_info")));
                intent2.putExtra("ftf_fixed_desc_required", iTransmitKvData.getBool("key_collect_desc_required"));
                intent2.putExtra("ftf_fixed_desc_placeholder", iTransmitKvData.getString("key_collect_fee_desc_placeholder"));
                iVar.onKindaBusinessCallback(intent2);
            }
        });
    }

    @Override // mq4.p
    public void startResetPwdUseCase(Context context, Bundle bundle) {
        g0.INSTANCE.idkeyStat(1004L, 17L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startResetPwdUseCase %s", new c4());
        initIfNeed();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (bundle == null) {
            iTransmitKvDataCreate.putBool("bResetPwdFromPayManage", false);
            iTransmitKvDataCreate.putInt("realnameScene", 0);
            iTransmitKvDataCreate.putInt("payScene", 0);
        } else {
            iTransmitKvDataCreate.putBool("bResetPwdFromPayManage", bundle.getBoolean("key_is_paymanager", false));
            iTransmitKvDataCreate.putInt("realnameScene", 0);
            iTransmitKvDataCreate.putInt("payScene", 0);
        }
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("resetPwdUseCase", iTransmitKvDataCreate, (UseCaseCallback) null);
    }

    @Override // mq4.p
    public boolean startResetPwdUseCaseFromJsApi(Intent intent, i iVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putBool("fromJsapi", true);
        startUseCase("resetPwdUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.55
            public AnonymousClass55() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
        return true;
    }

    @Override // mq4.p
    public void startSNSPay(Context context, PayInfo payInfo) {
        g0.INSTANCE.idkeyStat(1004L, 10L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startSNSPay %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(payInfo.f181649e);
        if (!((p) n0.c(p.class)).canOpenKindaCashier(context)) {
            e1.x(context, context.getString(com.tencent.mm.R.string.knf), "", context.getString(com.tencent.mm.R.string.apu), new DialogInterface.OnClickListener() { // from class: com.tencent.kinda.framework.WxCrossServices.9
                final /* synthetic */ Context val$context;

                public AnonymousClass9(Context context2) {
                    context = context2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                }
            });
            return;
        }
        ISnsSceneService iSnsSceneServiceCreateService = SnsSceneServiceFactory.createService(payInfo.f181649e);
        ISnsUseCaseCallback iSnsUseCaseCallbackCreateCallback = SnsSceneServiceFactory.createCallback(payInfo.f181649e);
        iSnsSceneServiceCreateService.setData(context2, payInfo);
        iSnsUseCaseCallbackCreateCallback.setData(context2, payInfo);
        ITransmitKvData iTransmitKvDataGenerateSnsUseCaseData = iSnsSceneServiceCreateService.generateSnsUseCaseData();
        iTransmitKvDataGenerateSnsUseCaseData.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("snsPay", iTransmitKvDataGenerateSnsUseCaseData, (UseCaseCallback) iSnsUseCaseCallbackCreateCallback);
    }

    @Override // mq4.p
    public void startScanQRCodePay(Context context, Bundle bundle) {
        g0.INSTANCE.idkeyStat(1004L, 13L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startScanQRCodePay %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(1);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("m_A8keyScene", bundle.getInt("a8key_scene"));
        iTransmitKvDataCreate.putString("qrCodeUrl", bundle.getString("qrcode_url"));
        iTransmitKvDataCreate.putInt("payChannel", bundle.getInt("channel"));
        iTransmitKvDataCreate.putInt("payScene", 1);
        iTransmitKvDataCreate.putInt("chat_type", bundle.getInt("chat_type"));
        iTransmitKvDataCreate.putInt("send_type", bundle.getInt("send_type"));
        iTransmitKvDataCreate.putInt("qrcode_session_type", bundle.getInt("qrcode_session_type"));
        iTransmitKvDataCreate.putString("qrcode_session_name", bundle.getString("qrcode_session_name"));
        iTransmitKvDataCreate.putString("qrcode_timeline_objid", bundle.getString("qrcode_timeline_objid"));
        iTransmitKvDataCreate.putString("qrcodeSenderName", bundle.getString("qrcodeSenderName"));
        iTransmitKvDataCreate.putString("qrcodeSenderMsgId", bundle.getString("qrcodeSenderMsgId"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        r3 r3Var = this.mDialogForScanPay;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.mDialogForScanPay = e1.P(context, context.getString(com.tencent.mm.R.string.tj), context.getString(com.tencent.mm.R.string.kvq), false, false, new DialogInterface.OnCancelListener() { // from class: com.tencent.kinda.framework.WxCrossServices.6
            public AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        startUseCase("scanQRCodePay", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.7
            public AnonymousClass7() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                m2.j(WxCrossServices.TAG, "startScanQRCodePay call()", null);
                if (WxCrossServices.this.mDialogForScanPay != null) {
                    WxCrossServices.this.mDialogForScanPay.dismiss();
                    WxCrossServices.this.mDialogForScanPay = null;
                }
                WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                int i16 = iTransmitKvData.getInt("scanQRCodeState");
                r10 r10Var = walletPayResultEvent.f52306g;
                r10Var.f213971c = i16;
                r10Var.f213973e = true;
                iTransmitKvData.getString("failReason");
                r10Var.getClass();
                walletPayResultEvent.e();
                WxCrossServices.report.reset();
            }
        });
    }

    @Override // mq4.p
    public void startTeenagerPay(Context context, byte[] bArr, i iVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (bArr != null && bArr.length > 0) {
            iTransmitKvDataCreate.putBinary("respData", bArr);
        }
        startUseCase("teenagerPayUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.45
            final /* synthetic */ i val$callback;

            public AnonymousClass45(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Intent intent = new Intent();
                intent.putExtra("event", iTransmitKvData.getString("event"));
                iVar.onKindaBusinessCallback(intent);
            }
        });
    }

    @Override // mq4.p
    public void startTeenagerPayGetDetail(Context context, n nVar) {
        startUseCase("teenagerPayGetDetailUseCase", ITransmitKvData.create(), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.44
            final /* synthetic */ n val$callback;

            public AnonymousClass44(n nVar2) {
                nVar = nVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                final String string = iTransmitKvData.getString("status");
                final byte[] binary = iTransmitKvData.getBinary("respData");
                SettingsTeenModeMain$$b settingsTeenModeMain$$b = (SettingsTeenModeMain$$b) nVar;
                settingsTeenModeMain$$b.getClass();
                int i16 = SettingsTeenModeMain.H;
                final SettingsTeenModeMain settingsTeenModeMain = settingsTeenModeMain$$b.f162970a;
                settingsTeenModeMain.getClass();
                x3.h(new Runnable() { // from class: com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        SettingsTeenModeMain settingsTeenModeMain2 = settingsTeenModeMain;
                        View view = settingsTeenModeMain2.f162958p;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "lambda$updateWCPayLimit$1", "(Ljava/lang/String;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "lambda$updateWCPayLimit$1", "(Ljava/lang/String;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        settingsTeenModeMain2.f162957o.setText(string);
                        settingsTeenModeMain2.f162957o.setVisibility(0);
                        settingsTeenModeMain2.f162959q = binary;
                    }
                });
            }
        });
    }

    @Override // mq4.p
    public void startTouchLockUseCase(Intent intent, boolean z16, i iVar) {
        m2.j(TAG, "startTouchLockUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("lock_scene", 1);
        if (intent != null) {
            iTransmitKvDataCreate.putBool("need_block_back", intent.getBooleanExtra("need_block_back", false));
        }
        iTransmitKvDataCreate.putBool("need_remove_same", z16);
        startUseCase("touchLockUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.53
            final /* synthetic */ i val$callback;
            final /* synthetic */ Intent val$pageIntent;

            public AnonymousClass53(Intent intent2, i iVar2) {
                intent = intent2;
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                int i16 = iTransmitKvData.getInt("retCode");
                m2.j(WxCrossServices.TAG, "touchLockUseCase kinda callback, retcode is %s", Integer.valueOf(i16));
                if (i16 == 1) {
                    String string = iTransmitKvData.getString("auth_fid");
                    if (!x8.K0(string)) {
                        wg4.a.a(string);
                    }
                    if (!iTransmitKvData.getBool("verifyByPwd")) {
                        wg4.a.f391910a = SystemClock.elapsedRealtime();
                    }
                }
                WxCrossServices.this.handleWalletLockKindaCallBack(i16, intent, iVar);
            }
        });
    }

    @Override // mq4.p
    public void startUiTest(String str) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        iTransmitKvDataCreate.putString("url", str);
        startUseCase("uiTest", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.35
            public AnonymousClass35() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iTransmitKvData.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) == 1) {
                    throw null;
                }
                if ("WalletDemoUI".equals(iTransmitKvData.getString("url"))) {
                    l.h(KindaContext.get(), "repairer", ".ui.RepairerPayDebugUI");
                }
            }
        });
    }

    @Override // mq4.p
    public void startUniPcPay(Bundle bundle, i iVar) {
        g0.INSTANCE.idkeyStat(1004L, 22L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "[startUniPcPay] %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(88);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("qrCodeUrl", bundle.getString("qrcode_url"));
        iTransmitKvDataCreate.putInt("payChannel", bundle.getInt("pay_channel"));
        iTransmitKvDataCreate.putInt("payScene", bundle.getInt("pay_scene"));
        iTransmitKvDataCreate.putInt("qrcode_session_type", bundle.getInt("qrcode_session_type"));
        iTransmitKvDataCreate.putString("qrcode_session_name", bundle.getString("qrcode_session_name"));
        iTransmitKvDataCreate.putString("qrcodeSenderName", bundle.getString("qrcode_sender_name"));
        iTransmitKvDataCreate.putString("qrcode_timeline_objid", bundle.getString("qrcode_timeline_objid"));
        iTransmitKvDataCreate.putInt("chat_type", bundle.getInt("chat_type"));
        iTransmitKvDataCreate.putInt("send_type", bundle.getInt("send_type"));
        iTransmitKvDataCreate.putString("qrcodeSenderMsgId", bundle.getString("msg_svr_id"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("uniPcPay", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.8
            final /* synthetic */ i val$callback;

            public AnonymousClass8(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null && iTransmitKvData != null) {
                    Intent intent = new Intent();
                    intent.putExtra(StateEvent.Name.ERROR_CODE, iTransmitKvData.getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE));
                    iVar.onKindaBusinessCallback(intent);
                }
                WxCrossServices.report.reset();
            }
        });
    }

    @Override // mq4.p
    public void startUseCase(String str, Object obj, Object obj2) {
        m2.j(TAG, "start common useCase", null);
        if (!(obj instanceof ITransmitKvData) || !(obj2 instanceof UseCaseCallback)) {
            m2.j(TAG, "startUseCase fail, data or callback is not the right type", null);
            return;
        }
        ITransmitKvData iTransmitKvData = (ITransmitKvData) obj;
        iTransmitKvData.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase(str, iTransmitKvData, (UseCaseCallback) obj2);
    }

    @Override // mq4.p
    public boolean startWalletBalanceEntryUseCase(Context context) {
        com.tencent.mm.wallet_core.b.a().getClass();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        j1.i();
        int iIntValue = ((Integer) j1.u().d().l(196660, 0)).intValue();
        j1.i();
        m2.j("MicroMsg.WalletSwitchConfig", "WalletSwitchConfig2 " + iIntValue + "balanceShow:" + ((Integer) j1.u().d().m(y2.USERINFO_WALLET_BALANCE_SHOW_INT, 0)).intValue(), null);
        boolean z16 = (32768 & iIntValue) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isShowRealnameGuide, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(iIntValue));
        if (z16) {
            j1.i();
            iTransmitKvDataCreate.putString("balance:entry:realnameGuideTitle", (String) j1.u().d().m(y2.USERINFO_WALLET_RELEAY_NAME_TIP_CONTENT_STRING_SYNC, null));
        }
        startUseCase("balanceEntryUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.21
            final /* synthetic */ Context val$context;

            /* renamed from: com.tencent.kinda.framework.WxCrossServices$21$1 */
            public class AnonymousClass1 implements od0.f {
                final /* synthetic */ int val$requestCode;
                final /* synthetic */ g1 val$scene;

                public AnonymousClass1(int iA2, g1 g1Var2) {
                    i = iA2;
                    g1Var = g1Var2;
                }

                @Override // od0.f
                public void handle(int i16, Intent intent) {
                    if (i != 32770) {
                        return;
                    }
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    if (g1Var == g1.f167612e) {
                        iTransmitKvDataCreate.putInt("balance:entry:refresh", 1);
                    } else if (i16 == -1) {
                        iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                    }
                    WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                }
            }

            public AnonymousClass21(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                String string = iTransmitKvData.getString("jumpToNativeUrl");
                String string2 = iTransmitKvData.getString("fromScene");
                Activity crossActivity = WxCrossServices.this.getCrossActivity();
                if (x8.K0(string) || crossActivity == null) {
                    return;
                }
                m2.j(WxCrossServices.TAG, "balance open nativeUrl: %s, fromScene: %s", string, string2);
                g1 g1Var2 = string2.equals("recharge") ? g1.f167613f : g1.f167612e;
                Bundle bundle = new Bundle();
                bundle.putInt("fromScene", g1Var2.ordinal());
                bundle.putString("bindSerial", iTransmitKvData.getString("lqtsave:bindSerial"));
                bundle.putString("amountString", iTransmitKvData.getString("lqtsave:amountString"));
                int iA2 = k1.f167641a.a(crossActivity, string, bundle);
                if (iA2 > 0) {
                    if (crossActivity instanceof UIPageFragmentActivity) {
                        ((UIPageFragmentActivity) crossActivity).f64166t.put(Integer.valueOf(iA2), new od0.f() { // from class: com.tencent.kinda.framework.WxCrossServices.21.1
                            final /* synthetic */ int val$requestCode;
                            final /* synthetic */ g1 val$scene;

                            public AnonymousClass1(int iA22, g1 g1Var22) {
                                i = iA22;
                                g1Var = g1Var22;
                            }

                            @Override // od0.f
                            public void handle(int i16, Intent intent) {
                                if (i != 32770) {
                                    return;
                                }
                                ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                                if (g1Var == g1.f167612e) {
                                    iTransmitKvDataCreate2.putInt("balance:entry:refresh", 1);
                                } else if (i16 == -1) {
                                    iTransmitKvDataCreate2.putInt("balance:recharge:chargedLQTInBalance", 1);
                                }
                                WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate2);
                            }
                        });
                    }
                } else if (string.startsWith("wxpay://lqp/balanceQuotaState")) {
                    l.j(context, "wallet_ecard", ".ui.WalletECardLogoutUI", new Intent(), null);
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public void startWalletBalanceFetchPageUseCase(Context context, Bundle bundle) {
        m2.j(TAG, "startWalletBalanceFetchPageUseCase", null);
        initIfNeed();
        startUseCase("FetchBalancePageUseCase", ITransmitKvData.create(), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.19
            public AnonymousClass19() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // mq4.p
    public void startWalletBalanceFetchUseCase(Context context, Bundle bundle) {
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWalletBalanceFetchUseCase %s", new c4());
        initIfNeed();
        preparePayDesk();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("payScene", bundle.getInt("payScene"));
        iTransmitKvDataCreate.putString("totalFee", bundle.getString("totalFee"));
        iTransmitKvDataCreate.putString("feeType", bundle.getString("feeType"));
        iTransmitKvDataCreate.putString("bankType", bundle.getString("bankType"));
        iTransmitKvDataCreate.putString("bindSerial", bundle.getString("bindSerial"));
        iTransmitKvDataCreate.putString("operation", bundle.getString("operation"));
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("fetchBalance", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.18
            private byte _hellAccFlag_;
            final /* synthetic */ Bundle val$bundle;
            final /* synthetic */ Context val$context;

            public AnonymousClass18(Context context2, Bundle bundle2) {
                context = context2;
                bundle = bundle2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (context instanceof WalletBalanceFetchUI) {
                    int i16 = iTransmitKvData.getInt("result");
                    m2.j(WxCrossServices.TAG, "startWalletBalanceFetchUseCase result\uff1a%s", Integer.valueOf(i16));
                    if (i16 != 1) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                m2.j(WxCrossServices.TAG, "startWalletBalanceFetch unknown result\uff1a%s", Integer.valueOf(i16));
                                return;
                            } else {
                                g0.INSTANCE.c(16398, bundle.getString("reportSessionId"), 8, "", "");
                                return;
                            }
                        }
                        return;
                    }
                    Intent intent = new Intent(context, (Class<?>) WalletBalanceManagerUI.class);
                    intent.addFlags(67108864);
                    Context context2 = context;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    a.d(context2, arrayList.toArray(), "com/tencent/kinda/framework/WxCrossServices$18", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList.get(0));
                    a.f(context2, "com/tencent/kinda/framework/WxCrossServices$18", "call", "(Lcom/tencent/kinda/gen/ITransmitKvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        });
    }

    @Override // mq4.p
    public void startWalletBalanceRechargeUIUseCase(Context context) {
        startUseCase("balanceRechargeUseCase", ITransmitKvData.create(), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.22

            /* renamed from: com.tencent.kinda.framework.WxCrossServices$22$1 */
            public class AnonymousClass1 implements od0.f {
                final /* synthetic */ int val$requestCode;

                public AnonymousClass1(int iA2) {
                    i = iA2;
                }

                @Override // od0.f
                public void handle(int i16, Intent intent) {
                    if (i != 32770) {
                        return;
                    }
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                    WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                }
            }

            public AnonymousClass22() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                String string = iTransmitKvData.getString("jumpToNativeUrl");
                Activity crossActivity = WxCrossServices.this.getCrossActivity();
                if (x8.K0(string) || crossActivity == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                com.tencent.mm.plugin.wallet.balance.model.lqt.f1 f1Var = g1.f167611d;
                bundle.putInt("fromScene", 1);
                bundle.putString("bindSerial", iTransmitKvData.getString("lqtsave:bindSerial"));
                bundle.putString("amountString", iTransmitKvData.getString("lqtsave:amountString"));
                int iA2 = k1.f167641a.a(crossActivity, string, bundle);
                if (iA2 <= 0 || !(crossActivity instanceof UIPageFragmentActivity)) {
                    return;
                }
                ((UIPageFragmentActivity) crossActivity).f64166t.put(Integer.valueOf(iA2), new od0.f() { // from class: com.tencent.kinda.framework.WxCrossServices.22.1
                    final /* synthetic */ int val$requestCode;

                    public AnonymousClass1(int iA22) {
                        i = iA22;
                    }

                    @Override // od0.f
                    public void handle(int i16, Intent intent) {
                        if (i != 32770) {
                            return;
                        }
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putInt("balance:recharge:chargedLQTInBalance", 1);
                        WxCrossServices.this.notifyAllUseCase(iTransmitKvDataCreate);
                    }
                });
            }
        });
    }

    @Override // mq4.p
    public void startWalletBalanceSaveUseCase(Context context, Bundle bundle) {
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWalletBalanceSaveUseCase %s", new c4());
        initIfNeed();
        preparePayDesk();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putInt("payScene", bundle.getInt("payScene"));
        iTransmitKvDataCreate.putString("totalFee", bundle.getString("totalFee"));
        iTransmitKvDataCreate.putString("feeType", bundle.getString("feeType"));
        iTransmitKvDataCreate.putString("bankType", bundle.getString("bankType"));
        iTransmitKvDataCreate.putString("bindSerial", bundle.getString("bindSerial"));
        iTransmitKvDataCreate.putString("operation", bundle.getString("operation"));
        startUseCase("saveBalance", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.20
            final /* synthetic */ Bundle val$bundle;
            final /* synthetic */ Context val$context;

            public AnonymousClass20(Context context2, Bundle bundle2) {
                context = context2;
                bundle = bundle2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (context instanceof WalletBalanceSaveUI) {
                    int i16 = iTransmitKvData.getInt("result");
                    m2.j(WxCrossServices.TAG, "startWalletBalanceSaveUseCase result\uff1a%s", Integer.valueOf(i16));
                    if (i16 == 1) {
                        Context context2 = context;
                        ((WalletBalanceSaveUI) context2).f167818w = false;
                        ((WalletBalanceSaveUI) context2).finish();
                    } else if (i16 == 2) {
                        ((WalletBalanceSaveUI) context).f167818w = false;
                    } else if (i16 != 3) {
                        m2.j(WxCrossServices.TAG, "startWalletBalanceSave unknown result\uff1a%s", Integer.valueOf(i16));
                    } else {
                        ((WalletBalanceSaveUI) context).f167818w = false;
                        g0.INSTANCE.c(16398, bundle.getString("reportSessionId"), 8, "", "");
                    }
                }
            }
        });
    }

    @Override // mq4.p
    public void startWalletLockSettingUseCase(Context context, Intent intent, i iVar) {
        m2.j(TAG, "startWalletLockSettingUseCase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (intent.getIntExtra("key_wallet_lock_setting_scene", -1) == 1) {
            iTransmitKvDataCreate.putBool("hide_checkmark", true);
        }
        startUseCase("walletLockSettingUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.52
            final /* synthetic */ i val$callback;

            public AnonymousClass52(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                m2.j(WxCrossServices.TAG, "wallet lock setting kinda callback, action_code is %d", Integer.valueOf(iTransmitKvData.getInt("action_code")));
                Intent intent2 = new Intent();
                intent2.putExtra("result", true);
                i iVar2 = iVar;
                if (iVar2 != null) {
                    iVar2.onKindaBusinessCallback(intent2);
                }
            }
        });
    }

    @Override // mq4.p
    public void startWalletSecuritySetting(Context context, Intent intent) {
        Activity crossActivity = getCrossActivity();
        if (crossActivity != null) {
            ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().l(crossActivity, intent);
        }
    }

    @Override // mq4.p
    public void startWeBankLoanPay(Context context, String str, String str2, o oVar) {
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("token", str);
        iTransmitKvDataCreate.putString("jsapi_reqkey", str2);
        startUseCase("webankLoanPayUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.48
            final /* synthetic */ o val$callback;

            public AnonymousClass48(o oVar2) {
                oVar = oVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iTransmitKvData.getInt("pay_success") != 1) {
                    ((com.tencent.mm.plugin.wallet.pay.ui.n) oVar).a(null, null);
                    return;
                }
                ((com.tencent.mm.plugin.wallet.pay.ui.n) oVar).a(iTransmitKvData.getString("result_token"), iTransmitKvData.getString("bind_serial"));
            }
        });
    }

    @Override // mq4.p
    public void startWxpayAppPay(Context context, Bundle bundle, String str, String str2, String str3, String str4) {
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWxpayAppPay %s", new c4());
        initIfNeed();
        preparePayDesk();
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(1004L, 11L, 1L, false);
        i14.n.k();
        report.markEnterPay(2);
        PayReq payReq = new PayReq();
        payReq.fromBundle(bundle);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("appid", payReq.appId);
        iTransmitKvDataCreate.putString("partner_id", payReq.partnerId);
        iTransmitKvDataCreate.putString("prepay_id", payReq.prepayId);
        iTransmitKvDataCreate.putString("nonce_str", payReq.nonceStr);
        iTransmitKvDataCreate.putString(AppMeasurement.Param.TIMESTAMP, payReq.timeStamp);
        iTransmitKvDataCreate.putString("package", payReq.packageValue);
        iTransmitKvDataCreate.putString("sign", payReq.sign);
        iTransmitKvDataCreate.putString("sign_type", payReq.signType);
        iTransmitKvDataCreate.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
        iTransmitKvDataCreate.putString(Constants.KEY_APP_PACKAGE_NAME, str2);
        iTransmitKvDataCreate.putString("safe_app_package_name", bundle.getString("key_app_packagename_safe"));
        iTransmitKvDataCreate.putString("app_display_name", str3);
        iTransmitKvDataCreate.putString("android_sign", str4);
        iTransmitKvDataCreate.putString("app_token", bundle.getString("key_app_token"));
        iTransmitKvDataCreate.putInt("app_token_verifyResult", bundle.getInt("key_app_token_verify_result"));
        iTransmitKvDataCreate.putString("app_sdkVersion", "" + bundle.getInt("key_sdk_version", 0));
        iTransmitKvDataCreate.putString("safe_app_sdkVersion", "" + bundle.getInt("key_sdk_version_safe", 0));
        iTransmitKvDataCreate.putString("bundle_id", "");
        iTransmitKvDataCreate.putInt("payScene", 2);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        String str5 = bundle.getInt("_wxapi_command_type", 0) == 27 ? "jointPay" : "appPay";
        m2.j(TAG, "app url: %s", str5);
        if (((g) ((f) n0.c(f.class))).f178354e) {
            startUseCase(str5, iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.2
                final /* synthetic */ Context val$context;

                public AnonymousClass2(Context context2) {
                    context = context2;
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData) {
                    Context context2 = context;
                    if (context2 instanceof OrderHandlerUI) {
                        ((OrderHandlerUI) context2).finish();
                        WxCrossServices.report.reset();
                    }
                }
            });
            return;
        }
        m2.s(TAG, "soter has not initialized, wait 1s", null);
        g0Var.y(1104, 48);
        x3.i(new Runnable() { // from class: com.tencent.kinda.framework.WxCrossServices.1
            final /* synthetic */ Context val$context;
            final /* synthetic */ ITransmitKvData val$data;
            final /* synthetic */ String val$url;

            /* renamed from: com.tencent.kinda.framework.WxCrossServices$1$1 */
            public class C00021 implements UseCaseCallback {
                public C00021() {
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData) {
                    Context context = context;
                    if (context instanceof OrderHandlerUI) {
                        ((OrderHandlerUI) context).finish();
                    }
                }
            }

            public AnonymousClass1(String str52, ITransmitKvData iTransmitKvDataCreate2, Context context2) {
                str = str52;
                iTransmitKvData = iTransmitKvDataCreate2;
                context = context2;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z162 = ((g) ((f) n0.c(f.class))).f178354e;
                WxCrossServices.this.startUseCase(str, iTransmitKvData, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.1.1
                    public C00021() {
                    }

                    @Override // com.tencent.kinda.gen.UseCaseCallback
                    public void call(ITransmitKvData iTransmitKvData) {
                        Context context2 = context;
                        if (context2 instanceof OrderHandlerUI) {
                            ((OrderHandlerUI) context2).finish();
                        }
                    }
                });
            }
        }, 1000L);
    }

    @Override // mq4.p
    public void startWxpayH5Pay(Context context, Bundle bundle, String str, String str2, String str3, String str4) {
        g0.INSTANCE.idkeyStat(1004L, 14L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWxpayH5Pay %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(36);
        PayReq payReq = new PayReq();
        payReq.fromBundle(bundle);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("appid", payReq.appId);
        iTransmitKvDataCreate.putString("partner_id", payReq.partnerId);
        iTransmitKvDataCreate.putString("prepay_id", payReq.prepayId);
        iTransmitKvDataCreate.putString("nonce_str", payReq.nonceStr);
        iTransmitKvDataCreate.putString(AppMeasurement.Param.TIMESTAMP, payReq.timeStamp);
        iTransmitKvDataCreate.putString("package", payReq.packageValue);
        iTransmitKvDataCreate.putString("sign", payReq.sign);
        iTransmitKvDataCreate.putString("sign_type", payReq.signType);
        iTransmitKvDataCreate.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
        iTransmitKvDataCreate.putString(Constants.KEY_APP_PACKAGE_NAME, str2);
        iTransmitKvDataCreate.putString("app_display_name", str3);
        iTransmitKvDataCreate.putString("android_sign", str4);
        iTransmitKvDataCreate.putString("android_sign", str4);
        iTransmitKvDataCreate.putString("bundle_id", "");
        iTransmitKvDataCreate.putInt("payScene", 36);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("h5Pay", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.4
            final /* synthetic */ Context val$context;

            public AnonymousClass4(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                Context context2 = context;
                if (context2 instanceof OrderHandlerUI) {
                    ((OrderHandlerUI) context2).finish();
                    WxCrossServices.report.reset();
                }
            }
        });
    }

    @Override // mq4.p
    public void startWxpayJsApiPay(Context context, WalletJsapiData walletJsapiData, v9 v9Var, int i16) {
        g0.INSTANCE.idkeyStat(1004L, 12L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWxpayJsApiPay %s", new c4());
        initIfNeed();
        preparePayDesk();
        i14.n.k();
        report.markEnterPay(walletJsapiData.f181682t);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("appid", walletJsapiData.f181669d);
        iTransmitKvDataCreate.putString("package", walletJsapiData.f181674i);
        iTransmitKvDataCreate.putString("signType", walletJsapiData.f181671f);
        iTransmitKvDataCreate.putString("timeStamp", walletJsapiData.f181673h);
        iTransmitKvDataCreate.putString("paySign", walletJsapiData.f181678p);
        iTransmitKvDataCreate.putString("nonce_str", walletJsapiData.f181672g);
        iTransmitKvDataCreate.putString("stepInAppUserName", walletJsapiData.f181681s);
        iTransmitKvDataCreate.putString("stepInURL", walletJsapiData.f181680r);
        iTransmitKvDataCreate.putInt("payChannel", walletJsapiData.f181684v);
        iTransmitKvDataCreate.putInt("payScene", walletJsapiData.f181682t);
        iTransmitKvDataCreate.putInt("codeScene", walletJsapiData.f181685w);
        iTransmitKvDataCreate.putInt("weappEnterScene", walletJsapiData.f181686x);
        iTransmitKvDataCreate.putString("weappPayCookies", walletJsapiData.f181679q);
        iTransmitKvDataCreate.putString("adUxInfo", walletJsapiData.H);
        iTransmitKvDataCreate.putString("commonUxInfo", walletJsapiData.I);
        iTransmitKvDataCreate.putInt("sendType", walletJsapiData.K);
        iTransmitKvDataCreate.putInt("chatType", walletJsapiData.f181668J);
        iTransmitKvDataCreate.putInt("qrcodeSessionType", walletJsapiData.L);
        iTransmitKvDataCreate.putString("qrcodeSessionName", walletJsapiData.M);
        iTransmitKvDataCreate.putString("qrcodeTimelineObjid", walletJsapiData.N);
        iTransmitKvDataCreate.putBool("imitationNativeTinyApp", walletJsapiData.f181688z == 1);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        iTransmitKvDataCreate.putString("extInfo", walletJsapiData.f181687y);
        iTransmitKvDataCreate.putString("qrcodeSenderMsgId", walletJsapiData.R);
        iTransmitKvDataCreate.putString("qrcodeSenderName", walletJsapiData.Q);
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setIMMOnActivityResult(v9Var);
        kindaJSEvent.setRequestCode(i16);
        kindaJSEvent.setType(x8.K0(walletJsapiData.E) ? KindaJSEventType.WEB : KindaJSEventType.TINYAPP);
        iTransmitKvDataCreate.putJSEvent("JSEvent", kindaJSEvent);
        String str = walletJsapiData.G ? "jointPay" : "jsapiPay";
        m2.j(TAG, "jsapi url: %s", str);
        startUseCase(str, iTransmitKvDataCreate, new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.3
            final /* synthetic */ Context val$context;

            public AnonymousClass3(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iTransmitKvData == null || !(context instanceof WalletBrandUI)) {
                    return;
                }
                String string = iTransmitKvData.getString("result");
                WxCrossServices.report.reset();
                if (string == null) {
                    m2.e(WxCrossServices.TAG, "JsApiPay UseCaseCallback get result null! ", null);
                    string = "";
                }
                int i162 = string.endsWith("ok") ? -1 : string.endsWith("fail") ? 5 : 0;
                String string2 = iTransmitKvData.getString("total_fee_str");
                WalletBrandUI walletBrandUI = (WalletBrandUI) context;
                m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback receive data, result: %s, resultCode:%d, total_fee_str: ", string, Integer.valueOf(i162), string2);
                if (!si.f.f(string2)) {
                    String strReplaceAll = string2.replaceAll("[^0-9\\.]", "");
                    m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback totalFee after format is: " + strReplaceAll, null);
                    Intent intent = new Intent();
                    intent.putExtra("key_total_fee", strReplaceAll);
                    if (!x8.K0(walletBrandUI.f171052o) && walletBrandUI.f171052o.equalsIgnoreCase("key_from_scene_appbrandgame")) {
                        walletBrandUI.L6(i162, intent);
                    }
                }
                if (!string.equals("pre_ok")) {
                    m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback finish WalletBrandUI.", null);
                    walletBrandUI.finish();
                    return;
                }
                m2.j(WxCrossServices.TAG, "JsApiPay UseCaseCallback preSuccess!", null);
                Intent intent2 = new Intent();
                String string3 = iTransmitKvData.getString("pay_completed_data");
                intent2.putExtra("key_is_clear_failure", -1);
                if (!si.f.f(string3)) {
                    intent2.putExtra("key_pay_completed_data", string3);
                }
                walletBrandUI.M6(i162, intent2);
            }
        });
    }

    @Override // mq4.p
    public void startWxpayQueryCashierPay(String str, int i16, int i17) {
        g0.INSTANCE.idkeyStat(1004L, 15L, 1L, false);
        boolean z16 = x8.f182599a;
        m2.j(TAG, "startWxpayQueryCashierPay %s", new c4());
        initIfNeed();
        preparePayDesk();
        report.markEnterPay(i16);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("req_key", str);
        iTransmitKvDataCreate.putInt("payScene", i16);
        iTransmitKvDataCreate.putInt("payChannel", i17);
        iTransmitKvDataCreate.putString("nativeReportSessionId", com.tencent.mm.wallet_core.ui.b0.a());
        startUseCase("queryCashierPay", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.5
            public AnonymousClass5() {
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                walletPayResultEvent.f52306g.f213971c = iTransmitKvData.getString("result").equals("ok") ? -1 : 0;
                walletPayResultEvent.e();
                WxCrossServices.report.reset();
            }
        });
    }

    @Override // mq4.p
    public void stopListen(String str) {
        KindaSessionIdListenerManager.INSTANCE.stopListen(str);
    }

    @Override // mq4.p
    public boolean tryStartTransferToBankDetailUseCase(String str, i iVar) {
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_transfer_to_bank_kinda_switch_android, false)) {
            return false;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("transferBillId", str);
            iTransmitKvDataCreate.putBool("isFromJsApi", true);
        }
        startUseCase("transferToBankShowDetailUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.39
            final /* synthetic */ i val$callback;

            public AnonymousClass39(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null) {
                    Intent intent = new Intent();
                    intent.putExtra("finished", iTransmitKvData.getInt("finished"));
                    iVar.onKindaBusinessCallback(intent);
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public boolean tryStartTransferToBankUseCase(String str, i iVar) {
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (!bVarA.d(d0.clicfg_transfer_to_bank_kinda_switch_android, false)) {
            return false;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        if (!x8.K0(str)) {
            iTransmitKvDataCreate.putString("bank_card_number", str);
        }
        startUseCase("transferToBankUseCase", iTransmitKvDataCreate, (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.38
            final /* synthetic */ i val$callback;

            public AnonymousClass38(i iVar2) {
                iVar = iVar2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                if (iVar != null) {
                    Intent intent = new Intent();
                    intent.putExtra("pay_success", iTransmitKvData.getInt("pay_success"));
                    iVar.onKindaBusinessCallback(intent);
                }
            }
        });
        return true;
    }

    @Override // mq4.p
    public void unregisterLiteAppModuleEventForPay(String event, int i16) {
        m2.j(TAG, "registerLiteAppModuleEventForPay, businessEventName: %s", event);
        pc.d dVarA = pc.d.f326507c.a();
        Integer numValueOf = Integer.valueOf(i16);
        kotlin.jvm.internal.o.g(event, "event");
        Map map = dVarA.f326509a;
        List list = (List) ((LinkedHashMap) map).get(event);
        if (list == null) {
            m2.e("LiteApp.ModuleEventManager", "unregisterEventCallback failed, event not found: %s", event);
            return;
        }
        if (numValueOf == null) {
            m2.j("LiteApp.ModuleEventManager", "unregisterEventCallback, event: %s, clear all", event);
            map.remove(event);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((pc.b) next).f326505a != numValueOf.intValue()) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            map.put(event, ph5.n0.T0(arrayList));
        } else {
            map.remove(event);
        }
        m2.j("LiteApp.ModuleEventManager", "unregisterEventCallback, event: %s, id: %s", event, numValueOf);
    }

    @Override // mq4.p
    public void updateLocationCacheIfNeed(float f16, float f17) {
        m2.j(TAG, "update loction cache", null);
        this.lastLat = f16;
        this.lastLng = f17;
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false)) {
            m2.j(TAG, "startGetLocation checkLocation false and ignore", null);
            return;
        }
        if (this.onLocationGet == null) {
            this.onLocationGet = new c() { // from class: com.tencent.kinda.framework.WxCrossServices.46
                public AnonymousClass46() {
                }

                @Override // ru0.c
                public boolean onGetLocation(boolean z16, float f162, float f172, int i16, double d16, double d17, double d18) {
                    m2.j(WxCrossServices.TAG, "onGetLocation isOk: %b, %s, %s", Boolean.valueOf(z16), Float.valueOf(f172), Float.valueOf(f162));
                    if (z16) {
                        if (f172 == WxCrossServices.this.lastLat && f162 == WxCrossServices.this.lastLng) {
                            m2.j(WxCrossServices.TAG, "lat and lng is same, ignore update address", null);
                        } else {
                            m2.j(WxCrossServices.TAG, "update four address data", null);
                            ((ru0.g) ((n20.e) ((o20.g) n0.c(o20.g.class))).aa()).b(new o20.h(f172, f162, true), WxCrossServices.this.upAddr);
                        }
                    }
                    ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
                    ru0.p.d().k(this);
                    return false;
                }
            };
        }
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        ru0.p.d().j(this.onLocationGet, true, false, false);
        c1.e(22, 10);
    }

    @Override // mq4.p
    public void updateOfflinePayDefaultCard(String str, String str2) {
        KindaApp.appKinda().updateOfflinePayDefaultCard(str, str2);
    }

    @Override // mq4.p
    public void updateOfflinePayTokenFromScene(int i16) {
        KindaApp.appKinda().updateOfflinePayTokenWithScene(i16);
    }

    @Override // mq4.p
    public void startInWxAppPayUseCase(Context context, Bundle bundle) {
        startUseCase("inWxAppPay", prepareInWxAppPayUseCase(bundle), (UseCaseCallback) new UseCaseCallback() { // from class: com.tencent.kinda.framework.WxCrossServices.34
            final /* synthetic */ Context val$context;

            public AnonymousClass34(Context context2) {
                context = context2;
            }

            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
                String string = iTransmitKvData.getString(oa.b.TRANSACTION_ID);
                boolean z16 = x8.f182599a;
                if (string == null) {
                    string = "";
                }
                String string2 = iTransmitKvData.getString("prepay_id");
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = iTransmitKvData.getString("result");
                if (string3 == null) {
                    string3 = "";
                }
                Context context2 = context;
                if (context2 instanceof RemittanceNewBaseUI) {
                    RemittanceNewBaseUI remittanceNewBaseUI = (RemittanceNewBaseUI) context2;
                    remittanceNewBaseUI.getClass();
                    m2.j("MicroMsg.RemittanceNewBaseUI", "onKindaInWxAppPayCallback result:%s prepayId:%s transactionId:%s", string3, string2, string);
                    if ("query:ok".equals(string3)) {
                        remittanceNewBaseUI.hideLoading();
                    } else if ("pre_ok".equals(string3)) {
                        remittanceNewBaseUI.P6(string2, string);
                        if (x8.K0(remittanceNewBaseUI.X)) {
                            rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148127h, "");
                        } else {
                            rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.X, remittanceNewBaseUI.f148127h);
                        }
                        if (remittanceNewBaseUI.f148156x1 > 0) {
                            if (x8.K0(remittanceNewBaseUI.X)) {
                                h.f147537b.a(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                            } else {
                                h.f147537b.a(remittanceNewBaseUI.X, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                            }
                        }
                    } else if ("ok".equals(string3)) {
                        if (remittanceNewBaseUI.A1) {
                            j1.u().d().x(y2.USERINFO_WALLET_UNION_TRANSFER_KEYBOARD_TIPS_DISABLE_BOOLEAN_SYNC, Boolean.TRUE);
                        }
                        remittanceNewBaseUI.finish();
                    } else {
                        remittanceNewBaseUI.hideLoading();
                    }
                } else if (context2 instanceof WalletLqtSaveFetchUI) {
                    WalletLqtSaveFetchUI walletLqtSaveFetchUI = (WalletLqtSaveFetchUI) context2;
                    walletLqtSaveFetchUI.getClass();
                    m2.j("MicroMsg.WalletLqtSaveFetchUI", "onKindaInWxAppPayCallback result:%s transactionId:%s", string3, string);
                    v2 v2Var = walletLqtSaveFetchUI.f168029f;
                    if (v2Var != null) {
                        String str = walletLqtSaveFetchUI.X;
                        if (string3.equalsIgnoreCase("ok")) {
                            m2.j("MicroMsg.LqtSaveFetchLogic", "%s onKindaInWxAppPayCallback, doQueryPurchaseResult, accountType: %s, reqkey: %s", Integer.valueOf(v2Var.hashCode()), Integer.valueOf(v2Var.f167709h), string2);
                            v2Var.f167705d = string;
                            String str2 = (String) ((HashMap) v2Var.f167714m).get(string2);
                            if (!x8.K0(str2)) {
                                v2Var.f167704c = str2;
                            }
                            WalletBaseUI walletBaseUI = v2Var.f167703b;
                            if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
                                WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = (WalletLqtSaveFetchUI) walletBaseUI;
                                walletLqtSaveFetchUI2.f168043r1 = true;
                                walletLqtSaveFetchUI2.a7();
                            }
                            v2Var.b(str, 0);
                        }
                    }
                } else if (context2 instanceof WalletIapUI) {
                    WalletIapUI walletIapUI = (WalletIapUI) context2;
                    com.tencent.mm.plugin.wallet_index.ui.f fVar = walletIapUI.f171073q;
                    if (fVar == null) {
                        m2.j("MicroMsg.WalletIapUI", "onKindaInWxAppPayCallback mPurchaseFinishedListener is null", null);
                    } else {
                        eg4.f fVarA = string3.equalsIgnoreCase("ok") ? eg4.f.a(0) : string3.equalsIgnoreCase("cancel") ? eg4.f.a(1) : eg4.f.a(6);
                        com.tencent.mm.plugin.wallet_index.ui.e eVar = walletIapUI.f171070n;
                        ((com.tencent.mm.plugin.wallet_index.ui.y) fVar).a(fVarA, new dg4.e(eVar.f171126l, eVar.f171124j, eVar.f171123i, eVar.f171122h));
                        m2.j("MicroMsg.WalletIapUI", "onKindaInWxAppPayCallback result:%s iapResult:%s", string3, fVarA);
                    }
                } else if (context2 instanceof WalletMerchantPayUI) {
                    WalletMerchantPayUI walletMerchantPayUI = (WalletMerchantPayUI) context2;
                    walletMerchantPayUI.getClass();
                    if (string3.equalsIgnoreCase("ok")) {
                        m2.j("MicroMsg.MerchantPayUI", "in wx app pay succ", null);
                        walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 0);
                        rd5.u0 u0Var = t0.f344539d;
                        v8 v8Var = new v8(walletMerchantPayUI);
                        t0 t0Var = (t0) u0Var;
                        t0Var.getClass();
                        t0Var.z(v8Var, 200L, false);
                    } else if (string3.equalsIgnoreCase("cancel")) {
                        m2.j("MicroMsg.MerchantPayUI", "in wx app pay cancel", null);
                        walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
                    } else if (string3.equalsIgnoreCase("fail")) {
                        m2.j("MicroMsg.MerchantPayUI", "in wx app pay fail", null);
                        walletMerchantPayUI.Q6(walletMerchantPayUI.f148300x, 1);
                    }
                }
                WxCrossServices.report.reset();
            }
        });
    }

    public UseCase startUseCase(String str, ITransmitKvData iTransmitKvData, UseCaseCallback useCaseCallback) {
        fillOpeimId(iTransmitKvData);
        this.kindaLiteMgr.updateLiteAppUseCaseGrayConfig(str);
        if (shouldStartLiteAppUseCase(str, iTransmitKvData)) {
            return this.kindaLiteMgr.startKindaLiteUseCase(str, iTransmitKvData, useCaseCallback);
        }
        return KindaApp.appKinda().startUseCase(str, iTransmitKvData, useCaseCallback);
    }
}
