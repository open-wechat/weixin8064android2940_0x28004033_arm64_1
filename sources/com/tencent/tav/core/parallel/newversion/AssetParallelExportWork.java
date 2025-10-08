package com.tencent.tav.core.parallel.newversion;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.lifecycle.k0;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.codec.IMediaFactory;
import com.tencent.tav.codec.MediaCodecAnalyse;
import com.tencent.tav.core.AssetExportSession;
import com.tencent.tav.core.AssetParallelExportSession;
import com.tencent.tav.core.AssetParallelSegmentStatus;
import com.tencent.tav.core.AudioMix;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.core.parallel.FixedParallelStrategy;
import com.tencent.tav.core.parallel.IParallelStrategy;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import com.tencent.tav.decoder.muxer.MediaMuxerFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001iB/\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\f\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u000108\u0012\u0006\u0010@\u001a\u00020?\u00a2\u0006\u0004\bg\u0010hJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0002J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J&\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\"\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 J\u0016\u0010%\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eJ\u0006\u0010&\u001a\u00020\u0003J\u0012\u0010'\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\u0006\u0010(\u001a\u00020\u0003J\u0006\u0010)\u001a\u00020\u000bR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u0001088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bJ\u0010KR$\u0010N\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bN\u0010OR$\u0010P\u001a\u0012\u0012\u0004\u0012\u00020\u00050Lj\b\u0012\u0004\u0012\u00020\u0005`M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bP\u0010OR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001e\u0010QR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b!\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bX\u0010UR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b[\u0010ZR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010ZR\u0016\u0010\\\u001a\u00020S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\\\u0010UR\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b]\u0010ZR\u0016\u0010^\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b^\u0010WR\u0016\u0010_\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b_\u0010WR\u0016\u0010`\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b`\u0010WR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\be\u0010f\u00a8\u0006j"}, d2 = {"Lcom/tencent/tav/core/parallel/newversion/AssetParallelExportWork;", "Landroidx/lifecycle/k0;", "Lcom/tencent/tav/core/parallel/info/PipelineIndicatorInfo;", "Loh5/f0;", "startAudioWork", "Lcom/tencent/tav/core/parallel/newversion/AssetSingleExportThread;", "work", "addWork", "startVideoWork", "findUnStartedIndicator", "triggerLoadBalance", "", "currentFrameRate", "currentVideoRunSize", "", "allWorkFinish", "hasUnknownWork", "mediaMux", "Lcom/tencent/tav/core/AssetExportSession$AssetExportSessionStatus;", "status", "Lcom/tencent/tav/core/ExportErrorStatus;", "error", "handleResult", "release", "info", "remove", "Ljava/lang/Runnable;", "runnable", "releaseSingleWork", "Lcom/tencent/tav/decoder/RenderContextParams;", "renderContextParams", "setRenderContextParams", "Lcom/tencent/tav/codec/IMediaFactory;", "mediaFactory", "setMediaFactory", "check", "interrupt", "setTimeoutParameter", "startExport", "onChanged", "cancel", "getParallelCount", "Lcom/tencent/tav/core/AssetParallelExportSession;", "exportSession", "Lcom/tencent/tav/core/AssetParallelExportSession;", "getExportSession", "()Lcom/tencent/tav/core/AssetParallelExportSession;", "setExportSession", "(Lcom/tencent/tav/core/AssetParallelExportSession;)V", "Lcom/tencent/tav/core/AssetParallelExportSession$ExportCallbackHandler;", "callbackHandler", "Lcom/tencent/tav/core/AssetParallelExportSession$ExportCallbackHandler;", "getCallbackHandler", "()Lcom/tencent/tav/core/AssetParallelExportSession$ExportCallbackHandler;", "setCallbackHandler", "(Lcom/tencent/tav/core/AssetParallelExportSession$ExportCallbackHandler;)V", "Lcom/tencent/tav/core/AudioMix;", "audioMix", "Lcom/tencent/tav/core/AudioMix;", "getAudioMix", "()Lcom/tencent/tav/core/AudioMix;", "setAudioMix", "(Lcom/tencent/tav/core/AudioMix;)V", "Lcom/tencent/tav/core/ExportConfig;", "encodeOption", "Lcom/tencent/tav/core/ExportConfig;", "getEncodeOption", "()Lcom/tencent/tav/core/ExportConfig;", "setEncodeOption", "(Lcom/tencent/tav/core/ExportConfig;)V", "Ljava/lang/Object;", "lock", "Ljava/lang/Object;", "Lcom/tencent/tav/core/parallel/IParallelStrategy;", "strategy", "Lcom/tencent/tav/core/parallel/IParallelStrategy;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "segmentIndicators", "Ljava/util/ArrayList;", "workList", "Lcom/tencent/tav/decoder/RenderContextParams;", "Lcom/tencent/tav/codec/IMediaFactory;", "", "lastProgressCallbackTimeStamp", "J", "hardwareLimit", "Z", "parallelStartTimeMs", "totalFrame", "I", "lastFrameRate", "lastBalanceTimestampMs", "maxParallelCount", "isNeedCheckFrameProcessTimeout", "timeoutInterruptWork", "resulted", "Landroid/os/HandlerThread;", "callbackHandleThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "callbackControlHandle", "Landroid/os/Handler;", "<init>", "(Lcom/tencent/tav/core/AssetParallelExportSession;Lcom/tencent/tav/core/AssetParallelExportSession$ExportCallbackHandler;Lcom/tencent/tav/core/AudioMix;Lcom/tencent/tav/core/ExportConfig;)V", "Companion", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class AssetParallelExportWork implements k0 {
    private static final int DEFAULT_FRAME = 20;
    private static final int FRAME_BUFF = 10;
    private static final int MAX_WORK_COUNT = 5;
    private static final int PROGRESS_CALLBACK_INTERVAL = 10;
    private static final String TAG = "AssetParallelExportWork";
    private static final int TIME_INTERVAL = 2000;
    private AudioMix<?> audioMix;
    private final Handler callbackControlHandle;
    private final HandlerThread callbackHandleThread;
    private AssetParallelExportSession.ExportCallbackHandler callbackHandler;
    private int currentFrameRate;
    private ExportConfig encodeOption;
    private AssetParallelExportSession exportSession;
    private boolean hardwareLimit;
    private volatile boolean isNeedCheckFrameProcessTimeout;
    private long lastBalanceTimestampMs;
    private int lastFrameRate;
    private long lastProgressCallbackTimeStamp;
    private final Object lock;
    private int maxParallelCount;
    private IMediaFactory mediaFactory;
    private long parallelStartTimeMs;
    private RenderContextParams renderContextParams;
    private volatile boolean resulted;
    private final ArrayList<PipelineIndicatorInfo> segmentIndicators;
    private final IParallelStrategy strategy;
    private volatile boolean timeoutInterruptWork;
    private int totalFrame;
    private final ArrayList<AssetSingleExportThread> workList;

    public AssetParallelExportWork(AssetParallelExportSession exportSession, AssetParallelExportSession.ExportCallbackHandler exportCallbackHandler, AudioMix<?> audioMix, ExportConfig encodeOption) {
        o.g(exportSession, "exportSession");
        o.g(encodeOption, "encodeOption");
        this.exportSession = exportSession;
        this.callbackHandler = exportCallbackHandler;
        this.audioMix = audioMix;
        this.encodeOption = encodeOption;
        this.lock = new Object();
        FixedParallelStrategy fixedParallelStrategy = new FixedParallelStrategy(this.exportSession);
        this.strategy = fixedParallelStrategy;
        ArrayList<PipelineIndicatorInfo> arrayList = new ArrayList<>();
        this.segmentIndicators = arrayList;
        this.workList = new ArrayList<>();
        this.totalFrame = 30;
        this.lastFrameRate = 20;
        this.currentFrameRate = 20;
        this.isNeedCheckFrameProcessTimeout = true;
        HandlerThread handlerThread = new HandlerThread("parallel-callback");
        this.callbackHandleThread = handlerThread;
        fixedParallelStrategy.calculateSubsection(this.exportSession, arrayList);
        this.exportSession.setIndicatorInfo(arrayList);
        handlerThread.start();
        this.callbackControlHandle = new Handler(handlerThread.getLooper());
    }

    private final void addWork(AssetSingleExportThread assetSingleExportThread) {
        synchronized (this.lock) {
            this.workList.add(assetSingleExportThread);
        }
    }

    private final boolean allWorkFinish() {
        Object next;
        Iterator<T> it = this.segmentIndicators.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PipelineIndicatorInfo) next).getSegmentStatus() != AssetParallelSegmentStatus.AssetExportStatusCompleted) {
                break;
            }
        }
        return next == null;
    }

    private final int currentFrameRate() {
        return (this.currentFrameRate * 1000) / 2000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int currentVideoRunSize() {
        int size;
        synchronized (this.lock) {
            ArrayList<AssetSingleExportThread> arrayList = this.workList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                AssetSingleExportThread assetSingleExportThread = (AssetSingleExportThread) obj;
                PipelineIndicatorInfo pipelineIndicatorInfo = assetSingleExportThread.indicatorInfo;
                boolean z16 = false;
                if ((pipelineIndicatorInfo != null ? pipelineIndicatorInfo.getSegmentStatus() : null) == AssetParallelSegmentStatus.AssetParallelStatusStarted) {
                    PipelineIndicatorInfo pipelineIndicatorInfo2 = assetSingleExportThread.indicatorInfo;
                    if (pipelineIndicatorInfo2 != null && pipelineIndicatorInfo2.type == 1) {
                        z16 = true;
                    }
                }
                if (z16) {
                    arrayList2.add(obj);
                }
            }
            size = arrayList2.size();
        }
        return size;
    }

    private final PipelineIndicatorInfo findUnStartedIndicator() {
        Object next;
        Iterator<T> it = this.segmentIndicators.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PipelineIndicatorInfo) next).getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusUnknown) {
                break;
            }
        }
        return (PipelineIndicatorInfo) next;
    }

    private final synchronized void handleResult(final AssetExportSession.AssetExportSessionStatus assetExportSessionStatus, final ExportErrorStatus exportErrorStatus) {
        Logger.i(TAG, "handleResult " + assetExportSessionStatus + " error:" + exportErrorStatus);
        this.callbackControlHandle.removeCallbacksAndMessages(null);
        this.callbackControlHandle.post(new Runnable() { // from class: com.tencent.tav.core.parallel.newversion.AssetParallelExportWork.handleResult.1
            @Override // java.lang.Runnable
            public final void run() {
                AssetParallelExportWork.this.getExportSession().status = assetExportSessionStatus;
                AssetParallelExportWork.this.getExportSession().exportErrorStatus = exportErrorStatus;
                AssetParallelExportSession.ExportCallbackHandler callbackHandler = AssetParallelExportWork.this.getCallbackHandler();
                if (callbackHandler != null) {
                    callbackHandler.handlerCallback(AssetParallelExportWork.this.getExportSession());
                }
                AssetParallelExportWork.this.setCallbackHandler(null);
                AssetParallelExportWork.this.release();
            }
        });
    }

    private final boolean hasUnknownWork() {
        Object next;
        Iterator<T> it = this.segmentIndicators.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PipelineIndicatorInfo) next).getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusUnknown) {
                break;
            }
        }
        return next != null;
    }

    private final int mediaMux() {
        int iParallelMux;
        Logger.i(TAG, "mediaMux:" + this.workList.size());
        synchronized (this.lock) {
            ArrayList<AssetSingleExportThread> arrayList = this.workList;
            ArrayList arrayList2 = new ArrayList();
            for (AssetSingleExportThread assetSingleExportThread : arrayList) {
                assetSingleExportThread.getMuxer().stop(false);
                IMediaMuxer muxer = assetSingleExportThread.getMuxer();
                if (muxer != null) {
                    arrayList2.add(muxer);
                }
            }
            iParallelMux = MediaMuxerFactory.parallelMux(arrayList2);
        }
        return iParallelMux;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release() {
        this.callbackHandleThread.quitSafely();
        synchronized (this.lock) {
            for (AssetSingleExportThread assetSingleExportThread : this.workList) {
                assetSingleExportThread.observe(null);
                assetSingleExportThread.release(null);
                assetSingleExportThread.clearResource();
            }
        }
    }

    private final void releaseSingleWork(PipelineIndicatorInfo pipelineIndicatorInfo, boolean z16, Runnable runnable) {
        Object next;
        Logger.i(TAG, "releaseSingleWork:" + pipelineIndicatorInfo + " remove:" + z16);
        synchronized (this.lock) {
            Iterator<T> it = this.workList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (o.b(((AssetSingleExportThread) next).indicatorInfo, pipelineIndicatorInfo)) {
                        break;
                    }
                }
            }
            AssetSingleExportThread assetSingleExportThread = (AssetSingleExportThread) next;
            if (assetSingleExportThread != null) {
                assetSingleExportThread.observe(null);
                assetSingleExportThread.release(runnable);
                if (z16) {
                    assetSingleExportThread.clearResource();
                    this.workList.remove(assetSingleExportThread);
                }
            }
        }
    }

    public static /* synthetic */ void releaseSingleWork$default(AssetParallelExportWork assetParallelExportWork, PipelineIndicatorInfo pipelineIndicatorInfo, boolean z16, Runnable runnable, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            runnable = null;
        }
        assetParallelExportWork.releaseSingleWork(pipelineIndicatorInfo, z16, runnable);
    }

    private final void startAudioWork() {
        List<AssetTrack> listTracksWithMediaType = this.exportSession.asset.tracksWithMediaType(2);
        if ((listTracksWithMediaType != null ? listTracksWithMediaType.size() : 0) > 0) {
            PipelineIndicatorInfo audioPipelineIndicatorInfo = PipelineIndicatorInfo.getAudioPipelineIndicatorInfo(this.exportSession.timeRange);
            this.segmentIndicators.add(audioPipelineIndicatorInfo);
            if (audioPipelineIndicatorInfo != null) {
                Logger.i(TAG, "startAudioWork " + audioPipelineIndicatorInfo);
                AssetSingleExportThread assetSingleExportThread = new AssetSingleExportThread(audioPipelineIndicatorInfo, this.exportSession, this.audioMix, this.encodeOption);
                assetSingleExportThread.setMediaFactory(this.mediaFactory);
                assetSingleExportThread.observe(this);
                assetSingleExportThread.setTimeoutParameter(this.isNeedCheckFrameProcessTimeout, this.timeoutInterruptWork);
                assetSingleExportThread.startExport();
                addWork(assetSingleExportThread);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void startVideoWork() {
        PipelineIndicatorInfo pipelineIndicatorInfoFindUnStartedIndicator = findUnStartedIndicator();
        if (pipelineIndicatorInfoFindUnStartedIndicator != null) {
            Logger.i(TAG, "startVideoWork " + pipelineIndicatorInfoFindUnStartedIndicator);
            pipelineIndicatorInfoFindUnStartedIndicator.setSegmentStatus(AssetParallelSegmentStatus.AssetParallelStatusPrepared);
            AssetSingleExportThread assetSingleExportThread = new AssetSingleExportThread(pipelineIndicatorInfoFindUnStartedIndicator, this.exportSession, this.audioMix, this.encodeOption);
            assetSingleExportThread.setMediaFactory(this.mediaFactory);
            assetSingleExportThread.observe(this);
            assetSingleExportThread.setTimeoutParameter(this.isNeedCheckFrameProcessTimeout, this.timeoutInterruptWork);
            assetSingleExportThread.startExport();
            addWork(assetSingleExportThread);
        }
    }

    private final void triggerLoadBalance() {
        this.currentFrameRate++;
        this.totalFrame++;
        int iCurrentVideoRunSize = currentVideoRunSize();
        if (System.currentTimeMillis() - this.lastBalanceTimestampMs >= 2000) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.lastBalanceTimestampMs = jCurrentTimeMillis;
            long j16 = (this.totalFrame * 1000) / (jCurrentTimeMillis - this.parallelStartTimeMs);
            if (currentFrameRate() - this.lastFrameRate >= 10 && !this.hardwareLimit) {
                startVideoWork();
            }
            Logger.i(TAG, "current video work size:" + iCurrentVideoRunSize + " frameRate:" + j16 + " currentRate:" + currentFrameRate() + " lastFrameRate:" + this.lastFrameRate + " maxParallelCount:" + this.maxParallelCount + " mediaCodec count:" + MediaCodecAnalyse.INSTANCE.instanceCount());
            int iCurrentFrameRate = currentFrameRate();
            int i16 = this.lastFrameRate;
            if (iCurrentFrameRate < i16) {
                iCurrentFrameRate = i16;
            }
            this.lastFrameRate = iCurrentFrameRate;
            this.currentFrameRate = 0;
        }
        int i17 = this.maxParallelCount;
        if (i17 >= iCurrentVideoRunSize) {
            iCurrentVideoRunSize = i17;
        }
        this.maxParallelCount = iCurrentVideoRunSize;
    }

    public final void cancel() {
        Logger.i(TAG, "cancel");
        handleResult(AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCancelled, new ExportErrorStatus(-11));
    }

    public final AudioMix<?> getAudioMix() {
        return this.audioMix;
    }

    public final AssetParallelExportSession.ExportCallbackHandler getCallbackHandler() {
        return this.callbackHandler;
    }

    public final ExportConfig getEncodeOption() {
        return this.encodeOption;
    }

    public final AssetParallelExportSession getExportSession() {
        return this.exportSession;
    }

    /* renamed from: getParallelCount, reason: from getter */
    public final int getMaxParallelCount() {
        return this.maxParallelCount;
    }

    public final void setAudioMix(AudioMix<?> audioMix) {
        this.audioMix = audioMix;
    }

    public final void setCallbackHandler(AssetParallelExportSession.ExportCallbackHandler exportCallbackHandler) {
        this.callbackHandler = exportCallbackHandler;
    }

    public final void setEncodeOption(ExportConfig exportConfig) {
        o.g(exportConfig, "<set-?>");
        this.encodeOption = exportConfig;
    }

    public final void setExportSession(AssetParallelExportSession assetParallelExportSession) {
        o.g(assetParallelExportSession, "<set-?>");
        this.exportSession = assetParallelExportSession;
    }

    public final void setMediaFactory(IMediaFactory iMediaFactory) {
        this.mediaFactory = iMediaFactory;
    }

    public final void setRenderContextParams(RenderContextParams renderContextParams) {
        this.renderContextParams = renderContextParams;
    }

    public final void setTimeoutParameter(boolean z16, boolean z17) {
        this.isNeedCheckFrameProcessTimeout = z16;
        this.timeoutInterruptWork = z17;
        Logger.i(TAG, "setNeedCheckFrameProcessTimeout:%b timeoutInterruptWork:%b", Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    public final void startExport() {
        Logger.i(TAG, "start work,print indicator info");
        Iterator<T> it = this.segmentIndicators.iterator();
        while (it.hasNext()) {
            Logger.i(TAG, String.valueOf((PipelineIndicatorInfo) it.next()));
        }
        this.exportSession.status = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusExporting;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.parallelStartTimeMs = jCurrentTimeMillis;
        this.lastBalanceTimestampMs = jCurrentTimeMillis;
        startAudioWork();
        startVideoWork();
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(PipelineIndicatorInfo pipelineIndicatorInfo) {
        if (pipelineIndicatorInfo != null) {
            if (pipelineIndicatorInfo.type == 1) {
                triggerLoadBalance();
            }
            if (pipelineIndicatorInfo.getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusStarted) {
                this.callbackControlHandle.post(new Runnable() { // from class: com.tencent.tav.core.parallel.newversion.AssetParallelExportWork$onChanged$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (System.currentTimeMillis() - this.this$0.lastProgressCallbackTimeStamp >= 10) {
                            double progress = 0.0d;
                            while (this.this$0.segmentIndicators.iterator().hasNext()) {
                                progress += ((PipelineIndicatorInfo) r0.next()).getProgress();
                            }
                            this.this$0.getExportSession().progress = (float) (progress / this.this$0.segmentIndicators.size());
                            AssetParallelExportSession.ExportCallbackHandler callbackHandler = this.this$0.getCallbackHandler();
                            if (callbackHandler != null) {
                                callbackHandler.handlerCallback(this.this$0.getExportSession());
                            }
                            this.this$0.lastProgressCallbackTimeStamp = System.currentTimeMillis();
                            Logger.d("AssetParallelExportWork", "handle progress:" + this.this$0.getExportSession().progress);
                        }
                    }
                });
                return;
            }
            if (pipelineIndicatorInfo.getSegmentStatus() == AssetParallelSegmentStatus.AssetExportStatusCompleted) {
                Logger.i(TAG, "PipelineIndicatorInfo finish:" + pipelineIndicatorInfo);
                if (hasUnknownWork()) {
                    releaseSingleWork(pipelineIndicatorInfo, false, new Runnable() { // from class: com.tencent.tav.core.parallel.newversion.AssetParallelExportWork$onChanged$1$2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.this$0.startVideoWork();
                        }
                    });
                    return;
                }
                if (!allWorkFinish() || this.resulted) {
                    return;
                }
                this.resulted = true;
                int iMediaMux = mediaMux();
                Logger.i(TAG, "mediaMux ret:" + iMediaMux);
                if (iMediaMux != 0) {
                    handleResult(AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed, new ExportErrorStatus(-205));
                    return;
                } else {
                    handleResult(AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCompleted, new ExportErrorStatus(0));
                    return;
                }
            }
            if (pipelineIndicatorInfo.getSegmentStatus() == AssetParallelSegmentStatus.AssetParallelStatusFailed) {
                this.hardwareLimit = true;
                Logger.e(TAG, "exportError index:" + pipelineIndicatorInfo.getIndex() + " parallel:" + getMaxParallelCount() + " :" + pipelineIndicatorInfo.errorStatus + " retry count:" + pipelineIndicatorInfo.getRetryCount() + " mediaCodec count:" + MediaCodecAnalyse.INSTANCE.instanceCount());
                if (pipelineIndicatorInfo.getRetryCount() <= 0) {
                    pipelineIndicatorInfo.retry();
                    releaseSingleWork(pipelineIndicatorInfo, true, new Runnable() { // from class: com.tencent.tav.core.parallel.newversion.AssetParallelExportWork$onChanged$1$3
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.this$0.currentVideoRunSize() <= 0) {
                                this.this$0.startVideoWork();
                            }
                        }
                    });
                } else {
                    AssetExportSession.AssetExportSessionStatus assetExportSessionStatus = AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusFailed;
                    ExportErrorStatus errorStatus = pipelineIndicatorInfo.errorStatus;
                    o.f(errorStatus, "errorStatus");
                    handleResult(assetExportSessionStatus, errorStatus);
                }
            }
        }
    }
}
