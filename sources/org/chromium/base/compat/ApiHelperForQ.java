package org.chromium.base.compat;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.hardware.biometrics.BiometricManager;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.Uri;
import android.os.FileUtils;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.view.MotionEvent;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.base.Callback;
import org.chromium.base.task.AsyncTask;

/* loaded from: classes11.dex */
public final class ApiHelperForQ {

    /* renamed from: org.chromium.base.compat.ApiHelperForQ$1 */
    public class AnonymousClass1 extends TelephonyManager.CellInfoCallback {
        public AnonymousClass1() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            callback.lambda$bind$0(list);
        }
    }

    private ApiHelperForQ() {
    }

    public static boolean bindIsolatedService(Context context, Intent intent, int i16, String str, Executor executor, ServiceConnection serviceConnection) {
        return context.bindIsolatedService(intent, i16, str, executor, serviceConnection);
    }

    public static int canAuthenticate(BiometricManager biometricManager) {
        return biometricManager.canAuthenticate();
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) {
        return FileUtils.copy(inputStream, outputStream);
    }

    public static BiometricManager getBiometricManagerSystemService(Context context) {
        return (BiometricManager) context.getSystemService(BiometricManager.class);
    }

    public static int getClassification(MotionEvent motionEvent) {
        return motionEvent.getClassification();
    }

    public static int getCurrentThermalStatus(PowerManager powerManager) {
        return powerManager.getCurrentThermalStatus();
    }

    public static Set<String> getExternalVolumeNames(Context context) {
        return MediaStore.getExternalVolumeNames(context);
    }

    public static TransportInfo getTransportInfo(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.getTransportInfo();
    }

    public static void requestCellInfoUpdate(TelephonyManager telephonyManager, Callback<List<CellInfo>> callback) {
        telephonyManager.requestCellInfoUpdate(AsyncTask.THREAD_POOL_EXECUTOR, new TelephonyManager.CellInfoCallback() { // from class: org.chromium.base.compat.ApiHelperForQ.1
            public AnonymousClass1() {
            }

            @Override // android.telephony.TelephonyManager.CellInfoCallback
            public void onCellInfo(List<CellInfo> list) {
                callback.lambda$bind$0(list);
            }
        });
    }

    public static Uri setIncludePending(Uri uri) {
        return MediaStore.setIncludePending(uri);
    }

    public static void startForeground(Service service, int i16, Notification notification, int i17) {
        service.startForeground(i16, notification, i17);
    }

    public static void updateServiceGroup(Context context, ServiceConnection serviceConnection, int i16, int i17) {
        context.updateServiceGroup(serviceConnection, i16, i17);
    }
}
