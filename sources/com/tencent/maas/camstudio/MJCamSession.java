package com.tencent.maas.camstudio;

import android.opengl.EGLContext;
import android.os.Handler;
import android.view.SurfaceView;
import com.facebook.jni.HybridData;
import com.tencent.maas.camerafun.MJAIGCParams;
import com.tencent.maas.camerafun.MJAudioFrame;
import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.internal.NativeCallbackManager;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import io.clipworks.corekit.NativeLogger;
import io.clipworks.displaysys.DSRenderView;
import io.clipworks.displaysys.DSViewProxy;
import java.security.InvalidParameterException;

/* loaded from: classes15.dex */
public class MJCamSession {

    /* renamed from: a, reason: collision with root package name */
    public final NativeCallbackManager f29409a;

    /* renamed from: b, reason: collision with root package name */
    public DSViewProxy f29410b = null;
    private final HybridData mHybridData;

    public MJCamSession(Handler handler) {
        NativeCallbackManager nativeCallbackManager = new NativeCallbackManager(handler.getLooper());
        this.f29409a = nativeCallbackManager;
        this.mHybridData = initHybrid(handler, nativeCallbackManager);
    }

    private native HybridData initHybrid(Handler handler, NativeCallbackManager nativeCallbackManager);

    private native void nativeBeginAdjustSpatialDesc(int i16);

    private native void nativeBeginPlayBackgroundMusic(MJCamMusicDesc mJCamMusicDesc, boolean z16, int i16);

    private native void nativeBeginUseAssetInput(MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativeBeginUseCameraInput(int i16);

    private native void nativeBeginUseComponentGroup(String str, int i16);

    private native void nativeBeginUseTemplate(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, int i16);

    private native void nativeCancelExportingVideo(int i16);

    private native void nativeClearComponentGroup(int i16);

    private native void nativeClearTemplate(MJCamTemplateOverridingParams mJCamTemplateOverridingParams, int i16);

    private native MJError nativeConnectRenderView(String str);

    private native MJError nativeConnectToView(Object obj);

    private native MJError nativeDisconnectFromView();

    private native void nativeEndAdjustSpatialDesc(MJCamSpatialDesc mJCamSpatialDesc, int i16);

    private native void nativeExportPhoto(VideoFrame videoFrame, String str, boolean z16, int i16, boolean z17, boolean z18, int i17);

    private native MJBeautyAdjustmentDesc nativeGetBeautyAdjustmentDesc();

    private native MJCamMusicDesc nativeGetCurrentBackgroundMusicDesc();

    private native int nativeGetCurrentState();

    private native MJCamFilterDesc nativeGetFilterDesc();

    private native MJCamGestureRecognizerSettings nativeGetGestureRecognizerSettings();

    private native MJCamMusicVolumeDesc nativeGetMusicVolumeDesc();

    private static native int nativeGetPreferredCameraDimensionLevel();

    private native EGLContext nativeGetSDKSharableEGL14EGLContext();

    private native Object nativeGetSDKSharableEGLContext();

    private native boolean nativeIsBeautyAndMakeupDisabled();

    private native void nativeNotifyAIGCTaskDidCompleted();

    private native void nativeNotifyDidModifyFov(float f16);

    private native void nativeNotifyDidSwitchCamera(boolean z16);

    private native void nativeOnExposureValueChecked(int i16);

    private native void nativeOpenAsyncAIGCDraft(String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativePauseBackgroundMusic(int i16);

    private native void nativePausePreviewing(boolean z16, int i16);

    private native void nativeRegisterAIGCBridgeService(MJAIGCBridgeService mJAIGCBridgeService);

    private native void nativeRegisterCDNBridgeService(MJCDNBridgeService mJCDNBridgeService);

    private native void nativeResumeBackgroundMusic(int i16);

    private native void nativeResumePreviewing(int i16);

    private native void nativeSaveAsyncAIGCDraft(String str, int i16);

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

    private native void nativeSetLocationInfo(GeographicInfo geographicInfo, int i16);

    private native void nativeSetMusicVolumeDesc(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, int i16);

    private native void nativeSetRecordingDidFailFunc(int i16);

    private native void nativeSetRecordingTimeDidChangeFunc(int i16);

    private native void nativeSetSegmentationDesc(MJCamSegmentationDesc mJCamSegmentationDesc, int i16);

    private native void nativeSetWeslamLibPath(String str);

    private native void nativeStartExportingVideo(int i16);

    private native void nativeStartExportingVideo(boolean z16, int i16);

    private native void nativeStartPreviewing(MJCamPreviewSettings mJCamPreviewSettings, int i16);

    private native void nativeStartPreviewingWithTemplate(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, String str2, MJCamTemplateOverridingParams mJCamTemplateOverridingParams2, MJCamPreviewSettings mJCamPreviewSettings, int i16);

    private native void nativeStartRecording(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, int i16);

    private native void nativeStopRecording(boolean z16, int i16);

    private native MJAsyncTaskInfo nativeSwitchToTemplate(String str, int i16, int i17);

    private native void nativeTeardown(int i16);

    private native void nativeToggleFaceGender(int i16);

    private native void nativeUpdateAIGCResult(MJAIGCParams mJAIGCParams, int i16);

    private native void nativeUpdateMusicLyrics(MJCamMusicDesc mJCamMusicDesc, int i16);

    private native void nativeUpdateRenderAspectRatio(int i16, int i17, int i18);

    public void A(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeResumePreviewing(iRegisterCallback);
    }

    public void B(String str, g0 g0Var) {
        int iRegisterCallback;
        if (g0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new q0(this, g0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSaveAsyncAIGCDraft(str, iRegisterCallback);
    }

    public void C(MJAudioFrame mJAudioFrame) {
        nativeSendAudioFrame(mJAudioFrame);
    }

    public void D(VideoFrame videoFrame) {
        nativeSendVideoFrame(videoFrame);
    }

    public void E(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetAIGCFinishCallback(iRegisterCallback);
    }

    public void F(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeautyAdjustmentDesc(mJBeautyAdjustmentDesc, iRegisterCallback);
    }

    public void G(boolean z16, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeautyAndMakeupDisabled(z16, iRegisterCallback);
    }

    public void H(a0 a0Var) {
        int iRegisterCallback;
        if (a0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new k0(this, a0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetBeginRequestAIGCFunc(iRegisterCallback);
    }

    public void I(MJExposureCheckParams mJExposureCheckParams) {
        nativeSetExposureCheckParams(mJExposureCheckParams);
    }

    public void J(e0 e0Var) {
        int iRegisterCallback;
        if (e0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new o0(this, e0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeOnExposureValueChecked(iRegisterCallback);
    }

    public void K(qf.d dVar, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFaceGender(dVar.f336401d, iRegisterCallback);
    }

    public void L(MJCamFilterDesc mJCamFilterDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFilterDesc(mJCamFilterDesc, iRegisterCallback);
    }

    public void M(c0 c0Var) {
        int iRegisterCallback;
        if (c0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new m0(this, c0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFirstFrameDidPresentAfterSwitchTemplateFunc(iRegisterCallback);
    }

    public void N(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetFirstFrameDidPresentFunc(iRegisterCallback);
    }

    public void O(d0 d0Var) {
        int iRegisterCallback;
        if (d0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new n0(this, d0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetGestureEventFunc(iRegisterCallback);
    }

    public void P(GeographicInfo geographicInfo, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetLocationInfo(geographicInfo, iRegisterCallback);
    }

    public void Q(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetMusicVolumeDesc(mJCamMusicVolumeDesc, iRegisterCallback);
    }

    public void R(f0 f0Var) {
        int iRegisterCallback;
        if (f0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new p0(this, f0Var, false));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetRecordingTimeDidChangeFunc(iRegisterCallback);
    }

    public void S(SurfaceView surfaceView) {
        if (!(surfaceView instanceof DSRenderView)) {
            NativeLogger.error("MJCamSession", "renderView must be SDK DSRenderView");
            throw new InvalidParameterException("renderView must be SDK DSRenderView");
        }
        if (this.f29410b != null) {
            throw new IllegalStateException("Already a view connected!");
        }
        DSViewProxy dSViewProxy = ((DSRenderView) surfaceView).getDSViewProxy();
        MJError mJErrorNativeConnectToView = nativeConnectToView(dSViewProxy);
        if (mJErrorNativeConnectToView == null) {
            this.f29410b = dSViewProxy;
            return;
        }
        NativeLogger.error("MJCamSession", "Fail to connect to RenderView, " + mJErrorNativeConnectToView.message);
        throw new IllegalStateException("Fail to connect to RenderView, " + mJErrorNativeConnectToView.message);
    }

    public void T(MJCamSegmentationDesc mJCamSegmentationDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeSetSegmentationDesc(mJCamSegmentationDesc, iRegisterCallback);
    }

    public void U(String str) {
        nativeSetWeslamLibPath(str);
    }

    public void V(boolean z16, h0 h0Var) {
        int iRegisterCallback;
        if (h0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new r0(this, h0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartExportingVideo(z16, iRegisterCallback);
    }

    public void W(MJCamPreviewSettings mJCamPreviewSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartPreviewing(mJCamPreviewSettings, iRegisterCallback);
    }

    public void X(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStartRecording(str, mJRecordingSettings, mJAuditCaptureSettings, iRegisterCallback);
    }

    public void Y(boolean z16, h0 h0Var) {
        int iRegisterCallback;
        if (h0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new r0(this, h0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeStopRecording(z16, iRegisterCallback);
    }

    public void Z(b0 b0Var) {
        int iRegisterCallback;
        if (this.f29410b != null) {
            NativeLogger.info("MJCamSession", "nativeDisconnectFromView");
            nativeDisconnectFromView();
            this.f29410b = null;
        }
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeTeardown(iRegisterCallback);
    }

    public void a(z zVar) {
        int iRegisterCallback;
        if (zVar != null) {
            iRegisterCallback = this.f29409a.registerCallback(new j0(this, zVar));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginAdjustSpatialDesc(iRegisterCallback);
    }

    public void a0(MJAIGCParams mJAIGCParams, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeUpdateAIGCResult(mJAIGCParams, iRegisterCallback);
    }

    public void b(MJCamMusicDesc mJCamMusicDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginPlayBackgroundMusic(mJCamMusicDesc, true, iRegisterCallback);
    }

    public void b0(MJCamMusicDesc mJCamMusicDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeUpdateMusicLyrics(mJCamMusicDesc, iRegisterCallback);
    }

    public void c(MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (mJRecordingSettings == null) {
            mJRecordingSettings = MJRecordingSettings.getDefault1080pSettings();
        }
        MJRecordingSettings mJRecordingSettings2 = mJRecordingSettings;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseAssetInput(mJAssetInfo, str, mJRecordingSettings2, mJAuditCaptureSettings, iRegisterCallback);
    }

    public void d(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseCameraInput(iRegisterCallback);
    }

    public void e(String str, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseComponentGroup(str, iRegisterCallback);
    }

    public void f(String str, i0 i0Var) {
        int iRegisterCallback;
        if (i0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new s0(this, i0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseTemplate(str, null, iRegisterCallback);
    }

    public void g(String str, MJCamTemplateOverridingParams mJCamTemplateOverridingParams, i0 i0Var) {
        int iRegisterCallback;
        if (i0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new s0(this, i0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeBeginUseTemplate(str, mJCamTemplateOverridingParams, iRegisterCallback);
    }

    public void h(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeCancelExportingVideo(iRegisterCallback);
    }

    public void i(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeClearComponentGroup(iRegisterCallback);
    }

    public void j(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeClearTemplate(null, iRegisterCallback);
    }

    public void k(MJCamSpatialDesc mJCamSpatialDesc, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeEndAdjustSpatialDesc(mJCamSpatialDesc, iRegisterCallback);
    }

    public void l(VideoFrame videoFrame, String str, boolean z16, y yVar, boolean z17, boolean z18, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeExportPhoto(videoFrame, str, z16, yVar.f29503d, z17, z18, iRegisterCallback);
    }

    public MJCamMusicDesc m() {
        return nativeGetCurrentBackgroundMusicDesc();
    }

    public MJCamMusicVolumeDesc n() {
        return nativeGetMusicVolumeDesc();
    }

    public EGLContext o() {
        return nativeGetSDKSharableEGL14EGLContext();
    }

    public boolean p() {
        return nativeIsBeautyAndMakeupDisabled();
    }

    public void q() {
        nativeNotifyAIGCTaskDidCompleted();
    }

    public void r(float f16) {
        nativeNotifyDidModifyFov(f16);
    }

    public void s(boolean z16) {
        nativeNotifyDidSwitchCamera(z16);
    }

    public void t(String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeOpenAsyncAIGCDraft(str, str2, mJRecordingSettings, mJAuditCaptureSettings, iRegisterCallback);
    }

    public void u(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativePauseBackgroundMusic(iRegisterCallback);
    }

    public void v(boolean z16, b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativePausePreviewing(z16, iRegisterCallback);
    }

    public void w(MJAIGCBridgeService mJAIGCBridgeService) {
        nativeRegisterAIGCBridgeService(mJAIGCBridgeService);
    }

    public void x(MJCDNBridgeService mJCDNBridgeService) {
        nativeRegisterCDNBridgeService(mJCDNBridgeService);
    }

    public void y() {
        this.mHybridData.resetNative();
    }

    public void z(b0 b0Var) {
        int iRegisterCallback;
        if (b0Var != null) {
            iRegisterCallback = this.f29409a.registerCallback(new l0(this, b0Var));
        } else {
            iRegisterCallback = -1;
        }
        nativeResumeBackgroundMusic(iRegisterCallback);
    }
}
