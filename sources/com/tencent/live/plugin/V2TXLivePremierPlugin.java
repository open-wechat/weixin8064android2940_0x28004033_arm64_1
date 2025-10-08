package com.tencent.live.plugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.live.TXLivePluginDef;
import com.tencent.live.utils.Logger;
import com.tencent.live.utils.MethodUtils;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import oa.b;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class V2TXLivePremierPlugin implements MethodChannel.MethodCallHandler {
    private static final String TAG = "V2TXLivePremierPlugin";
    private MethodChannel mChannel;
    private Context mContext;
    private Handler mHandler;
    private BinaryMessenger mMessenger;

    /* loaded from: classes9.dex */
    public static class UIHandler extends Handler {
        WeakReference<V2TXLivePremierPlugin> pluginReference;

        public UIHandler(V2TXLivePremierPlugin v2TXLivePremierPlugin) {
            super(Looper.getMainLooper());
            this.pluginReference = new WeakReference<>(v2TXLivePremierPlugin);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    }

    public class V2TXLivePremierObserverImpl extends V2TXLivePremier.V2TXLivePremierObserver {

        /* renamed from: com.tencent.live.plugin.V2TXLivePremierPlugin$V2TXLivePremierObserverImpl$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Map val$map;
            final /* synthetic */ TXLivePluginDef.V2TXLivePremierObserverType val$type;

            public AnonymousClass1(TXLivePluginDef.V2TXLivePremierObserverType v2TXLivePremierObserverType, Map map) {
                v2TXLivePremierObserverType = v2TXLivePremierObserverType;
                map = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap();
                map.put("type", v2TXLivePremierObserverType.getName());
                Map map2 = map;
                if (map2 != null) {
                    map.put("params", map2);
                }
                if (V2TXLivePremierPlugin.this.mChannel != null) {
                    V2TXLivePremierPlugin.this.mChannel.invokeMethod("onPremierListener", map);
                }
            }
        }

        public V2TXLivePremierObserverImpl() {
        }

        public void invokeListener(TXLivePluginDef.V2TXLivePremierObserverType v2TXLivePremierObserverType, Map map) {
            V2TXLivePremierPlugin.this.mHandler.post(new Runnable() { // from class: com.tencent.live.plugin.V2TXLivePremierPlugin.V2TXLivePremierObserverImpl.1
                final /* synthetic */ Map val$map;
                final /* synthetic */ TXLivePluginDef.V2TXLivePremierObserverType val$type;

                public AnonymousClass1(TXLivePluginDef.V2TXLivePremierObserverType v2TXLivePremierObserverType2, Map map2) {
                    v2TXLivePremierObserverType = v2TXLivePremierObserverType2;
                    map = map2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    HashMap map2 = new HashMap();
                    map2.put("type", v2TXLivePremierObserverType.getName());
                    Map map22 = map;
                    if (map22 != null) {
                        map2.put("params", map22);
                    }
                    if (V2TXLivePremierPlugin.this.mChannel != null) {
                        V2TXLivePremierPlugin.this.mChannel.invokeMethod("onPremierListener", map2);
                    }
                }
            });
        }

        @Override // com.tencent.live2.V2TXLivePremier.V2TXLivePremierObserver
        public void onLicenceLoaded(int i16, String str) throws JSONException {
            Logger.premierPrint(2, "V2TXLivePremierPlugin, onLicenceLoaded result:" + i16 + ",reason:" + str);
            HashMap map = new HashMap();
            map.put("result", Integer.valueOf(i16));
            map.put(TPReportKeys.PlayerStep.PLAYER_REASON, str);
            invokeListener(TXLivePluginDef.V2TXLivePremierObserverType.getByName("onLicenceLoaded"), map);
        }

        @Override // com.tencent.live2.V2TXLivePremier.V2TXLivePremierObserver
        public void onLog(int i16, String str) {
            HashMap map = new HashMap();
            map.put(b.LEVEL, Integer.valueOf(i16));
            map.put("log", str);
            invokeListener(TXLivePluginDef.V2TXLivePremierObserverType.getByName("onLog"), map);
        }
    }

    public V2TXLivePremierPlugin(BinaryMessenger binaryMessenger, Context context) {
        this.mMessenger = binaryMessenger;
        this.mContext = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "live_cloud_premier");
        this.mChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.mHandler = new UIHandler(this);
    }

    public static void setSocks5Proxy(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) MethodUtils.getMethodParams(methodCall, result, "host");
        int iIntValue = ((Integer) MethodUtils.getMethodParams(methodCall, result, "port")).intValue();
        String str2 = (String) MethodUtils.getMethodParams(methodCall, result, d4.COL_USERNAME);
        String str3 = (String) MethodUtils.getMethodParams(methodCall, result, "password");
        Map map = (Map) MethodUtils.getMethodParams(methodCall, result, "config");
        V2TXLiveDef.V2TXLiveSocks5ProxyConfig v2TXLiveSocks5ProxyConfig = new V2TXLiveDef.V2TXLiveSocks5ProxyConfig();
        if (map != null && map.containsKey("supportHttps")) {
            v2TXLiveSocks5ProxyConfig.supportHttps = ((Boolean) map.get("supportHttps")).booleanValue();
        }
        if (map != null && map.containsKey("supportTcp")) {
            v2TXLiveSocks5ProxyConfig.supportTcp = ((Boolean) map.get("supportTcp")).booleanValue();
        }
        if (map != null && map.containsKey("supportUdp")) {
            v2TXLiveSocks5ProxyConfig.supportUdp = ((Boolean) map.get("supportUdp")).booleanValue();
        }
        V2TXLivePremier.setSocks5Proxy(str, iIntValue, str2, str3, v2TXLiveSocks5ProxyConfig);
        result.success(0);
    }

    public static void setUserId(MethodCall methodCall, MethodChannel.Result result) {
        V2TXLivePremier.setUserId((String) MethodUtils.getMethodParams(methodCall, result, "userId"));
        result.success(0);
    }

    public void getSDKVersionStr(MethodCall methodCall, MethodChannel.Result result) {
        result.success(V2TXLivePremier.getSDKVersionStr());
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Logger.premierPrint(2, "V2TXLivePremierPlugin, onMethodCall -> method:" + methodCall.method + ", arguments:" + methodCall.arguments);
        try {
            V2TXLivePremierPlugin.class.getDeclaredMethod(methodCall.method, MethodCall.class, MethodChannel.Result.class).invoke(this, methodCall, result);
        } catch (Exception e16) {
            Logger.premierPrint(4, "V2TXLivePremierPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e16);
        }
    }

    public void setEnvironment(MethodCall methodCall, MethodChannel.Result result) {
        V2TXLivePremier.setEnvironment((String) MethodUtils.getMethodParams(methodCall, result, "env"));
        result.success(0);
    }

    public void setLicence(MethodCall methodCall, MethodChannel.Result result) {
        V2TXLivePremier.setLicence(this.mContext, (String) MethodUtils.getMethodParams(methodCall, result, "url"), (String) MethodUtils.getMethodParams(methodCall, result, "key"));
        V2TXLivePremier.setObserver(new V2TXLivePremierObserverImpl());
        result.success(0);
    }

    public void setLogConfig(MethodCall methodCall, MethodChannel.Result result) {
        V2TXLiveDef.V2TXLiveLogConfig v2TXLiveLogConfig = new V2TXLiveDef.V2TXLiveLogConfig();
        Map map = (Map) MethodUtils.getMethodParams(methodCall, result, "config");
        if (map != null && map.containsKey("logLevel")) {
            v2TXLiveLogConfig.logLevel = ((Integer) map.get("logLevel")).intValue();
        }
        if (map != null && map.containsKey("enableObserver")) {
            v2TXLiveLogConfig.enableObserver = ((Boolean) map.get("enableObserver")).booleanValue();
        }
        if (map != null && map.containsKey("enableConsole")) {
            v2TXLiveLogConfig.enableConsole = ((Boolean) map.get("enableConsole")).booleanValue();
        }
        if (map != null && map.containsKey("enableLogFile")) {
            v2TXLiveLogConfig.enableLogFile = ((Boolean) map.get("enableLogFile")).booleanValue();
        }
        if (map != null && map.containsKey("logPath")) {
            v2TXLiveLogConfig.logPath = (String) map.get("logPath");
        }
        V2TXLivePremier.setLogConfig(v2TXLiveLogConfig);
        result.success(0);
    }
}
