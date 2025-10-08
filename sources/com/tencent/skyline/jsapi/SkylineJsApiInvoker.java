package com.tencent.skyline.jsapi;

import com.tencent.skyline.jsapi.SkylineJsApiExecutor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u001cB\u000f\u0012\u0006\u0010\u0019\u001a\u00028\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0010\u001a\u00028\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00170\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0015\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker;", "Lcom/tencent/skyline/jsapi/SkylineJsApiExecutor;", "EXECUTOR", "", "", "jsapiName", "Lorg/json/JSONObject;", "data", "", "callbackId", "Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker$SkylineJsApiCallback;", "callback", "Loh5/f0;", "invoke", TPReportKeys.PlayerStep.PLAYER_REASON, "onCallback", "mSkylineJsApiExecutor", "Lcom/tencent/skyline/jsapi/SkylineJsApiExecutor;", "", "Lcom/tencent/skyline/jsapi/BaseJsApiForSkyline;", "mJsApiMap", "Ljava/util/Map;", "", "Ljava/lang/ref/WeakReference;", "mJsApiCallbackMap", "executor", "<init>", "(Lcom/tencent/skyline/jsapi/SkylineJsApiExecutor;)V", "SkylineJsApiCallback", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SkylineJsApiInvoker<EXECUTOR extends SkylineJsApiExecutor> {
    private Map<Integer, WeakReference<SkylineJsApiCallback>> mJsApiCallbackMap;
    private Map<String, ? extends BaseJsApiForSkyline<EXECUTOR>> mJsApiMap;
    private final EXECUTOR mSkylineJsApiExecutor;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&\u00a8\u0006\n\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/skyline/jsapi/SkylineJsApiInvoker$SkylineJsApiCallback;", "", "", "callbackId", "", TPReportKeys.PlayerStep.PLAYER_REASON, "Lorg/json/JSONObject;", "data", "Loh5/f0;", "callback", "skyline_release"}, k = 1, mv = {1, 9, 0})
    public interface SkylineJsApiCallback {
        void callback(int i16, String str, JSONObject jSONObject);
    }

    public SkylineJsApiInvoker(EXECUTOR executor) {
        o.g(executor, "executor");
        this.mSkylineJsApiExecutor = executor;
        this.mJsApiCallbackMap = new HashMap();
        JsApiPoolForSkyline jsApiPoolForSkyline = JsApiPoolForSkyline.INSTANCE;
        jsApiPoolForSkyline.init();
        Map<String, BaseJsApiForSkyline<?>> jsApiMap = jsApiPoolForSkyline.getJsApiMap();
        o.e(jsApiMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.tencent.skyline.jsapi.BaseJsApiForSkyline<EXECUTOR of com.tencent.skyline.jsapi.SkylineJsApiInvoker>>");
        this.mJsApiMap = jsApiMap;
        executor.attach(this);
    }

    public final void invoke(String jsapiName, JSONObject data, int i16, SkylineJsApiCallback callback) {
        o.g(jsapiName, "jsapiName");
        o.g(data, "data");
        o.g(callback, "callback");
        if (this.mJsApiMap.containsKey(jsapiName)) {
            BaseJsApiForSkyline<EXECUTOR> baseJsApiForSkyline = this.mJsApiMap.get(jsapiName);
            if (baseJsApiForSkyline != null) {
                baseJsApiForSkyline.invoke(this.mSkylineJsApiExecutor, data, i16);
            }
            this.mJsApiCallbackMap.put(Integer.valueOf(i16), new WeakReference<>(callback));
        }
    }

    public final void onCallback(int i16, String reason, JSONObject jSONObject) {
        SkylineJsApiCallback skylineJsApiCallback;
        o.g(reason, "reason");
        WeakReference<SkylineJsApiCallback> weakReference = this.mJsApiCallbackMap.get(Integer.valueOf(i16));
        if (weakReference == null || (skylineJsApiCallback = weakReference.get()) == null) {
            return;
        }
        skylineJsApiCallback.callback(i16, reason, jSONObject);
    }
}
