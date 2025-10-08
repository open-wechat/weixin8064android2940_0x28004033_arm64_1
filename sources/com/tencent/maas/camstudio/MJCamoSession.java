package com.tencent.maas.camstudio;

import android.opengl.EGLContext;
import android.os.Handler;
import android.view.SurfaceView;
import com.facebook.jni.HybridData;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.camerafun.MJAIGCParams;
import com.tencent.maas.camerafun.MJAudioFrame;
import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.internal.NativeCallbackManager;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJTemplateMetadata;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import io.clipworks.corekit.NativeLogger;
import io.clipworks.displaysys.DSRenderView;
import io.clipworks.displaysys.DSViewProxy;
import java.security.InvalidParameterException;
import java.util.List;

/* loaded from: classes15.dex */
public class MJCamoSession {

    /* renamed from: a */
    public final NativeCallbackManager f29419a;

    /* renamed from: b */
    public DSViewProxy f29420b = null;
    private final HybridData mHybridData;

    public MJCamoSession(Handler handler) {
        NativeCallbackManager nativeCallbackManager = new NativeCallbackManager(handler.getLooper());
        this.f29419a = nativeCallbackManager;
        this.mHybridData = initHybrid(handler, nativeCallbackManager);
    }

    private native HybridData initHybrid(Handler handler, NativeCallbackManager nativeCallbackManager);

    private native void nativeBeginAdjustSpatialDesc(int i16);

    private native void nativeBeginPlayBackgroundMusic(MJCamMusicDesc mJCamMusicDesc, boolean z16, int i16);

    private native void nativeBeginUseAssetInput(MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativeBeginUseCameraInput(int i16);

    private native void nativeBeginUseComponentGroup(String str, int i16);

    private native void nativeBeginUseTemplate(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, int i16);

    private native void nativeCancelAll();

    private native void nativeCancelExportingVideo(int i16);

    private native void nativeCancelLoad(int i16);

    private native void nativeCancelLoadMaterial(int i16);

    private native void nativeCancelLoadMaterialPack(int i16);

    private native void nativeCancelLoadMusic(int i16);

    private native void nativeCancelSelectAndLoadMusic();

    private native void nativeClearComponentGroup(int i16);

    private native void nativeClearTemplate(MJCamTemplateOverridingParams mJCamTemplateOverridingParams, int i16);

    private native MJError nativeConnectRenderView(String str);

    private native MJError nativeConnectToView(Object obj);

    private native MJError nativeDisconnectFromView();

    private native void nativeEndAdjustSpatialDesc(MJCamSpatialDesc mJCamSpatialDesc, int i16);

    private native void nativeExportPhoto(VideoFrame videoFrame, String str, boolean z16, int i16, boolean z17, boolean z18, int i17);

    private native void nativeFocusOn(Vec2 vec2);

    private native MJBeautyAdjustmentDesc nativeGetBeautyAdjustmentDesc();

    private native MJBeautyAdjustmentDesc nativeGetBeautyAdjustmentDesc(String str);

    private native MJCamMusicDesc nativeGetCurrentBackgroundMusicDesc();

    private native MJCamFilterDesc nativeGetFilterDesc();

    private native float nativeGetFov();

    private native MJCamGestureRecognizerSettings nativeGetGestureRecognizerSettings();

    private native String nativeGetMusicFilePath(String str);

    private native MJCamMusicVolumeDesc nativeGetMusicVolumeDesc();

    private static native int nativeGetPreferredCameraDimensionLevel();

    private static native int nativeGetPreferredDecodeDimensionLevel();

    private native EGLContext nativeGetSDKSharableEGL14EGLContext();

    private native MJCamTemplateInfo nativeGetTemplateInfo(String str, long j16);

    private native boolean nativeIsBeautyAndMakeupDisabled();

    private native boolean nativeIsMusicLoaded(String str);

    private native boolean nativeIsTemplateLoaded(String str, long j16);

    private native int nativeLoadBuiltinCommonResources(int i16);

    private native int nativeLoadMaterial(String str, int i16, int i17);

    private native int nativeLoadMaterialByInfo(String str, long j16, String str2, int i16, int i17);

    private native int nativeLoadMaterialPack(int i16, int i17);

    private native int nativeLoadMusic(String str, int i16, int i17);

    private native int nativeLoadTemplate(String str, int i16, int i17, int i18);

    private native int nativeLoadTemplateByMeta(MJTemplateMetadata mJTemplateMetadata, int i16, int i17, int i18);

    private native void nativeNotifyAIGCTaskDidCompleted();

    private native void nativeNotifyDidModifyFov(float f16);

    private native void nativeNotifyDidSwitchCamera(boolean z16);

    private native void nativeOnExposureValueChecked(int i16);

    private native void nativeOpenAsyncAIGCDraft(String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativePauseBackgroundMusic(int i16);

    private native void nativePausePreviewing(boolean z16, int i16);

    private native void nativeRegisterAIGCBridgeService(MJAIGCBridgeService mJAIGCBridgeService);

    private native void nativeRegisterCDNBridgeService(MJCDNBridgeService mJCDNBridgeService);

    private native void nativeRegisterLocalMusic(MJMusicInfo mJMusicInfo, String str);

    private native void nativeRegisterLocalStickerMaterialIfNeeded(String str, long j16, String str2, int i16);

    private native boolean nativeRemoveTemplate(String str, long j16);

    private native void nativeResumeBackgroundMusic(int i16);

    private native void nativeResumePreviewing(int i16);

    private native void nativeSaveAsyncAIGCDraft(String str, int i16);

    private native void nativeSelectAndLoadMusic(List<String> list, int i16, int i17);

    private native void nativeSendAudioFrame(MJAudioFrame mJAudioFrame);

    private native void nativeSendVideoFrame(VideoFrame videoFrame);

    private native void nativeSetAIGCFinishCallback(int i16);

    private native void nativeSetAIGCStartedCallback(int i16);

    private native void nativeSetAudioDeviceType(int i16);

    private native void nativeSetBeautyAdjustmentDesc(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, int i16);

    private native void nativeSetBeautyAndMakeupDisabled(boolean z16, int i16);

    private native void nativeSetBeginRequestAIGCFunc(int i16);

    private native void nativeSetDidRenderFirstAudioFrameFunc(int i16);

    private native void nativeSetExposureCheckParams(MJExposureCheckParams mJExposureCheckParams);

    private native void nativeSetFaceGender(int i16, int i17);

    private native void nativeSetFilterDesc(MJCamFilterDesc mJCamFilterDesc, int i16);

    private native void nativeSetFirstFrameDidPresentAfterSwitchTemplateFunc(int i16);

    private native void nativeSetFirstFrameDidPresentFunc(int i16);

    private native void nativeSetGestureEventFunc(int i16);

    private native void nativeSetLightTorch(boolean z16);

    private native void nativeSetLocationInfo(GeographicInfo geographicInfo, int i16);

    private native void nativeSetMusicVolumeDesc(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, int i16);

    private native void nativeSetRecordingDidFailFunc(int i16);

    private native void nativeSetRecordingTimeDidChangeFunc(int i16);

    private native void nativeSetSegmentationDesc(MJCamSegmentationDesc mJCamSegmentationDesc, int i16);

    private native void nativeSetWeslamLibPath(String str);

    private native void nativeStartExportingVideo(int i16);

    private native void nativeStartExportingVideo(boolean z16, int i16);

    private native void nativeStartPreviewing(MJCamPreviewSettings mJCamPreviewSettings, int i16);

    private native void nativeStartRecording(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativeStartRunning(int i16);

    private native void nativeStartup(MJCamPreviewSettings mJCamPreviewSettings, int i16);

    private native void nativeStopRecording(boolean z16, int i16);

    private native void nativeStopRunning(int i16);

    private native void nativeSwitchCameraToPosition(boolean z16);

    private native void nativeSwitchFlash(boolean z16);

    private native MJAsyncTaskInfo nativeSwitchToTemplate(String str, int i16, int i17);

    private native void nativeTeardown(int i16);

    private native void nativeToggleFaceGender(int i16);

    private native void nativeUpdateAIGCResult(MJAIGCParams mJAIGCParams, int i16);

    private native void nativeUpdateMusicLyrics(MJCamMusicDesc mJCamMusicDesc, int i16);

    private native void nativeZoom(boolean z16);

    public static yf.c u() {
        return yf.c.a(nativeGetPreferredCameraDimensionLevel());
    }

    public static yf.c v() {
        return yf.c.a(nativeGetPreferredDecodeDimensionLevel());
    }

    public int A(String str, long j16, String str2, t tVar, q qVar) {
        NativeCallbackManager nativeCallbackManager = this.f29419a;
        if (tVar == null) {
            return nativeLoadMaterialByInfo(str, j16, str2, -1, qVar != null ? nativeCallbackManager.registerCallback(new u(this, qVar)) : -1);
        }
        int[] iArrRegisterProgressWithComplete = nativeCallbackManager.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadMaterialByInfo(str, j16, str2, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int B(String str, t tVar, q qVar) {
        NativeCallbackManager nativeCallbackManager = this.f29419a;
        if (tVar == null) {
            return nativeLoadMaterial(str, -1, qVar != null ? nativeCallbackManager.registerCallback(new u(this, qVar)) : -1);
        }
        int[] iArrRegisterProgressWithComplete = nativeCallbackManager.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadMaterial(str, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int C(com.tencent.maas.material.g gVar, r rVar) {
        int iRegisterCallback;
        if (rVar != null) {
            iRegisterCallback = this.f29419a.registerCallback(new v(this, rVar));
        } else {
            iRegisterCallback = -1;
        }
        return nativeLoadMaterialPack(gVar.f29698d, iRegisterCallback);
    }

    public int D(String str, t tVar, q qVar) {
        int[] iArrRegisterProgressWithComplete = this.f29419a.registerProgressWithComplete(new x(this, tVar, false), new w(this, qVar));
        return nativeLoadMusic(str, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public int E(String str, p pVar, t tVar, q qVar) {
        int[] iArrRegisterProgressWithComplete = this.f29419a.registerProgressWithComplete(new x(this, tVar, false), new u(this, qVar));
        return nativeLoadTemplate(str, pVar.f29486d, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public void F() {
        nativeNotifyAIGCTaskDidCompleted();
    }

    public void G(float f16) {
        nativeNotifyDidModifyFov(f16);
    }

    public void H(boolean z16) {
        nativeNotifyDidSwitchCamera(z16);
    }

    public void I(String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeOpenAsyncAIGCDraft(str, str2, mJRecordingSettings, mJAuditCaptureSettings, iRegisterCallback);
    }

    public void J(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativePauseBackgroundMusic(iRegisterCallback);
    }

    public void K(boolean z16, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativePausePreviewing(z16, iRegisterCallback);
    }

    public void L(MJAIGCBridgeService mJAIGCBridgeService) {
        nativeRegisterAIGCBridgeService(mJAIGCBridgeService);
    }

    public void M(MJCDNBridgeService mJCDNBridgeService) {
        nativeRegisterCDNBridgeService(mJCDNBridgeService);
    }

    public void N(MJMusicInfo mJMusicInfo, String str) {
        nativeRegisterLocalMusic(mJMusicInfo, str);
    }

    public void O() {
        this.mHybridData.resetNative();
    }

    public void P(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeResumeBackgroundMusic(iRegisterCallback);
    }

    public void Q(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeResumePreviewing(iRegisterCallback);
    }

    public void R(String str, g0 g0Var) {
        int iRegisterCallback;
        if (g0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new q0(this, g0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSaveAsyncAIGCDraft(str, iRegisterCallback);
    }

    public void S(List list, t tVar, s sVar) {
        int[] iArrRegisterProgressWithComplete = this.f29419a.registerProgressWithComplete(new x(this, tVar, false), new w(this, sVar));
        nativeSelectAndLoadMusic(list, iArrRegisterProgressWithComplete[0], iArrRegisterProgressWithComplete[1]);
    }

    public void T(MJAudioFrame mJAudioFrame) {
        nativeSendAudioFrame(mJAudioFrame);
    }

    public void U(VideoFrame videoFrame) {
        nativeSendVideoFrame(videoFrame);
    }

    public void V(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetAIGCFinishCallback(iRegisterCallback);
    }

    public void W(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeautyAdjustmentDesc(mJBeautyAdjustmentDesc, iRegisterCallback);
    }

    public void X(boolean z16, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeautyAndMakeupDisabled(z16, iRegisterCallback);
    }

    public void Y(a0 a0Var) {
        int iRegisterCallback;
        if (a0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new k0(this, a0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeginRequestAIGCFunc(iRegisterCallback);
    }

    public void Z(MJExposureCheckParams mJExposureCheckParams) {
        nativeSetExposureCheckParams(mJExposureCheckParams);
    }

    public void a(z zVar) {
        int iRegisterCallback;
        if (zVar != null) {
            iRegisterCallback = this.f29419a.registerCallback(new j0(this, zVar));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginAdjustSpatialDesc(iRegisterCallback);
    }

    public void a0(e0 e0Var) {
        int iRegisterCallback;
        if (e0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new o0(this, e0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeOnExposureValueChecked(iRegisterCallback);
    }

    public void b(MJCamMusicDesc mJCamMusicDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginPlayBackgroundMusic(mJCamMusicDesc, true, iRegisterCallback);
    }

    public void b0(qf.d dVar, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFaceGender(dVar.f336401d, iRegisterCallback);
    }

    public void c(MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        int i16 = iRegisterCallback;
        if (mJRecordingSettings == null) {
            mJRecordingSettings = MJRecordingSettings.getDefault1080pSettings();
        }
        nativeBeginUseAssetInput(mJAssetInfo, str, mJRecordingSettings, mJAuditCaptureSettings, i16);
    }

    public void c0(MJCamFilterDesc mJCamFilterDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFilterDesc(mJCamFilterDesc, iRegisterCallback);
    }

    public void d(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseCameraInput(iRegisterCallback);
    }

    public void d0(c0 c0Var) {
        int iRegisterCallback;
        if (c0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new m0(this, c0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFirstFrameDidPresentAfterSwitchTemplateFunc(iRegisterCallback);
    }

    public void e(String str, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseComponentGroup(str, iRegisterCallback);
    }

    public void e0(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFirstFrameDidPresentFunc(iRegisterCallback);
    }

    public void f(String str, i0 i0Var) {
        int iRegisterCallback;
        if (i0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new s0(this, i0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseTemplate(str, null, iRegisterCallback);
    }

    public void f0(boolean z16) {
        nativeSwitchFlash(z16);
    }

    public void g(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, i0 i0Var) {
        int iRegisterCallback;
        if (i0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new s0(this, i0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseTemplate(str, mJCamTemplateOverridingParams, iRegisterCallback);
    }

    public void g0(d0 d0Var) {
        int iRegisterCallback;
        if (d0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new n0(this, d0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetGestureEventFunc(iRegisterCallback);
    }

    public void h() {
        nativeCancelAll();
    }

    public void h0(boolean z16) {
        nativeSetLightTorch(z16);
    }

    public void i(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeCancelExportingVideo(iRegisterCallback);
    }

    public void i0(GeographicInfo geographicInfo, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetLocationInfo(geographicInfo, iRegisterCallback);
    }

    public void j(int i16) {
        nativeCancelLoad(i16);
    }

    public void j0(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetMusicVolumeDesc(mJCamMusicVolumeDesc, iRegisterCallback);
    }

    public void k(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeClearComponentGroup(iRegisterCallback);
    }

    public void k0(f0 f0Var) {
        int iRegisterCallback;
        if (f0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new p0(this, f0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetRecordingTimeDidChangeFunc(iRegisterCallback);
    }

    public void l(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeClearTemplate(null, iRegisterCallback);
    }

    public void l0(SurfaceView surfaceView) {
        if (!(surfaceView instanceof DSRenderView)) {
            NativeLogger.error("MJCamoSession", "renderView must be SDK DSRenderView");
            throw new InvalidParameterException("renderView must be SDK DSRenderView");
        }
        if (this.f29420b != null) {
            throw new IllegalStateException("Already a view connected!");
        }
        DSViewProxy dSViewProxy = ((DSRenderView) surfaceView).getDSViewProxy();
        MJError mJErrorNativeConnectToView = nativeConnectToView(dSViewProxy);
        if (mJErrorNativeConnectToView == null) {
            this.f29420b = dSViewProxy;
            return;
        }
        NativeLogger.error("MJCamoSession", "Fail to connect to RenderView, " + mJErrorNativeConnectToView.message);
        throw new IllegalStateException("Fail to connect to RenderView, " + mJErrorNativeConnectToView.message);
    }

    public void m(MJCamSpatialDesc mJCamSpatialDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeEndAdjustSpatialDesc(mJCamSpatialDesc, iRegisterCallback);
    }

    public void m0(MJCamSegmentationDesc mJCamSegmentationDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetSegmentationDesc(mJCamSegmentationDesc, iRegisterCallback);
    }

    public void n(VideoFrame videoFrame, String str, boolean z16, y yVar, boolean z17, boolean z18, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeExportPhoto(videoFrame, str, z16, yVar.f29503d, z17, z18, iRegisterCallback);
    }

    public void n0(String str) {
        nativeSetWeslamLibPath(str);
    }

    public void o(Vec2 vec2) {
        nativeFocusOn(vec2);
    }

    public void o0(boolean z16, h0 h0Var) {
        int iRegisterCallback;
        if (h0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new r0(this, h0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartExportingVideo(z16, iRegisterCallback);
    }

    public MJBeautyAdjustmentDesc p(String str) {
        return nativeGetBeautyAdjustmentDesc(str);
    }

    public void p0(MJCamPreviewSettings mJCamPreviewSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartup(mJCamPreviewSettings, iRegisterCallback);
    }

    public MJCamMusicDesc q() {
        return nativeGetCurrentBackgroundMusicDesc();
    }

    public void q0(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartRecording(str, mJRecordingSettings, mJAuditCaptureSettings, iRegisterCallback);
    }

    public float r() {
        return nativeGetFov();
    }

    public void r0() {
        nativeStartRunning(-1);
    }

    public String s(String str) {
        return nativeGetMusicFilePath(str);
    }

    public void s0(boolean z16, h0 h0Var) {
        int iRegisterCallback;
        if (h0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new r0(this, h0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStopRecording(z16, iRegisterCallback);
    }

    public MJCamMusicVolumeDesc t() {
        return nativeGetMusicVolumeDesc();
    }

    public void t0(boolean z16) {
        nativeSwitchCameraToPosition(z16);
    }

    public void u0(b0 b0Var) {
        int iRegisterCallback;
        if (this.f29420b != null) {
            NativeLogger.info("MJCamoSession", "nativeDisconnectFromView");
            nativeDisconnectFromView();
            this.f29420b = null;
        }
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeTeardown(iRegisterCallback);
    }

    public void v0(MJAIGCParams mJAIGCParams, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeUpdateAIGCResult(mJAIGCParams, iRegisterCallback);
    }

    public MJCamTemplateInfo w(String str, long j16) {
        return nativeGetTemplateInfo(str, j16);
    }

    public void w0(MJCamMusicDesc mJCamMusicDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29419a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeUpdateMusicLyrics(mJCamMusicDesc, iRegisterCallback);
    }

    public boolean x() {
        return nativeIsBeautyAndMakeupDisabled();
    }

    public void x0(boolean z16) {
        nativeZoom(z16);
    }

    public boolean y(String str, long j16) {
        return nativeIsTemplateLoaded(str, j16);
    }

    public int z(q qVar) {
        int iRegisterCallback;
        if (qVar != null) {
            iRegisterCallback = this.f29419a.registerCallback(new u(this, qVar));
        } else {
            iRegisterCallback = -1;
        }
        return nativeLoadBuiltinCommonResources(iRegisterCallback);
    }
}
