package gc;

import android.app.Activity;
import android.content.Context;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetCheckAndGetLiteAppPathMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetCreateStoreMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetCreateStoreWithPkgPathMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetDestroyMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetDispatchStoreMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishEventToTopPageMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToAllMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetPublishGlobalEventToTopPageMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetReleaseStoreMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetShowViewMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetStoreIsAliveMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetSubscribeStoreMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetUnsubscribeStoreMessage;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class b0 implements FlutterPlugin, ActivityAware, WxaLiteAppWidgetHostPluginApi {

    /* renamed from: d, reason: collision with root package name */
    public Activity f237178d;

    /* renamed from: e, reason: collision with root package name */
    public Object f237179e;

    /* renamed from: f, reason: collision with root package name */
    public FlutterEngine f237180f;

    /* renamed from: g, reason: collision with root package name */
    public Context f237181g;

    /* renamed from: h, reason: collision with root package name */
    public BinaryMessenger f237182h;

    /* renamed from: i, reason: collision with root package name */
    public PluginRegistry f237183i;

    /* renamed from: m, reason: collision with root package name */
    public WxaLiteAppWidgetFlutterPluginApi f237184m;

    /* renamed from: n, reason: collision with root package name */
    public final kotlinx.coroutines.z f237185n = new kotlinx.coroutines.a0(null);

    /* renamed from: o, reason: collision with root package name */
    public final Map f237186o = new LinkedHashMap();

    /* renamed from: p, reason: collision with root package name */
    public Long f237187p;

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void checkAndGetLiteAppPath(WxaLiteAppWidgetCheckAndGetLiteAppPathMessage msg, di5.l callback) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(callback, "callback");
        LiteAppCenter.checkAndGetLiteAppPath(msg.getAppId(), msg.getCheckUpdate(), msg.getSyncCheckUpdate(), new z(callback));
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void createStore(WxaLiteAppWidgetCreateStoreMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        String appId = msg.getAppId();
        long aliveSeconds = msg.getAliveSeconds();
        LiteAppCenter.createStoreForLiteAppWidget(appId, (int) aliveSeconds, msg.getWaitDownload(), (int) msg.getDownloadTimeout());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void createStoreWithPkgPath(WxaLiteAppWidgetCreateStoreWithPkgPathMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.createStoreWithPkgPathForLiteAppWidget(msg.getAppId(), (int) msg.getAliveSeconds(), msg.getPkgPath());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void destroyLiteAppView(WxaLiteAppWidgetDestroyMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        long appUuid = msg.getAppUuid();
        Map map = this.f237186o;
        int i16 = (int) appUuid;
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = (WxaLiteAppWidgetAdapter) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        if (wxaLiteAppWidgetAdapter != null) {
            wxaLiteAppWidgetAdapter.a();
        }
        map.remove(Integer.valueOf(i16));
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public long dispatchStore(WxaLiteAppWidgetDispatchStoreMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return LiteAppCenter.dispatchStoreForLiteAppWidget(msg.getAppId(), msg.getActionName(), msg.getParams());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void genLiteAppUuid(com.tencent.pigeon.liteapp.WxaLiteAppWidgetGenLiteAppUuidMessage r5, di5.l r6) {
        /*
            r4 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = r5.getAppId()
            java.lang.String r1 = r5.getPage()
            java.lang.String r5 = r5.getPath()
            com.tencent.mm.plugin.lite.LiteAppCenter$PageInfo r5 = com.tencent.mm.plugin.lite.LiteAppCenter.queryPreloadAppInfo(r0, r1, r5)
            if (r5 == 0) goto L25
            long r0 = r5.appUuid
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L25
            goto L29
        L25:
            long r0 = com.tencent.mm.plugin.lite.LiteAppCenter.genAppUuid()
        L29:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r5)
            kotlin.Result r5 = kotlin.Result.m310boximpl(r5)
            r6.invoke(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gc.b0.genLiteAppUuid(com.tencent.pigeon.liteapp.WxaLiteAppWidgetGenLiteAppUuidMessage, di5.l):void");
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public long getLiteAppEngineId() {
        if (this.f237187p == null) {
            this.f237187p = Long.valueOf(y.f237230a);
            y.f237230a++;
        }
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "WxaLiteAppWidgetPlugin hash: " + hashCode() + ", getLiteAppEngineId: " + this.f237187p, new Object[0]);
        Long l16 = this.f237187p;
        kotlin.jvm.internal.o.d(l16);
        return l16.longValue();
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void init() {
        LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
        if (iWxaLiteAppCallback != null) {
            iWxaLiteAppCallback.onLiteAppWidgetPrepared();
        }
        qf5.n.i().j(this.f237180f);
        qf5.n nVarI = qf5.n.i();
        int iHashCode = hashCode();
        FlutterEngine flutterEngine = this.f237180f;
        if (flutterEngine != null) {
            nVarI.f336586g.put(iHashCode, flutterEngine);
        } else {
            nVarI.getClass();
            tf5.c.e("WxaRouter.WxaRouter", "engine is null.", new Object[0]);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) throws Throwable {
        kotlin.jvm.internal.o.g(binding, "binding");
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onAttachedToActivity " + binding.getActivity() + ' ' + binding.getLifecycle(), new Object[0]);
        this.f237178d = binding.getActivity();
        this.f237179e = binding.getLifecycle();
        ((kotlinx.coroutines.a0) this.f237185n).T(f0.f319900a);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onAttachedToEngine " + flutterPluginBinding.getApplicationContext(), new Object[0]);
        WxaLiteAppWidgetHostPluginApi.Companion companion = WxaLiteAppWidgetHostPluginApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        companion.setUp(binaryMessenger, this);
        this.f237180f = flutterPluginBinding.getFlutterEngine();
        this.f237181g = flutterPluginBinding.getApplicationContext();
        this.f237182h = flutterPluginBinding.getBinaryMessenger();
        this.f237183i = flutterPluginBinding.getFlutterEngine().getPlugins();
        BinaryMessenger binaryMessenger2 = this.f237182h;
        kotlin.jvm.internal.o.d(binaryMessenger2);
        this.f237184m = new WxaLiteAppWidgetFlutterPluginApi(binaryMessenger2);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onDetachedFromActivity", new Object[0]);
        this.f237178d = null;
        this.f237179e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onDetachedFromActivityForConfigChanges", new Object[0]);
        this.f237178d = null;
        this.f237179e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onDetachedFromEngine", new Object[0]);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f237186o;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((WxaLiteAppWidgetAdapter) ((Map.Entry) it.next()).getValue()).a();
        }
        linkedHashMap.clear();
        qf5.n nVarI = qf5.n.i();
        nVarI.f336586g.remove(hashCode());
        WxaLiteAppWidgetHostPluginApi.Companion companion = WxaLiteAppWidgetHostPluginApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        companion.setUp(binaryMessenger, null);
        this.f237181g = null;
        this.f237182h = null;
        this.f237180f = null;
        this.f237187p = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "onReattachedToActivityForConfigChanges " + binding.getActivity() + ' ' + binding.getLifecycle(), new Object[0]);
        this.f237178d = binding.getActivity();
        this.f237179e = binding.getLifecycle();
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void publishEventToTopPage(WxaLiteAppWidgetPublishEventToTopPageMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        long appUuid = msg.getAppUuid();
        LiteAppCenter.publishEventToTopPageForLiteAppWidget((int) appUuid, (int) msg.getNodeId(), msg.getEventName(), msg.getData());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void publishGlobalEvent(WxaLiteAppWidgetPublishGlobalEventMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        long appUuid = msg.getAppUuid();
        LiteAppCenter.publishGlobalEventForLiteAppWidget((int) appUuid, (int) msg.getPageId(), msg.getEventName(), msg.getData());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void publishGlobalEventToAll(WxaLiteAppWidgetPublishGlobalEventToAllMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.publishGlobalEventToAllForLiteAppWidget(msg.getEventName(), msg.getData());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void publishGlobalEventToAllByAppId(WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.publishGlobalEventToAllByAppIdForLiteAppWidget(msg.getAppId(), msg.getEventName(), msg.getData());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void publishGlobalEventToTopPage(WxaLiteAppWidgetPublishGlobalEventToTopPageMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.publishGlobalEventToTopPageForLiteAppWidget((int) msg.getAppUuid(), msg.getEventName(), msg.getData());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void releaseStore(WxaLiteAppWidgetReleaseStoreMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.releaseStoreForLiteAppWidget(msg.getAppId());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void showLiteAppView(WxaLiteAppWidgetShowViewMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        x0 x0VarA = y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
        rc.c.c("LiteApp.WxaLiteAppWidgetPlugin", "showLiteAppView appId: " + msg.getAppId() + " appUuid: " + msg.getAppUuid(), new Object[0]);
        String appId = msg.getAppId();
        String page = msg.getPage();
        String query = msg.getQuery();
        String path = msg.getPath();
        String signatureKey = msg.getSignatureKey();
        msg.isTransparent();
        kotlinx.coroutines.l.d(x0VarA, null, null, new a0(this, msg.getAppUuid(), appId, page, query, path, signatureKey, LiteAppCenter.liteAppWidgetGetStartReport(appId), null), 3, null);
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public boolean storeIsAlive(WxaLiteAppWidgetStoreIsAliveMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return LiteAppCenter.storeIsAliveForLiteAppWidget(msg.getAppId());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void subscribeStore(WxaLiteAppWidgetSubscribeStoreMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.subscribeStoreForLiteAppWidget(msg.getAppId(), msg.getPointers());
    }

    @Override // com.tencent.pigeon.liteapp.WxaLiteAppWidgetHostPluginApi
    public void unsubscribeStore(WxaLiteAppWidgetUnsubscribeStoreMessage msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiteAppCenter.unsubscribeStoreForLiteAppWidget(msg.getAppId(), msg.getPointers());
    }
}
