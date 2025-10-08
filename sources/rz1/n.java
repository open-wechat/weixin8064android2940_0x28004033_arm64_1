package rz1;

import bv4.n0;
import com.tencent.youtu.ytcommon.YTCommonExInterface;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;

/* loaded from: classes13.dex */
public class n {

    /* renamed from: a */
    public YTPoseDetectInterface.PoseDetectOnFrame f351100a = null;

    /* renamed from: b */
    public m f351101b;

    static {
        a();
        YTCommonExInterface.setIsEnabledLog(true);
        YTCommonExInterface.setIsEnabledNativeLog(true);
    }

    public static void a() {
        com.tencent.mm.plugin.facedetect.e.aa();
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("FacePro");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("YTCommon");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("YTAGReflectLiveCheck");
    }
}
