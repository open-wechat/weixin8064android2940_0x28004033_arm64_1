package dz0;

import android.app.Activity;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.pigeon.mm_foundation.MMLocationGeoMode;
import com.tencent.pigeon.mm_foundation.MMLocationNativeApi;
import com.tencent.pigeon.mm_foundation.MMUserLocationInfo;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes11.dex */
public final class ja implements FlutterPlugin, MMLocationNativeApi, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f217237d;

    @Override // com.tencent.pigeon.mm_foundation.MMLocationNativeApi
    public MMUserLocationInfo convertWGS84LocationToGCJ02(MMUserLocationInfo locationInfo) {
        kotlin.jvm.internal.o.g(locationInfo, "locationInfo");
        o20.g gVar = (o20.g) bv4.n0.c(o20.g.class);
        double latitude = locationInfo.getLatitude();
        double longitude = locationInfo.getLongitude();
        ((n20.e) gVar).getClass();
        double[] dArr = new double[2];
        TencentLocationUtils.wgs84ToGcj02(new double[]{latitude, longitude}, dArr);
        return new MMUserLocationInfo(dArr[1], dArr[0], locationInfo.getHorizontalAccuracy(), locationInfo.getVerticalAccuracy());
    }

    @Override // com.tencent.pigeon.mm_foundation.MMLocationNativeApi
    public void getUserCurrentLocation(long j16, MMLocationGeoMode locationGeoMode, di5.l callback) {
        kotlin.jvm.internal.o.g(locationGeoMode, "locationGeoMode");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((q40.g0) ((r40.c0) bv4.n0.c(r40.c0.class))).da(this.f217237d, j16, locationGeoMode, callback);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f217237d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MMLocationNativeApi.Companion companion = MMLocationNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MMLocationNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f217237d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f217237d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MMLocationNativeApi.Companion companion = MMLocationNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MMLocationNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f217237d = binding.getActivity();
    }
}
