package ls0;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceView;
import com.tencent.maas.base.Vec2;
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
import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.camstudio.MJExposureCheckParams;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class vb implements zj0.p0, em0.h {

    /* renamed from: d */
    public kotlinx.coroutines.q2 f300087d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f300088e;

    /* renamed from: f */
    public final HashSet f300089f;

    /* renamed from: g */
    public volatile kotlinx.coroutines.q2 f300090g;

    /* renamed from: h */
    public boolean f300091h;

    /* renamed from: i */
    public MJCamoSession f300092i;

    /* renamed from: m */
    public final ReentrantReadWriteLock.ReadLock f300093m;

    /* renamed from: n */
    public final ReentrantReadWriteLock.WriteLock f300094n;

    /* renamed from: o */
    public final kotlinx.coroutines.flow.i2 f300095o;

    public vb(MJCamoSession camoSession) {
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        this.f300088e = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.f300089f = new HashSet();
        this.f300092i = camoSession;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f300093m = reentrantReadWriteLock.readLock();
        this.f300094n = reentrantReadWriteLock.writeLock();
        this.f300095o = kotlinx.coroutines.flow.h3.a(new oh5.l(em0.g.f222062d, new Bundle()));
    }

    public static final void M0(vb vbVar, di5.l lVar) {
        vbVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "installFirstFrameCallback", null);
        vbVar.f300087d = kotlinx.coroutines.l.d(vbVar.f300088e, null, null, new ib(vbVar, lVar, null), 3, null);
    }

    @Override // zj0.p0
    public MJCamMusicVolumeDesc A0() {
        MJCamMusicVolumeDesc mJCamMusicVolumeDescT;
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getMusicVolumeDesc>> when main call is release", null);
                stateReadLock.unlock();
                mJCamMusicVolumeDescT = null;
            } else {
                mJCamMusicVolumeDescT = mJCamoSession.t();
            }
            return mJCamMusicVolumeDescT == null ? new MJCamMusicVolumeDesc(1.0f) : mJCamMusicVolumeDescT;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object B(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setBeautyAndMakeupDisabled", null);
        return O0("1059", new cb(z16), continuation);
    }

    @Override // zj0.p0
    public void B0(com.tencent.maas.camstudio.b0 b0Var) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.d(b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "beginUseCameraInput>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object C(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "startRecording", null);
        return O0("1033", new rb(str, mJRecordingSettings, mJAuditCaptureSettings), continuation);
    }

    @Override // zj0.p0
    public void C0(MJAudioFrame audioFrame) {
        kotlin.jvm.internal.o.g(audioFrame, "audioFrame");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.T(audioFrame);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "sendAudioFrame>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object D(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadMusic >> " + str, null);
        return O0("1039", new ka(this, str, tVar), continuation);
    }

    @Override // zj0.p0
    public void D0() {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                MJCamoSession mJCamoSession2 = this.f300092i;
                if (mJCamoSession2 != null) {
                    mJCamoSession2.F();
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "notifyAIGCTaskCompleted>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object E(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "pausePreview", null);
        return O0("1025", new oa(z16), continuation);
    }

    @Override // em0.j
    public Object E0(Continuation continuation) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    @Override // zj0.p0
    public Object F(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearBeautyDesc", null);
        return O0("1030", y9.f300191d, continuation);
    }

    @Override // zj0.p0
    public Object F0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "resumePreview", null);
        return O0("1026", ua.f300060d, continuation);
    }

    @Override // zj0.p0
    public Object G(MJCamPreviewSettings mJCamPreviewSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "startPreview", null);
        return O0("1024", new ob(this, mJCamPreviewSettings), continuation);
    }

    @Override // zj0.p0
    public Object G0(GeographicInfo geographicInfo, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setLocationInfo", null);
        return O0("1048", new kb(geographicInfo), continuation);
    }

    @Override // zj0.p0
    public Object H(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "pauseBackgroundMusic", null);
        return O0("1057", na.f299869d, continuation);
    }

    @Override // zj0.p0
    public void H0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.n0(path);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setWeslamLibPath>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object I(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearMusicLyrics", null);
        return O0("1054", ba.f299468d, continuation);
    }

    @Override // zj0.p0
    public int I0(String materialID, long j16, String downloadURL, com.tencent.maas.camstudio.t onProgress, com.tencent.maas.camstudio.q onComplete) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        kotlin.jvm.internal.o.g(downloadURL, "downloadURL");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadMaterial >> " + materialID + ", " + j16 + ", " + downloadURL, null);
        if (N0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamoSession", "loadMaterial >> when call is release", null);
            return -1;
        }
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession == null) {
            return -1;
        }
        return mJCamoSession.A(materialID, j16, downloadURL, onProgress, onComplete);
    }

    @Override // zj0.p0
    public Object J(MJCamSpatialDesc mJCamSpatialDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "endAdjustSpatialDesc >> " + mJCamSpatialDesc, null);
        return O0("1056", new da(mJCamSpatialDesc), continuation);
    }

    @Override // zj0.p0
    public EGLContext J0() {
        EGLContext eGLContext;
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getSharedEGLContext>> when main call is release", null);
                stateReadLock.unlock();
                eGLContext = null;
            } else {
                eGLContext = EGL14.EGL_NO_CONTEXT;
            }
            return eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void K0(SurfaceView renderView) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.l0(renderView);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "bindRenderView>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void L(com.tencent.maas.camstudio.d0 onGestureEvent) {
        kotlin.jvm.internal.o.g(onGestureEvent, "onGestureEvent");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.g0(onGestureEvent);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setGestureEventCallback>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object L0(List list, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "selectAndLoadMusic >> " + list, null);
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            if (N0()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamoSession", "1042 >> when call is release", null);
                return null;
            }
            stateReadLock.unlock();
            return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f300088e).f293145d, new bb(this, list, null), continuation);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object M(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearFilterDesc", null);
        return O0("1032", aa.f299440d, continuation);
    }

    @Override // zj0.p0
    public MJBeautyAdjustmentDesc N(String materialID) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getBeautyDesc >> ".concat(materialID), null);
        if (N0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getBeautyDesc>> when main call is release", null);
            return null;
        }
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession != null) {
            return mJCamoSession.p(materialID);
        }
        return null;
    }

    public final boolean N0() {
        kotlinx.coroutines.q2 q2Var = this.f300090g;
        return (q2Var != null && q2Var.a()) || this.f300091h;
    }

    @Override // zj0.p0
    public Object O(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearBackgroundMusic", null);
        return O0("1038", x9.f300167d, continuation);
    }

    public final Object O0(String str, di5.p pVar, Continuation continuation) {
        return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f300088e).f293145d, new ma(this, str, pVar, null), continuation);
    }

    @Override // zj0.p0
    public String P(String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                return mJCamoSession.s(musicId);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getMusicFilePath>> when main call is release", null);
            return null;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void Q(MJAIGCBridgeService aigcBridgeService) {
        kotlin.jvm.internal.o.g(aigcBridgeService, "aigcBridgeService");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.L(aigcBridgeService);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "registerAIGCBridgeService>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object R(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setBeautyDesc", null);
        return O0("1029", new db(mJBeautyAdjustmentDesc), continuation);
    }

    @Override // zj0.p0
    public Object S(Continuation continuation) {
        kotlinx.coroutines.q2 q2Var;
        Object objS;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "awaitFirstFrame", null);
        kotlinx.coroutines.q2 q2Var2 = this.f300087d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (q2Var2 != null) {
            boolean z16 = false;
            if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
                z16 = true;
            }
            if (z16 && (q2Var = this.f300087d) != null && (objS = ((kotlinx.coroutines.b3) q2Var).S(continuation)) == uh5.a.f373049d) {
                return objS;
            }
        }
        return f0Var;
    }

    @Override // zj0.p0
    public void T(com.tencent.maas.camstudio.a0 onBeginRequestAIGC) {
        kotlin.jvm.internal.o.g(onBeginRequestAIGC, "onBeginRequestAIGC");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.Y(onBeginRequestAIGC);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setBeginRequestAIGCFunc>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object U(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadBuiltinCommonResources", null);
        return O0("1010", fa.f299590d, continuation);
    }

    @Override // zj0.p0
    public boolean V(com.tencent.maas.material.g materialScene) {
        kotlin.jvm.internal.o.g(materialScene, "materialScene");
        return this.f300089f.contains(materialScene);
    }

    @Override // zj0.p0
    public Object W(MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation) {
        return O0("1060", new mb(mJCamSegmentationDesc), continuation);
    }

    @Override // zj0.p0
    public void X(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.i(onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "cancelExportingVideo>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public int Y(String templateId, com.tencent.maas.camstudio.p loadPriority, com.tencent.maas.camstudio.t onProgress, di5.l onCompletion) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(loadPriority, "loadPriority");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onCompletion, "onCompletion");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadTemplate>> when main call is release", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadTemplateAsync >> ".concat(templateId), null);
                MJCamoSession mJCamoSession2 = this.f300092i;
                numValueOf = mJCamoSession2 != null ? Integer.valueOf(mJCamoSession2.E(templateId, loadPriority, onProgress, new va(onCompletion))) : null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return -1;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object Z(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "exportPhoto", null);
        return O0("1035", new ea(videoFrame, str, z16, yVar, z17, z18), continuation);
    }

    @Override // em0.j
    public void a() {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.x0(false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "onZoomOut>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0013  */
    @Override // em0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a0(boolean r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ls0.tb
            if (r0 == 0) goto L13
            r0 = r9
            ls0.tb r0 = (ls0.tb) r0
            int r1 = r0.f300032g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f300032g = r1
            goto L18
        L13:
            ls0.tb r0 = new ls0.tb
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f300030e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f300032g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r8 = r0.f300029d
            java.util.concurrent.locks.Lock r8 = (java.util.concurrent.locks.Lock) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2d
            goto L7b
        L2d:
            r9 = move-exception
            goto L90
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = "stateReadLock"
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r7.f300093m
            kotlin.jvm.internal.o.f(r2, r9)
            r2.lock()
            com.tencent.maas.camstudio.MJCamoSession r9 = r7.f300092i     // Catch: java.lang.Throwable -> L8e
            boolean r5 = r7.N0()     // Catch: java.lang.Throwable -> L8e
            if (r5 != 0) goto L82
            if (r9 != 0) goto L4f
            goto L82
        L4f:
            r5 = 0
            if (r8 != 0) goto L54
            r6 = r4
            goto L55
        L54:
            r6 = r5
        L55:
            r9.t0(r6)     // Catch: java.lang.Throwable -> L8e
            android.os.Bundle r9 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8e
            r9.<init>()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r6 = "camera_boolean"
            if (r8 != 0) goto L62
            r5 = r4
        L62:
            r9.putBoolean(r6, r5)     // Catch: java.lang.Throwable -> L8e
            kotlinx.coroutines.flow.i2 r8 = r7.f300095o     // Catch: java.lang.Throwable -> L8e
            oh5.l r5 = new oh5.l     // Catch: java.lang.Throwable -> L8e
            em0.g r6 = em0.g.f222064f     // Catch: java.lang.Throwable -> L8e
            r5.<init>(r6, r9)     // Catch: java.lang.Throwable -> L8e
            r0.f300029d = r2     // Catch: java.lang.Throwable -> L8e
            r0.f300032g = r4     // Catch: java.lang.Throwable -> L8e
            kotlinx.coroutines.flow.g3 r8 = (kotlinx.coroutines.flow.g3) r8     // Catch: java.lang.Throwable -> L7f
            r8.emit(r5, r0)     // Catch: java.lang.Throwable -> L7f
            if (r3 != r1) goto L7a
            return r1
        L7a:
            r8 = r2
        L7b:
            r8.unlock()
            goto L8d
        L7f:
            r8 = move-exception
            r9 = r8
            goto L8f
        L82:
            java.lang.String r8 = "MicroMsg.MaasSafeCamoSession"
            java.lang.String r9 = "setUpCamera>> when main call is release"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r0)     // Catch: java.lang.Throwable -> L8e
            r2.unlock()
        L8d:
            return r3
        L8e:
            r9 = move-exception
        L8f:
            r8 = r2
        L90:
            r8.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.vb.a0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // em0.j
    public void b() {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.x0(true);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "onZoomIn>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object b0(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadTemplate >> " + str, null);
        return O0("1011", new la(str, pVar, tVar), continuation);
    }

    @Override // em0.j
    public int c(int i16) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return 0;
    }

    @Override // zj0.p0
    public void c0(MJAIGCParams params, com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.v0(params, onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "updateAIGCResult>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.h
    public void d() {
    }

    @Override // zj0.p0
    public void d0(VideoFrame videoFrame) {
        kotlin.jvm.internal.o.g(videoFrame, "videoFrame");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.U(videoFrame);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "sendVideoFrame>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public void e(boolean z16) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.f0(z16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "switchFlash>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object e0(MJCamFilterDesc mJCamFilterDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setFilterDesc", null);
        return O0("1031", new fb(mJCamFilterDesc), continuation);
    }

    @Override // em0.j
    public Object f(int i16, Continuation continuation) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return Boolean.TRUE;
    }

    @Override // zj0.p0
    public Object f0(MJCamPreviewSettings mJCamPreviewSettings, di5.l lVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "startPreview", null);
        return O0("1024", new qb(this, lVar, mJCamPreviewSettings), continuation);
    }

    @Override // em0.j
    public boolean g(float f16) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return true;
    }

    @Override // zj0.p0
    public void g0(String draftBundleDirPath, com.tencent.maas.camstudio.g0 onSaveAIGCCraftComplete) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(onSaveAIGCCraftComplete, "onSaveAIGCCraftComplete");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.R(draftBundleDirPath, onSaveAIGCCraftComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "saveAsyncAIGCDraft>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public kotlinx.coroutines.flow.e3 getCameraState() {
        return kotlinx.coroutines.flow.l.b(this.f300095o);
    }

    @Override // em0.j
    public Float getHorizontalViewAngle() {
        Float fValueOf;
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getHorizontalViewAngle>> when main call is release", null);
                stateReadLock.unlock();
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(mJCamoSession.r());
            }
            return fValueOf == null ? Float.valueOf(0.0f) : fValueOf;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public void h(float f16, float f17) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.o(new Vec2(f16, f17));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setUpCamera>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object h0(qf.d dVar, Continuation continuation) {
        return O0("1051", new eb(dVar), continuation);
    }

    @Override // zj0.p0
    public void i(di5.l cb6) {
        kotlin.jvm.internal.o.g(cb6, "cb");
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession != null) {
            mJCamoSession.d0(new jb(cb6));
        }
    }

    @Override // zj0.p0
    public void i0(String draftBundleDirPath, String videoOutputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(videoOutputFilePath, "videoOutputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.I(draftBundleDirPath, videoOutputFilePath, recordingSettings, mJAuditCaptureSettings, b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "openAsyncAIGCDraft>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void j(MJCDNBridgeService cdnBridgeService) {
        kotlin.jvm.internal.o.g(cdnBridgeService, "cdnBridgeService");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.M(cdnBridgeService);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "registerCDNBridgeService>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public MJCamMusicDesc k() {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                return mJCamoSession.q();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getCurrentBackgroundMusic>> when main call is release", null);
            return null;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object k0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "resumeBackgroundMusic", null);
        return O0("1058", ta.f300028d, continuation);
    }

    @Override // zj0.p0
    public MJCamTemplateInfo l(String templateID, long j16) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getTemplateInfo >> " + templateID + ", " + j16, null);
        if (N0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "getTemplateInfo>> when main call is release", null);
            return null;
        }
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession != null) {
            return mJCamoSession.w(templateID, j16);
        }
        return null;
    }

    @Override // zj0.p0
    public boolean l0() {
        Boolean boolValueOf;
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "isBeautyAndMakeupDisabled>> when main call is release", null);
                stateReadLock.unlock();
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(mJCamoSession.x());
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object m(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadMaterial >> " + str, null);
        if (N0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasSafeCamoSession", "loadMaterial >> when call is release", null);
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        } else {
            MJCamoSession mJCamoSession = this.f300092i;
            Integer num = mJCamoSession != null ? new Integer(mJCamoSession.B(str, tVar, new ha(rVar))) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadMaterial >> taskID: " + num, null);
            rVar.l(new ga(num, this));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // em0.j
    public void m0(androidx.lifecycle.y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
    }

    @Override // em0.j
    public void n(Context context, am0.h setting) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(setting, "setting");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setUpCamera>> when main call is release", null);
            }
        } finally {
            stateReadLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n0(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ls0.sa
            if (r0 == 0) goto L13
            r0 = r6
            ls0.sa r0 = (ls0.sa) r0
            int r1 = r0.f299998f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299998f = r1
            goto L18
        L13:
            ls0.sa r0 = new ls0.sa
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f299996d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299998f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L4e
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L4e
            kotlinx.coroutines.q2 r6 = r5.release()     // Catch: java.lang.Throwable -> L4e
            if (r6 == 0) goto L49
            r0.f299998f = r4     // Catch: java.lang.Throwable -> L4e
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r6 = r6.S(r0)     // Catch: java.lang.Throwable -> L4e
            if (r6 != r1) goto L47
            return r1
        L47:
            r6 = r3
            goto L4a
        L49:
            r6 = 0
        L4a:
            kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> L4e
            goto L58
        L4e:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m311constructorimpl(r6)
        L58:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.vb.n0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public Object o(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "updateMusicLyrics", null);
        return O0("1053", new ub(mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public boolean o0(String templateId, long j16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "isTemplateLoaded: templateId=" + templateId + ", templateVersion=" + j16, null);
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession == null) {
            return false;
        }
        return mJCamoSession.y(templateId, j16);
    }

    @Override // zj0.p0
    public Object p(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "beginAdjustSpatialDesc", null);
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession == null) {
            return null;
        }
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        mJCamoSession.a(new r9(new g(nVar, "1055", System.currentTimeMillis())));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // zj0.p0
    public void p0(com.tencent.maas.camstudio.f0 onRecordingTimeChange) {
        kotlin.jvm.internal.o.g(onRecordingTimeChange, "onRecordingTimeChange");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.k0(onRecordingTimeChange);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setRecordingTimeDidChangeFunc>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadBuiltinCommonResourcesAsync", null);
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            if (N0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "loadBuiltinCommonResourcesAsync >> when main call is release", null);
                return;
            }
            MJCamoSession mJCamoSession = this.f300092i;
            if (mJCamoSession != null) {
                mJCamoSession.z(null);
            }
        } finally {
            stateReadLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object q0(java.lang.String r6, com.tencent.maas.camstudio.MJCamTemplateOverridingParams r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ls0.u9
            if (r0 == 0) goto L13
            r0 = r8
            ls0.u9 r0 = (ls0.u9) r0
            int r1 = r0.f300059f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f300059f = r1
            goto L18
        L13:
            ls0.u9 r0 = new ls0.u9
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f300057d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f300059f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.x0 r8 = r5.f300088e
            kotlinx.coroutines.internal.h r8 = (kotlinx.coroutines.internal.h) r8
            th5.l r8 = r8.f293145d
            ls0.w9 r2 = new ls0.w9
            r4 = 0
            r2.<init>(r6, r5, r7, r4)
            r0.f300059f = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.vb.q0(java.lang.String, com.tencent.maas.camstudio.MJCamTemplateOverridingParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public Object r(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "beginPlayBackgroundMusic >> " + mJCamMusicDesc.getMusicID(), null);
        return O0("1037", new s9(mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public Object r0(String str, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "beginUseComponentGroup", null);
        return O0("1049", new t9(str), continuation);
    }

    @Override // zj0.p0
    public kotlinx.coroutines.q2 release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "release", null);
        ReentrantReadWriteLock.WriteLock stateWriteLock = this.f300094n;
        kotlin.jvm.internal.o.f(stateWriteLock, "stateWriteLock");
        stateWriteLock.lock();
        try {
            if (!this.f300091h && this.f300090g == null) {
                this.f300091h = true;
                this.f300089f.clear();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    kotlinx.coroutines.y0.e(this.f300088e, null, 1, null);
                    Result.m311constructorimpl(oh5.f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                MJCamoSession mJCamoSession = this.f300092i;
                if (mJCamoSession == null) {
                    return null;
                }
                this.f300092i = null;
                this.f300090g = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new ra(mJCamoSession, null), 2, null);
                return this.f300090g;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "has releaseJob", null);
            return this.f300090g;
        } finally {
            stateWriteLock.unlock();
        }
    }

    @Override // zj0.p0
    public void s(boolean z16) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.H(z16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "notifySwitchCamera>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void s0(MJExposureCheckParams params, com.tencent.maas.camstudio.e0 finishCallback) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(finishCallback, "finishCallback");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.a0(finishCallback);
                mJCamoSession.Z(params);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setExposureCheck>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public void setCameraViewRatio(em0.f ratio) {
        kotlin.jvm.internal.o.g(ratio, "ratio");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // ql0.b0
    public void setCustomRender(ql0.c cVar) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // em0.j
    public void setLightTorch(boolean z16) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.h0(z16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setUpCamera>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public void switchCamera() {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (N0() || mJCamoSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "switchCamera>> when main call is release", null);
            }
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object t(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, Continuation continuation) {
        Object objO0 = O0("1060", new lb(mJCamMusicVolumeDesc), continuation);
        return objO0 == uh5.a.f373049d ? objO0 : oh5.f0.f319900a;
    }

    @Override // zj0.p0
    public void t0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "cancelLoad >> " + i16, null);
        MJCamoSession mJCamoSession = this.f300092i;
        if (mJCamoSession != null) {
            mJCamoSession.j(i16);
        }
    }

    @Override // zj0.p0
    public void u(float f16) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.G(f16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "notifyHorizontalFOV>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object u0(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "stopRecording", null);
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            if (N0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "stopRecording>> when main call is release", null);
                return null;
            }
            stateReadLock.unlock();
            MJCamoSession mJCamoSession = this.f300092i;
            if (mJCamoSession == null) {
                return null;
            }
            sb sbVar = new sb(z16);
            th5.n nVar = new th5.n(uh5.f.b(continuation));
            sbVar.invoke(mJCamoSession, new g(nVar, "1034", System.currentTimeMillis()));
            Object objA = nVar.a();
            uh5.a aVar = uh5.a.f373049d;
            return objA;
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public Object v(int i16, int i17, int i18, String str, boolean z16, Continuation continuation) {
        return new Integer(-1);
    }

    @Override // zj0.p0
    public Object v0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearTemplate", null);
        return O0("1028", ca.f299508d, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object w(com.tencent.maas.material.g r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ls0.ia
            if (r0 == 0) goto L13
            r0 = r7
            ls0.ia r0 = (ls0.ia) r0
            int r1 = r0.f299702h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299702h = r1
            goto L18
        L13:
            ls0.ia r0 = new ls0.ia
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f299700f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299702h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f299699e
            com.tencent.maas.material.g r6 = (com.tencent.maas.material.g) r6
            java.lang.Object r0 = r0.f299698d
            ls0.vb r0 = (ls0.vb) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6f
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "loadMaterialPack >> "
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "MicroMsg.MaasSafeCamoSession"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r4)
            boolean r7 = r5.N0()
            if (r7 == 0) goto L5a
            java.lang.String r6 = "loadMaterialPack>> when call is release"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r6, r4)
            return r4
        L5a:
            ls0.ja r7 = new ls0.ja
            r7.<init>(r5, r6)
            r0.f299698d = r5
            r0.f299699e = r6
            r0.f299702h = r3
            java.lang.String r2 = "1044"
            java.lang.Object r7 = ls0.j.a(r2, r7, r0)
            if (r7 != r1) goto L6e
            return r1
        L6e:
            r0 = r5
        L6f:
            com.tencent.maas.material.MJMaterialPack r7 = (com.tencent.maas.material.MJMaterialPack) r7
            if (r7 == 0) goto L78
            java.util.HashSet r0 = r0.f300089f
            r0.add(r6)
        L78:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.vb.w(com.tencent.maas.material.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public void w0(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.V(onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "setAIGCFinishCallback>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // em0.j
    public Object x(int i16, int i17, int i18, boolean z16, Continuation continuation) {
        return new oh5.l(new Integer(-1), null);
    }

    @Override // zj0.p0
    public void x0(MJMusicInfo musicInfo, String musicFilePath) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(musicFilePath, "musicFilePath");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.N(musicInfo, musicFilePath);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "registerLocalMusic>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public void y(MJAssetInfo assetInfo, String outputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(assetInfo, "assetInfo");
        kotlin.jvm.internal.o.g(outputFilePath, "outputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.c(assetInfo, outputFilePath, recordingSettings, mJAuditCaptureSettings, b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "beginUseAssetInput>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object y0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "clearComponentGroup", null);
        return O0("1050", z9.f300216d, continuation);
    }

    @Override // em0.h
    public void z(Surface surface, Integer num, Integer num2) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    @Override // zj0.p0
    public void z0(boolean z16, com.tencent.maas.camstudio.h0 h0Var) {
        ReentrantReadWriteLock.ReadLock stateReadLock = this.f300093m;
        kotlin.jvm.internal.o.f(stateReadLock, "stateReadLock");
        stateReadLock.lock();
        try {
            MJCamoSession mJCamoSession = this.f300092i;
            if (!N0() && mJCamoSession != null) {
                mJCamoSession.o0(z16, h0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "startExportingVideo>> when main call is release", null);
        } finally {
            stateReadLock.unlock();
        }
    }
}
