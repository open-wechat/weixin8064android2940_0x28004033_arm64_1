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
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class q9 implements zj0.p0 {

    /* renamed from: d */
    public final MJCamResourceManager f299948d;

    /* renamed from: e */
    public kotlinx.coroutines.q2 f299949e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f299950f;

    /* renamed from: g */
    public final HashSet f299951g;

    /* renamed from: h */
    public volatile kotlinx.coroutines.q2 f299952h;

    /* renamed from: i */
    public boolean f299953i;

    /* renamed from: m */
    public MJCamSession f299954m;

    /* renamed from: n */
    public final ReentrantReadWriteLock.ReadLock f299955n;

    /* renamed from: o */
    public final ReentrantReadWriteLock.WriteLock f299956o;

    public q9(MJCamSession camSession, MJCamResourceManager camSourceManager) {
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(camSourceManager, "camSourceManager");
        this.f299948d = camSourceManager;
        this.f299950f = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.f299951g = new HashSet();
        this.f299954m = camSession;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f299955n = reentrantReadWriteLock.readLock();
        this.f299956o = reentrantReadWriteLock.writeLock();
    }

    public static final boolean a(q9 q9Var) {
        kotlinx.coroutines.q2 q2Var = q9Var.f299952h;
        return (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) || q9Var.f299953i;
    }

    public static final void b(q9 q9Var, di5.l lVar) {
        q9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "installFirstFrameCallback", null);
        q9Var.f299949e = kotlinx.coroutines.l.d(q9Var.f299950f, null, null, new f9(q9Var, lVar, null), 3, null);
    }

    @Override // zj0.p0
    public MJCamMusicVolumeDesc A0() {
        MJCamMusicVolumeDesc mJCamMusicVolumeDescN = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getMusicVolumeDesc", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getMusicVolumeDesc>> when main call is release", null);
            } else {
                mJCamMusicVolumeDescN = mJCamSession.n();
            }
            return mJCamMusicVolumeDescN == null ? new MJCamMusicVolumeDesc(1.0f) : mJCamMusicVolumeDescN;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object B(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setBeautyAndMakeupDisabled", null);
        return c("1059", new z8(z16), continuation);
    }

    @Override // zj0.p0
    public void B0(com.tencent.maas.camstudio.b0 b0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginUseCameraInput", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.d(b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginUseCameraInput>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object C(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "startRecording", null);
        return c("1033", new m9(str, mJRecordingSettings, mJAuditCaptureSettings), continuation);
    }

    @Override // zj0.p0
    public void C0(MJAudioFrame audioFrame) {
        kotlin.jvm.internal.o.g(audioFrame, "audioFrame");
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.C(audioFrame);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "sendAudioFrame>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object D(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadMusic >> " + str, null);
        return c("1039", new h8(this, str, tVar), continuation);
    }

    @Override // zj0.p0
    public void D0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifyAIGCTaskCompleted", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.q();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifyAIGCTaskCompleted>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object E(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "pausePreview", null);
        return c("1025", new m8(z16), continuation);
    }

    @Override // zj0.p0
    public Object F(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearBeautyDesc", null);
        return c("1030", w7.f300132d, continuation);
    }

    @Override // zj0.p0
    public Object F0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "resumePreview", null);
        return c("1026", s8.f299994d, continuation);
    }

    @Override // zj0.p0
    public Object G(MJCamPreviewSettings mJCamPreviewSettings, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "startPreview", null);
        return c("1024", new k9(this, mJCamPreviewSettings), continuation);
    }

    @Override // zj0.p0
    public Object G0(GeographicInfo geographicInfo, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setLocationInfo", null);
        return c("1048", new h9(geographicInfo), continuation);
    }

    @Override // zj0.p0
    public Object H(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "pauseBackgroundMusic", null);
        return c("1057", l8.f299799d, continuation);
    }

    @Override // zj0.p0
    public void H0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setWeslamLibPath", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.U(path);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setWeslamLibPath>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object I(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearMusicLyrics", null);
        return c("1054", z7.f300214d, continuation);
    }

    @Override // zj0.p0
    public int I0(String materialID, long j16, String downloadURL, com.tencent.maas.camstudio.t onProgress, com.tencent.maas.camstudio.q onComplete) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        kotlin.jvm.internal.o.g(downloadURL, "downloadURL");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        Integer numValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadMaterialAsync", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadMaterialAsync>> when main call is release", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadMaterial >> " + materialID + ", " + j16 + ", " + downloadURL, null);
                numValueOf = Integer.valueOf(this.f299948d.i(materialID, j16, downloadURL, onProgress, onComplete));
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return -1;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object J(MJCamSpatialDesc mJCamSpatialDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "endAdjustSpatialDesc >> " + mJCamSpatialDesc, null);
        return c("1056", new b8(mJCamSpatialDesc), continuation);
    }

    @Override // zj0.p0
    public EGLContext J0() {
        EGLContext eGLContextO = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getSharedEGLContext", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getSharedEGLContext>> when main call is release", null);
            } else {
                eGLContextO = mJCamSession.o();
            }
            return eGLContextO == null ? EGL14.EGL_NO_CONTEXT : eGLContextO;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void K0(SurfaceView renderView) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "bindRenderView", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.S(renderView);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "bindRenderView>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void L(com.tencent.maas.camstudio.d0 onGestureEvent) {
        kotlin.jvm.internal.o.g(onGestureEvent, "onGestureEvent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setGestureEventCallback", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.O(onGestureEvent);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setGestureEventCallback>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object L0(List list, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "selectAndLoadMusic >> " + list, null);
        return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f299950f).f293145d, new j8(this, "1042", new y8(this, list), null), continuation);
    }

    @Override // zj0.p0
    public Object M(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearFilterDesc", null);
        return c("1032", y7.f300188d, continuation);
    }

    @Override // zj0.p0
    public MJBeautyAdjustmentDesc N(String materialID) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getBeautyDesc", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getBeautyDesc >> ".concat(materialID), null);
                return this.f299948d.c(materialID);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getBeautyDesc>> when main call is release", null);
            return null;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object O(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearBackgroundMusic", null);
        return c("1038", v7.f300082d, continuation);
    }

    @Override // zj0.p0
    public String P(String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        String strD = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getMusicFilePath", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getMusicFilePath>> when main call is release", null);
            } else {
                strD = this.f299948d.d(musicId);
            }
            return strD;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void Q(MJAIGCBridgeService aigcBridgeService) {
        kotlin.jvm.internal.o.g(aigcBridgeService, "aigcBridgeService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerAIGCBridgeService", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.w(aigcBridgeService);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerAIGCBridgeService>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object R(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setBeautyDesc", null);
        return c("1029", new a9(mJBeautyAdjustmentDesc), continuation);
    }

    @Override // zj0.p0
    public Object S(Continuation continuation) {
        kotlinx.coroutines.q2 q2Var;
        Object objS;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "awaitFirstFrame", null);
        kotlinx.coroutines.q2 q2Var2 = this.f299949e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (q2Var2 != null) {
            boolean z16 = false;
            if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
                z16 = true;
            }
            if (z16 && (q2Var = this.f299949e) != null && (objS = ((kotlinx.coroutines.b3) q2Var).S(continuation)) == uh5.a.f373049d) {
                return objS;
            }
        }
        return f0Var;
    }

    @Override // zj0.p0
    public void T(com.tencent.maas.camstudio.a0 onBeginRequestAIGC) {
        kotlin.jvm.internal.o.g(onBeginRequestAIGC, "onBeginRequestAIGC");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setBeginRequestAIGCFunc", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.H(onBeginRequestAIGC);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setBeginRequestAIGCFunc>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object U(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadBuiltinCommonResources", null);
        return c("1010", new d8(this), continuation);
    }

    @Override // zj0.p0
    public boolean V(com.tencent.maas.material.g materialScene) {
        kotlin.jvm.internal.o.g(materialScene, "materialScene");
        return this.f299951g.contains(materialScene);
    }

    @Override // zj0.p0
    public Object W(MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setSegmentationDesc", null);
        return c("1060", new j9(mJCamSegmentationDesc), continuation);
    }

    @Override // zj0.p0
    public void X(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "cancelExportingVideo", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.h(onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "cancelExportingVideo>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public int Y(String templateId, com.tencent.maas.camstudio.p loadPriority, com.tencent.maas.camstudio.t onProgress, di5.l onCompletion) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(loadPriority, "loadPriority");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onCompletion, "onCompletion");
        Integer numValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadTemplate", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadTemplate>> when main call is release", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadTemplateAsync >> ".concat(templateId), null);
                numValueOf = Integer.valueOf(this.f299948d.m(templateId, loadPriority, onProgress, new t8(onCompletion)));
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return -1;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object Z(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "exportPhoto", null);
        return c("1035", new c8(videoFrame, str, z16, yVar, z17, z18), continuation);
    }

    @Override // zj0.p0
    public Object b0(String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadTemplate >> " + str, null);
        return c("1011", new i8(this, str, pVar, tVar), continuation);
    }

    public final Object c(String str, di5.p pVar, Continuation continuation) {
        return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f299950f).f293145d, new k8(this, str, pVar, null), continuation);
    }

    @Override // zj0.p0
    public void c0(MJAIGCParams params, com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "updateAIGCResult", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.a0(params, onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "updateAIGCResult>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void d0(VideoFrame videoFrame) {
        kotlin.jvm.internal.o.g(videoFrame, "videoFrame");
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.D(videoFrame);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "sendVideoFrame>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object e0(MJCamFilterDesc mJCamFilterDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setFilterDesc", null);
        return c("1031", new c9(mJCamFilterDesc), continuation);
    }

    @Override // zj0.p0
    public Object f0(MJCamPreviewSettings mJCamPreviewSettings, di5.l lVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "startPreview", null);
        return c("1024", new l9(this, lVar, mJCamPreviewSettings), continuation);
    }

    @Override // zj0.p0
    public void g0(String draftBundleDirPath, com.tencent.maas.camstudio.g0 onSaveAIGCCraftComplete) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(onSaveAIGCCraftComplete, "onSaveAIGCCraftComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "saveAsyncAIGCDraft", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.B(draftBundleDirPath, onSaveAIGCCraftComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "saveAsyncAIGCDraft>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object h0(qf.d dVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setFaceGender >> " + dVar, null);
        return c("1051", new b9(dVar), continuation);
    }

    @Override // zj0.p0
    public void i(di5.l cb6) {
        kotlin.jvm.internal.o.g(cb6, "cb");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setFirstFrameCallbackAfterSwitchTemplate", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.M(new g9(cb6));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setFirstFrameCallbackAfterSwitchTemplate>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void i0(String draftBundleDirPath, String videoOutputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
        kotlin.jvm.internal.o.g(videoOutputFilePath, "videoOutputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "openAsyncAIGCDraft", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.t(draftBundleDirPath, videoOutputFilePath, recordingSettings, mJAuditCaptureSettings, b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "openAsyncAIGCDraft>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void j(MJCDNBridgeService cdnBridgeService) {
        kotlin.jvm.internal.o.g(cdnBridgeService, "cdnBridgeService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerCDNBridgeService", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.x(cdnBridgeService);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerCDNBridgeService>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public MJCamMusicDesc k() {
        MJCamMusicDesc mJCamMusicDescM = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getCurrentBackgroundMusic", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getCurrentBackgroundMusic>> when main call is release", null);
            } else {
                mJCamMusicDescM = mJCamSession.m();
            }
            return mJCamMusicDescM;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object k0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "resumeBackgroundMusic", null);
        return c("1058", r8.f299970d, continuation);
    }

    @Override // zj0.p0
    public MJCamTemplateInfo l(String templateID, long j16) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        MJCamTemplateInfo mJCamTemplateInfoE = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getTemplateInfo", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getTemplateInfo>> when main call is release", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "getTemplateInfo >> " + templateID + ", " + j16, null);
                mJCamTemplateInfoE = this.f299948d.e(templateID, j16);
            }
            return mJCamTemplateInfoE;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public boolean l0() {
        Boolean boolValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "isBeautyAndMakeupDisabled", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "isBeautyAndMakeupDisabled>> when main call is release", null);
            } else {
                boolValueOf = Boolean.valueOf(mJCamSession.p());
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object m(String str, com.tencent.maas.camstudio.t tVar, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadMaterial >> " + str, null);
        return c("1045", new e8(this, str, tVar), continuation);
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
            boolean r0 = r6 instanceof ls0.q8
            if (r0 == 0) goto L13
            r0 = r6
            ls0.q8 r0 = (ls0.q8) r0
            int r1 = r0.f299947f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299947f = r1
            goto L18
        L13:
            ls0.q8 r0 = new ls0.q8
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f299945d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299947f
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
            r0.f299947f = r4     // Catch: java.lang.Throwable -> L4e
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
        throw new UnsupportedOperationException("Method not decompiled: ls0.q9.n0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public Object o(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "updateMusicLyrics", null);
        return c("1053", new p9(mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public boolean o0(String templateId, long j16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        Boolean boolValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "isTemplateLoaded", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (a(this) || mJCamSession == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "isTemplateLoaded>> when main call is release", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "isTemplateLoaded: templateId=" + templateId + ", templateVersion=" + j16, null);
                boolValueOf = Boolean.valueOf(this.f299948d.g(templateId, j16));
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object p(Continuation continuation) {
        return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f299950f).f293145d, new p7(this, null), continuation);
    }

    @Override // zj0.p0
    public void p0(com.tencent.maas.camstudio.f0 onRecordingTimeChange) {
        kotlin.jvm.internal.o.g(onRecordingTimeChange, "onRecordingTimeChange");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setRecordingTimeDidChangeFunc", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.R(onRecordingTimeChange);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setRecordingTimeDidChangeFunc>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadBuiltinCommonResourcesAsync", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                this.f299948d.h(null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "loadBuiltinCommonResourcesAsync>> when main call is release", null);
        } finally {
            readLock.unlock();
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
            boolean r0 = r8 instanceof ls0.s7
            if (r0 == 0) goto L13
            r0 = r8
            ls0.s7 r0 = (ls0.s7) r0
            int r1 = r0.f299993f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299993f = r1
            goto L18
        L13:
            ls0.s7 r0 = new ls0.s7
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f299991d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299993f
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
            kotlinx.coroutines.x0 r8 = r5.f299950f
            kotlinx.coroutines.internal.h r8 = (kotlinx.coroutines.internal.h) r8
            th5.l r8 = r8.f293145d
            ls0.u7 r2 = new ls0.u7
            r4 = 0
            r2.<init>(r6, r5, r7, r4)
            r0.f299993f = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.q9.q0(java.lang.String, com.tencent.maas.camstudio.MJCamTemplateOverridingParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public Object r(MJCamMusicDesc mJCamMusicDesc, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginPlayBackgroundMusic >> " + mJCamMusicDesc.getMusicID(), null);
        return c("1037", new q7(mJCamMusicDesc), continuation);
    }

    @Override // zj0.p0
    public Object r0(String str, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginUseComponentGroup", null);
        return c("1049", new r7(str), continuation);
    }

    @Override // zj0.p0
    public kotlinx.coroutines.q2 release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "release", null);
        ReentrantReadWriteLock.WriteLock stateWriteLock = this.f299956o;
        kotlin.jvm.internal.o.f(stateWriteLock, "stateWriteLock");
        stateWriteLock.lock();
        try {
            if (!this.f299953i && this.f299952h == null) {
                this.f299953i = true;
                this.f299951g.clear();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    kotlinx.coroutines.y0.e(this.f299950f, null, 1, null);
                    Result.m311constructorimpl(oh5.f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                MJCamSession mJCamSession = this.f299954m;
                if (mJCamSession == null) {
                    return null;
                }
                this.f299954m = null;
                this.f299952h = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new p8(mJCamSession, this, null), 2, null);
                return this.f299952h;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "has releaseJob", null);
            return this.f299952h;
        } finally {
            stateWriteLock.unlock();
        }
    }

    @Override // zj0.p0
    public void s(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifySwitchCamera", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.s(z16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifySwitchCamera>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void s0(MJExposureCheckParams params, com.tencent.maas.camstudio.e0 finishCallback) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(finishCallback, "finishCallback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setExposureCheck", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.J(finishCallback);
                mJCamSession.I(params);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setExposureCheck>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object t(MJCamMusicVolumeDesc mJCamMusicVolumeDesc, Continuation continuation) {
        Object objC = c("1060", new i9(mJCamMusicVolumeDesc), continuation);
        return objC == uh5.a.f373049d ? objC : oh5.f0.f319900a;
    }

    @Override // zj0.p0
    public void t0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "cancelLoad", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "cancelLoad >> " + i16, null);
                this.f299948d.b(i16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "cancelLoad>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void u(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifyHorizontalFOV", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.r(f16);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "notifyHorizontalFOV>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object u0(boolean z16, Continuation continuation) {
        return kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) this.f299950f).f293145d, new o9(this, z16, null), continuation);
    }

    @Override // zj0.p0
    public Object v0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearTemplate", null);
        return c("1028", a8.f299438d, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    @Override // zj0.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object w(com.tencent.maas.material.g r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ls0.f8
            if (r0 == 0) goto L13
            r0 = r8
            ls0.f8 r0 = (ls0.f8) r0
            int r1 = r0.f299586h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299586h = r1
            goto L18
        L13:
            ls0.f8 r0 = new ls0.f8
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f299584f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299586h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.f299583e
            com.tencent.maas.material.g r7 = (com.tencent.maas.material.g) r7
            java.lang.Object r0 = r0.f299582d
            ls0.q9 r0 = (ls0.q9) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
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
            java.lang.String r2 = "MicroMsg.MaasSafeCamSession"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r4)
            ls0.g8 r8 = new ls0.g8
            r8.<init>(r6, r7)
            r0.f299582d = r6
            r0.f299583e = r7
            r0.f299586h = r3
            kotlinx.coroutines.x0 r2 = r6.f299950f
            kotlinx.coroutines.internal.h r2 = (kotlinx.coroutines.internal.h) r2
            th5.l r2 = r2.f293145d
            ls0.j8 r3 = new ls0.j8
            java.lang.String r5 = "1044"
            r3.<init>(r6, r5, r8, r4)
            java.lang.Object r8 = kotlinx.coroutines.l.g(r2, r3, r0)
            if (r8 != r1) goto L6d
            return r1
        L6d:
            r0 = r6
        L6e:
            com.tencent.maas.material.MJMaterialPack r8 = (com.tencent.maas.material.MJMaterialPack) r8
            if (r8 == 0) goto L77
            java.util.HashSet r0 = r0.f299951g
            r0.add(r7)
        L77:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.q9.w(com.tencent.maas.material.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zj0.p0
    public void w0(com.tencent.maas.camstudio.b0 onComplete) {
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setAIGCFinishCallback", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.E(onComplete);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "setAIGCFinishCallback>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void x0(MJMusicInfo musicInfo, String musicFilePath) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(musicFilePath, "musicFilePath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerLocalMusic", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                this.f299948d.n(musicInfo, musicFilePath);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "registerLocalMusic>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public void y(MJAssetInfo assetInfo, String outputFilePath, MJRecordingSettings recordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, com.tencent.maas.camstudio.b0 b0Var) {
        kotlin.jvm.internal.o.g(assetInfo, "assetInfo");
        kotlin.jvm.internal.o.g(outputFilePath, "outputFilePath");
        kotlin.jvm.internal.o.g(recordingSettings, "recordingSettings");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginUseAssetInput", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.c(assetInfo, outputFilePath, recordingSettings, mJAuditCaptureSettings, b0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "beginUseAssetInput>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // zj0.p0
    public Object y0(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "clearComponentGroup", null);
        return c("1050", x7.f300165d, continuation);
    }

    @Override // zj0.p0
    public void z0(boolean z16, com.tencent.maas.camstudio.h0 h0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "startExportingVideo", null);
        ReentrantReadWriteLock.ReadLock readLock = this.f299955n;
        kotlin.jvm.internal.o.f(readLock, "access$getStateReadLock$p(...)");
        readLock.lock();
        try {
            MJCamSession mJCamSession = this.f299954m;
            if (!a(this) && mJCamSession != null) {
                mJCamSession.V(z16, h0Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "startExportingVideo>> when main call is release", null);
        } finally {
            readLock.unlock();
        }
    }
}
