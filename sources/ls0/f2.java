package ls0;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.view.SurfaceView;
import com.tencent.maas.camerafun.MJAIGCParams;
import com.tencent.maas.camerafun.MJAudioFrame;
import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.MJAIGCBridgeService;
import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.camstudio.MJCamFilterDesc;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.camstudio.MJCamMusicVolumeDesc;
import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamResourceManager;
import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.camstudio.MJExposureCheckParams;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class f2 implements zj0.p0 {

    /* renamed from: d */
    public final MJCamSession f299566d;

    /* renamed from: e */
    public final MJCamResourceManager f299567e;

    /* renamed from: f */
    public kotlinx.coroutines.q2 f299568f;

    /* renamed from: g */
    public final kotlinx.coroutines.x0 f299569g;

    /* renamed from: h */
    public volatile kotlinx.coroutines.q2 f299570h;

    /* renamed from: i */
    public boolean f299571i;

    /* renamed from: m */
    public final HashSet f299572m;

    public f2(MJCamSession camSession, MJCamResourceManager camSourceManager) {
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(camSourceManager, "camSourceManager");
        this.f299566d = camSession;
        this.f299567e = camSourceManager;
        this.f299569g = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.f299572m = new HashSet();
    }

    public static final void a(f2 f2Var) {
        f2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "installFirstFrameCallback", null);
        f2Var.f299568f = kotlinx.coroutines.l.d(f2Var.f299569g, null, null, new u1(f2Var, null), 3, null);
    }

    @Override // zj0.p0
    public MJCamMusicVolumeDesc A0() {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getMusicVolumeDesc>> when main call is release", null);
            return new MJCamMusicVolumeDesc(1.0f);
        }
        MJCamMusicVolumeDesc mJCamMusicVolumeDescN = this.f299566d.n();
        return mJCamMusicVolumeDescN == null ? new MJCamMusicVolumeDesc(1.0f) : mJCamMusicVolumeDescN;
    }

    @Override // zj0.p0
    public Object B(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setBeautyAndMakeupDisabled >> " + z16, null);
        return c("1059", new o1(this, z16), continuation);
    }

    @Override // zj0.p0
    public void B0(com.tencent.maas.camstudio.b0 b0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginUseCameraInput", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginUseCameraInput >> when main call is release", null);
        } else {
            this.f299566d.d(b0Var);
        }
    }

    @Override // zj0.p0
    public Object C(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "startRecording", null);
        return c("1033", new c2(this, str, mJRecordingSettings, mJAuditCaptureSettings), continuation);
    }

    @Override // zj0.p0
    public void C0(MJAudioFrame audioFrame) {
        kotlin.jvm.internal.o.g(audioFrame, "audioFrame");
        b("sendAudioFrame", new m1(this, audioFrame));
    }

    @Override // zj0.p0
    public Object D(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadMusic >> " + str, null);
        return c("1039", new w0(this, str, tVar), continuation);
    }

    @Override // zj0.p0
    public void D0() {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "notifyAIGCTaskCompleted >> when main call is release", null);
        } else {
            this.f299566d.q();
        }
    }

    @Override // zj0.p0
    public Object E(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "pausePreview", null);
        return c("1025", new a1(this, z16), continuation);
    }

    @Override // zj0.p0
    public Object F(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearBeautyDesc", null);
        return c("1030", new k0(this), continuation);
    }

    @Override // zj0.p0
    public Object F0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "resumePreview", null);
        return c("1026", new f1(this), continuation);
    }

    @Override // zj0.p0
    public Object G(MJCamPreviewSettings mJCamPreviewSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "startPreview", null);
        return c("1024", new a2(this, mJCamPreviewSettings), continuation);
    }

    @Override // zj0.p0
    public Object G0(GeographicInfo geographicInfo, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setLocationInfo", null);
        return c("1048", new w1(this, geographicInfo), continuation);
    }

    @Override // zj0.p0
    public Object H(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "pauseBackgroundMusic", null);
        return c("1057", new z0(this), continuation);
    }

    @Override // zj0.p0
    public void H0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        b("setWeslamLibPath", new z1(this, path));
    }

    @Override // zj0.p0
    public Object I(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearMusicLyrics", null);
        return c("1054", new n0(this), continuation);
    }

    @Override // zj0.p0
    public int I0(String materialID, long j16, String downloadURL, com.tencent.maas.camstudio.t onProgress, com.tencent.maas.camstudio.q onComplete) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        kotlin.jvm.internal.o.g(downloadURL, "downloadURL");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadMaterial >> " + materialID + ", " + j16 + ", " + downloadURL, null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return this.f299567e.i(materialID, j16, downloadURL, onProgress, onComplete);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasImproveCamManager", "loadMaterial >> when call is release", null);
        return -1;
    }

    @Override // zj0.p0
    public Object J(MJCamSpatialDesc mJCamSpatialDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "endAdjustSpatialDesc >> " + mJCamSpatialDesc, null);
        return c("1056", new p0(this, mJCamSpatialDesc), continuation);
    }

    @Override // zj0.p0
    public EGLContext J0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getSharedEGLContext", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return this.f299566d.o();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getSharedEGLContext>> when main call is release", null);
        return EGL14.EGL_NO_CONTEXT;
    }

    @Override // zj0.p0
    public void K0(SurfaceView renderView) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        b("bindRenderView", new i0(this, renderView));
    }

    @Override // zj0.p0
    public void L(com.tencent.maas.camstudio.d0 onGestureEvent) {
        kotlin.jvm.internal.o.g(onGestureEvent, "onGestureEvent");
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setAIGCFinishCallback >> when main call is release", null);
        } else {
            this.f299566d.O(onGestureEvent);
        }
    }

    @Override // zj0.p0
    public Object L0(List list, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "selectAndLoadMusic >> " + list, null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return j.a("1042", new l1(this, list), continuation);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasImproveCamManager", "1042 >> when call is release", null);
        return null;
    }

    @Override // zj0.p0
    public Object M(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearFilterDesc", null);
        return c("1032", new m0(this), continuation);
    }

    @Override // zj0.p0
    public MJBeautyAdjustmentDesc N(String materialID) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getBeautyDesc >> ".concat(materialID), null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return this.f299567e.c(materialID);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getBeautyDesc>> when main call is release", null);
        return null;
    }

    @Override // zj0.p0
    public Object O(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearBackgroundMusic", null);
        return c("1038", new j0(this), continuation);
    }

    @Override // zj0.p0
    public String P(String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        return null;
    }

    @Override // zj0.p0
    public void Q(MJAIGCBridgeService aigcBridgeService) {
        kotlin.jvm.internal.o.g(aigcBridgeService, "aigcBridgeService");
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "registerAIGCBridgeService >> when main call is release", null);
        } else {
            this.f299566d.w(aigcBridgeService);
        }
    }

    @Override // zj0.p0
    public Object R(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setBeautyDesc", null);
        return c("1029", new p1(this, mJBeautyAdjustmentDesc), continuation);
    }

    @Override // zj0.p0
    public Object S(Continuation continuation) {
        kotlinx.coroutines.q2 q2Var;
        Object objS;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "awaitFirstFrame", null);
        kotlinx.coroutines.q2 q2Var2 = this.f299568f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (q2Var2 != null) {
            boolean z16 = false;
            if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
                z16 = true;
            }
            if (z16 && (q2Var = this.f299568f) != null && (objS = ((kotlinx.coroutines.b3) q2Var).S(continuation)) == uh5.a.f373049d) {
                return objS;
            }
        }
        return f0Var;
    }

    @Override // zj0.p0
    public void T(com.tencent.maas.camstudio.a0 onBeginRequestAIGC) {
        kotlin.jvm.internal.o.g(onBeginRequestAIGC, "onBeginRequestAIGC");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setBeginRequestAIGCFunc", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setBeginRequestAIGCFunc >> when main call is release", null);
        } else {
            this.f299566d.H(onBeginRequestAIGC);
        }
    }

    @Override // zj0.p0
    public Object U(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadBuiltinCommonResources", null);
        return c("1010", new r0(this), continuation);
    }

    @Override // zj0.p0
    public boolean V(com.tencent.maas.material.g materialScene) {
        kotlin.jvm.internal.o.g(materialScene, "materialScene");
        return this.f299572m.contains(materialScene);
    }

    @Override // zj0.p0
    public Object W(MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setSegmentationDesc", null);
        return c("1060", new y1(this, mJCamSegmentationDesc), continuation);
    }

    @Override // zj0.p0
    public void X(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "cancelExportingVideo", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "cancelExportingVideo >> when main call is release", null);
        } else {
            this.f299566d.h(onComplete);
        }
    }

    @Override // zj0.p0
    public int Y(String templateId, com.tencent.maas.camstudio.p loadPriority, com.tencent.maas.camstudio.t onProgress, di5.l onCompletion) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(loadPriority, "loadPriority");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onCompletion, "onCompletion");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadTemplateAsync >> ".concat(templateId), null);
        return this.f299567e.m(templateId, loadPriority, onProgress, new g1(onCompletion));
    }

    @Override // zj0.p0
    public Object Z(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "exportPhoto", null);
        return c("1035", new q0(this, videoFrame, str, z16, yVar, z17, z18), continuation);
    }

    public final void b(String str, di5.a aVar) {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            aVar.invoke();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", str + ">> when main call is release", null);
    }

    @Override // zj0.p0
    public Object b0(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadTemplate >> " + str, null);
        return c("1011", new x0(this, str, pVar, tVar), continuation);
    }

    public final Object c(String str, di5.l lVar, Continuation continuation) {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return j.b(str, lVar, continuation);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasImproveCamManager", str + " >> when call is release", null);
        return Boolean.FALSE;
    }

    @Override // zj0.p0
    public void c0(MJAIGCParams params, com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "updateAIGCResult", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "updateAIGCResult >> when main call is release", null);
        } else {
            this.f299566d.a0(params, onComplete);
        }
    }

    @Override // zj0.p0
    public void d0(VideoFrame videoFrame) {
        kotlin.jvm.internal.o.g(videoFrame, "videoFrame");
        b("sendVideoFrame", new n1(this, videoFrame));
    }

    @Override // zj0.p0
    public Object e0(MJCamFilterDesc mJCamFilterDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setFilterDesc", null);
        return c("1031", new s1(this, mJCamFilterDesc), continuation);
    }

    @Override // zj0.p0
    public Object f0(MJCamPreviewSettings mJCamPreviewSettings, di5.l lVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "startPreview", null);
        return c("1024", new b2(this, mJCamPreviewSettings), continuation);
    }

    @Override // zj0.p0
    public void g0(String draftBundleDirPath, com.tencent.maas.camstudio.g0 onSaveAIGCCraftComplete) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(onSaveAIGCCraftComplete, "onSaveAIGCCraftComplete");
    }

    @Override // zj0.p0
    public Object h0(qf.d dVar, Continuation continuation) {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return c("1051", new r1(this, dVar), continuation);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setFaceGender>> when main call is release", null);
        return Boolean.FALSE;
    }

    @Override // zj0.p0
    public void i(di5.l cb6) {
        kotlin.jvm.internal.o.g(cb6, "cb");
        this.f299566d.M(new v1(cb6));
    }

    @Override // zj0.p0
    public void i0(String draftBundleDirPath, String videoOutputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(videoOutputFilePath, "videoOutputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
    }

    @Override // zj0.p0
    public void j(MJCDNBridgeService cdnBridgeService) {
        kotlin.jvm.internal.o.g(cdnBridgeService, "cdnBridgeService");
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "registerCDNBridgeService >> when main call is release", null);
        } else {
            this.f299566d.x(cdnBridgeService);
        }
    }

    @Override // zj0.p0
    public MJCamMusicDesc k() {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return this.f299566d.m();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getCurrentBackgroundMusic>> when main call is release", null);
        return null;
    }

    @Override // zj0.p0
    public Object k0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "resumeBackgroundMusic", null);
        return c("1058", new e1(this), continuation);
    }

    @Override // zj0.p0
    public MJCamTemplateInfo l(String templateID, long j16) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getTemplateInfo >> " + templateID + ", " + j16, null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (!z16 && !this.f299571i) {
            return this.f299567e.e(templateID, j16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "getTemplateInfo>> when main call is release", null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000f  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l0() {
        /*
            r4 = this;
            kotlinx.coroutines.q2 r0 = r4.f299570h
            r1 = 0
            if (r0 == 0) goto Lf
            kotlinx.coroutines.a r0 = (kotlinx.coroutines.a) r0
            boolean r0 = r0.a()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 != 0) goto L1e
            boolean r0 = r4.f299571i
            if (r0 == 0) goto L17
            goto L1e
        L17:
            com.tencent.maas.camstudio.MJCamSession r0 = r4.f299566d
            boolean r0 = r0.p()
            return r0
        L1e:
            r0 = 0
            java.lang.String r2 = "MicroMsg.MaasImproveCamManager"
            java.lang.String r3 = "isBeautyAndMakeupDisabled>> when main call is release"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.f2.l0():boolean");
    }

    @Override // zj0.p0
    public Object m(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadMaterial >> " + str, null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        if ((q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasImproveCamManager", "loadMaterial >> when call is release", null);
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        } else {
            int iJ = this.f299567e.j(str, tVar, new t0(rVar));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadMaterial >> taskID: " + iJ, null);
            rVar.l(new s0(this, iJ));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // zj0.p0
    public Object n0(Continuation continuation) {
        return oh5.f0.f319900a;
    }

    @Override // zj0.p0
    public Object o(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "updateMusicLyrics", null);
        return c("1053", new e2(this, mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public boolean o0(String templateId, long j16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "isTemplateLoaded: templateId=" + templateId + ", templateVersion=" + j16, null);
        return this.f299567e.g(templateId, j16);
    }

    @Override // zj0.p0
    public Object p(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginAdjustSpatialDesc", null);
        return j.a("1055", new d0(this), continuation);
    }

    @Override // zj0.p0
    public void p0(com.tencent.maas.camstudio.f0 onRecordingTimeChange) {
        kotlin.jvm.internal.o.g(onRecordingTimeChange, "onRecordingTimeChange");
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setRecordingTimeDidChangeFunc >> when main call is release", null);
        } else {
            this.f299566d.R(onRecordingTimeChange);
        }
    }

    @Override // zj0.p0
    public void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadBuiltinCommonResourcesAsync", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "loadBuiltinCommonResourcesAsync >> when main call is release", null);
        } else {
            this.f299567e.h(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object q0(java.lang.String r7, com.tencent.maas.camstudio.MJCamTemplateOverridingParams r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ls0.g0
            if (r0 == 0) goto L13
            r0 = r9
            ls0.g0 r0 = (ls0.g0) r0
            int r1 = r0.f299608i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299608i = r1
            goto L18
        L13:
            ls0.g0 r0 = new ls0.g0
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f299606g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299608i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8a
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "beginUseTemplateV2 >> "
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            java.lang.String r2 = "MicroMsg.MaasImproveCamManager"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r4)
            kotlinx.coroutines.q2 r9 = r6.f299570h
            if (r9 == 0) goto L54
            kotlinx.coroutines.a r9 = (kotlinx.coroutines.a) r9
            boolean r9 = r9.a()
            if (r9 != r3) goto L54
            r9 = r3
            goto L55
        L54:
            r9 = 0
        L55:
            if (r9 != 0) goto L91
            boolean r9 = r6.f299571i
            if (r9 == 0) goto L5c
            goto L91
        L5c:
            long r4 = java.lang.System.currentTimeMillis()
            r0.f299603d = r6
            r0.f299604e = r7
            r0.f299605f = r8
            r0.f299608i = r3
            th5.n r9 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r9.<init>(r0)
            ls0.h0 r0 = new ls0.h0
            r0.<init>(r9, r4)
            if (r8 != 0) goto L7e
            com.tencent.maas.camstudio.MJCamSession r8 = r6.f299566d
            r8.f(r7, r0)
            goto L83
        L7e:
            com.tencent.maas.camstudio.MJCamSession r2 = r6.f299566d
            r2.g(r7, r8, r0)
        L83:
            java.lang.Object r9 = r9.a()
            if (r9 != r1) goto L8a
            return r1
        L8a:
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r7 = r9.getValue()
            return r7
        L91:
            java.lang.String r7 = "beginUseTemplateV2 >> when call is release"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r7, r4)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Exception r7 = new java.lang.Exception
            java.lang.String r8 = "when call is release"
            r7.<init>(r8)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.f2.q0(java.lang.String, com.tencent.maas.camstudio.MJCamTemplateOverridingParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public Object r(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginPlayBackgroundMusic >> " + mJCamMusicDesc.getMusicID(), null);
        return c("1037", new e0(this, mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public Object r0(String str, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginUseComponentGroup", null);
        return c("1049", new f0(this, str), continuation);
    }

    @Override // zj0.p0
    public kotlinx.coroutines.q2 release() {
        this.f299572m.clear();
        if (this.f299570h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "has releaseJob", null);
            return this.f299570h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "release", null);
        this.f299570h = kotlinx.coroutines.l.d(this.f299569g, null, null, new d1(this, null), 3, null);
        return this.f299570h;
    }

    @Override // zj0.p0
    public void s(boolean z16) {
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z17 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z17 = true;
        }
        if (z17 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "notifySwitchCamera >> when main call is release", null);
        } else {
            this.f299566d.s(z16);
        }
    }

    @Override // zj0.p0
    public void s0(MJExposureCheckParams params, com.tencent.maas.camstudio.e0 finishCallback) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(finishCallback, "finishCallback");
        b("setExposureCheck", new q1(this, finishCallback, params));
    }

    @Override // zj0.p0
    public Object t(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, Continuation continuation) {
        Object objC = c("1061", new x1(this, mJCamMusicVolumeDesc), continuation);
        return objC == uh5.a.f373049d ? objC : oh5.f0.f319900a;
    }

    @Override // zj0.p0
    public void t0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "cancelLoad >> " + i16, null);
        this.f299567e.b(i16);
    }

    @Override // zj0.p0
    public void u(float f16) {
        b("notifyHorizontalFOV", new y0(this, f16));
    }

    @Override // zj0.p0
    public Object u0(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "stopRecording", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z17 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z17 = true;
        }
        if (!z17 && !this.f299571i) {
            return j.a("1034", new d2(this, z16), continuation);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "stopRecording>> when main call is release", null);
        return null;
    }

    @Override // zj0.p0
    public Object v0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearTemplate", null);
        return c("1028", new o0(this), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object w(com.tencent.maas.material.g r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ls0.u0
            if (r0 == 0) goto L13
            r0 = r8
            ls0.u0 r0 = (ls0.u0) r0
            int r1 = r0.f300039h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f300039h = r1
            goto L18
        L13:
            ls0.u0 r0 = new ls0.u0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f300037f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f300039h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.f300036e
            com.tencent.maas.material.g r7 = (com.tencent.maas.material.g) r7
            java.lang.Object r0 = r0.f300035d
            ls0.f2 r0 = (ls0.f2) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "loadMaterialPack >> "
            r8.<init>(r2)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "MicroMsg.MaasImproveCamManager"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r4)
            kotlinx.coroutines.q2 r8 = r6.f299570h
            r5 = 0
            if (r8 == 0) goto L5c
            kotlinx.coroutines.a r8 = (kotlinx.coroutines.a) r8
            boolean r8 = r8.a()
            if (r8 != r3) goto L5c
            r5 = r3
        L5c:
            if (r5 != 0) goto L82
            boolean r8 = r6.f299571i
            if (r8 == 0) goto L63
            goto L82
        L63:
            ls0.v0 r8 = new ls0.v0
            r8.<init>(r6, r7)
            r0.f300035d = r6
            r0.f300036e = r7
            r0.f300039h = r3
            java.lang.String r2 = "1044"
            java.lang.Object r8 = ls0.j.a(r2, r8, r0)
            if (r8 != r1) goto L77
            return r1
        L77:
            r0 = r6
        L78:
            com.tencent.maas.material.MJMaterialPack r8 = (com.tencent.maas.material.MJMaterialPack) r8
            if (r8 == 0) goto L81
            java.util.HashSet r0 = r0.f299572m
            r0.add(r7)
        L81:
            return r8
        L82:
            java.lang.String r7 = "loadMaterialPack>> when call is release"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r7, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.f2.w(com.tencent.maas.material.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public void w0(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "setAIGCFinishCallback >> when main call is release", null);
        } else {
            this.f299566d.E(onComplete);
        }
    }

    @Override // zj0.p0
    public void x0(MJMusicInfo musicInfo, String musicFilePath) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(musicFilePath, "musicFilePath");
    }

    @Override // zj0.p0
    public void y(MJAssetInfo assetInfo, String outputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(assetInfo, "assetInfo");
        kotlin.jvm.internal.o.g(outputFilePath, "outputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginUseAssetInput", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        if (z16 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "beginUseAssetInput >> when main call is release", null);
        } else {
            this.f299566d.c(assetInfo, outputFilePath, recordingSettings, mJAuditCaptureSettings, b0Var);
        }
    }

    @Override // zj0.p0
    public Object y0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "clearComponentGroup", null);
        return c("1050", new l0(this), continuation);
    }

    @Override // zj0.p0
    public void z0(boolean z16, com.tencent.maas.camstudio.h0 h0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "startExportingVideo", null);
        kotlinx.coroutines.q2 q2Var = this.f299570h;
        boolean z17 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z17 = true;
        }
        if (z17 || this.f299571i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "startExportingVideo >> when main call is release", null);
        } else {
            this.f299566d.V(z16, h0Var);
        }
    }
}
