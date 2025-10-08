package com.tencent.mm.plugin.sns.statistics;

import android.os.Build;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import v55.c1;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a */
    public static final d f155086a = new d();

    public final void a(RecordConfigProvider provider, int i16) {
        SnsMethodCalculate.markStartTimeMs("dealRecordEntrance", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        kotlin.jvm.internal.o.g(provider, "provider");
        if (i16 == 1) {
            provider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout");
        } else if (i16 == 2) {
            provider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveShieldCameraKitPluginLayout");
        } else if (i16 == 3) {
            provider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout");
        } else if (i16 == 4) {
            provider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout");
            provider.M.putInt("key_camera_light_type", 1);
        }
        SnsMethodCalculate.markEndTimeMs("dealRecordEntrance", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("enableUseMusicPickerV2", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        boolean zNa = false;
        int iR = j1.u().d().r(y2.USERINFO_SNS_EDIT_VIDEO_EDIT_MUSIC_V2_INT_SYNC, 0);
        if (iR != 1) {
            if (iR != 2) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_musicdrawer_v2, true);
            } else {
                zNa = true;
            }
        }
        m2.j("MicroMsg.EditorVideoCompositionConfig", "enableUseMusicPickerV2 " + zNa, null);
        SnsMethodCalculate.markEndTimeMs("enableUseMusicPickerV2", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return zNa;
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("getSnsAlbumVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_Media_SnsAlbumUseVideoComposition_Int, 0);
        m2.j("MicroMsg.EditorVideoCompositionConfig", "getSnsAlbumVideoCompositionSwitch: true, repairConfig: " + i16, null);
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getSnsAlbumVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return true;
        }
        boolean z16 = i16 == 1;
        SnsMethodCalculate.markEndTimeMs("getSnsAlbumVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return z16;
    }

    public final void d(RecordConfigProvider provider) {
        SnsMethodCalculate.markStartTimeMs("getSnsRecordVideoCompositionProvider", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        kotlin.jvm.internal.o.g(provider, "provider");
        int i16 = i();
        m2.j("MicroMsg.EditorVideoCompositionConfig", "getSnsRecordVideoCompositionProvider >> " + i16, null);
        boolean zNa = false;
        if (i16 > 0) {
            a(provider, i16);
            provider.M.putInt("key_camera_instance", f());
            provider.M.putBoolean("key_record_keep_ratio", true);
            provider.M.putInt("key_maas_template_scene", 7);
            provider.a(2, "com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout");
            int i17 = c1.f378898a.i(v55.y.RepairerConfig_Media_PhotoImproveEdit_Int, 0);
            if (i17 == 0) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_photo_edit_improve_enable, true);
            } else if (i17 == 1) {
                zNa = true;
            }
            if (zNa) {
                provider.a(1, "com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveRecordEditPhotoPluginLayout");
            } else {
                provider.a(1, "com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout");
            }
        } else {
            if (gw3.a.f256635a.a()) {
                provider.a(0, SnsFixedResolutionCameraKitPluginLayout.class.getName());
                ax3.g gVar = ax3.g.f10275a;
                SnsMethodCalculate.markStartTimeMs("updateCurrentResolutionRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
                SnsMethodCalculate.markStartTimeMs("calculateResolutionRadioConfig$default", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
                ax3.a aVarA = gVar.a(-1);
                SnsMethodCalculate.markEndTimeMs("calculateResolutionRadioConfig$default", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
                SnsMethodCalculate.markStartTimeMs("setRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
                ax3.g.f10276b = aVarA;
                SnsMethodCalculate.markEndTimeMs("setRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
                SnsMethodCalculate.markEndTimeMs("updateCurrentResolutionRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            }
            if (e()) {
                provider.a(2, "com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout");
            }
            int i18 = c1.f378898a.i(v55.y.RepairerConfig_Media_PhotoImproveEdit_Int, 0);
            if (i18 == 0) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_photo_edit_improve_enable, true);
            } else if (i18 == 1) {
                zNa = true;
            }
            if (zNa) {
                provider.a(1, "com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout");
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoCompositionProvider", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
    }

    public final boolean e() {
        SnsMethodCalculate.markStartTimeMs("getSnsRecordVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_Media_SnsRecordUseVideoComposition_Int, 0);
        m2.j("MicroMsg.EditorVideoCompositionConfig", "SnsRecordVideoCompositionSwitch: true, repairConfig: " + i16, null);
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return true;
        }
        boolean z16 = i16 == 1;
        SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return z16;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("improveUseCameraKitInstance", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        Object objD = c1.f378898a.d(v55.y.RepairerConfig_Camera_CameraKitImproveInstance_Int, 0);
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue == 0) {
            iIntValue = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_camera_improve_camera_instance, 3);
        }
        SnsMethodCalculate.markEndTimeMs("improveUseCameraKitInstance", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return iIntValue;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("isSnsAlbumBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        boolean zC = c();
        m2.j("MicroMsg.EditorVideoCompositionConfig", "isSnsAlbumBackgroundRemux >> videoCompositionSwitch " + zC, null);
        if (!zC) {
            SnsMethodCalculate.markEndTimeMs("isSnsAlbumBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsAlbumVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_album_video_remux_background, false);
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_Media_SnsAlbumBackgroundRemux_Int, 0);
        m2.j("MicroMsg.EditorVideoCompositionConfig", "getSnsAlbumVideoRemuxBackgroundSwitch: " + zNa + ", repairConfig: " + i16, null);
        if (i16 != 0) {
            boolean z16 = i16 == 1;
            SnsMethodCalculate.markEndTimeMs("getSnsAlbumVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            zNa = z16;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSnsAlbumVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        }
        m2.j("MicroMsg.EditorVideoCompositionConfig", "isSnsAlbumBackgroundRemux >> backGroundSwitch " + zNa, null);
        SnsMethodCalculate.markEndTimeMs("isSnsAlbumBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return zNa;
    }

    public final boolean h() {
        SnsMethodCalculate.markStartTimeMs("isSnsRecordBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        boolean zE = e();
        m2.j("MicroMsg.EditorVideoCompositionConfig", "isSnsRecordBackgroundRemux >> videoCompositionSwitch " + zE, null);
        if (!zE) {
            SnsMethodCalculate.markEndTimeMs("isSnsRecordBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsRecordVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_record_video_remux_background, false);
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_Media_SnsRecordBackgroundRemux_Int, 0);
        m2.j("MicroMsg.EditorVideoCompositionConfig", "getSnsAlbumVideoRemuxBackgroundSwitch: " + zNa + ", repairConfig: " + i16, null);
        if (i16 != 0) {
            boolean z16 = i16 == 1;
            SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            zNa = z16;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoRemuxBackgroundSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        }
        m2.j("MicroMsg.EditorVideoCompositionConfig", "isSnsRecordBackgroundRemux >> backGroundSwitch " + zNa, null);
        SnsMethodCalculate.markEndTimeMs("isSnsRecordBackgroundRemux", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return zNa;
    }

    public final int i() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("useProfessionalRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        Object objD = c1.f378898a.d(v55.y.RepairerConfig_Camera_CameraKitIsUseImproveILayout_Int, 0);
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objD).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2 || iIntValue == 3 || iIntValue == 4) {
                SnsMethodCalculate.markEndTimeMs("useProfessionalRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
                return iIntValue;
            }
            SnsMethodCalculate.markEndTimeMs("useProfessionalRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return 0;
        }
        if (oj.Q() || oj.A()) {
            SnsMethodCalculate.markEndTimeMs("useProfessionalRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            return 0;
        }
        List list = j.f155100b;
        SnsMethodCalculate.markStartTimeMs("checkModelIsInBlackList", "com.tencent.mm.plugin.sns.statistics.ImproveCameraDeviceUtil");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!j.f155101c || jCurrentTimeMillis - j.f155099a >= 3600000) {
            SnsMethodCalculate.markStartTimeMs("changeBlackModelsWithConfig", "com.tencent.mm.plugin.sns.statistics.ImproveCameraDeviceUtil");
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_camerakit_black_model, "", true);
            kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
            m2.j("MicroMsg.ImproveCameraDeviceUtil", "changeBlackModelsWithConfig ".concat(strFa), null);
            if (strFa.length() > 0) {
                j.f155100b = wk5.n0.b0(strFa, new String[]{";"}, false, 0, 6, null);
            }
            SnsMethodCalculate.markEndTimeMs("changeBlackModelsWithConfig", "com.tencent.mm.plugin.sns.statistics.ImproveCameraDeviceUtil");
            String str = Build.MANUFACTURER;
            Iterator it = j.f155100b.iterator();
            while (it.hasNext()) {
                if (wk5.i0.n((String) it.next(), str, true)) {
                    j.f155102d = true;
                }
            }
            j.f155101c = true;
            j.f155099a = jCurrentTimeMillis;
            m2.j("MicroMsg.ImproveCameraDeviceUtil", "checkModelIsInBlackList >> " + str + ' ' + j.f155102d, null);
            z16 = j.f155102d;
            SnsMethodCalculate.markEndTimeMs("checkModelIsInBlackList", "com.tencent.mm.plugin.sns.statistics.ImproveCameraDeviceUtil");
        } else {
            m2.j("MicroMsg.ImproveCameraDeviceUtil", "checkModelIsInBlackList >> isCheck " + j.f155102d, null);
            z16 = j.f155102d;
            SnsMethodCalculate.markEndTimeMs("checkModelIsInBlackList", "com.tencent.mm.plugin.sns.statistics.ImproveCameraDeviceUtil");
        }
        int i16 = (z16 || !ql0.a.f337915a.a()) ? 2 : 1;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_camerakit_use_professional, false);
        int i17 = zNa ? z16 ? 4 : 3 : i16;
        m2.j("MicroMsg.EditorVideoCompositionConfig", "useProfessionalRecord >> " + z16 + ' ' + i16 + ' ' + zNa + ' ' + i17, null);
        SnsMethodCalculate.markEndTimeMs("useProfessionalRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
        return i17;
    }
}
