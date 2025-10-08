package com.tencent.midas.control;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.IAPMidasNetCallBack;
import com.tencent.midas.api.IAPMidasPayCallBack;
import com.tencent.midas.api.IAPWebView;
import com.tencent.midas.api.IMidasSoCallback;
import com.tencent.midas.api.request.APMidasBaseRequest;
import com.tencent.midas.api.request.APMidasDirectRequest;
import com.tencent.midas.api.request.APMidasGameRequest;
import com.tencent.midas.api.request.APMidasNetRequest;
import com.tencent.midas.api.request.APPurchase;
import com.tencent.midas.comm.APIPConfig;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.APPluginDataStorage;
import com.tencent.midas.control.APCallBackResultReceiver;
import com.tencent.midas.data.APDataId;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.midas.data.APMultiProcessData;
import com.tencent.midas.data.APPluginDataInterface;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.midas.jsbridge.APWebJSBridgeActivity;
import com.tencent.midas.plugin.APPluginChecker;
import com.tencent.midas.plugin.APPluginInstallerAndUpdater;
import com.tencent.midas.plugin.APPluginInterfaceManager;
import com.tencent.midas.plugin.APPluginLoader;
import com.tencent.midas.plugin.APPluginUtils;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ie0.a;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import oa.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class APMidasPayHelper implements APCallBackResultReceiver.Receiver {
    public static String MED_DISTRIBUTE_CALL = "openMidasCall";
    public static String MED_DISTRIBUTE_CALL2 = "openMidasCall2";
    public static final String MED_DISTRIBUTE_CALLBACK_FROM_MIDAS_PAY = "callbackFromMidasPay";
    public static String MED_DISTRIBUTE_DIRECT_PAY = "openMidasDirectPay";
    public static String MED_DISTRIBUTE_H5PAY = "openMidasH5Pay";
    public static String MED_DISTRIBUTE_HANDLE_QQ_WALLET_INTENT = "handleQQWalletIntent";
    public static String MED_DISTRIBUTE_HANDLE_WX_INTENT = "handleWXIntent";
    public static final String MED_DISTRIBUTE_HF_COUPONS_ROLLBACK = "hfCouponsRollBack";
    public static String MED_DISTRIBUTE_INFO = "openMidasInfo";
    public static String MED_DISTRIBUTE_INIT = "golbalInit";
    public static String MED_DISTRIBUTE_LongConnection = "setLongConnection";
    public static String MED_DISTRIBUTE_NET = "openMidasNet";
    public static String MED_DISTRIBUTE_PAY = "openMidasPay";
    public static String MED_DISTRIBUTE_PYA_SCORE_CONTRACT = "openMidasPayScoreContract";
    public static String MED_DISTRIBUTE_RECEIVE = "receiveMidas";
    public static String MED_DISTRIBUTE_RELEASE = "release";
    public static String MED_DISTRIBUTE_SIGN_PAY = "openMidasSignPay";
    public static String MED_DISTRIBUTE_WEB = "openMidasWeb";
    public static String MED_DISTRIBUTE_WECHATPAY = "openMidasWechatPay";
    public static final String MED_DISTRIBUTE_WX_MINIPROGRAM = "launchWXMiniProgram";
    public static final String MED_DISTRIBUTE_WX_MINIPROGRAM_ONRESPONSE = "launchWXMiniProgram_OnResponse";
    public static final String MED_DISTRIBUTE_XGAME_CONSUME = "consumeAsync";
    public static final String MED_DISTRIBUTE_XGAME_QUERY = "queryInventoryAsync";
    public static int MIDAS_INNER_WEBVIEW = 0;
    public static int MIDAS_OUT_WEBVIEW = 1;
    public static String MIDAS_PLUGIN_NAME = "MidasPay";
    public static final String MIDAS_PLUGIN_VERSION = "1.9.9k";
    public static int MIDAS_WEBVIEW = 0;
    public static String PKG_DISTRIBUTE = "com.tencent.midas.pay.APMidasDistribute";
    public static final int PLUGIN_INITFAIL = 2;
    private static final int PLUGIN_INITIDLE = -1;
    public static final int PLUGIN_INITING = 0;
    public static final int PLUGIN_INITSUCC = 1;
    private static final int RET_CHANGE_H5 = -100011;
    private static final String RET_MSG_CHANGE_H5 = "needChangeH5";
    private static final String TAG = "APMidasPayHelper";
    public static boolean cutoutEnable = false;
    private static String env = "release";
    public static boolean hasCheckedProcess = false;
    private static int initCount = 0;
    private static APMidasBaseRequest initRequest = null;
    public static int initState = -1;
    private static boolean isInitSucc = false;
    private static boolean isNeedLocalUpdate = false;
    public static boolean isNewProcess = false;
    public static boolean isPayCenterSDK = false;
    private static String logCallbackClassName = "";
    private static boolean logEnable = false;
    public static IAPMidasPayCallBack midasCallBack = null;
    public static IMidasSoCallback midasSoCallback = null;
    public static IAPMidasNetCallBack netCallBack = null;
    private static String netCallBack_ReqType = "";
    private static APCallBackResultReceiver remotRecevier;
    public static APMidasBaseRequest requestObject;
    public static IAPWebView sIWebView;
    public static Context staticActivityContext;
    public static WebView webview;
    public static com.tencent.smtt.sdk.WebView x5Webview;
    private byte _hellAccFlag_;
    private static Object initObject = new Object();
    private static Object dexloadObject = new Object();
    private static Object loadingObject = new Object();
    public int saveType = 0;
    public int screenType = 0;
    Object retobj = null;

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$1 */
    public static class AnonymousClass1 implements IAPInitCallBack {
        final /* synthetic */ ResultReceiver val$resultReceiver;

        public AnonymousClass1(ResultReceiver resultReceiver) {
            resultReceiver = resultReceiver;
        }

        @Override // com.tencent.midas.control.IAPInitCallBack
        public void result(int i16, String str, String str2, Bundle bundle) {
            APLog.i(APMidasPayHelper.TAG, "initcallback ret:" + i16 + " msg:" + str);
            synchronized (APMidasPayHelper.dexloadObject) {
                boolean unused = APMidasPayHelper.isInitSucc = true;
                APMidasPayHelper.dexloadObject.notifyAll();
                ResultReceiver resultReceiver = resultReceiver;
                if (resultReceiver != null) {
                    resultReceiver.send(i16, bundle);
                }
            }
            APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$10 */
    /* loaded from: classes11.dex */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$message;
        final /* synthetic */ ProgressDialog val$progressDialog;
        final /* synthetic */ String val$toMethod;
        final /* synthetic */ String val$url;

        public AnonymousClass10(ProgressDialog progressDialog, Activity activity, String str, String str2, String str3) {
            progressDialog = progressDialog;
            activity = activity;
            str = str;
            str = str2;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (APMidasPayHelper.loadingObject) {
                    APMidasPayHelper.loadingObject.wait();
                }
            } catch (InterruptedException e16) {
                APLog.w(APMidasPayHelper.TAG, "toH5Midas e:" + e16.toString());
            }
            try {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
            } catch (Throwable unused) {
            }
            APMidasPayHelper.this.toH5MidasPay(activity, str, str, str);
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$11 */
    public class AnonymousClass11 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$method;
        final /* synthetic */ String val$url;

        public AnonymousClass11(String str, String str2, Activity activity, String str3) {
            str = str;
            str = str2;
            activity = activity;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, APMidasPayAPI.getMidasPluginVersion());
            intent.putExtra("env", APMidasPayHelper.env);
            intent.putExtra("screenType", APMidasPayHelper.this.screenType);
            intent.putExtra("logEnable", APMidasPayHelper.logEnable);
            intent.putExtra("req", "H5Pay");
            intent.putExtra("url", str);
            intent.putExtra(StateEvent.Name.MESSAGE, str);
            intent.putExtra("reqType", APMidasPayHelper.netCallBack_ReqType);
            try {
                APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
                if (processData != null) {
                    intent.putExtra("launchPayGUID", processData.getGuid());
                    intent.putExtra("launchPayTime", processData.getPayInterfaceTime());
                    intent.putExtra("launchPayDataid", APDataId.getDataId());
                    intent.putExtra("launchIntervalTime", processData.getIntervalTime());
                }
            } catch (Exception unused) {
            }
            if (APMidasPayHelper.isNewProcess) {
                APCallBackResultReceiver unused2 = APMidasPayHelper.remotRecevier = new APCallBackResultReceiver(new Handler());
                APMidasPayHelper.remotRecevier.setReceiver(APMidasPayHelper.this);
                intent.putExtra("remoteReceiver", APMidasPayHelper.remotRecevier);
            }
            APMidasPayHelper.this.openPlugin(activity, intent, str);
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$12 */
    public static class AnonymousClass12 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$from;
        final /* synthetic */ IAPInitCallBack val$initCallback;

        public AnonymousClass12(Context context, String str, IAPInitCallBack iAPInitCallBack) {
            context = context;
            str = str;
            iAPInitCallBack = iAPInitCallBack;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            APMidasPayHelper.preLoadMidasPay(context, str, iAPInitCallBack);
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$13 */
    public static class AnonymousClass13 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$from;
        final /* synthetic */ IAPInitCallBack val$initCallback;
        final /* synthetic */ String val$launchInterfaceName;

        public AnonymousClass13(String str, Context context, IAPInitCallBack iAPInitCallBack, String str2) {
            str = str;
            context = context;
            iAPInitCallBack = iAPInitCallBack;
            str = str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r8 = this;
                android.content.Intent r0 = new android.content.Intent
                r0.<init>()
                java.lang.String r1 = "version"
                java.lang.String r2 = "1.9.9k"
                r0.putExtra(r1, r2)
                java.lang.String r1 = "req"
                com.tencent.midas.api.request.APMidasBaseRequest r2 = com.tencent.midas.control.APMidasPayHelper.access$200()
                r0.putExtra(r1, r2)
                java.lang.String r1 = "env"
                java.lang.String r2 = com.tencent.midas.control.APMidasPayHelper.access$300()
                r0.putExtra(r1, r2)
                java.lang.String r1 = "logEnable"
                boolean r2 = com.tencent.midas.control.APMidasPayHelper.access$400()
                r0.putExtra(r1, r2)
                java.lang.String r1 = "launchInterfaceName"
                java.lang.String r2 = r1
                r0.putExtra(r1, r2)
                android.content.Context r1 = r2
                android.app.Activity r1 = (android.app.Activity) r1
                r2 = 0
                long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L5f
                java.lang.String r5 = com.tencent.midas.control.APMidasPayHelper.MIDAS_PLUGIN_NAME     // Catch: java.lang.Exception -> L5f
                java.lang.String r6 = com.tencent.midas.control.APMidasPayHelper.PKG_DISTRIBUTE     // Catch: java.lang.Exception -> L5f
                java.lang.String r7 = com.tencent.midas.control.APMidasPayHelper.MED_DISTRIBUTE_INIT     // Catch: java.lang.Exception -> L5f
                java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}     // Catch: java.lang.Exception -> L5f
                java.lang.Object r0 = com.tencent.midas.plugin.APPluginInterfaceManager.initPluginInterface(r1, r5, r6, r7, r0)     // Catch: java.lang.Exception -> L5f
                com.tencent.midas.data.APPluginReportManager r1 = com.tencent.midas.data.APPluginReportManager.getInstance()     // Catch: java.lang.Exception -> L5d
                java.lang.String r5 = r1     // Catch: java.lang.Exception -> L5d
                java.lang.String r6 = "sdk.plugin.init.kernel.totaltime"
                r1.insertTimeDataEx(r5, r6, r3)     // Catch: java.lang.Exception -> L5d
                com.tencent.midas.control.IAPInitCallBack r1 = r3     // Catch: java.lang.Exception -> L5d
                if (r1 == 0) goto L6f
                java.lang.String r3 = "succ"
                java.lang.String r4 = r4     // Catch: java.lang.Exception -> L5d
                r5 = 0
                r1.result(r5, r3, r4, r2)     // Catch: java.lang.Exception -> L5d
                goto L6f
            L5d:
                r1 = move-exception
                goto L61
            L5f:
                r1 = move-exception
                r0 = r2
            L61:
                com.tencent.midas.control.IAPInitCallBack r3 = r3
                if (r3 == 0) goto L6f
                java.lang.String r1 = r1.toString()
                java.lang.String r4 = r4
                r5 = -2
                r3.result(r5, r1, r4, r2)
            L6f:
                java.lang.String r1 = "APMidasPayHelper"
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "preLoadMidasPay openPlugin obj:"
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                com.tencent.midas.comm.APLog.i(r1, r0)
                com.tencent.midas.data.APPluginReportManager r0 = com.tencent.midas.data.APPluginReportManager.getInstance()
                java.lang.String r1 = r1
                java.lang.String r2 = "sdk.plugin.init.totaltime"
                r0.insertTimeData(r1, r2)
                java.lang.String r0 = "APMidasPayHelper"
                java.lang.String r1 = "preLoadMidasPay initState = PLUGIN_INITSUCC"
                com.tencent.midas.comm.APLog.i(r0, r1)
                r0 = 1
                com.tencent.midas.control.APMidasPayHelper.initState = r0
                java.lang.Object r0 = com.tencent.midas.control.APMidasPayHelper.access$600()
                monitor-enter(r0)
                java.lang.Object r1 = com.tencent.midas.control.APMidasPayHelper.access$600()     // Catch: java.lang.Throwable -> La5
                r1.notifyAll()     // Catch: java.lang.Throwable -> La5
                monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
                return
            La5:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.control.APMidasPayHelper.AnonymousClass13.run():void");
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$14 */
    public class AnonymousClass14 implements Runnable {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass14(Activity activity) {
            activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_FORMAT_APKLOAD_ERROR, "", APPluginUtils.getInitErrorMsg());
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 1).show();
            APMidasResponse aPMidasResponse = new APMidasResponse();
            aPMidasResponse.resultCode = -100;
            IAPMidasPayCallBack iAPMidasPayCallBack = APMidasPayHelper.midasCallBack;
            if (iAPMidasPayCallBack != null) {
                iAPMidasPayCallBack.MidasPayCallBack(aPMidasResponse);
                APMidasPayHelper.midasCallBack = null;
                APMidasPayHelper.requestObject = null;
                APMidasPayHelper.staticActivityContext = null;
            }
            IAPMidasNetCallBack iAPMidasNetCallBack = APMidasPayHelper.netCallBack;
            if (iAPMidasNetCallBack != null) {
                iAPMidasNetCallBack.MidasNetError(APMidasPayHelper.netCallBack_ReqType, -100, "\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5");
                APMidasPayHelper.netCallBack = null;
                String unused = APMidasPayHelper.netCallBack_ReqType = "";
                APMidasPayHelper.requestObject = null;
                APMidasPayHelper.staticActivityContext = null;
            }
            APPluginReportManager.getInstance().dataReport(APPluginDataInterface.singleton().getLaunchInterface());
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ ResultReceiver val$resultReceiver;

        public AnonymousClass2(ResultReceiver resultReceiver, Context context) {
            resultReceiver = resultReceiver;
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            APLog.i(APMidasPayHelper.TAG, "initcallback isInitSucc direct call init function");
            Intent intent = new Intent();
            intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1.9.9k");
            intent.putExtra("req", APMidasPayHelper.initRequest);
            intent.putExtra("env", APMidasPayHelper.env);
            intent.putExtra("logEnable", APMidasPayHelper.logEnable);
            intent.putExtra("launchInterfaceName", Thread.currentThread().getName());
            ResultReceiver resultReceiver = resultReceiver;
            if (resultReceiver != null) {
                intent.putExtra("receiver", resultReceiver);
            }
            try {
                Context context = context;
                APPluginInterfaceManager.initPluginInterface(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_INIT, new Object[]{context, intent});
            } catch (Exception e16) {
                APLog.i(APMidasPayHelper.TAG, "initcallback isInitSucc direct call init function e:" + e16.toString());
            }
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$3 */
    public static class AnonymousClass3 implements IAPInitCallBack {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass3(Activity activity) {
            activity = activity;
        }

        @Override // com.tencent.midas.control.IAPInitCallBack
        public void result(int i16, String str, String str2, Bundle bundle) {
            APLog.i(APMidasPayHelper.TAG, "h5InitUnifier ret:" + i16 + " msg:" + str);
            APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
            if (i16 == 0) {
                APMidasPayHelper aPMidasPayHelper = new APMidasPayHelper();
                Activity activity = activity;
                String str3 = (String) aPMidasPayHelper.call(activity, "getH5JS", new Object[]{activity});
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        IAPWebView iAPWebView = APMidasPayHelper.sIWebView;
                        if (iAPWebView != null) {
                            iAPWebView.loadUrl("javascript:" + str3);
                        }
                    } catch (Exception e16) {
                        APLog.w(APMidasPayHelper.TAG, "h5InitUnifier loadJS error:" + e16.toString());
                    }
                }
                boolean unused = APMidasPayHelper.isInitSucc = true;
                APMidasPayHelper.access$508();
            }
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$4 */
    public static class AnonymousClass4 implements IAPInitCallBack {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass4(Activity activity) {
            activity = activity;
        }

        @Override // com.tencent.midas.control.IAPInitCallBack
        public void result(int i16, String str, String str2, Bundle bundle) {
            APLog.i(APMidasPayHelper.TAG, "init ret:" + i16 + " msg:" + str);
            APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
            if (i16 == 0) {
                APMidasPayHelper aPMidasPayHelper = new APMidasPayHelper();
                Activity activity = activity;
                String str3 = (String) aPMidasPayHelper.call(activity, "getH5JS", new Object[]{activity});
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        WebView webView = APMidasPayHelper.webview;
                        if (webView != null) {
                            webView.loadUrl("javascript:" + str3);
                        }
                        com.tencent.smtt.sdk.WebView webView2 = APMidasPayHelper.x5Webview;
                        if (webView2 != null) {
                            webView2.loadUrl("javascript:" + str3);
                        }
                        APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, APPluginReportManager.MIDASPLUGIN_H5_LOAD_JS, "");
                    } catch (Exception e16) {
                        APLog.w(APMidasPayHelper.TAG, "h5Init loadJS error:" + e16.toString());
                    }
                }
                boolean unused = APMidasPayHelper.isInitSucc = true;
                APMidasPayHelper.access$508();
            }
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$5 */
    /* loaded from: classes11.dex */
    public class AnonymousClass5 extends ResultReceiver {
        final /* synthetic */ Bundle val$bundle;
        final /* synthetic */ Context val$context;
        final /* synthetic */ ResultReceiver val$resultReceiver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Handler handler, Context context, Bundle bundle, ResultReceiver resultReceiver) {
            super(handler);
            context = context;
            bundle = bundle;
            resultReceiver = resultReceiver;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i16, Bundle bundle) {
            if (i16 == 0) {
                try {
                    APMidasPayHelper aPMidasPayHelper = APMidasPayHelper.this;
                    Context context = context;
                    aPMidasPayHelper.retobj = APPluginInterfaceManager.initPluginInterface(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_RECEIVE, new Object[]{context, bundle, resultReceiver}, new Class[]{Context.class, Bundle.class, ResultReceiver.class});
                    return;
                } catch (Exception e16) {
                    APLog.e(APMidasPayHelper.TAG, "sendMidas() e = " + e16.toString());
                    return;
                }
            }
            if (resultReceiver != null) {
                String string = bundle.getString("__midas_ability_baseReq__postBack");
                Bundle bundle2 = new Bundle();
                bundle2.putString("midas_callback_ability_postBack", string);
                bundle2.putInt("midas_callback_ability_code", -1999);
                bundle2.putString("midas_callback_ability_msg", "MidasPlugin load failure");
                bundle2.putBundle("midas_callback_ability_data", bundle);
                resultReceiver.send(-1, bundle2);
            }
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$6 */
    /* loaded from: classes11.dex */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ ResultReceiver val$followupAction;
        final /* synthetic */ ProgressDialog val$progressDialog;
        final /* synthetic */ long val$startTime;

        public AnonymousClass6(ProgressDialog progressDialog, long j16, ResultReceiver resultReceiver) {
            progressDialog = progressDialog;
            j = j16;
            resultReceiver = resultReceiver;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (APMidasPayHelper.loadingObject) {
                    APMidasPayHelper.loadingObject.wait();
                }
            } catch (InterruptedException e16) {
                APLog.w(APMidasPayHelper.TAG, e16.toString());
            }
            try {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
            } catch (Throwable unused) {
            }
            APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_LAUNCHPAY_WAIT_INIT, j);
            resultReceiver.send(0, new Bundle());
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$methodName;
        final /* synthetic */ Object[] val$params;
        final /* synthetic */ Class[] val$paramsType;

        /* renamed from: com.tencent.midas.control.APMidasPayHelper$7$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                    APMidasPayHelper.this.retobj = APPluginInterfaceManager.initPluginInterface2(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_CALL2, new Object[]{str, objArr, clsArr});
                } catch (Exception e16) {
                    APLog.e("callWithContext", "error1 " + e16.toString());
                }
            }
        }

        public AnonymousClass7(Context context, String str, Object[] objArr, Class[] clsArr) {
            context = context;
            str = str;
            objArr = objArr;
            clsArr = clsArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                APLog.d("callWithContext ", "PLUGIN_INITING wait");
                synchronized (APMidasPayHelper.dexloadObject) {
                    APMidasPayHelper.dexloadObject.wait();
                }
                APLog.d("callWithContext ", "PLUGIN_INITING go");
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.7.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            APMidasPayHelper.this.retobj = APPluginInterfaceManager.initPluginInterface2(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_CALL2, new Object[]{str, objArr, clsArr});
                        } catch (Exception e16) {
                            APLog.e("callWithContext", "error1 " + e16.toString());
                        }
                    }
                });
            } catch (InterruptedException e16) {
                APLog.e("callWithContext", "error2 " + e16.toString());
            } catch (Exception e17) {
                APLog.e("callWithContext", "error3 " + e17.toString());
            } catch (Throwable th6) {
                APLog.e("callWithContext", "error4 " + th6.toString());
            }
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$8 */
    /* loaded from: classes11.dex */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$fromMethod;
        final /* synthetic */ ProgressDialog val$progressDialog;
        final /* synthetic */ APMidasBaseRequest val$request;
        final /* synthetic */ long val$startTime;
        final /* synthetic */ String val$toMethod;

        public AnonymousClass8(ProgressDialog progressDialog, long j16, Activity activity, APMidasBaseRequest aPMidasBaseRequest, String str, String str2) {
            progressDialog = progressDialog;
            j = j16;
            activity = activity;
            aPMidasBaseRequest = aPMidasBaseRequest;
            str = str;
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (APMidasPayHelper.loadingObject) {
                    APMidasPayHelper.loadingObject.wait();
                }
            } catch (InterruptedException e16) {
                APLog.w(APMidasPayHelper.TAG, e16.toString());
            }
            try {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
            } catch (Throwable unused) {
            }
            APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_LAUNCHPAY_WAIT_INIT, j);
            APMidasPayHelper.this.toMidasPay(activity, aPMidasBaseRequest, str, str);
        }
    }

    /* renamed from: com.tencent.midas.control.APMidasPayHelper$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ APMidasBaseRequest val$request;
        final /* synthetic */ String val$toMethod;

        public AnonymousClass9(APMidasBaseRequest aPMidasBaseRequest, String str, Activity activity) {
            aPMidasBaseRequest = aPMidasBaseRequest;
            str = str;
            activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, APMidasPayAPI.getMidasPluginVersion());
            intent.putExtra("env", APMidasPayHelper.env);
            intent.putExtra("screenType", APMidasPayHelper.this.screenType);
            intent.putExtra("logEnable", APMidasPayHelper.logEnable);
            intent.putExtra("req", aPMidasBaseRequest);
            intent.putExtra("reqType", APMidasPayHelper.netCallBack_ReqType);
            intent.putExtra(b.METHOD, str);
            if (APMidasPayHelper.isNewProcess) {
                APCallBackResultReceiver unused = APMidasPayHelper.remotRecevier = new APCallBackResultReceiver(new Handler());
                APMidasPayHelper.remotRecevier.setReceiver(APMidasPayHelper.this);
                intent.putExtra("remoteReceiver", APMidasPayHelper.remotRecevier);
            }
            intent.putExtra("launchInterfaceName", APPluginDataInterface.singleton().getLaunchInterface());
            try {
                APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
                if (processData != null) {
                    intent.putExtra("launchPayGUID", processData.getGuid());
                    intent.putExtra("launchPayTime", processData.getPayInterfaceTime());
                    intent.putExtra("launchPayDataid", APDataId.getDataId());
                    intent.putExtra("launchIntervalTime", processData.getIntervalTime());
                }
            } catch (Exception unused2) {
            }
            APMidasPayHelper.this.openPlugin(activity, intent, str);
        }
    }

    public static /* synthetic */ int access$508() {
        int i16 = initCount;
        initCount = i16 + 1;
        return i16;
    }

    public static synchronized String getJSContent(Context context) {
        APLog.i(TAG, "getJSContent");
        init(context, null);
        return (String) new APMidasPayHelper().callWithContext(context, "getH5JS", new Object[]{context});
    }

    public static String getLogCallbackClassName() {
        return logCallbackClassName;
    }

    public static synchronized void h5Init(Activity activity, WebView webView, com.tencent.smtt.sdk.WebView webView2) {
        APLog.i(TAG, "h5Init");
        APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, APPluginReportManager.MIDASPLUGIN_H5_INIT, "");
        x5Webview = webView2;
        webview = webView;
        isNewProcess = isNewProcess(activity);
        if (initCount < 1) {
            APPluginUtils.release();
            preLoadPlugin(activity, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new IAPInitCallBack() { // from class: com.tencent.midas.control.APMidasPayHelper.4
                final /* synthetic */ Activity val$activity;

                public AnonymousClass4(Activity activity2) {
                    activity = activity2;
                }

                @Override // com.tencent.midas.control.IAPInitCallBack
                public void result(int i16, String str, String str2, Bundle bundle) {
                    APLog.i(APMidasPayHelper.TAG, "init ret:" + i16 + " msg:" + str);
                    APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
                    if (i16 == 0) {
                        APMidasPayHelper aPMidasPayHelper = new APMidasPayHelper();
                        Activity activity2 = activity;
                        String str3 = (String) aPMidasPayHelper.call(activity2, "getH5JS", new Object[]{activity2});
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                WebView webView3 = APMidasPayHelper.webview;
                                if (webView3 != null) {
                                    webView3.loadUrl("javascript:" + str3);
                                }
                                com.tencent.smtt.sdk.WebView webView22 = APMidasPayHelper.x5Webview;
                                if (webView22 != null) {
                                    webView22.loadUrl("javascript:" + str3);
                                }
                                APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, APPluginReportManager.MIDASPLUGIN_H5_LOAD_JS, "");
                            } catch (Exception e16) {
                                APLog.w(APMidasPayHelper.TAG, "h5Init loadJS error:" + e16.toString());
                            }
                        }
                        boolean unused = APMidasPayHelper.isInitSucc = true;
                        APMidasPayHelper.access$508();
                    }
                }
            });
        } else {
            String str = (String) new APMidasPayHelper().call(activity2, "getH5JS", new Object[]{activity2});
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (webview != null) {
                        webView.loadUrl("javascript:" + str);
                    }
                    com.tencent.smtt.sdk.WebView webView3 = x5Webview;
                    if (webView3 != null) {
                        webView3.loadUrl("javascript:" + str);
                    }
                    APPluginReportManager.getInstance().reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, APPluginReportManager.MIDASPLUGIN_H5_LOAD_JS, "");
                } catch (Exception e16) {
                    APLog.w(TAG, "h5Init loadJS error:" + e16.toString());
                }
            }
        }
    }

    public static synchronized void h5InitUnifier(Activity activity, IAPWebView iAPWebView) {
        APLog.i(TAG, "h5InitUnifier");
        sIWebView = iAPWebView;
        isNewProcess = isNewProcess(activity);
        if (initCount < 1) {
            APPluginUtils.release();
            preLoadPlugin(activity, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new IAPInitCallBack() { // from class: com.tencent.midas.control.APMidasPayHelper.3
                final /* synthetic */ Activity val$activity;

                public AnonymousClass3(Activity activity2) {
                    activity = activity2;
                }

                @Override // com.tencent.midas.control.IAPInitCallBack
                public void result(int i16, String str, String str2, Bundle bundle) {
                    APLog.i(APMidasPayHelper.TAG, "h5InitUnifier ret:" + i16 + " msg:" + str);
                    APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
                    if (i16 == 0) {
                        APMidasPayHelper aPMidasPayHelper = new APMidasPayHelper();
                        Activity activity2 = activity;
                        String str3 = (String) aPMidasPayHelper.call(activity2, "getH5JS", new Object[]{activity2});
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                IAPWebView iAPWebView2 = APMidasPayHelper.sIWebView;
                                if (iAPWebView2 != null) {
                                    iAPWebView2.loadUrl("javascript:" + str3);
                                }
                            } catch (Exception e16) {
                                APLog.w(APMidasPayHelper.TAG, "h5InitUnifier loadJS error:" + e16.toString());
                            }
                        }
                        boolean unused = APMidasPayHelper.isInitSucc = true;
                        APMidasPayHelper.access$508();
                    }
                }
            });
        } else {
            String str = (String) new APMidasPayHelper().call(activity2, "getH5JS", new Object[]{activity2});
            if (!TextUtils.isEmpty(str)) {
                try {
                    IAPWebView iAPWebView2 = sIWebView;
                    if (iAPWebView2 != null) {
                        iAPWebView2.loadUrl("javascript:" + str);
                    }
                } catch (Exception e16) {
                    APLog.w(TAG, "h5InitUnifier loadJS error:" + e16.toString());
                }
            }
        }
    }

    public static synchronized void init(Context context, APMidasBaseRequest aPMidasBaseRequest) {
        init(context, aPMidasBaseRequest, null);
    }

    public static boolean isLogEnable() {
        return logEnable;
    }

    public static boolean isNewProcess(Context context) {
        if (hasCheckedProcess) {
            return isNewProcess;
        }
        try {
            hasCheckedProcess = true;
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(packageManager.getPackageInfo(context.getApplicationContext().getPackageName(), 0).packageName, 1).activities;
            for (ActivityInfo activityInfo : activityInfoArr) {
                if (activityInfo.name.equals("com.tencent.midas.proxyactivity.APMidasPayProxyActivity")) {
                    String str = activityInfo.processName;
                    if (!TextUtils.isEmpty(str) && str.contains("midasPay")) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
            hasCheckedProcess = false;
        }
        return false;
    }

    public static void midasCallBack(APMidasResponse aPMidasResponse) {
        if (aPMidasResponse != null && aPMidasResponse.resultCode == RET_CHANGE_H5 && RET_MSG_CHANGE_H5.equals(aPMidasResponse.resultMsg) && APWebJSBridgeActivity.startPureH5Pay(staticActivityContext, "", "change_h5_from_cgi")) {
            staticActivityContext = null;
            return;
        }
        APLog.i(TAG, "midasCallBack resultCode :" + aPMidasResponse.resultCode + " midasCallBack:" + midasCallBack);
        IAPMidasPayCallBack iAPMidasPayCallBack = midasCallBack;
        if (iAPMidasPayCallBack != null) {
            iAPMidasPayCallBack.MidasPayCallBack(aPMidasResponse);
            midasCallBack = null;
        }
        APCallBackResultReceiver aPCallBackResultReceiver = remotRecevier;
        if (aPCallBackResultReceiver != null) {
            aPCallBackResultReceiver.setReceiver(null);
            remotRecevier = null;
        }
        APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY);
        requestObject = null;
        APPluginUtils.release();
        APLog.closeLog();
        staticActivityContext = null;
    }

    public static void midasH5CallBack(String str) {
        APLog.i(TAG, "midasH5CallBack params:" + str + " webview:" + webview + " x5Webview:" + x5Webview);
        WebView webView = webview;
        if (webView != null) {
            try {
                webView.loadUrl(str);
            } catch (Exception e16) {
                APLog.w(TAG, "midasH5CallBack error:" + e16.toString());
            }
        }
        com.tencent.smtt.sdk.WebView webView2 = x5Webview;
        if (webView2 != null) {
            try {
                webView2.loadUrl(str);
            } catch (Exception e17) {
                APLog.w(TAG, "midasH5CallBack error:" + e17.toString());
            }
        }
        APCallBackResultReceiver aPCallBackResultReceiver = remotRecevier;
        if (aPCallBackResultReceiver != null) {
            aPCallBackResultReceiver.setReceiver(null);
            remotRecevier = null;
        }
        APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY);
        APPluginUtils.release();
        APLog.closeLog();
        staticActivityContext = null;
        requestObject = null;
    }

    public static void midasLoginExpire() {
        IAPMidasPayCallBack iAPMidasPayCallBack = midasCallBack;
        if (iAPMidasPayCallBack != null) {
            iAPMidasPayCallBack.MidasPayNeedLogin();
            midasCallBack = null;
        }
        APCallBackResultReceiver aPCallBackResultReceiver = remotRecevier;
        if (aPCallBackResultReceiver != null) {
            aPCallBackResultReceiver.setReceiver(null);
            remotRecevier = null;
        }
        APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY);
        APPluginUtils.release();
        APLog.closeLog();
        staticActivityContext = null;
        requestObject = null;
    }

    public static void onNetError(String str, Integer num, String str2) {
        IAPMidasNetCallBack iAPMidasNetCallBack = netCallBack;
        if (iAPMidasNetCallBack != null) {
            iAPMidasNetCallBack.MidasNetError(str, num.intValue(), str2);
            netCallBack = null;
            netCallBack_ReqType = "";
        }
        staticActivityContext = null;
    }

    public static void onNetFinish(String str, String str2) {
        IAPMidasNetCallBack iAPMidasNetCallBack = netCallBack;
        if (iAPMidasNetCallBack != null) {
            iAPMidasNetCallBack.MidasNetFinish(str, str2);
            netCallBack = null;
            netCallBack_ReqType = "";
        }
        staticActivityContext = null;
    }

    public static void onNetStop(String str) {
        IAPMidasNetCallBack iAPMidasNetCallBack = netCallBack;
        if (iAPMidasNetCallBack != null) {
            iAPMidasNetCallBack.MidasNetStop(str);
            netCallBack = null;
            netCallBack_ReqType = "";
        }
        staticActivityContext = null;
    }

    public void openPlugin(Activity activity, Intent intent, String str) {
        Object objInitPluginInterface;
        APLog.d(TAG, "Calling into openPlugin, method = " + str + " caller = " + Thread.currentThread().getStackTrace()[3].toString());
        try {
            objInitPluginInterface = APPluginInterfaceManager.initPluginInterface(activity, MIDAS_PLUGIN_NAME, PKG_DISTRIBUTE, str, new Object[]{activity, intent});
        } catch (Exception e16) {
            APLog.e(TAG, "openPlugin e:" + e16.toString());
            objInitPluginInterface = null;
        }
        try {
            APPluginReportManager.getInstance().dataReport(APPluginDataInterface.singleton().getLaunchInterface());
        } catch (Exception e17) {
            APLog.i(TAG, "openPlugin dataReport:" + e17.toString());
        }
        APLog.i(TAG, "openPlugin obj:" + objInitPluginInterface);
    }

    private void pluginInitErrCallBack(Activity activity) {
        APLog.i(TAG, "pluginInitErrCallBack" + midasCallBack);
        if (APWebJSBridgeActivity.startPureH5Pay(activity, APPluginUtils.getInitErrorMsg(), "pluginInitErrCallBack")) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.14
            final /* synthetic */ Activity val$activity;

            public AnonymousClass14(Activity activity2) {
                activity = activity2;
            }

            @Override // java.lang.Runnable
            public void run() {
                APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_FORMAT_APKLOAD_ERROR, "", APPluginUtils.getInitErrorMsg());
                Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5", 1).show();
                APMidasResponse aPMidasResponse = new APMidasResponse();
                aPMidasResponse.resultCode = -100;
                IAPMidasPayCallBack iAPMidasPayCallBack = APMidasPayHelper.midasCallBack;
                if (iAPMidasPayCallBack != null) {
                    iAPMidasPayCallBack.MidasPayCallBack(aPMidasResponse);
                    APMidasPayHelper.midasCallBack = null;
                    APMidasPayHelper.requestObject = null;
                    APMidasPayHelper.staticActivityContext = null;
                }
                IAPMidasNetCallBack iAPMidasNetCallBack = APMidasPayHelper.netCallBack;
                if (iAPMidasNetCallBack != null) {
                    iAPMidasNetCallBack.MidasNetError(APMidasPayHelper.netCallBack_ReqType, -100, "\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u9000\u51fa\u91cd\u8bd5");
                    APMidasPayHelper.netCallBack = null;
                    String unused = APMidasPayHelper.netCallBack_ReqType = "";
                    APMidasPayHelper.requestObject = null;
                    APMidasPayHelper.staticActivityContext = null;
                }
                APPluginReportManager.getInstance().dataReport(APPluginDataInterface.singleton().getLaunchInterface());
            }
        });
    }

    public static void preLoadMidasPay(Context context, String str, IAPInitCallBack iAPInitCallBack) throws JSONException, IOException {
        int iInstallPlugin;
        APLog.d(TAG, "Calling into preLoadMidasPay " + Thread.currentThread().getStackTrace()[3].toString());
        APPluginUtils.deletePluginOat(context);
        if (isPayCenterSDK) {
            APIPConfig.loadIPMappingFile(context);
        }
        System.currentTimeMillis();
        if (isNeedLocalUpdate) {
            APLog.d(TAG, "Calling into preLoadMidasPay isNeedLocalUpdate == true");
            APPluginInstallerAndUpdater.installFromLocal(context);
            APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_INSTALL_FROM_LOCAL, System.currentTimeMillis());
            isNeedLocalUpdate = false;
        } else {
            APLog.d(TAG, "Calling into preLoadMidasPay isNeedLocalUpdate == false");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIsNeedUpdateFromAssets = APPluginInstallerAndUpdater.isNeedUpdateFromAssets(context, env);
        APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_IS_NEED_ASSETS_UPDATE, jCurrentTimeMillis);
        APLog.d(TAG, "preLoadMidasPay isNeedUpdateFromAssets = " + iIsNeedUpdateFromAssets);
        if (iIsNeedUpdateFromAssets > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            iInstallPlugin = APPluginInstallerAndUpdater.installPlugin(context, iIsNeedUpdateFromAssets);
            APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_INSTALL_FROM_ASSETS, jCurrentTimeMillis2);
        } else {
            iInstallPlugin = 0;
        }
        APLog.i(TAG, "preLoadMidasPay installPlugin ret:" + iInstallPlugin + " initRequest:" + initRequest);
        synchronized (initObject) {
            if (iInstallPlugin != 0) {
                initCount = 0;
                initState = 2;
                if (iAPInitCallBack != null) {
                    iAPInitCallBack.result(-1, APPluginUtils.getInitErrorMsg(), str, null);
                }
            } else {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                boolean zIsPluginValid = APPluginChecker.isPluginValid(context);
                APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_PLUGIN_VALID, jCurrentTimeMillis3);
                if (zIsPluginValid) {
                    try {
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        APPluginLoader.preCreateClassLoaderByPath(context);
                        APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_LOAD_DEX, jCurrentTimeMillis4);
                    } catch (Exception e16) {
                        APLog.e(TAG, "preLoadMidasPay preCreateClassLoaderByPath e: " + e16.toString());
                    }
                    String name = Thread.currentThread().getName();
                    if (context instanceof Activity) {
                        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.13
                            final /* synthetic */ Context val$context;
                            final /* synthetic */ String val$from;
                            final /* synthetic */ IAPInitCallBack val$initCallback;
                            final /* synthetic */ String val$launchInterfaceName;

                            public AnonymousClass13(String name2, Context context2, IAPInitCallBack iAPInitCallBack2, String str2) {
                                str = name2;
                                context = context2;
                                iAPInitCallBack = iAPInitCallBack2;
                                str = str2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                /*
                                    this = this;
                                    android.content.Intent r0 = new android.content.Intent
                                    r0.<init>()
                                    java.lang.String r1 = "version"
                                    java.lang.String r2 = "1.9.9k"
                                    r0.putExtra(r1, r2)
                                    java.lang.String r1 = "req"
                                    com.tencent.midas.api.request.APMidasBaseRequest r2 = com.tencent.midas.control.APMidasPayHelper.access$200()
                                    r0.putExtra(r1, r2)
                                    java.lang.String r1 = "env"
                                    java.lang.String r2 = com.tencent.midas.control.APMidasPayHelper.access$300()
                                    r0.putExtra(r1, r2)
                                    java.lang.String r1 = "logEnable"
                                    boolean r2 = com.tencent.midas.control.APMidasPayHelper.access$400()
                                    r0.putExtra(r1, r2)
                                    java.lang.String r1 = "launchInterfaceName"
                                    java.lang.String r2 = r1
                                    r0.putExtra(r1, r2)
                                    android.content.Context r1 = r2
                                    android.app.Activity r1 = (android.app.Activity) r1
                                    r2 = 0
                                    long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L5f
                                    java.lang.String r5 = com.tencent.midas.control.APMidasPayHelper.MIDAS_PLUGIN_NAME     // Catch: java.lang.Exception -> L5f
                                    java.lang.String r6 = com.tencent.midas.control.APMidasPayHelper.PKG_DISTRIBUTE     // Catch: java.lang.Exception -> L5f
                                    java.lang.String r7 = com.tencent.midas.control.APMidasPayHelper.MED_DISTRIBUTE_INIT     // Catch: java.lang.Exception -> L5f
                                    java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}     // Catch: java.lang.Exception -> L5f
                                    java.lang.Object r0 = com.tencent.midas.plugin.APPluginInterfaceManager.initPluginInterface(r1, r5, r6, r7, r0)     // Catch: java.lang.Exception -> L5f
                                    com.tencent.midas.data.APPluginReportManager r1 = com.tencent.midas.data.APPluginReportManager.getInstance()     // Catch: java.lang.Exception -> L5d
                                    java.lang.String r5 = r1     // Catch: java.lang.Exception -> L5d
                                    java.lang.String r6 = "sdk.plugin.init.kernel.totaltime"
                                    r1.insertTimeDataEx(r5, r6, r3)     // Catch: java.lang.Exception -> L5d
                                    com.tencent.midas.control.IAPInitCallBack r1 = r3     // Catch: java.lang.Exception -> L5d
                                    if (r1 == 0) goto L6f
                                    java.lang.String r3 = "succ"
                                    java.lang.String r4 = r4     // Catch: java.lang.Exception -> L5d
                                    r5 = 0
                                    r1.result(r5, r3, r4, r2)     // Catch: java.lang.Exception -> L5d
                                    goto L6f
                                L5d:
                                    r1 = move-exception
                                    goto L61
                                L5f:
                                    r1 = move-exception
                                    r0 = r2
                                L61:
                                    com.tencent.midas.control.IAPInitCallBack r3 = r3
                                    if (r3 == 0) goto L6f
                                    java.lang.String r1 = r1.toString()
                                    java.lang.String r4 = r4
                                    r5 = -2
                                    r3.result(r5, r1, r4, r2)
                                L6f:
                                    java.lang.String r1 = "APMidasPayHelper"
                                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                                    java.lang.String r3 = "preLoadMidasPay openPlugin obj:"
                                    r2.<init>(r3)
                                    r2.append(r0)
                                    java.lang.String r0 = r2.toString()
                                    com.tencent.midas.comm.APLog.i(r1, r0)
                                    com.tencent.midas.data.APPluginReportManager r0 = com.tencent.midas.data.APPluginReportManager.getInstance()
                                    java.lang.String r1 = r1
                                    java.lang.String r2 = "sdk.plugin.init.totaltime"
                                    r0.insertTimeData(r1, r2)
                                    java.lang.String r0 = "APMidasPayHelper"
                                    java.lang.String r1 = "preLoadMidasPay initState = PLUGIN_INITSUCC"
                                    com.tencent.midas.comm.APLog.i(r0, r1)
                                    r0 = 1
                                    com.tencent.midas.control.APMidasPayHelper.initState = r0
                                    java.lang.Object r0 = com.tencent.midas.control.APMidasPayHelper.access$600()
                                    monitor-enter(r0)
                                    java.lang.Object r1 = com.tencent.midas.control.APMidasPayHelper.access$600()     // Catch: java.lang.Throwable -> La5
                                    r1.notifyAll()     // Catch: java.lang.Throwable -> La5
                                    monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
                                    return
                                La5:
                                    r1 = move-exception
                                    monitor-exit(r0)     // Catch: java.lang.Throwable -> La5
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.control.APMidasPayHelper.AnonymousClass13.run():void");
                            }
                        });
                    } else {
                        initState = 1;
                        synchronized (loadingObject) {
                            loadingObject.notifyAll();
                        }
                    }
                } else {
                    APLog.i(TAG, "preLoadMidasPay isPluginValid false");
                    APPluginInstallerAndUpdater.unInstallPlugin(context2);
                    initState = -1;
                    if (iAPInitCallBack2 != null) {
                        initCount = 0;
                        iAPInitCallBack2.result(-1, "\u652f\u4ed8\u63d2\u4ef6\u6821\u9a8c\u5931\u8d25", str2, null);
                    }
                    synchronized (loadingObject) {
                        loadingObject.notifyAll();
                    }
                }
            }
        }
    }

    private static void preLoadPlugin(Context context, String str, IAPInitCallBack iAPInitCallBack) {
        synchronized (initObject) {
            initState = 0;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.12
            final /* synthetic */ Context val$context;
            final /* synthetic */ String val$from;
            final /* synthetic */ IAPInitCallBack val$initCallback;

            public AnonymousClass12(Context context2, String str2, IAPInitCallBack iAPInitCallBack2) {
                context = context2;
                str = str2;
                iAPInitCallBack = iAPInitCallBack2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException, IOException {
                APMidasPayHelper.preLoadMidasPay(context, str, iAPInitCallBack);
            }
        });
        thread.setName(APPluginDataInterface.singleton().getLaunchInterface());
        thread.start();
    }

    public static void release(Context context) {
        APLog.d(TAG, "release");
        APPluginInstallerAndUpdater.unInstallPlugin(context);
        synchronized (initObject) {
            initState = -1;
        }
    }

    public static void releaseSDK(Activity activity) {
        midasSoCallback = null;
        midasCallBack = null;
        netCallBack = null;
        remotRecevier = null;
        new APMidasPayHelper().call(activity, MED_DISTRIBUTE_RELEASE, new Object[0]);
    }

    public static void setEnv(String str) {
        if (!"release".equals(str) && !"test".equals(str) && !APMidasPayAPI.ENV_DEV.equals(str) && !"debug".equals(str) && !APMidasPayAPI.ENV_TESTING.equals(str)) {
            str = "release";
        }
        env = str;
    }

    public static void setLogCallbackClassName(String str) {
        logCallbackClassName = str;
    }

    public static void setLogEnable(boolean z16) {
        logEnable = z16;
    }

    public static synchronized void setLongConnection(Context context, boolean z16) {
        APLog.i(TAG, "setLongConnection to open = " + z16);
        Intent intent = new Intent();
        intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1.9.9k");
        intent.putExtra("env", env);
        intent.putExtra("logEnable", logEnable);
        intent.putExtra("openLongConnection", z16);
        intent.putExtra("launchInterfaceName", Thread.currentThread().getName());
        try {
            APPluginInterfaceManager.initPluginInterface(context, MIDAS_PLUGIN_NAME, PKG_DISTRIBUTE, MED_DISTRIBUTE_LongConnection, new Object[]{context, intent});
        } catch (Exception e16) {
            APLog.i(TAG, "initcallback isInitSucc direct call init function e:" + e16.toString());
        }
    }

    private int toH5Midas(Activity activity, WebView webView, String str, String str2, String str3, String str4) {
        APLog.i(TAG, "toH5Midas initState: " + initState);
        synchronized (initObject) {
            ProgressDialog progressDialog = new ProgressDialog(activity);
            progressDialog.setIndeterminate(false);
            progressDialog.setProgressStyle(0);
            progressDialog.setTitle("\u6e29\u99a8\u63d0\u793a");
            progressDialog.setMessage("\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u521d\u59cb\u5316\u4e2d");
            int i16 = initState;
            if (i16 == -1 || i16 == 0) {
                try {
                    progressDialog.show();
                } catch (Throwable unused) {
                }
            }
            if (initState == -1) {
                preLoadPlugin(activity, str4, null);
            }
            if (initState == 0) {
                new Thread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.10
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$message;
                    final /* synthetic */ ProgressDialog val$progressDialog;
                    final /* synthetic */ String val$toMethod;
                    final /* synthetic */ String val$url;

                    public AnonymousClass10(ProgressDialog progressDialog2, Activity activity2, String str5, String str22, String str32) {
                        progressDialog = progressDialog2;
                        activity = activity2;
                        str = str5;
                        str = str22;
                        str = str32;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (APMidasPayHelper.loadingObject) {
                                APMidasPayHelper.loadingObject.wait();
                            }
                        } catch (InterruptedException e16) {
                            APLog.w(APMidasPayHelper.TAG, "toH5Midas e:" + e16.toString());
                        }
                        try {
                            if (progressDialog.isShowing()) {
                                progressDialog.dismiss();
                            }
                        } catch (Throwable unused2) {
                        }
                        APMidasPayHelper.this.toH5MidasPay(activity, str, str, str);
                    }
                }).start();
                return 0;
            }
            return toH5MidasPay(activity2, str5, str22, str32);
        }
    }

    public int toH5MidasPay(Activity activity, String str, String str2, String str3) {
        synchronized (initObject) {
            if (initState != 2) {
                activity.runOnUiThread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.11
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$message;
                    final /* synthetic */ String val$method;
                    final /* synthetic */ String val$url;

                    public AnonymousClass11(String str4, String str22, Activity activity2, String str32) {
                        str = str4;
                        str = str22;
                        activity = activity2;
                        str = str32;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Intent intent = new Intent();
                        intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, APMidasPayAPI.getMidasPluginVersion());
                        intent.putExtra("env", APMidasPayHelper.env);
                        intent.putExtra("screenType", APMidasPayHelper.this.screenType);
                        intent.putExtra("logEnable", APMidasPayHelper.logEnable);
                        intent.putExtra("req", "H5Pay");
                        intent.putExtra("url", str);
                        intent.putExtra(StateEvent.Name.MESSAGE, str);
                        intent.putExtra("reqType", APMidasPayHelper.netCallBack_ReqType);
                        try {
                            APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
                            if (processData != null) {
                                intent.putExtra("launchPayGUID", processData.getGuid());
                                intent.putExtra("launchPayTime", processData.getPayInterfaceTime());
                                intent.putExtra("launchPayDataid", APDataId.getDataId());
                                intent.putExtra("launchIntervalTime", processData.getIntervalTime());
                            }
                        } catch (Exception unused) {
                        }
                        if (APMidasPayHelper.isNewProcess) {
                            APCallBackResultReceiver unused2 = APMidasPayHelper.remotRecevier = new APCallBackResultReceiver(new Handler());
                            APMidasPayHelper.remotRecevier.setReceiver(APMidasPayHelper.this);
                            intent.putExtra("remoteReceiver", APMidasPayHelper.remotRecevier);
                        }
                        APMidasPayHelper.this.openPlugin(activity, intent, str);
                    }
                });
                return 0;
            }
            APLog.i(TAG, "toH5MidasPay plugin init error");
            pluginInitErrCallBack(activity2);
            initState = -1;
            return -1;
        }
    }

    private int toMidas(Activity activity, APMidasBaseRequest aPMidasBaseRequest, String str, String str2) {
        if (aPMidasBaseRequest == null) {
            APLog.w(TAG, "toMidas pay request is null");
            return -1;
        }
        requestObject = aPMidasBaseRequest;
        staticActivityContext = activity.getApplicationContext();
        APLog.i(TAG, "ToMidas initState = " + initState);
        synchronized (initObject) {
            ProgressDialog progressDialog = new ProgressDialog(activity);
            progressDialog.setIndeterminate(false);
            progressDialog.setProgressStyle(0);
            progressDialog.setTitle("\u6e29\u99a8\u63d0\u793a");
            progressDialog.setMessage("\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u521d\u59cb\u5316\u4e2d");
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zIsNeedUpdateFromLocal = APPluginInstallerAndUpdater.isNeedUpdateFromLocal(activity);
            isNeedLocalUpdate = zIsNeedUpdateFromLocal;
            if (zIsNeedUpdateFromLocal) {
                synchronized (initObject) {
                    initState = -1;
                }
            }
            int i16 = initState;
            if ((i16 == -1 || i16 == 0) && !MED_DISTRIBUTE_NET.equals(str) && !MED_DISTRIBUTE_INFO.equals(str)) {
                try {
                    progressDialog.show();
                } catch (Throwable unused) {
                }
            }
            if (initState == 1 && !APPluginChecker.isPluginExists(activity)) {
                initState = -1;
            }
            if (initState == -1) {
                if (isNeedLocalUpdate) {
                    releaseSDK(activity);
                }
                preLoadPlugin(activity, str2, null);
            }
            if (initState == 0) {
                new Thread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.8
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ String val$fromMethod;
                    final /* synthetic */ ProgressDialog val$progressDialog;
                    final /* synthetic */ APMidasBaseRequest val$request;
                    final /* synthetic */ long val$startTime;
                    final /* synthetic */ String val$toMethod;

                    public AnonymousClass8(ProgressDialog progressDialog2, long jCurrentTimeMillis2, Activity activity2, APMidasBaseRequest aPMidasBaseRequest2, String str3, String str22) {
                        progressDialog = progressDialog2;
                        j = jCurrentTimeMillis2;
                        activity = activity2;
                        aPMidasBaseRequest = aPMidasBaseRequest2;
                        str = str3;
                        str = str22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (APMidasPayHelper.loadingObject) {
                                APMidasPayHelper.loadingObject.wait();
                            }
                        } catch (InterruptedException e16) {
                            APLog.w(APMidasPayHelper.TAG, e16.toString());
                        }
                        try {
                            if (progressDialog.isShowing()) {
                                progressDialog.dismiss();
                            }
                        } catch (Throwable unused2) {
                        }
                        APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_LAUNCHPAY_WAIT_INIT, j);
                        APMidasPayHelper.this.toMidasPay(activity, aPMidasBaseRequest, str, str);
                    }
                }).start();
                return 0;
            }
            return toMidasPay(activity2, aPMidasBaseRequest2, str3, str22);
        }
    }

    public int toMidasPay(Activity activity, APMidasBaseRequest aPMidasBaseRequest, String str, String str2) {
        synchronized (initObject) {
            if (initState == 2) {
                APLog.i(TAG, "toMidasPay plugin init error");
                pluginInitErrCallBack(activity);
                initState = -1;
                return -1;
            }
            requestObject = aPMidasBaseRequest;
            staticActivityContext = activity.getApplicationContext();
            isNewProcess = isNewProcess(activity);
            try {
                this.screenType = activity.getResources().getConfiguration().orientation;
            } catch (Exception unused) {
            }
            try {
                activity.runOnUiThread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.9
                    final /* synthetic */ Activity val$activity;
                    final /* synthetic */ APMidasBaseRequest val$request;
                    final /* synthetic */ String val$toMethod;

                    public AnonymousClass9(APMidasBaseRequest aPMidasBaseRequest2, String str3, Activity activity2) {
                        aPMidasBaseRequest = aPMidasBaseRequest2;
                        str = str3;
                        activity = activity2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Intent intent = new Intent();
                        intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, APMidasPayAPI.getMidasPluginVersion());
                        intent.putExtra("env", APMidasPayHelper.env);
                        intent.putExtra("screenType", APMidasPayHelper.this.screenType);
                        intent.putExtra("logEnable", APMidasPayHelper.logEnable);
                        intent.putExtra("req", aPMidasBaseRequest);
                        intent.putExtra("reqType", APMidasPayHelper.netCallBack_ReqType);
                        intent.putExtra(b.METHOD, str);
                        if (APMidasPayHelper.isNewProcess) {
                            APCallBackResultReceiver unused2 = APMidasPayHelper.remotRecevier = new APCallBackResultReceiver(new Handler());
                            APMidasPayHelper.remotRecevier.setReceiver(APMidasPayHelper.this);
                            intent.putExtra("remoteReceiver", APMidasPayHelper.remotRecevier);
                        }
                        intent.putExtra("launchInterfaceName", APPluginDataInterface.singleton().getLaunchInterface());
                        try {
                            APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
                            if (processData != null) {
                                intent.putExtra("launchPayGUID", processData.getGuid());
                                intent.putExtra("launchPayTime", processData.getPayInterfaceTime());
                                intent.putExtra("launchPayDataid", APDataId.getDataId());
                                intent.putExtra("launchIntervalTime", processData.getIntervalTime());
                            }
                        } catch (Exception unused22) {
                        }
                        APMidasPayHelper.this.openPlugin(activity, intent, str);
                    }
                });
                return 0;
            } catch (Exception unused2) {
                return 0;
            }
        }
    }

    private void waitingPluginReady(Context context, ResultReceiver resultReceiver) {
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(context, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        if (isNewProcess) {
            APPluginDataStorage.storeData(context, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        APLog.i(TAG, "ToMidas initState = " + initState);
        synchronized (initObject) {
            ProgressDialog progressDialog = new ProgressDialog(context);
            progressDialog.setIndeterminate(false);
            progressDialog.setProgressStyle(0);
            progressDialog.setTitle("\u6e29\u99a8\u63d0\u793a");
            progressDialog.setMessage("\u817e\u8baf\u652f\u4ed8\u670d\u52a1\u521d\u59cb\u5316\u4e2d");
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zIsNeedUpdateFromLocal = APPluginInstallerAndUpdater.isNeedUpdateFromLocal(context);
            isNeedLocalUpdate = zIsNeedUpdateFromLocal;
            if (zIsNeedUpdateFromLocal) {
                synchronized (initObject) {
                    initState = -1;
                }
            }
            int i16 = initState;
            if ((i16 == -1 || i16 == 0) && !MED_DISTRIBUTE_NET.equals("launchFunction") && !MED_DISTRIBUTE_INFO.equals("launchFunction")) {
                try {
                    progressDialog.show();
                } catch (Throwable unused) {
                }
            }
            if (initState == -1) {
                if (isNeedLocalUpdate) {
                    release(context);
                }
                preLoadPlugin(context, "launchFunction", null);
            }
            if (initState == 0) {
                new Thread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.6
                    final /* synthetic */ ResultReceiver val$followupAction;
                    final /* synthetic */ ProgressDialog val$progressDialog;
                    final /* synthetic */ long val$startTime;

                    public AnonymousClass6(ProgressDialog progressDialog2, long jCurrentTimeMillis2, ResultReceiver resultReceiver2) {
                        progressDialog = progressDialog2;
                        j = jCurrentTimeMillis2;
                        resultReceiver = resultReceiver2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (APMidasPayHelper.loadingObject) {
                                APMidasPayHelper.loadingObject.wait();
                            }
                        } catch (InterruptedException e16) {
                            APLog.w(APMidasPayHelper.TAG, e16.toString());
                        }
                        try {
                            if (progressDialog.isShowing()) {
                                progressDialog.dismiss();
                            }
                        } catch (Throwable unused2) {
                        }
                        APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_LAUNCHPAY_WAIT_INIT, j);
                        resultReceiver.send(0, new Bundle());
                    }
                }).start();
            } else {
                resultReceiver2.send(0, new Bundle());
            }
        }
    }

    public Object call(Activity activity, String str, Object[] objArr) {
        return callWithContext(activity, str, objArr);
    }

    public Object callWithContext(Context context, String str, Object[] objArr) {
        try {
            return APPluginInterfaceManager.initPluginInterface(context, MIDAS_PLUGIN_NAME, PKG_DISTRIBUTE, MED_DISTRIBUTE_CALL, new Object[]{str, objArr});
        } catch (Exception e16) {
            APLog.i(TAG, "callWithContext error:" + e16.toString());
            return null;
        }
    }

    public int directWxPay(Activity activity, APMidasDirectRequest aPMidasDirectRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        APLog.d(TAG, "\u76f4\u63a5\u62c9\u8d77\u5fae\u4fe1\u652f\u4ed8, caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        midasCallBack = iAPMidasPayCallBack;
        if (isNewProcess) {
            APPluginDataStorage.storeData(activity, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        return toMidas(activity, aPMidasDirectRequest, MED_DISTRIBUTE_DIRECT_PAY, "directWxPay");
    }

    public int getInfo(Activity activity, String str, APMidasBaseRequest aPMidasBaseRequest, IAPMidasNetCallBack iAPMidasNetCallBack) {
        netCallBack = iAPMidasNetCallBack;
        netCallBack_ReqType = str;
        return toMidas(activity, aPMidasBaseRequest, MED_DISTRIBUTE_INFO, "getInfo");
    }

    public int h5Pay(Activity activity, WebView webView, com.tencent.smtt.sdk.WebView webView2, String str, String str2) {
        webview = webView;
        x5Webview = webView2;
        APLog.i(TAG, "h5Pay webview:" + webview + " x5Webview:" + x5Webview + " msg:" + str2);
        APPluginReportManager aPPluginReportManager = APPluginReportManager.getInstance();
        StringBuilder sb6 = new StringBuilder("msg:");
        sb6.append(str2);
        aPPluginReportManager.reportImmediatelyOneRecord(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, APPluginReportManager.MIDASPLUGIN_H5_PAY_HOOK, sb6.toString());
        if (TextUtils.isEmpty(str2) || !str2.startsWith("midas_js_bridge_")) {
            return -2;
        }
        return toH5Midas(activity, webView, str, str2, MED_DISTRIBUTE_H5PAY, "h5Pay");
    }

    public void launchWXMiniProgram(Context context, Bundle bundle, ResultReceiver resultReceiver) {
        call(context, MED_DISTRIBUTE_WX_MINIPROGRAM, new Class[]{Context.class, Bundle.class, ResultReceiver.class}, new Object[]{context, bundle, resultReceiver});
    }

    public void launchWXMiniProgram_OnResponse(Context context, int i16, Bundle bundle) {
        call(context, MED_DISTRIBUTE_WX_MINIPROGRAM_ONRESPONSE, new Class[]{Integer.TYPE, Bundle.class}, new Object[]{Integer.valueOf(i16), bundle});
    }

    public int launchWeChat(Activity activity, JSONObject jSONObject, IAPMidasPayCallBack iAPMidasPayCallBack) {
        APLog.d(TAG, "Calling into pay, caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        midasCallBack = iAPMidasPayCallBack;
        if (isNewProcess) {
            APPluginDataStorage.storeData(activity, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        APMidasGameRequest aPMidasGameRequest = new APMidasGameRequest();
        try {
            aPMidasGameRequest.reserv = "H5PayParams=" + URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
        } catch (Exception unused) {
        }
        return toMidas(activity, aPMidasGameRequest, MED_DISTRIBUTE_WECHATPAY, "launchWeChat");
    }

    public void launchWeb(Activity activity, APMidasBaseRequest aPMidasBaseRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        Intent intent = new Intent();
        intent.setClass(activity, APWebJSBridgeActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(activity, arrayList.toArray(), "com/tencent/midas/control/APMidasPayHelper", "launchWeb", "(Landroid/app/Activity;Lcom/tencent/midas/api/request/APMidasBaseRequest;Lcom/tencent/midas/api/IAPMidasPayCallBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        a.f(activity, "com/tencent/midas/control/APMidasPayHelper", "launchWeb", "(Landroid/app/Activity;Lcom/tencent/midas/api/request/APMidasBaseRequest;Lcom/tencent/midas/api/IAPMidasPayCallBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public int net(Activity activity, APMidasNetRequest aPMidasNetRequest, IAPMidasNetCallBack iAPMidasNetCallBack) {
        netCallBack = iAPMidasNetCallBack;
        netCallBack_ReqType = aPMidasNetRequest.reqType;
        return toMidas(activity, aPMidasNetRequest, MED_DISTRIBUTE_NET, "net");
    }

    @Override // com.tencent.midas.control.APCallBackResultReceiver.Receiver
    public void onReceiveResult(int i16, Bundle bundle) {
        APLog.i(TAG, "remotRecevier payHelper resultCode:" + i16);
        if (i16 == 0) {
            progressRemoteInfo(bundle);
        }
    }

    public int pay(Activity activity, APMidasBaseRequest aPMidasBaseRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        APLog.d(TAG, "Calling into pay, caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        midasCallBack = iAPMidasPayCallBack;
        if (isNewProcess) {
            APPluginDataStorage.storeData(activity, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        return toMidas(activity, aPMidasBaseRequest, MED_DISTRIBUTE_PAY, "pay");
    }

    public int payScoreContract(Activity activity, APMidasBaseRequest aPMidasBaseRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        APLog.d(TAG, "payScoreContract, caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        midasCallBack = iAPMidasPayCallBack;
        if (isNewProcess) {
            APPluginDataStorage.storeData(activity, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        return toMidas(activity, aPMidasBaseRequest, MED_DISTRIBUTE_PYA_SCORE_CONTRACT, "payScoreContract");
    }

    public void progressRemoteInfo(Bundle bundle) {
        APPurchase aPPurchase;
        String string = bundle.getString("type");
        APLog.i(TAG, "progressRemoteInfo type:" + string);
        if (!"callback".equals(string)) {
            if ("h5callback".equals(string)) {
                midasH5CallBack(bundle.getString("callbackinfo"));
                return;
            } else {
                if ("needlogin".equals(string)) {
                    midasLoginExpire();
                    return;
                }
                return;
            }
        }
        APMidasResponse aPMidasResponse = new APMidasResponse();
        aPMidasResponse.resultCode = bundle.getInt("resultCode", -1);
        aPMidasResponse.resultInerCode = bundle.getInt("resultInerCode");
        aPMidasResponse.realSaveNum = bundle.getInt("realSaveNum");
        aPMidasResponse.payChannel = bundle.getInt("payChannel");
        aPMidasResponse.payState = bundle.getInt("payState");
        aPMidasResponse.provideState = bundle.getInt("provideState");
        aPMidasResponse.resultMsg = bundle.getString("resultMsg");
        aPMidasResponse.extendInfo = bundle.getString("extendInfo");
        aPMidasResponse.payReserve1 = bundle.getString("payReserve1");
        aPMidasResponse.payReserve2 = bundle.getString("payReserve2");
        aPMidasResponse.payReserve3 = bundle.getString("payReserve3");
        try {
            aPPurchase = new APPurchase(bundle.getString("purchaseJson"), bundle.getString("purchaseSign"));
        } catch (JSONException e16) {
            aPPurchase = new APPurchase();
            APLog.w("progressRemoteInfo", "purchase creat fail1 " + e16.toString());
        } catch (Exception e17) {
            aPPurchase = new APPurchase();
            APLog.w("progressRemoteInfo", "purchase creat fail2 " + e17.toString());
        }
        aPMidasResponse.mAPPurchase = aPPurchase;
        midasCallBack(aPMidasResponse);
    }

    public void sendMidas(Context context, Bundle bundle, ResultReceiver resultReceiver) {
        waitingPluginReady(context, new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: com.tencent.midas.control.APMidasPayHelper.5
            final /* synthetic */ Bundle val$bundle;
            final /* synthetic */ Context val$context;
            final /* synthetic */ ResultReceiver val$resultReceiver;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(Handler handler, Context context2, Bundle bundle2, ResultReceiver resultReceiver2) {
                super(handler);
                context = context2;
                bundle = bundle2;
                resultReceiver = resultReceiver2;
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle2) {
                if (i16 == 0) {
                    try {
                        APMidasPayHelper aPMidasPayHelper = APMidasPayHelper.this;
                        Context context2 = context;
                        aPMidasPayHelper.retobj = APPluginInterfaceManager.initPluginInterface(context2, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_RECEIVE, new Object[]{context2, bundle, resultReceiver}, new Class[]{Context.class, Bundle.class, ResultReceiver.class});
                        return;
                    } catch (Exception e16) {
                        APLog.e(APMidasPayHelper.TAG, "sendMidas() e = " + e16.toString());
                        return;
                    }
                }
                if (resultReceiver != null) {
                    String string = bundle.getString("__midas_ability_baseReq__postBack");
                    Bundle bundle22 = new Bundle();
                    bundle22.putString("midas_callback_ability_postBack", string);
                    bundle22.putInt("midas_callback_ability_code", -1999);
                    bundle22.putString("midas_callback_ability_msg", "MidasPlugin load failure");
                    bundle22.putBundle("midas_callback_ability_data", bundle2);
                    resultReceiver.send(-1, bundle22);
                }
            }
        });
    }

    public void setScreenType(int i16) {
    }

    public int signPay(Activity activity, APMidasBaseRequest aPMidasBaseRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        APLog.d(TAG, "Calling into pay, caller = " + Thread.currentThread().getStackTrace()[3].toString());
        if ("test".equals(env) && initCount < 1) {
            Toast.makeText(activity, "\u817e\u8baf\u652f\u4ed8\u5c1a\u672a\u521d\u59cb\u5316\uff0c\u8bf7\u5148\u8c03\u7528\u521d\u59cb\u5316\u63a5\u53e3!", 1).show();
        }
        midasCallBack = iAPMidasPayCallBack;
        if (isNewProcess) {
            APPluginDataStorage.storeData(activity, APPluginDataInterface.SHARE_PREFERENCE_NAME, "launchpaycalling", "1");
        }
        return toMidas(activity, aPMidasBaseRequest, MED_DISTRIBUTE_SIGN_PAY, "signPay");
    }

    public void web(Activity activity, APMidasBaseRequest aPMidasBaseRequest, IAPMidasPayCallBack iAPMidasPayCallBack) {
        midasCallBack = iAPMidasPayCallBack;
        launchWeb(activity, aPMidasBaseRequest, iAPMidasPayCallBack);
    }

    public Object call(Activity activity, String str, Object[] objArr, Class<?>[] clsArr) {
        return callWithContext(activity, str, objArr, clsArr);
    }

    public static synchronized void init(Context context, APMidasBaseRequest aPMidasBaseRequest, ResultReceiver resultReceiver) {
        APLog.i(TAG, "init initCount:" + initCount);
        isNewProcess = isNewProcess(context);
        initRequest = aPMidasBaseRequest;
        if (initCount < 1 && !isInitSucc) {
            APPluginUtils.release();
            preLoadPlugin(context, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new IAPInitCallBack() { // from class: com.tencent.midas.control.APMidasPayHelper.1
                final /* synthetic */ ResultReceiver val$resultReceiver;

                public AnonymousClass1(ResultReceiver resultReceiver2) {
                    resultReceiver = resultReceiver2;
                }

                @Override // com.tencent.midas.control.IAPInitCallBack
                public void result(int i16, String str, String str2, Bundle bundle) {
                    APLog.i(APMidasPayHelper.TAG, "initcallback ret:" + i16 + " msg:" + str);
                    synchronized (APMidasPayHelper.dexloadObject) {
                        boolean unused = APMidasPayHelper.isInitSucc = true;
                        APMidasPayHelper.dexloadObject.notifyAll();
                        ResultReceiver resultReceiver2 = resultReceiver;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i16, bundle);
                        }
                    }
                    APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
                }
            });
        } else if (isInitSucc) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.2
                final /* synthetic */ Context val$context;
                final /* synthetic */ ResultReceiver val$resultReceiver;

                public AnonymousClass2(ResultReceiver resultReceiver2, Context context2) {
                    resultReceiver = resultReceiver2;
                    context = context2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    APLog.i(APMidasPayHelper.TAG, "initcallback isInitSucc direct call init function");
                    Intent intent = new Intent();
                    intent.putExtra(ProviderConstants.API_COLNAME_FEATURE_VERSION, "1.9.9k");
                    intent.putExtra("req", APMidasPayHelper.initRequest);
                    intent.putExtra("env", APMidasPayHelper.env);
                    intent.putExtra("logEnable", APMidasPayHelper.logEnable);
                    intent.putExtra("launchInterfaceName", Thread.currentThread().getName());
                    ResultReceiver resultReceiver2 = resultReceiver;
                    if (resultReceiver2 != null) {
                        intent.putExtra("receiver", resultReceiver2);
                    }
                    try {
                        Context context2 = context;
                        APPluginInterfaceManager.initPluginInterface(context2, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_INIT, new Object[]{context2, intent});
                    } catch (Exception e16) {
                        APLog.i(APMidasPayHelper.TAG, "initcallback isInitSucc direct call init function e:" + e16.toString());
                    }
                }
            });
        }
        APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        initCount++;
    }

    public Object call(Context context, String str, Class<?>[] clsArr, Object[] objArr) {
        return callWithContext(context, str, objArr, clsArr);
    }

    public Object callWithContext(Context context, String str, Object[] objArr, Class<?>[] clsArr) {
        synchronized (initObject) {
            APLog.i("callWithContext ", "initState:" + initState);
            if (initState == 0) {
                new Thread(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.7
                    final /* synthetic */ Context val$context;
                    final /* synthetic */ String val$methodName;
                    final /* synthetic */ Object[] val$params;
                    final /* synthetic */ Class[] val$paramsType;

                    /* renamed from: com.tencent.midas.control.APMidasPayHelper$7$1 */
                    public class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                APMidasPayHelper.this.retobj = APPluginInterfaceManager.initPluginInterface2(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_CALL2, new Object[]{str, objArr, clsArr});
                            } catch (Exception e16) {
                                APLog.e("callWithContext", "error1 " + e16.toString());
                            }
                        }
                    }

                    public AnonymousClass7(Context context2, String str2, Object[] objArr2, Class[] clsArr2) {
                        context = context2;
                        str = str2;
                        objArr = objArr2;
                        clsArr = clsArr2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            APLog.d("callWithContext ", "PLUGIN_INITING wait");
                            synchronized (APMidasPayHelper.dexloadObject) {
                                APMidasPayHelper.dexloadObject.wait();
                            }
                            APLog.d("callWithContext ", "PLUGIN_INITING go");
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.midas.control.APMidasPayHelper.7.1
                                public AnonymousClass1() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                        APMidasPayHelper.this.retobj = APPluginInterfaceManager.initPluginInterface2(context, APMidasPayHelper.MIDAS_PLUGIN_NAME, APMidasPayHelper.PKG_DISTRIBUTE, APMidasPayHelper.MED_DISTRIBUTE_CALL2, new Object[]{str, objArr, clsArr});
                                    } catch (Exception e16) {
                                        APLog.e("callWithContext", "error1 " + e16.toString());
                                    }
                                }
                            });
                        } catch (InterruptedException e16) {
                            APLog.e("callWithContext", "error2 " + e16.toString());
                        } catch (Exception e17) {
                            APLog.e("callWithContext", "error3 " + e17.toString());
                        } catch (Throwable th6) {
                            APLog.e("callWithContext", "error4 " + th6.toString());
                        }
                    }
                }).start();
            } else {
                try {
                    this.retobj = APPluginInterfaceManager.initPluginInterface2(context2, MIDAS_PLUGIN_NAME, PKG_DISTRIBUTE, MED_DISTRIBUTE_CALL2, new Object[]{str2, objArr2, clsArr2});
                } catch (Exception e16) {
                    APLog.e("callWithContext", "error3 " + e16.toString());
                }
            }
        }
        return this.retobj;
    }
}
