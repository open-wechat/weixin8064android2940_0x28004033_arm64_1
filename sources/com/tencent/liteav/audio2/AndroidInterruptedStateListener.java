package com.tencent.liteav.audio2;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.liteav.audio2.d;
import com.tencent.liteav.audio2.e;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.ThreadUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

@JNINamespace("liteav::audio")
/* loaded from: classes11.dex */
public class AndroidInterruptedStateListener implements d.a, e.b {
    private static final int RECORDING_CONFIGS_LIMIT = 10;
    public static final String TAG = "AndroidInterruptedStateListener";
    private static d mRecordingCallback = new d();
    private byte _hellAccFlag_;
    private final long mNativeRecordingConfigListener;
    private volatile boolean mNeedNotify = false;
    private Object mObject = new Object();
    private e mPhoneStateManager;

    public static class RecordingConfig {

        /* renamed from: a, reason: collision with root package name */
        int f27777a = 0;

        /* renamed from: b, reason: collision with root package name */
        boolean f27778b = false;

        public int getSessionId() {
            return this.f27777a;
        }

        public boolean isSilenced() {
            return this.f27778b;
        }
    }

    public AndroidInterruptedStateListener(long j16) {
        this.mNativeRecordingConfigListener = j16;
        Log.d(TAG, "new AndroidInterruptedStateListener" + hashCode(), new Object[0]);
    }

    public static void lambda$registerAudioRecordingCallback$0(AndroidInterruptedStateListener androidInterruptedStateListener) {
        if (androidInterruptedStateListener.mPhoneStateManager == null) {
            androidInterruptedStateListener.mPhoneStateManager = new e(androidInterruptedStateListener);
        }
        e eVar = androidInterruptedStateListener.mPhoneStateManager;
        if (e.b()) {
            try {
                TelephonyManager telephonyManager = eVar.f27787a;
                if (telephonyManager == null) {
                    Log.w("PhoneStateManager", "TelephonyManager is null, start listen phone state failed.", new Object[0]);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(32);
                arrayList.add(eVar);
                Collections.reverse(arrayList);
                ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/liteav/audio2/AndroidInterruptedStateListener", "lambda$registerAudioRecordingCallback$0", "(Lcom/tencent/liteav/audio2/AndroidInterruptedStateListener;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(telephonyManager, "com/tencent/liteav/audio2/AndroidInterruptedStateListener", "lambda$registerAudioRecordingCallback$0", "(Lcom/tencent/liteav/audio2/AndroidInterruptedStateListener;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                return;
            } catch (Throwable th6) {
                Log.e("PhoneStateManager", "start listen phone state failed, " + th6.getMessage(), new Object[0]);
                return;
            }
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 31) {
            if (i16 < 26 || e.f27786c == null) {
                return;
            }
            Log.i("PhoneStateManager", "register audio playback callback.", new Object[0]);
            e.f27786c.f27784a = eVar;
            return;
        }
        try {
            if (eVar.f27789d == null) {
                eVar.f27789d = Class.forName("android.media.AudioManager$OnModeChangedListener");
            }
            if (eVar.f27790e == null) {
                eVar.f27790e = Proxy.newProxyInstance(eVar.f27789d.getClassLoader(), new Class[]{eVar.f27789d}, new e.a(eVar));
            }
            AudioManager.class.getMethod("addOnModeChangedListener", Executor.class, eVar.f27789d).invoke(eVar.f27788b, g.a(eVar), eVar.f27790e);
        } catch (Throwable th7) {
            Log.e("PhoneStateManager", "add mode changed listener failed, " + th7.getMessage(), new Object[0]);
        }
    }

    public static void lambda$unregisterAudioRecordingCallback$1(AndroidInterruptedStateListener androidInterruptedStateListener) {
        e eVar = androidInterruptedStateListener.mPhoneStateManager;
        if (eVar != null) {
            if (!e.b()) {
                if (Build.VERSION.SDK_INT < 31) {
                    e.c();
                    return;
                }
                try {
                    Class<?> cls = eVar.f27789d;
                    if (cls == null || eVar.f27790e == null) {
                        return;
                    }
                    AudioManager.class.getMethod("removeOnModeChangedListener", cls).invoke(eVar.f27788b, eVar.f27790e);
                    return;
                } catch (Throwable th6) {
                    Log.e("PhoneStateManager", "remove mode changed listener failed, " + th6.getMessage(), new Object[0]);
                    return;
                }
            }
            try {
                TelephonyManager telephonyManager = eVar.f27787a;
                if (telephonyManager != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    arrayList.add(eVar);
                    Collections.reverse(arrayList);
                    ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/liteav/audio2/AndroidInterruptedStateListener", "lambda$unregisterAudioRecordingCallback$1", "(Lcom/tencent/liteav/audio2/AndroidInterruptedStateListener;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                    telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.f(telephonyManager, "com/tencent/liteav/audio2/AndroidInterruptedStateListener", "lambda$unregisterAudioRecordingCallback$1", "(Lcom/tencent/liteav/audio2/AndroidInterruptedStateListener;)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                }
                eVar.f27791f = 0;
            } catch (Throwable th7) {
                Log.e("PhoneStateManager", "stop listen phone state failed, " + th7.getMessage(), new Object[0]);
            }
        }
    }

    private static native void nativeNotifyAudioRecordingConfigChangedFromJava(long j16, RecordingConfig[] recordingConfigArr);

    private static native void nativeNotifyInterruptedByPhoneCallFromJava(long j16);

    private static native void nativeNotifyResumedByPhoneCallFromJava(long j16);

    @Override // com.tencent.liteav.audio2.d.a
    public void OnRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
        if (list == null) {
            return;
        }
        int iMin = Math.min(list.size(), 10);
        RecordingConfig[] recordingConfigArr = new RecordingConfig[iMin];
        for (int i16 = 0; i16 < iMin; i16++) {
            recordingConfigArr[i16] = new RecordingConfig();
            AudioRecordingConfiguration audioRecordingConfiguration = list.get(i16);
            recordingConfigArr[i16].f27777a = audioRecordingConfiguration.getClientAudioSessionId();
            if (LiteavSystemInfo.getSystemOSVersionInt() < 29) {
                recordingConfigArr[i16].f27778b = false;
            } else if (Build.VERSION.SDK_INT >= 29) {
                recordingConfigArr[i16].f27778b = audioRecordingConfiguration.isClientSilenced();
            }
        }
        synchronized (this.mObject) {
            if (this.mNeedNotify) {
                nativeNotifyAudioRecordingConfigChangedFromJava(this.mNativeRecordingConfigListener, recordingConfigArr);
            }
        }
    }

    @Override // com.tencent.liteav.audio2.e.b
    public void onInterruptedByPhoneCall() {
        synchronized (this.mObject) {
            if (this.mNeedNotify) {
                nativeNotifyInterruptedByPhoneCallFromJava(this.mNativeRecordingConfigListener);
            }
        }
    }

    @Override // com.tencent.liteav.audio2.e.b
    public void onResumedByPhoneCall() {
        synchronized (this.mObject) {
            if (this.mNeedNotify) {
                nativeNotifyResumedByPhoneCallFromJava(this.mNativeRecordingConfigListener);
            }
        }
    }

    public void registerAudioRecordingCallback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 24) {
            return;
        }
        d dVar = mRecordingCallback;
        if (dVar != null) {
            dVar.f27785a = this;
        }
        ThreadUtils.getUiThreadHandler().post(a.a(this));
        this.mNeedNotify = true;
    }

    public void unregisterAudioRecordingCallback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 24 && mRecordingCallback != null) {
            synchronized (this.mObject) {
                this.mNeedNotify = false;
                mRecordingCallback.f27785a = null;
                ThreadUtils.getUiThreadHandler().post(b.a(this));
            }
        }
    }
}
