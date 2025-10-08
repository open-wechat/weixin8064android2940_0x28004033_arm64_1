package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import rg0.j1;

/* loaded from: classes13.dex */
public enum y {
    INSTANCE;


    /* renamed from: f */
    public static final q3 f94506f = new q3("face_process");

    /* renamed from: d */
    public FaceDetectProcessService f94508d = null;

    y() {
    }

    public int h() {
        FaceProNative faceProNative = this.f94508d.f94510i.f94509a;
        if (faceProNative != null) {
            return faceProNative.engineGetCurrMotion();
        }
        m2.e("MicroMsg.FaceDetectNativeManager", "hy: getCurrentMotion not init", null);
        return -1;
    }

    public boolean i(boolean z16) {
        m2.j("MicroMsg.FaceDetectManager", "face detect isCheckDynCfg: %b", Boolean.valueOf(z16));
        boolean zHasSystemFeature = a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.camera.front");
        boolean zC = s0.c(true);
        com.tencent.mm.plugin.facedetect.e.aa();
        boolean z17 = !oj.A() || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_face_flash_enable_pad, true);
        if (!z16) {
            m2.j("MicroMsg.FaceDetectManager", "hy: hardware support: %b, isModelFileValid: %b, isPluginFaceEnabled: %b", Boolean.valueOf(zHasSystemFeature), Boolean.valueOf(zC), Boolean.TRUE);
            return zC && zHasSystemFeature && z17;
        }
        boolean z18 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("BioSigFaceEntry"), 0) == 1;
        m2.j("MicroMsg.FaceDetectManager", "hy: face config support: %b, hardware support: %b, isModelFileValid: %b, isPluginFaceEnabled: %b", Boolean.valueOf(z18), Boolean.valueOf(zHasSystemFeature), Boolean.valueOf(zC), Boolean.TRUE);
        return z18 && zHasSystemFeature && zC && z17;
    }
}
