package tn;

import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.util.ArrayMap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.concurrent.FutureTask;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static int f365961b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f365962c = false;

    /* renamed from: d, reason: collision with root package name */
    public static FutureTask f365963d = null;

    /* renamed from: e, reason: collision with root package name */
    public static int f365964e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static String f365965f;

    /* renamed from: a, reason: collision with root package name */
    public static final q f365960a = new q();

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayMap f365966g = new ArrayMap();

    /* renamed from: h, reason: collision with root package name */
    public static int f365967h = -1;

    /* renamed from: i, reason: collision with root package name */
    public static int f365968i = -1;

    public final void a() throws CameraAccessException {
        try {
            f365965f = null;
            Object systemService = a3.f181960a.getSystemService("camera");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cameraManager = (CameraManager) systemService;
            String[] cameraIdList = cameraManager.getCameraIdList();
            kotlin.jvm.internal.o.f(cameraIdList, "getCameraIdList(...)");
            for (String str : cameraIdList) {
                if (f365965f == null) {
                    f365965f = str + '-' + cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL) + '-' + cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING) + '+';
                } else {
                    f365965f += str + '-' + cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL) + '-' + cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING) + '+';
                }
            }
        } catch (AssertionError unused) {
            m2.e("MicroMsg.PluginCamera", "some device has some problem in LegecyCamera ", null);
        } catch (Exception unused2) {
            m2.e("MicroMsg.PluginCamera", "a camera access exception happend", null);
        }
    }

    public final void b() {
        try {
            Object systemService = a3.f181960a.getSystemService("camera");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            f365964e = ((CameraManager) systemService).getCameraIdList().length;
        } catch (AssertionError unused) {
            m2.e("MicroMsg.PluginCamera", "some device has some problem in LegecyCamera ", null);
        } catch (Exception unused2) {
            m2.e("MicroMsg.PluginCamera", "a camera access exception happend", null);
        }
    }

    public final Camera.CameraInfo c(int i16) {
        if (d() != 2) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i16, cameraInfo);
            return cameraInfo;
        }
        Integer numValueOf = Integer.valueOf(i16);
        ArrayMap arrayMap = f365966g;
        if (!arrayMap.containsKey(numValueOf)) {
            m2.j("MicroMsg.PluginCamera", "cameraInfoList is empty, miss Cache, to make CameraInfo Cache", null);
            Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
            int iN = r4.G().n("PluginCamera_CameraInfo_facing_" + i16, -1);
            int iN2 = r4.G().n("PluginCamera_CameraInfo_orientation_" + i16, -1);
            boolean z16 = false;
            boolean zI = r4.G().i("PluginCamera_CameraInfo_canDisableShutterSound_" + i16, false);
            m2.j("MicroMsg.PluginCamera", "getCameraInfoFromMMKVCacheById, id = " + i16 + ", facing = " + iN + ", orientation =" + iN2 + ", canDisableShutterSound = " + zI, null);
            if (iN == -1 || iN2 == -1) {
                m2.j("MicroMsg.PluginCamera", "getCameraInfoFromMMKVCacheById no MMKV cache", null);
            } else {
                cameraInfo2.facing = iN;
                cameraInfo2.orientation = iN2;
                cameraInfo2.canDisableShutterSound = zI;
                arrayMap.put(Integer.valueOf(i16), cameraInfo2);
                z16 = true;
            }
            if (!z16) {
                m2.j("MicroMsg.PluginCamera", "getCameraInfoFromMMKVCacheById failed, refresh CameraCache", null);
                e();
            }
        }
        Camera.CameraInfo cameraInfo3 = (Camera.CameraInfo) arrayMap.get(Integer.valueOf(i16));
        m2.j("MicroMsg.PluginCamera", "getCameraInfo cameraInfoList.size = " + arrayMap.size(), null);
        m2.j("MicroMsg.PluginCamera", "getCameraInfo id = " + i16 + ", ret = " + cameraInfo3, null);
        return cameraInfo3;
    }

    public final int d() {
        int i16 = f365961b;
        if (i16 == -1) {
            m2.j("MicroMsg.PluginCamera", "mCameraNumber == -1\uff0cslow initCameraNumbers, use MMKV cache", null);
            int i17 = r4.G().getInt("cameraNumberCache", -1);
            m2.j("MicroMsg.PluginCamera", "get cameraNumberCache from MMKV cameraNumberCache is " + i17, null);
            if (i17 != -1) {
                m2.j("MicroMsg.PluginCamera", "cameraNumberCache from MMKV successful, return cameraNumberCache : " + i17, null);
                if (!f365962c) {
                    int numberOfCameras = Camera.getNumberOfCameras();
                    f365961b = numberOfCameras;
                    return numberOfCameras;
                }
                if (i17 != 0) {
                    f365961b = i17;
                    return i17;
                }
                m2.j("MicroMsg.PluginCamera", "cameraNumberCache from MMKV is 0, error, getNumberOfCameras freshly ", null);
                int numberOfCameras2 = Camera.getNumberOfCameras();
                f365961b = numberOfCameras2;
                return numberOfCameras2;
            }
            m2.j("MicroMsg.PluginCamera", "cameraNumberCache from MMKV failed, just getNumberOfCameras freshly", null);
            f365961b = Camera.getNumberOfCameras();
            m2.j("MicroMsg.PluginCamera", "cameraNumberCache from MMKV failed, just getNumberOfCameras freshly DONE", null);
            r4.G().putInt("cameraNumberCache", f365961b);
            m2.j("MicroMsg.PluginCamera", "cameraNumberCache from MMKV failed, just getNumberOfCameras freshly save cache done", null);
        } else if (i16 == 0) {
            m2.j("MicroMsg.PluginCamera", "mCameraNumber == 0\uff0c happened error to get camera number and try again", null);
            f365961b = Camera.getNumberOfCameras();
            m2.j("MicroMsg.PluginCamera", "mCameraNumber == 0\uff0c happened error to get camera number and try again DONE", null);
            r4.G().putInt("cameraNumberCache", f365961b);
        }
        m2.j("MicroMsg.PluginCamera", "mCameraNumber is " + f365961b, null);
        return f365961b;
    }

    public final void e() {
        m2.j("MicroMsg.PluginCamera", "makeCameraInfoCache", null);
        synchronized (this) {
            try {
                m2.j("MicroMsg.PluginCamera", "before getCameraNumbers", null);
                int iD = f365960a.d();
                m2.j("MicroMsg.PluginCamera", "after getCameraNumbers", null);
                for (int i16 = 0; i16 < iD; i16++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i16, cameraInfo);
                    ArrayMap arrayMap = f365966g;
                    arrayMap.put(Integer.valueOf(i16), cameraInfo);
                    f365960a.f(i16, cameraInfo.facing, cameraInfo.orientation, cameraInfo.canDisableShutterSound);
                    boolean z16 = true;
                    if (f365967h == -1) {
                        Camera.CameraInfo cameraInfo2 = (Camera.CameraInfo) arrayMap.get(Integer.valueOf(i16));
                        if (cameraInfo2 != null && cameraInfo2.facing == 0) {
                            f365967h = i16;
                            r4.G().x("PluginCamera_BackCameraId", i16);
                        }
                    }
                    if (f365968i == -1) {
                        Camera.CameraInfo cameraInfo3 = (Camera.CameraInfo) arrayMap.get(Integer.valueOf(i16));
                        if (cameraInfo3 == null || cameraInfo3.facing != 1) {
                            z16 = false;
                        }
                        if (z16) {
                            f365968i = i16;
                            r4.G().x("PluginCamera_FrontCameraId", i16);
                        }
                    }
                    m2.j("MicroMsg.PluginCamera", "makeCameraInfoCache, id = " + i16 + ", facint = " + cameraInfo.facing, null);
                }
                m2.j("MicroMsg.PluginCamera", "makeCameraInfoCache mBackCameraId = " + f365967h + ", mFrontCameraId = " + f365968i, null);
            } catch (Throwable th6) {
                m2.e("MicroMsg.PluginCamera", "makeCameraInfoCache failed : " + th6.getMessage() + ", clear cameraInfoList", null);
                f365966g.clear();
            }
        }
    }

    public final void f(int i16, int i17, int i18, boolean z16) {
        m2.j("MicroMsg.PluginCamera", "saveCameraInfoToMMKVCache, id = " + i16 + ", orientation = " + i18 + ", canDisableShutterSound = " + z16, null);
        r4 r4VarG = r4.G();
        StringBuilder sb6 = new StringBuilder("PluginCamera_CameraInfo_facing_");
        sb6.append(i16);
        r4VarG.x(sb6.toString(), i17);
        r4.G().x("PluginCamera_CameraInfo_orientation_" + i16, i18);
        r4.G().C("PluginCamera_CameraInfo_canDisableShutterSound_" + i16, z16);
    }

    public final void g(int i16, Camera.CameraInfo cameraInfo) {
        kotlin.jvm.internal.o.g(cameraInfo, "cameraInfo");
        m2.j("MicroMsg.PluginCamera", "updateCameraInfoCache " + i16, null);
        f365966g.put(Integer.valueOf(i16), cameraInfo);
    }
}
