package com.tencent.mm.hardcoder;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.cso.CsoLoader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class HardCoderJNI {
    public static final int APP_SCENE_COMMUNICATE = 6;
    public static final int APP_SCENE_DATA_LOADING_AND_PROCESS = 4;
    public static final int APP_SCENE_MULTI_MEDIA_PROCESS = 5;
    public static final int APP_SCENE_STARTUP = 1;
    public static final int APP_SCENE_SYSTEM_DEVICE = 7;
    public static final int APP_SCENE_UNDEFINE = 0;
    public static final int APP_SCENE_WINDOW_SCROLL = 3;
    public static final int APP_SCENE_WINDOW_SWITCH = 2;
    public static final int CALLBACK_TYPE_BASE = 0;
    public static final int CALLBACK_TYPE_DATA = 2;
    public static final int CALLBACK_TYPE_STATUS = 1;
    public static final int CLIENT_CONNECT = -20000;
    public static final int CLIENT_DISCONNECT = -20001;
    public static final String CLIENT_SOCK = ".hardcoder.client.sock";
    public static final int CPU_LEVEL_0 = 0;
    public static final int CPU_LEVEL_1 = 1;
    public static final int CPU_LEVEL_2 = 2;
    public static final int CPU_LEVEL_3 = 3;
    public static final int ERROR_CODE_CHECKENV_FAIL = -2;
    public static final int ERROR_CODE_DISCONNECT = -6;
    public static final int ERROR_CODE_FAILED = -1;
    public static final int ERROR_CODE_HCPERFMANAGER_NULL = -5;
    public static final int ERROR_CODE_NOT_ENABLE = -3;
    public static final int ERROR_CODE_NOT_FOREGROUND = -4;
    public static final int ERROR_CODE_SUCCESS = 0;
    public static final int ERR_CLIENT_ALREADY_INIT = -20002;
    public static final int ERR_UNAUTHORIZED = -10001;
    public static final int FUNC_BASE = 1000;
    public static final int FUNC_CANCEL_CPU_CORE_FOR_THREAD = 1005;
    public static final int FUNC_CANCEL_CPU_HIGH_FREQ = 1003;
    public static final int FUNC_CANCEL_GPU_HIGH_FREQ = 1017;
    public static final int FUNC_CANCEL_HIGH_IO_FREQ = 1007;
    public static final int FUNC_CANCEL_UNIFY_CPU_IO_THREAD_CORE = 1014;
    public static final int FUNC_CHECK_PERMISSION = 1001;
    public static final int FUNC_CONFIGURE = 1018;
    public static final int FUNC_CPU_CORE_FOR_THREAD = 1004;
    public static final int FUNC_CPU_HIGH_FREQ = 1002;
    public static final int FUNC_GPU_HIGH_FREQ = 1016;
    public static final int FUNC_HIGH_IO_FREQ = 1006;
    public static final int FUNC_LOCAL = 0;
    public static final int FUNC_REG_ANR_CALLBACK = 1010;
    public static final int FUNC_REG_PRELOAD_BOOT_RESOURCE = 1011;
    public static final int FUNC_REG_SYSTEM_EVENT_CALLBACK = 1015;
    public static final int FUNC_RESET_SCREEN_RESOLUTION = 1009;
    public static final int FUNC_SET_SCREEN_RESOLUTION = 1008;
    public static final int FUNC_TERMINATE_APP = 1012;
    public static final int FUNC_UNIFY_CPU_IO_THREAD_CORE = 1013;
    public static final int GPU_LEVEL_0 = 0;
    public static final int GPU_LEVEL_1 = 1;
    public static final int IO_LEVEL_0 = 0;
    public static final int IO_LEVEL_1 = 1;
    public static final int IO_LEVEL_2 = 2;
    public static final int IO_LEVEL_3 = 3;
    public static final String LIB_NAME = "hardcoder";
    public static final int RET_CPU_HIGH_FREQ = 8;
    public static final int RET_CPU_HIGH_FREQ_LEVEL_1 = 9;
    public static final int RET_CPU_HIGH_FREQ_LEVEL_2 = 10;
    public static final int RET_CPU_HIGH_FREQ_LEVEL_3 = 11;
    public static final int RET_GPU_HIGH_FREQ = 32;
    public static final int RET_HIGH_IO_FREQ = 16;
    public static final int RET_HIGH_IO_FREQ_LEVEL_1 = 17;
    public static final int RET_HIGH_IO_FREQ_LEVEL_2 = 18;
    public static final int RET_HIGH_IO_FREQ_LEVEL_3 = 19;
    public static final int RET_LEVEL_1 = 1;
    public static final int RET_LEVEL_2 = 2;
    public static final int RET_LEVEL_3 = 3;
    public static final int RET_OK = 0;
    public static final String SERVER_PROP_KEY = "persist.sys.hardcoder.name";
    private static final String TAG = "Hardcoder.HardCoderJNI";
    private static AnrCallback anrCallback = null;
    private static boolean checkEnv = false;
    private static boolean connect = false;
    private static i connectStatusCallback = null;
    private static boolean hcDebug = false;
    private static boolean hcEnable = true;
    private static f hcPerfManager = null;
    private static Method sGetStringPropsMethod = null;
    private static volatile Class<?> sSystemPropertiesClazz = null;
    public static l sceneReportCallback = null;
    public static int tickRate = 100;
    private byte _hellAccFlag_;
    private static byte[] lock = new byte[0];
    private static HashMap<Long, j> funcRetCallback = new HashMap<>();
    private static HashMap<Long, k> requestStatusCallback = new HashMap<>();

    public interface AnrCallback {
        void onANR(byte[] bArr);
    }

    /* loaded from: classes13.dex */
    public interface HCPerfManagerThread {
        Thread newThread(Runnable runnable, String str, int i16);
    }

    /* loaded from: classes13.dex */
    public interface NativeLibraryLoader {
        void loadLibrary(String str);
    }

    private HardCoderJNI() {
    }

    public static native long cancelCpuCoreForThread(int[] iArr, int i16, long j16);

    public static native long cancelCpuHighFreq(int i16, long j16);

    public static native long cancelGpuHighFreq(int i16, long j16);

    public static native long cancelHighIOFreq(int i16, long j16);

    public static native long cancelUnifyCpuIOThreadCoreGpu(boolean z16, boolean z17, boolean z18, boolean z19, int[] iArr, int i16, long j16);

    public static native long checkPermission(String[] strArr, String[] strArr2, int i16, int i17, int i18, long j16);

    public static long checkPermission(String[] strArr, String[] strArr2, j jVar) {
        if (!connect) {
            n.b(TAG, "startPerformance error disconnect");
            return -6L;
        }
        long jCheckPermission = checkPermission(strArr, strArr2, Process.myPid(), Process.myUid(), Process.myTid(), SystemClock.elapsedRealtimeNanos());
        funcRetCallback.put(Long.valueOf(jCheckPermission), jVar);
        return jCheckPermission;
    }

    public static native long configure(byte[] bArr, int i16, long j16);

    public static native long getParameters(byte[] bArr, int i16, long j16);

    private static native int getTickRate();

    private static native int initHardCoder(String str, int i16, String str2);

    public static int initHardCoder(String str, int i16, String str2, HCPerfManagerThread hCPerfManagerThread, i iVar) {
        if (!isHcEnable()) {
            n.b(TAG, String.format("initHardCoder client not enable Hardcoder, hcEnable:%b, checkEnv:%b", Boolean.valueOf(isHcEnable()), Boolean.valueOf(isCheckEnv())));
            return -3;
        }
        checkEnv = (str == null || str.equals("")) ? false : true;
        synchronized (lock) {
            if (hcPerfManager == null) {
                if (hCPerfManagerThread == null) {
                    hCPerfManagerThread = new HCPerfManagerThread() { // from class: com.tencent.mm.hardcoder.HardCoderJNI.1
                        @Override // com.tencent.mm.hardcoder.HardCoderJNI.HCPerfManagerThread
                        public Thread newThread(Runnable runnable, String str3, int i17) {
                            return new Thread(runnable, str3);
                        }
                    };
                }
                hcPerfManager = new f(hCPerfManagerThread);
            }
        }
        tickRate = getTickRate();
        connectStatusCallback = iVar;
        return initHardCoder(str, i16, str2);
    }

    public static boolean isCheckEnv() {
        return checkEnv;
    }

    public static boolean isHcDebug() {
        return hcDebug;
    }

    public static boolean isHcEnable() {
        return hcEnable;
    }

    public static native int isRunning();

    public static void loadLibrary(NativeLibraryLoader nativeLibraryLoader) {
        if (nativeLibraryLoader != null) {
            nativeLibraryLoader.loadLibrary(LIB_NAME);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIB_NAME);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/hardcoder/HardCoderJNI", "loadLibrary", "(Lcom/tencent/mm/hardcoder/HardCoderJNI$NativeLibraryLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/hardcoder/HardCoderJNI", "loadLibrary", "(Lcom/tencent/mm/hardcoder/HardCoderJNI$NativeLibraryLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static void onData(int i16, long j16, long j17, int i17, int i18, int i19, byte[] bArr) {
        n.c(TAG, "onData callbackType:" + i16 + ", requestId:" + j16 + ", timestamp:" + j17 + ", retCode:" + i17 + ", funcId:" + i18 + ", dataType:" + i19);
        if (i16 != 1) {
            if (i16 != 2) {
                onRequestCallback(i16, j16, i17, i18, i19, bArr);
                return;
            }
            if (i18 != 1010) {
                onRequestCallback(i16, j16, i17, i18, i19, bArr);
                return;
            }
            AnrCallback anrCallback2 = anrCallback;
            if (anrCallback2 != null) {
                anrCallback2.onANR(bArr);
                return;
            }
            return;
        }
        if (i18 != 0) {
            onRequestCallback(i16, j16, i17, i18, i19, bArr);
            return;
        }
        switch (i17) {
            case ERR_CLIENT_ALREADY_INIT /* -20002 */:
                connect = true;
                n.c(TAG, "onData callback, already initHardcoder!");
                break;
            case CLIENT_DISCONNECT /* -20001 */:
                connect = false;
                i iVar = connectStatusCallback;
                if (iVar != null) {
                    iVar.onConnectStatus(false);
                    break;
                }
                break;
            case CLIENT_CONNECT /* -20000 */:
                connect = true;
                i iVar2 = connectStatusCallback;
                if (iVar2 != null) {
                    iVar2.onConnectStatus(true);
                    break;
                }
                break;
        }
    }

    public static void onRequestCallback(int i16, long j16, int i17, int i18, int i19, byte[] bArr) {
        HashMap<Long, k> map = requestStatusCallback;
        j jVarRemove = null;
        k kVarRemove = map != null ? map.remove(Long.valueOf(j16)) : null;
        HashMap<Long, j> map2 = funcRetCallback;
        if (map2 != null && (jVarRemove = map2.remove(Long.valueOf(j16))) != null) {
            jVarRemove.onFuncRet(i16, j16, i17, i18, i19, bArr);
        }
        if (kVarRemove == null && jVarRemove == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onRequestCallback, funcId:");
        sb6.append(i18);
        sb6.append(", requestId:");
        sb6.append(j16);
        sb6.append(", retCode:");
        sb6.append(i17);
        sb6.append(", requestStatus:");
        sb6.append(kVarRemove == null ? "null" : kVarRemove.toString());
        sb6.append(", funcRetCallback:");
        sb6.append(jVarRemove == null ? "false" : "true");
        n.c(TAG, sb6.toString());
    }

    public static void putFuncRetHashMap(long j16, j jVar) {
        HashMap<Long, j> map = funcRetCallback;
        if (map != null) {
            map.put(Long.valueOf(j16), jVar);
        }
    }

    public static void putRequestStatusHashMap(long j16, k kVar) {
        HashMap<Long, k> map = requestStatusCallback;
        if (map != null) {
            map.put(Long.valueOf(j16), kVar);
        }
    }

    public static String readServerAddr() {
        String str;
        try {
            synchronized (lock) {
                if (sSystemPropertiesClazz == null) {
                    sSystemPropertiesClazz = Class.forName("android.os.SystemProperties");
                    Method declaredMethod = sSystemPropertiesClazz.getDeclaredMethod("get", String.class, String.class);
                    sGetStringPropsMethod = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                str = (String) sGetStringPropsMethod.invoke(null, SERVER_PROP_KEY, "");
                n.c(TAG, String.format("readServerAddr, serverprop[%s] result[%s]", SERVER_PROP_KEY, str));
            }
            return str;
        } catch (Throwable th6) {
            Object[] objArr = new Object[0];
            m mVar = n.f64278a;
            if (mVar == null) {
                return "";
            }
            mVar.printErrStackTrace(TAG, th6, "readServerAddr", objArr);
            return "";
        }
    }

    public static native long registerANRCallback(int i16, long j16);

    public static long registerANRCallback(AnrCallback anrCallback2) {
        anrCallback = anrCallback2;
        return registerANRCallback(Process.myTid(), SystemClock.elapsedRealtime());
    }

    public static native long registerBootPreloadResource(String[] strArr, int i16, long j16);

    public static native long registerSystemEventCallback(int i16, long j16);

    public static native long requestCpuCoreForThread(int i16, long j16, int[] iArr, int i17, int i18, long j17);

    public static native long requestCpuHighFreq(int i16, long j16, int i17, int i18, int i19, long j17);

    public static native long requestGpuHighFreq(int i16, long j16, int i17, int i18, int i19, long j17);

    public static native long requestHighIOFreq(int i16, long j16, int i17, int i18, int i19, long j17);

    public static native long requestScreenResolution(int i16, String str, int i17, long j16);

    public static native long requestUnifyCpuIOThreadCoreGpu(int i16, long j16, int i17, int i18, int i19, int[] iArr, int i26, int i27, long j17);

    public static native long resetScreenResolution(int i16, long j16);

    public static void setCheckEnv(boolean z16) {
        checkEnv = z16;
    }

    private static native void setDebug(boolean z16);

    private static native void setHCEnable(boolean z16);

    public static void setHcDebug(boolean z16) {
        hcDebug = z16;
        if (checkEnv) {
            setDebug(z16);
        }
    }

    public static void setHcEnable(boolean z16) {
        hcEnable = z16;
        if (checkEnv) {
            setHCEnable(z16);
        }
    }

    public static native void setRetryConnectInterval(int i16);

    public static void setSceneReportCallback(l lVar) {
        sceneReportCallback = lVar;
    }

    public static int startPerformance(int i16, int i17, int i18, int i19, int i26, int i27, long j16, int i28, String str) {
        return startPerformance(i16, i17, i18, 0, new int[]{i19}, i26, i27, j16, i28, str);
    }

    public static native int startTraceCpuLoad(int i16, int i17);

    public static int stopPerformance(int i16) {
        f fVar = hcPerfManager;
        if (fVar == null) {
            n.b(TAG, "stopPerformance error HCPerfManager is null, please initHardCoder first!");
            return -5;
        }
        if (!connect) {
            n.b(TAG, "stopPerformance error disconnect");
            return -6;
        }
        fVar.getClass();
        e eVar = new e();
        eVar.f64259a = System.currentTimeMillis();
        eVar.f64260b = i16;
        boolean zOffer = i16 != 0 ? fVar.f64263c.offer(eVar) : false;
        n.a("Hardcoder.HCPerfManager", String.format("stop ret:%b, hashcode:%x", Boolean.valueOf(zOffer), Integer.valueOf(i16)));
        n.c(TAG, String.format("stopPerformance:%d, ret:%b", Integer.valueOf(i16), Boolean.valueOf(zOffer)));
        return zOffer ? 0 : -1;
    }

    public static native int stopTraceCpuLoad(int i16);

    public static native long terminateApp(int i16, long j16);

    public boolean isConnect() {
        return connect;
    }

    public static int startPerformance(int i16, int i17, int i18, int i19, int[] iArr, int i26, int i27, long j16, int i28, String str) {
        f fVar = hcPerfManager;
        if (fVar == null) {
            n.b(TAG, "startPerformance error HCPerfManager is null, please initHardCoder first!");
            return -5;
        }
        if (!connect) {
            n.b(TAG, "startPerformance error disconnect");
            return -6;
        }
        fVar.getClass();
        int iHashCode = 0;
        if ((i16 >= 0 && i17 >= 0 && i19 >= 0 && i18 >= 0 && iArr != null && iArr.length > 0 && i26 > 0) && (i17 != 0 || i18 != 0 || i19 != 0 || iArr.length != 1 || iArr[0] != 0)) {
            d dVar = new d();
            dVar.f64239b = i16;
            dVar.f64241d = i17;
            dVar.f64243f = i18;
            dVar.f64244g = (int[]) iArr.clone();
            dVar.f64242e = i19;
            dVar.f64240c = i26;
            dVar.f64245h = i27;
            dVar.f64246i = j16;
            dVar.f64250m = i28;
            long jCurrentTimeMillis = System.currentTimeMillis();
            dVar.f64248k = jCurrentTimeMillis;
            long j17 = jCurrentTimeMillis + i16;
            dVar.f64247j = j17;
            dVar.f64249l = i26 + j17;
            dVar.f64251n = str;
            dVar.f64254q = j17;
            boolean zOffer = fVar.f64263c.offer(dVar);
            n.a("Hardcoder.HCPerfManager", String.format("start ret:%b ,task:%s", Boolean.valueOf(zOffer), dVar.c(dVar.f64248k)));
            if (zOffer) {
                iHashCode = dVar.hashCode();
            }
        } else {
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Integer.valueOf(i17);
            objArr[2] = Integer.valueOf(i18);
            objArr[3] = Integer.valueOf(i19);
            objArr[4] = Integer.valueOf(iArr == null ? 0 : iArr.length);
            objArr[5] = Integer.valueOf(i26);
            n.b("Hardcoder.HCPerfManager", String.format("start error params, ignore this task! delay:%d, [cpu:%d, io:%d, gpu:%d], bindTids:%d, timeout:%d", objArr));
        }
        n.c(TAG, String.format("hcPerfManager startPerformance:%d, scene:%d", Integer.valueOf(iHashCode), Integer.valueOf(i27)));
        return iHashCode;
    }
}
