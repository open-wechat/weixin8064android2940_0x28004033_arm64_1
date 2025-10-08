package wq2;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class f implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f394299d;

    /* renamed from: e, reason: collision with root package name */
    public Context f394300e;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        m2.j("MicroMsg.Flutter.FlutterLvCppHandler", "onAttachedToEngine FlutterLvCppHandler CHANNEL%s", "com.tencent.mm.mmflutter.lvcppmethod");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.tencent.mm.mmflutter.lvcppmethod");
        this.f394299d = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.f394300e = flutterPluginBinding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f394299d.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        if (!methodCall.method.equals("getDisplayParams")) {
            result.notImplemented();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            DisplayMetrics displayMetrics = this.f394300e.getResources().getDisplayMetrics();
            Point pointH = oj.h(this.f394300e);
            jSONObject.put("screenWidth", pointH.x);
            jSONObject.put("screenHeight", pointH.y);
            jSONObject.put("densityDpi", displayMetrics.densityDpi);
            jSONObject.put(Constants.PARAM_DENSITY, displayMetrics.density);
        } catch (JSONException e16) {
            m2.n("MicroMsg.Flutter.FlutterLvCppHandler", e16, "", new Object[0]);
        }
        result.success(jSONObject.toString());
    }
}
