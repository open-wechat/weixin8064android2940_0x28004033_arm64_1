package ah5;

import android.content.ContentResolver;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class b implements MethodChannel.MethodCallHandler {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f3574e = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public final PackageManager f3575d;

    public b(ContentResolver contentResolver, PackageManager packageManager) {
        this.f3575d = packageManager;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String[] strArr;
        if (!methodCall.method.equals("getAndroidDeviceInfo")) {
            result.notImplemented();
            return;
        }
        HashMap map = new HashMap();
        map.put("board", Build.BOARD);
        map.put("bootloader", Build.BOOTLOADER);
        String str = Build.BRAND;
        map.put("brand", str);
        String str2 = Build.DEVICE;
        map.put(TPReportKeys.Common.COMMON_DEVICE_NAME, str2);
        map.put("display", Build.DISPLAY);
        String str3 = Build.FINGERPRINT;
        map.put(FingerprintManagerProxy.FINGERPRINT_SERVICE, str3);
        String str4 = Build.HARDWARE;
        map.put("hardware", str4);
        map.put("host", Build.HOST);
        map.put(d4.COL_ID, Build.ID);
        String str5 = Build.MANUFACTURER;
        map.put("manufacturer", str5);
        String str6 = Build.MODEL;
        map.put("model", str6);
        String str7 = Build.PRODUCT;
        map.put("product", str7);
        map.put("supported32BitAbis", Arrays.asList(Build.SUPPORTED_32_BIT_ABIS));
        map.put("supported64BitAbis", Arrays.asList(Build.SUPPORTED_64_BIT_ABIS));
        map.put("supportedAbis", Arrays.asList(Build.SUPPORTED_ABIS));
        map.put("tags", Build.TAGS);
        map.put("type", Build.TYPE);
        map.put("isPhysicalDevice", Boolean.valueOf(!((str.startsWith("generic") && str2.startsWith("generic")) || str3.startsWith("generic") || str3.startsWith(Platform.UNKNOWN) || str4.contains("goldfish") || str4.contains("ranchu") || str6.contains("google_sdk") || str6.contains("Emulator") || str6.contains("Android SDK built for x86") || str5.contains("Genymotion") || str7.contains("sdk_google") || str7.contains("google_sdk") || str7.contains("sdk") || str7.contains("sdk_x86") || str7.contains("vbox86p") || str7.contains("emulator") || str7.contains("simulator"))));
        map.put("androidId", "");
        FeatureInfo[] systemAvailableFeatures = this.f3575d.getSystemAvailableFeatures();
        if (systemAvailableFeatures == null) {
            strArr = f3574e;
        } else {
            String[] strArr2 = new String[systemAvailableFeatures.length];
            for (int i16 = 0; i16 < systemAvailableFeatures.length; i16++) {
                strArr2[i16] = systemAvailableFeatures[i16].name;
            }
            strArr = strArr2;
        }
        map.put("systemFeatures", Arrays.asList(strArr));
        HashMap map2 = new HashMap();
        int i17 = Build.VERSION.SDK_INT;
        map2.put("baseOS", Build.VERSION.BASE_OS);
        map2.put("previewSdkInt", Integer.valueOf(Build.VERSION.PREVIEW_SDK_INT));
        map2.put("securityPatch", Build.VERSION.SECURITY_PATCH);
        map2.put("codename", Build.VERSION.CODENAME);
        map2.put("incremental", Build.VERSION.INCREMENTAL);
        map2.put("release", Build.VERSION.RELEASE);
        map2.put("sdkInt", Integer.valueOf(i17));
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, map2);
        result.success(map);
    }
}
