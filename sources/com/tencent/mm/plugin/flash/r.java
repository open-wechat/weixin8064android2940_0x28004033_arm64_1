package com.tencent.mm.plugin.flash;

import android.hardware.Camera;
import bv4.n0;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.ytcommon.YTCommonExInterface;
import com.tencent.youtu.ytcommon.tools.YTCameraSetting;
import com.tencent.ytcommon.auth.Auth;
import iw1.e0;
import java.io.IOException;

/* loaded from: classes13.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static final String f129052a = s0.h().concat("/fdv_");

    static {
        com.tencent.mm.plugin.facedetect.e.aa();
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("FacePro");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("YTCommon");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("YTAGReflectLiveCheck");
        YTCommonExInterface.setIsEnabledLog(true);
        YTCommonExInterface.setIsEnabledNativeLog(true);
    }

    public r() {
        int i16 = 2;
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_face_sdk_log_level, 2);
        if (iSa >= 0 && iSa <= 5) {
            i16 = iSa;
        }
        YtLogger.setLogLevel(i16);
        m2.j("MicroMsg.FaceFlashManager", "choose sdk log level:%s", Integer.valueOf(i16));
        YtLogger.setLoggerListener(new q(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.YtSDKKitFrameworkWorkMode r20, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.flash.r.a(com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$YtSDKKitFrameworkWorkMode, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$IYtSDKKitFrameworkEventListener):boolean");
    }

    public boolean b(Camera camera, int i16) {
        int iInitCamera = YTCameraSetting.initCamera(a3.f181960a, camera, i16);
        m2.j("MicroMsg.FaceFlashManager", "YTCameraSetting  initCamera result:%s", Integer.valueOf(iInitCamera));
        if (iInitCamera != 0) {
            m2.e("MicroMsg.FaceFlashManagerError", "YTCommonInterface  initAuth error:%s", Integer.valueOf(iInitCamera));
            return false;
        }
        YtSDKKitFramework.YtSDKPlatformContext platformContext = YtSDKKitFramework.getInstance().getPlatformContext();
        platformContext.currentCamera = camera;
        platformContext.currentCameraId = i16;
        platformContext.currentRotateState = YTCameraSetting.getRotate(a3.f181960a, i16, 1);
        platformContext.currentAppContext = a3.f181960a;
        return true;
    }

    public boolean c() throws IOException {
        int iB = Auth.b(a3.f181960a, "rel_wechat_2055-12-06.lic1.2", "", 0);
        if (iB == 0) {
            Auth.a();
            Auth.getFailedReason(iB);
        } else {
            Auth.a();
            Auth.getFailedReason(iB);
        }
        m2.j("MicroMsg.FaceFlashManager", "YTCommonInterface  initAuth result:%s", Integer.valueOf(iB));
        if (iB == 0) {
            return true;
        }
        m2.e("MicroMsg.FaceFlashManagerError", "YTCommonInterface  initAuth error:%s", Integer.valueOf(iB));
        return false;
    }
}
