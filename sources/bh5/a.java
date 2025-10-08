package bh5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import ph5.z;

/* loaded from: classes9.dex */
public final class a implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public Context f16174d;

    /* renamed from: e, reason: collision with root package name */
    public MethodChannel f16175e;

    public final String a(PackageManager packageManager) {
        String strB;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context = this.f16174d;
                o.d(context);
                SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                if (signingInfo.hasMultipleSigners()) {
                    Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                    o.f(apkContentsSigners, "getApkContentsSigners(...)");
                    byte[] byteArray = ((Signature) z.J(apkContentsSigners)).toByteArray();
                    o.f(byteArray, "toByteArray(...)");
                    strB = b(byteArray);
                } else {
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    o.f(signingCertificateHistory, "getSigningCertificateHistory(...)");
                    byte[] byteArray2 = ((Signature) z.J(signingCertificateHistory)).toByteArray();
                    o.f(byteArray2, "toByteArray(...)");
                    strB = b(byteArray2);
                }
            } else {
                Context context2 = this.f16174d;
                o.d(context2);
                Signature[] signatures = packageManager.getPackageInfo(context2.getPackageName(), 64).signatures;
                boolean z16 = true;
                if (signatures != null) {
                    if (!(signatures.length == 0)) {
                        z16 = false;
                    }
                }
                if (z16) {
                    return null;
                }
                o.f(signatures, "signatures");
                if (z.J(signatures) == null) {
                    return null;
                }
                o.d(signatures);
                byte[] byteArray3 = ((Signature) z.J(signatures)).toByteArray();
                o.f(byteArray3, "toByteArray(...)");
                strB = b(byteArray3);
            }
            return strB;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final String b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        o.d(bArrDigest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArrDigest.length * 2];
        int length = bArrDigest.length;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = bArrDigest[i16] & 255;
            int i18 = i16 * 2;
            cArr2[i18] = cArr[i17 >>> 4];
            cArr2[i18 + 1] = cArr[i17 & 15];
        }
        return new String(cArr2);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        this.f16174d = binding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "dev.fluttercommunity.plus/package_info");
        this.f16175e = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        this.f16174d = null;
        MethodChannel methodChannel = this.f16175e;
        o.d(methodChannel);
        methodChannel.setMethodCallHandler(null);
        this.f16175e = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) throws PackageManager.NameNotFoundException {
        o.g(call, "call");
        o.g(result, "result");
        try {
            if (!o.b(call.method, "getAll")) {
                result.notImplemented();
                return;
            }
            Context context = this.f16174d;
            o.d(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f16174d;
            o.d(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            String strA = a(packageManager);
            HashMap map = new HashMap();
            map.put("appName", packageInfo.applicationInfo.loadLabel(packageManager).toString());
            Context context3 = this.f16174d;
            o.d(context3);
            map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, context3.getPackageName());
            map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, packageInfo.versionName);
            map.put("buildNumber", String.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            if (strA != null) {
                map.put("buildSignature", strA);
            }
            result.success(map);
        } catch (PackageManager.NameNotFoundException e16) {
            result.error("Name not found", e16.getMessage(), null);
        }
    }
}
