package rg;

import com.tencent.mapsdk.internal.kx;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    public static final e3 f345268a = new e3();

    /* renamed from: b, reason: collision with root package name */
    public static final List f345269b;

    static {
        q2 q2Var = new q2("ART", null, null, ph5.c0.i(new y2("HeapTaskDaemon", 0, 2, null), new y2("FinalizerDaemon", 0, 2, null), new y2("Signal", 0, 2, null), new y2("Runtime", 0, 2, null), new y2("Jit", 0, 2, null), new y2("JDWP", 0, 2, null), new y2("ADB-JDWP", 0, 2, null), new z2("FinalizerWatchd", 0, 2, null), new z2("ReferenceQueueD", 0, 2, null), new y2("UI", 0, 2, null), new y2("RenderThread", 0, 2, null), new z2("SurfaceSyncGrou", 0, 2, null), new y2("android.bg", 0, 2, null), new y2("binder:?", 0, 2, null), new y2("AsyncWorker", 0, 2, null), new y2("VsyncReceiver", 0, 2, null), new y2("hwuiTask?", 0, 2, null), new z2("InsetsAnimation", 0, 2, null), new z2("InteractionJank", 0, 2, null), new z2("perfetto_hprof_", 0, 2, null), new y2("magnifier", 0, 2, null), new z2("queued-work-loo", 0, 2, null), new z2("ConnectivityThr", 0, 2, null), new z2("WifiManagerThre", 0, 2, null), new z2("AudioPortEventH", 0, 2, null), new z2("TimeCheckThread", 0, 2, null), new z2("CameraManagerGl", 0, 2, null), new y2("WM.task-?", 2), new y2("androidx.work-?", 2), new y2("FileObserver", 2), new y2("OkHttp", 2), new y2("Okio", 2), new y2("TcmReceiver", 2), new y2("Camera", 2), new y2("CameraManager", 2), new z2("CameraX-core_ca", 2)), 6, null);
        q2 q2Var2 = new q2("Manu", ph5.b0.c(new v2("libhuawei.so", null, 0, 6, null)), ph5.c0.i(new u2("com.huawei.contentsensor.agent.ContentSensorManager", null, 0, 6, null), new u2("android.view.dragenhancement.HwDragEnhancementImpl", null, 0, 6, null)), ph5.c0.i(new y2("Measurement", 0, 2, null), new z2("GAC_Executor", 0, 2, null), new z2("Firebase-WCFire", 0, 2, null), new y2("FramePolicy", 0, 2, null), new y2("ScrollPolicy", 0, 2, null), new y2("TouchPolicy", 0, 2, null), new y2("launch", 0, 2, null), new y2("NavDrawThread", 0, 2, null), new y2("ANRMonitor", 0, 2, null), new z2("ContentCatcher-", 0, 2, null), new z2("vivo.", 0, 2, null), new z2("VivoLifeCycleMo", 0, 2, null), new z2("VivoWifiViewHan", 0, 2, null), new z2("VIVORsaForLocat", 0, 2, null), new y2("luckmoney", 0, 2, null), new z2("BaseOplusCamera", 0, 2, null), new z2("UIMonitorThread", 0, 2, null), new z2("LooperMessageSu", 0, 2, null), new z2("oplus.", 0, 2, null), new z2("Oplus", 0, 2, null), new y2("AnimThread-?", 0, 2, null), new y2("TB_Client", 0, 2, null), new z2("Miui", 0, 2, null), new z2("?-ScoutStat", 0, 2, null), new z2("AppScoutStat", 0, 2, null), new z2("Binder:intercep", 0, 2, null), new y2("TaskExecutor", 0, 2, null), new y2("DetectViewRect", 0, 2, null), new z2("AppEyeUiProbeTh", 0, 2, null), new z2("SRManagerThread", 0, 2, null), new y2("appthread-read", 0, 2, null), new y2("PurgeThread", 0, 2, null), new y2("miniapp", 0, 2, null), new z2("ContentDelivere", 0, 2, null), new z2("CacheHandlerThr", 0, 2, null), new z2("FaceRecognizeMa", 0, 2, null), new z2("FluencyDetector", 0, 2, null), new z2("FrameAwareSched", 0, 2, null), new z2("SystemHandlerTh", 0, 2, null)));
        ph5.p0 p0Var = ph5.p0.f327427d;
        q2 q2Var3 = new q2("Opt", p0Var, null, ph5.c0.i(new y2("VFS.Maintenance", 0, 2, null), new y2("WCDB.Operation", 0, 2, null), new y2("matrix_batt", 0, 2, null), new y2("matrix_li", 0, 2, null), new y2("matrix_res", 0, 2, null), new z2("matrix_time_upd", 0, 2, null), new z2("default_matrix_", 0, 2, null), new y2("process", 2), new z2("matrix.gl_", 0, 2, null), new z2("historyMsgHandl", 0, 2, null), new z2("GpuResLeakMonit", 0, 2, null), new z2("MMCrashANRThrea", 0, 2, null), new z2("IdleHandlerLagT", 0, 2, null), new z2("xh_refresh_loop", 0, 2, null), new z2("[GT]HCPerfManag", 0, 2, null), new z2("[GT]ForceNotify", 0, 2, null)), 4, null);
        q2 q2Var4 = new q2("Com", ph5.c0.i(new v2("libwechatmm.so", null, 0, 6, null), new v2("libandromeda.so", null, 0, 6, null)), null, ph5.c0.i(new y2("[GT]ThreadPool", 0, 2, null), new y2("[GT]TP#Internal", 0, 2, null), new y2("[D]#worker", 0, 2, null), new y2("IPCThreadPool#?", 0, 2, null), new y2("wc_srvinit_?", 0, 2, null), new y2("wc_lp_srvinit_?", 0, 2, null), new y2("RunCgi", 0, 2, null), new z2("[GT]push-worker", 0, 2, null), new z2("AppForegroundDe", 0, 2, null), new z2("Vending-Heavy", 0, 2, null), new z2("Vending-Logic", 0, 2, null), new z2("Vending-Inflate", 0, 2, null)), 4, null);
        q2 q2Var5 = new q2("AppBrand", ph5.c0.i(new v2("libmmv8.so", null, 0, 6, null), new v2("libmmj2v8.so", null, 0, 6, null)), null, ph5.c0.i(new y2("V?", 0, 2, null), new y2("JSRuntimeLooper", 0, 2, null), new y2("JSAdBrandSer#?", 0, 2, null), new y2("JSAdPublicSe#?", 0, 2, null), new y2("JSBrandServi#?", 0, 2, null), new y2("JSSclPublicS#?", 0, 2, null), new y2("MB.SclPublicS#?", 0, 2, null), new z2("JSBizRenderJsEn", 0, 2, null), new z2("JSBizLogicJsEng", 0, 2, null), new z2("JSWebPrefetcher", 0, 2, null), new x2("PublicS#?", 0, 2, null), new x2("WeChat.WORKER", 0, 2, null), new x2(".GLThread?", 0, 2, null), new y2("skyline.worker", 0, 2, null), new y2("hi.task?", 0, 2, null), new y2("hi.invoke", 0, 2, null), new y2("hi.notify", 0, 2, null), new y2("hi.update", 0, 2, null), new x2("WorkerThread#?", 0, 2, null), new y2("MB.GLThread#?", 0, 2, null), new y2("[GT]VideoThread", 0, 2, null), new z2("[GT]AppBrand", 0, 2, null), new z2("[GT]app_brand", 0, 2, null), new z2("[GT]MagicBrush", 0, 2, null), new z2("[GT]GameTexture", 0, 2, null), new z2("native_image_de", 0, 2, null), new y2("CronetInit", 0, 2, null), new y2("ChromiumNet", 0, 2, null), new y2("L.Network", 0, 2, null), new y2("L.network", 0, 2, null), new z2("L.#?ThreadPool", 0, 2, null), new z2("L.ThreadPool", 0, 2, null), new z2("audio_mix_contr", 0, 2, null), new z2("audio_mix_threa", 0, 2, null), new y2("Verification", 2), new y2("Profile", 2), new y2("th_ArMgrImpl", 0, 2, null), new y2("d_thread", 0, 2, null), new z2("[GT]SLocationMa", 0, 2, null), new z2("TxLocThreadPool", 0, 2, null), new z2(StateEvent.ActionValue.NET_REQ, 0, 2, null), new z2("GeoLocationServ", 0, 2, null), new z2("tms-", 0, 2, null), new z2("-gl.", 0, 2, null), new z2("tx_", 0, 2, null), new z2("th_", 0, 2, null)), 4, null);
        q2 q2Var6 = new q2("Flutter", p0Var, null, ph5.c0.i(new y2("DartWorker", 0, 2, null), new y2("?.raster", 0, 2, null), new y2("?.io", 0, 2, null), new y2("?.ui", 0, 2, null), new y2("dart:io", 0, 2, null), new y2("ui.preload", 0, 2, null), new z2("[GT]FlutterEng", 0, 2, null), new z2("flutter-worker-", 0, 2, null), new z2("mm_foundation_", 0, 2, null)), 4, null);
        q2 q2Var7 = new q2("Cross", ph5.c0.i(new v2("libowl.so", null, 0, 6, null), new v2("libaff_biz.so", null, 0, 6, null)), null, ph5.c0.i(new y2("mars::?", 0, 2, null), new y2("netmod", 0, 2, null), new y2("Callbacker", 0, 2, null), new y2("transThread", 0, 2, null), new y2("DNSThread", 0, 2, null), new y2("cableThread", 0, 2, null), new y2("udpcheck", 0, 2, null), new z2("andromeda::", 0, 2, null), new y2("looper_?", 0, 2, null), new y2("ilink?_cloud_lp", 0, 2, null), new y2("ilink?_main_lp", 0, 2, null), new y2("ilink_net_lp", 0, 2, null), new z2("iLinkCloudClien", 0, 2, null), new z2("common::Thread", 0, 2, null), new z2("common::AffCoro", 0, 2, null), new z2("aff::Context", 0, 2, null), new z2("aff::IlinkCore", 0, 2, null), new z2("aff::NetworkSes", 0, 2, null), new z2("aff::VoipmpCore", 0, 2, null), new z2("cara/live_cell", 0, 2, null), new y2("wechatlv:app", 0, 2, null), new z2("luggageview::", 0, 2, null), new y2("Zidl", 0, 2, null)), 4, null);
        q2 q2Var8 = new q2("MP", ph5.b0.c(new v2("libxwebcore.so", null, 0, 6, null)), null, ph5.c0.i(new y2("XWebThread", 0, 2, null), new z2("xweb_", 0, 2, null), new z2("AudioDeviceThre", 0, 2, null), new z2("[GT]ScanCameraL", 0, 2, null), new y2("CrAsyncTask", 2), new y2("JavaBridge", 2), new y2("Geolocation", 2), new y2("AudioThread", 2), new z2("ThreadPoolForeg", 2), new z2("ThreadPoolSingl", 2), new z2("ThreadPoolServi", 2), new z2("Chrome_InProcGp", 2), new z2("Chrome_InProcRe", 2), new z2("TaskSchedulerFo", 2), new z2("TaskSchedulerSi", 2), new z2("TaskSchedulerBa", 2), new z2("TaskSchedulerSe", 2), new z2("ThreadPoolUtili", 2), new z2("Chrome_ProcessL", 2), new z2("CleanupReferenc", 2), new z2("VideoCaptureThr", 2), new z2("AndroidCellular", 2), new z2("VizCompositorTh", 2), new y2("MemoryInfra", 2), new y2("NetworkService", 2), new y2("VizWebView", 2), new z2("Chrome_IOThread", 2), new z2("Chrome_ChildIOT", 2), new z2("CookieMonsterBa", 2), new z2("CookieMonsterCl", 2), new z2("GoogleApiHandle", 2), new z2("PlatformService", 2)), 4, null);
        q2 q2Var9 = new q2(kx.f31648k, p0Var, null, ph5.c0.i(new y2("TP-Thread?", 0, 2, null), new y2("TPDecoder#?", 0, 2, null), new y2("TPDemuxer#?", 0, 2, null), new y2("TPPlayerAPI#?", 0, 2, null), new y2("TPPlayerTimer", 0, 2, null), new y2("TPAudioTrack", 0, 2, null), new y2("TP-workthread", 0, 2, null), new y2("TVKDL-MDSEHttps", 0, 2, null), new y2("TVKDL-Storage", 0, 2, null), new y2("TVKDL-Cache", 0, 2, null), new y2("TVKDL-DNS", 0, 2, null), new y2("TVKDL-Listener", 0, 2, null), new y2("TVKDL-LServer", 0, 2, null), new y2("TVKDL-TcpLayer", 0, 2, null), new y2("TVKDL-UdpLayer", 0, 2, null), new y2("TVKDL-Timer", 0, 2, null), new y2("TVKDL-VFSModule", 0, 2, null), new y2("tmediacodec-sub", 0, 2, null), new z2("TPImageGen", 0, 2, null), new z2("TPAssetResource", 0, 2, null), new z2("TPOpenGLRender", 0, 2, null), new z2("TVKDL-BaseTask", 0, 2, null), new z2("TP-ShareThread", 0, 2, null), new z2("[GT]FinderTPWor", 0, 2, null), new y2("CodecLooper", 2), new y2("VideoWriter", 2), new y2("TimerThread", 2), new y2("CCodecWatchdog", 2), new z2("JNISurfaceTextu", 2), new z2("MediaCodec_loop", 2)), 4, null);
        q2 q2Var10 = new q2("GPU", p0Var, null, ph5.c0.i(new y2("GPU", 2), new y2("HWC", 2), new y2("ged-swd", 2), new y2("mali-mem-purge", 2), new y2("mali-hist-dump", 2), new y2("mali-compiler", 2), new y2("mali-event-hnd", 2), new y2("mali-renderer", 2), new z2("mali-cmar-backe", 2), new z2("mali-utility-wo", 2), new z2("mali-cpu-comman", 2), new z2("mali-event-hand", 2), new y2("gpu-mem-report", 2), new y2("gpu-mem-pool", 2), new y2("gpu-work-client", 2), new y2("gpu-work-server", 2)), 4, null);
        q2 q2Var11 = new q2("Fund", null, null, ph5.c0.i(new y2("SearchDaemon", 0, 2, null), new z2("PreMeasuredThre", 0, 2, null), new z2("chatting-image", 0, 2, null), new z2("X?C_LAYOUT_", 0, 2, null), new z2("readerapp-", 0, 2, null)), 6, null);
        bv4.m mVarC = bv4.n0.c(c70.j3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        q2 q2Var12 = new q2("Func", null, ph5.b0.c(new u2(c70.j3.bd((c70.j3) mVarC, 1001, false, 2, null), null, 0, 6, null)), ph5.c0.i(new y2("pag-renderer", 0, 2, null), new y2("TGFX_JNIEnv", 0, 2, null), new z2("PAG_JNIEnvironm", 0, 2, null), new y2("AudioWriter", 0, 2, null), new y2("writerThread", 0, 2, null), new z2("AudioDecoderThr", 0, 2, null), new z2("FrameMetricsAgg", 0, 2, null), new z2("chatting-image", 0, 2, null), new z2("galleryAssistHa", 0, 2, null), new z2("galleryQuerySub", 0, 2, null), new z2("smartGalleryQue", 0, 2, null), new z2("[GT]CameraPrevi", 0, 2, null), new z2("[GT]EmojiCaptur", 0, 2, null), new z2("[GT]SceneVoiceS", 0, 2, null), new z2("[GT]playSoundTh", 0, 2, null), new z2("[GT]Sns-Dispatc", 0, 2, null), new z2("[GT]SnsKeywordM", 0, 2, null), new z2("[GT]apkStateMac", 0, 2, null), new z2("[GT]VideoPlayer", 0, 2, null), new z2("[GT]CameraKit-G", 0, 2, null), new z2("[GT]CameraKit-U", 0, 2, null), new z2("[GT]ShootCompos", 0, 2, null), new z2("[GT]finder_soft", 0, 2, null), new y2("HybridData", 0, 2, null), new y2("AC.Parallel.?", 0, 2, null), new y2(" AC.Serial", 0, 2, null), new z2("TimelineLoader.", 0, 2, null), new z2("MJResource", 0, 2, null), new z2("SeqMegaClipRead", 0, 2, null), new z2("CameraX-schedul", 0, 2, null), new z2("ExtractorLoader", 0, 2, null)), 2, null);
        bv4.m mVarC2 = bv4.n0.c(c70.j3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        q2 q2Var13 = new q2("Voip", null, ph5.b0.c(new u2(c70.j3.bd((c70.j3) mVarC2, 1002, false, 2, null), null, 0, 6, null)), ph5.c0.i(new y2("VoipEngine", 0, 2, null), new y2("TalkRoomService", 0, 2, null), new z2("[GT]voip{", 0, 2, null), new z2("[GT]MTRHandlerT", 0, 2, null), new z2("[GT]GLHandlerTh", 0, 2, null), new z2("[GT]RecordModeA", 2), new y2("X?DEffects", 2), new y2("AudioTrack", 2), new y2("AudioRecord", 2), new y2("Richtap-Sync", 0, 2, null), new y2("XNet", 2)), 2, null);
        q2 q2Var14 = new q2("Finder", null, null, ph5.c0.i(new y2("ExoPlayer", 0, 2, null), new z2("ExoPlayerImplIn", 0, 2, null), new z2("ExoPlayer:Frame", 0, 2, null), new z2("ExoPlayer:Playb", 0, 2, null), new z2("Loader:Extract", 0, 2, null), new z2("Loader:HlsSampl", 0, 2, null), new z2("ChoreographerOw", 0, 2, null), new z2("RSMessageThread", 2)), 6, null);
        q2 q2Var15 = new q2("Live", ph5.b0.c(new v2("libliteavsdk.so", null, 0, 6, null)), null, ph5.c0.i(new y2(".LiveCoreRender", 0, 2, null), new y2("LicenseChecker", 0, 2, null), new y2("AudioTrackJni", 0, 2, null), new y2("HttpClient_?", 0, 2, null), new y2("LivePlayer", 0, 2, null), new z2("AudioRouteManag", 0, 2, null), new z2("https_event_", 0, 2, null), new z2("Lite_ThreadPool", 0, 2, null), new z2("Liteav_NtpThrea", 0, 2, null), new y2("APIThread", 0, 2, null), new z2("TRTC_", 0, 2, null), new z2("completion_repo", 0, 2, null), new z2("xp?pLoggerCallb", 0, 2, null), new x2("stomRender_?", 0, 2, null), new x2("Render?", 0, 2, null), new x2("tickerMaasLogic", 0, 2, null), new z2("video-decoder-c", 0, 2, null), new z2("HardwareVideoDe", 0, 2, null), new z2("VideoConsumer_?", 0, 2, null), new y2("CameraHandler", 2), new z2("EffectRenderVie", 2)), 4, null);
        q2 q2Var16 = new q2("Mix", null, null, ph5.c0.i(new y2("dns-main", 0, 2, null), new y2("Network", 2), new z2("APDatabaseThrea", 0, 2, null), new z2("Midas_IPThread-", 0, 2, null), new z2("SoterGenKey", 0, 2, null)), 6, null);
        t2 t2Var = b3.f345242c;
        f345269b = ph5.c0.i(q2Var, q2Var2, q2Var3, q2Var4, q2Var5, q2Var6, q2Var7, q2Var8, q2Var9, q2Var10, q2Var11, q2Var12, q2Var13, q2Var14, q2Var15, q2Var16, new q2("Bad", null, null, ph5.c0.i(new y2("DefaultDispatch", 0, 2, null), new y2("DefaultExecutor", 0, 2, null), t2Var.a(), t2Var.b()), 6, null));
    }

    public final oh5.o a(f3 threadIdCard) {
        Object next;
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        ArrayList arrayList = new ArrayList();
        ArrayList<oh5.l> arrayList2 = new ArrayList();
        for (q2 q2Var : f345269b) {
            List listR0 = ph5.n0.r0(ph5.n0.r0(q2Var.f345375b, q2Var.f345376c), q2Var.f345377d);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listR0, 10));
            Iterator it = listR0.iterator();
            while (it.hasNext()) {
                arrayList3.add(new oh5.l(q2Var, (b3) it.next()));
            }
            ph5.h0.u(arrayList2, arrayList3);
        }
        for (oh5.l lVar : arrayList2) {
            q2 q2Var2 = (q2) lVar.f319907d;
            b3 b3Var = (b3) lVar.f319908e;
            int iA = b3Var.a(threadIdCard);
            if (iA > 0) {
                if (iA == 1) {
                    return new oh5.o(q2Var2.f345374a, b3Var.f345245a, 1);
                }
                arrayList.add(new oh5.o(q2Var2, b3Var, Integer.valueOf(iA)));
            }
        }
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                int iIntValue = ((Number) ((oh5.o) next).f319917f).intValue();
                do {
                    Object next2 = it5.next();
                    int iIntValue2 = ((Number) ((oh5.o) next2).f319917f).intValue();
                    if (iIntValue > iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        oh5.o oVar = (oh5.o) next;
        if (oVar != null) {
            return new oh5.o(((q2) oVar.f319915d).f345374a, ((b3) oVar.f319916e).f345245a, oVar.f319917f);
        }
        return null;
    }
}
