package nr2;

import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class r0 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: e, reason: collision with root package name */
    public MethodChannel f313501e;

    /* renamed from: f, reason: collision with root package name */
    public FlutterPlugin.FlutterPluginBinding f313502f;

    /* renamed from: h, reason: collision with root package name */
    public q0 f313504h;

    /* renamed from: g, reason: collision with root package name */
    public final Map f313503g = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final z f313500d = new z(this);

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        m2.j("MicroMsg.FlutterVideoPlayerPlugin", "onAttachedToEngine", null);
        this.f313502f = flutterPluginBinding;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.tencent.mm.flutter/liteappVideoPlayer");
        this.f313501e = methodChannel;
        methodChannel.setMethodCallHandler(this);
        a3.f181960a.registerReceiver(this.f313500d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        m2.j("MicroMsg.FlutterVideoPlayerPlugin", "onDetachedFromEngine", null);
        this.f313501e.setMethodCallHandler(null);
        HashMap map = (HashMap) this.f313503g;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((q0) it.next()).a();
        }
        map.clear();
        w wVar = y.f313530d;
        HashMap map2 = wVar.a().f313534c.f313455d;
        if (map2 != null) {
            map2.clear();
        }
        y yVarA = wVar.a();
        x xVar = new x(this);
        ph5.q qVar = yVarA.f313532a;
        qVar.removeIf(xVar);
        m2.j("MicroMsg.FlutterVideoPlayerMgr", "removeFlutterVideoPlayer plugin: " + this + " total size: " + qVar.d(), null);
        a3.f181960a.unregisterReceiver(this.f313500d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011e  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r18, io.flutter.plugin.common.MethodChannel.Result r19) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr2.r0.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
