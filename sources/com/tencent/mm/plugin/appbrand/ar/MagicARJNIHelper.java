package com.tencent.mm.plugin.appbrand.ar;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import g70.f;
import h70.j;
import iw1.d0;
import iw1.e0;
import kc0.k;
import lc0.a0;
import oy1.e;
import pp4.u;
import wm4.a3;
import wm4.s3;

/* loaded from: classes4.dex */
public class MagicARJNIHelper {
    public static final String TAG = "MagicARJNIHelper";

    public static int getARImplType() {
        return ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wa_ar_impl_type_android, 0);
    }

    public static String getBodyConfig_pbinPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_BODY_POSE");
    }

    public static String getBodyConfig_pose3dPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_BODY_POSE3D");
    }

    public static String getDepthConfig_modelPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_DEPTH");
    }

    public static String getDepthConfig_settingPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_DEPTH_SETTING");
    }

    public static String getFaceConfig_alignModelBinPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_FACE_ALIGNMENT");
    }

    public static String getFaceConfig_detModelBinPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_FACE_DETECT");
    }

    public static String getFaceConfig_tdmmBinPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_FACE3D_XBIN");
    }

    public static String getFaceConfig_tdmmParamPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_FACE3D_PARAMS");
    }

    public static String getHandConfig_modelPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_HAND");
    }

    public static String getHandConfig_pose3dPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_HAND_POSE3D");
    }

    public static String getOCRConfig_certModelPath() {
        ((a0) n0.c(a0.class)).getClass();
        return s3.f393929a.a("MODEL_OCR_IDCARD");
    }

    public static String getOCRConfig_detModelPath() {
        ((a0) n0.c(a0.class)).getClass();
        return s3.f393929a.a("MODEL_OCR_DET");
    }

    public static String getOCRConfig_labelPath() {
        ((a0) n0.c(a0.class)).getClass();
        return s3.f393929a.a("MODEL_OCR_REC_MAP");
    }

    public static String getOCRConfig_recModelPath() {
        ((a0) n0.c(a0.class)).getClass();
        return s3.f393929a.a("MODEL_OCR_REC_MODEL");
    }

    public static String getOSDConfig_modelBackBonePath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_OSD_BACKBONE");
    }

    public static String getOSDConfig_modelHeadPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_OSD_HEAD");
    }

    public static String getOSDConfig_modelPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_OSD");
    }

    public static String getShoeConfig_legsegPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_LEGSEGMENT");
    }

    public static String getShoeConfig_pbinPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_SHOE");
    }

    public static String getVIOConfigPath() {
        ((k) ((a0) n0.c(a0.class))).getClass();
        return a3.f393682a.f("MODEL_VIO_CONFIG");
    }

    public static boolean hasCameraPermission() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((f) ((j) n0.c(j.class))).getClass();
        return u.h(context, "android.permission.CAMERA");
    }

    public static void reportIDKey(int i16, int i17, int i18, boolean z16) {
        g0.INSTANCE.idkeyStat(i16, i17, i18, z16);
    }

    public static void reportKV(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }
}
