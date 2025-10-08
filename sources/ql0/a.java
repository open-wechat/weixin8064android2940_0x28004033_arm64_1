package ql0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Parcelable;
import com.tencent.mm.media.camera.CameraSupportInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f337915a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final Integer[] f337916b;

    /* renamed from: c, reason: collision with root package name */
    public static final CameraSupportInfo f337917c;

    /* renamed from: d, reason: collision with root package name */
    public static final CameraSupportInfo f337918d;

    /* renamed from: e, reason: collision with root package name */
    public static final r4 f337919e;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i16 = 1;
        f337916b = Build.VERSION.SDK_INT < 28 ? new Integer[]{0, 1} : new Integer[]{0, 1, 3, 4};
        r4 r4VarH = r4.H("MicroMsg.Camera.CameraKitUtil");
        f337919e = r4VarH;
        Parcelable parcelableR = r4VarH.r("key_front_support_info", CameraSupportInfo.class, new CameraSupportInfo(null, 0, 0, null, 15, null));
        kotlin.jvm.internal.o.f(parcelableR, "decodeParcelable(...)");
        CameraSupportInfo cameraSupportInfo = (CameraSupportInfo) parcelableR;
        f337917c = cameraSupportInfo;
        Parcelable parcelableR2 = r4VarH.r("key_back_support_info", CameraSupportInfo.class, new CameraSupportInfo(null, 0, 0, 0 == true ? 1 : 0, 15, null));
        kotlin.jvm.internal.o.f(parcelableR2, "decodeParcelable(...)");
        CameraSupportInfo cameraSupportInfo2 = (CameraSupportInfo) parcelableR2;
        f337918d = cameraSupportInfo2;
        m2.j("MicroMsg.Camera.CameraKitUtil", "init camera support info from mmkv, front info:" + cameraSupportInfo + "  back info:" + cameraSupportInfo2, null);
        if ((cameraSupportInfo2.f64851g.length() == 0) == false) {
            if ((cameraSupportInfo.f64851g.length() == 0) == false) {
                return;
            }
        }
        Object systemService = a3.f181960a.getSystemService("camera");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager cameraManager = (CameraManager) systemService;
        String[] cameraIdList = cameraManager.getCameraIdList();
        kotlin.jvm.internal.o.f(cameraIdList, "getCameraIdList(...)");
        int length = cameraIdList.length;
        int i17 = 0;
        while (i17 < length) {
            String str = cameraIdList[i17];
            try {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                kotlin.jvm.internal.o.f(cameraCharacteristics, "getCameraCharacteristics(...)");
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == i16) {
                    Integer num2 = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                    CameraSupportInfo cameraSupportInfo3 = f337918d;
                    kotlin.jvm.internal.o.d(str);
                    cameraSupportInfo3.getClass();
                    cameraSupportInfo3.f64848d = str;
                    cameraSupportInfo3.f64849e = i16;
                    cameraSupportInfo3.f64850f = num2 != null ? num2.intValue() : -1;
                    String strB = f337915a.b(num2);
                    cameraSupportInfo3.getClass();
                    cameraSupportInfo3.f64851g = strB;
                    m2.j("MicroMsg.Camera.CameraKitUtil", "back camera info id:" + str + " level:" + num2 + " str:" + f337917c.f64851g, null);
                } else {
                    Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    if (num3 != null && num3.intValue() == 0) {
                        Integer num4 = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                        CameraSupportInfo cameraSupportInfo4 = f337917c;
                        kotlin.jvm.internal.o.d(str);
                        cameraSupportInfo4.getClass();
                        cameraSupportInfo4.f64848d = str;
                        cameraSupportInfo4.f64849e = 0;
                        cameraSupportInfo4.f64850f = num4 != null ? num4.intValue() : -1;
                        String strB2 = f337915a.b(num4);
                        cameraSupportInfo4.getClass();
                        cameraSupportInfo4.f64851g = strB2;
                        m2.j("MicroMsg.Camera.CameraKitUtil", "front camera info id:" + str + " level:" + num4 + " str:" + cameraSupportInfo4.f64851g, null);
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Camera.CameraKitUtil", e16, "getCameraCharacteristics error!", new Object[0]);
            }
            i17++;
            i16 = 1;
        }
        r4 r4Var = f337919e;
        r4Var.z("key_front_support_info", f337917c);
        r4Var.z("key_back_support_info", f337918d);
    }

    public final boolean a() {
        boolean zE = ph5.z.E(f337916b, Integer.valueOf(f337918d.f64850f));
        m2.j("MicroMsg.Camera.CameraKitUtil", "enableCamerax :" + zE, null);
        return zE;
    }

    public final String b(Integer num) {
        return (num != null && num.intValue() == 0) ? "LIMITED" : (num != null && num.intValue() == 1) ? "FULL" : (num != null && num.intValue() == 2) ? "LEGACY" : (num != null && num.intValue() == 3) ? "LEVEL_3" : (num != null && num.intValue() == 4) ? "EXTERNAL" : "UNKNOW";
    }
}
