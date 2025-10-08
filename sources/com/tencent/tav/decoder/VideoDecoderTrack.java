package com.tencent.tav.decoder;

import android.view.Surface;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.AssetTrackSegment;
import com.tencent.tav.codec.IDecoderFactory;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMPerformance;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.IDecoder;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.decoder.thread.ReActionHandlerThread;
import com.tencent.tav.extractor.ExtractorUtils;
import com.tencent.tav.report.AverageTimeReporter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class VideoDecoderTrack implements IDecoderTrack {
    public static boolean LOG_VERBOSE = false;
    public static boolean PRE_READ = true;
    private static String TAG = "VDecoderTrack";
    private Surface _outputSurface;
    private float _speed;
    private IVideoDecoder currentDecoder;
    private final Object currentDecoderLock;
    private CMSampleBuffer currentFrame;
    private CMTime currentSegmentStartTime;
    private boolean decodeError;
    private Exception decodeException;
    private final AverageTimeReporter decodeReporter;
    private DecoderCreateThread decoderCreateThread;
    private IDecoderFactory decoderFactory;
    private final DecoderThread decoderThread;
    private CMTime duration;
    private boolean isReleased;
    private CMSampleState lastSampleState;
    private DecoderWrapper nextDecoder;
    private final Object nextDecoderLock;
    private CMSampleBuffer nextFrame;
    private final Object nextFrameDecoderLock;
    private boolean started;
    private IDecoderTrack.SurfaceCreator surfaceCreator;
    private int trackId;
    private VideoComposition videoComposition;
    private CMTime frameDuration = new CMTime(1, 44);
    private int frameRate = 44;
    private ArrayList<DecoderTrackSegment> segments = new ArrayList<>();
    private ArrayList<AverageTimeReporter> preReadReporters = new ArrayList<>();
    private IDecoder.DecodeType decodeType = IDecoder.DecodeType.Video;
    private int segmentIndex = -1;

    public class DecoderCreateThread extends Thread {
        private Surface outputSurface;
        private int segmentIndex;
        DecoderAssetTrack videoAsset;

        private void checkCreateDecoder() {
            if (VideoDecoderTrack.this.nextDecoder == null || !ExtractorUtils.isSameExtractor(VideoDecoderTrack.this.nextDecoder.extractor, this.videoAsset)) {
                if (VideoDecoderTrack.this.nextDecoder == null) {
                    createDecoder();
                    return;
                }
                Logger.d(VideoDecoderTrack.TAG, "DecoderCreateThread create - " + this.videoAsset.assetPath);
                if (VideoDecoderTrack.this.nextDecoder.decoder != null && VideoDecoderTrack.this.nextDecoder.decoder != VideoDecoderTrack.this.currentDecoder) {
                    releaseNextDecoder();
                }
                createDecoder();
            }
        }

        private void createDecoder() {
            IVideoDecoder videoDecoder;
            if (VideoDecoderTrack.this.segments == null || this.segmentIndex >= VideoDecoderTrack.this.segments.size()) {
                return;
            }
            IVideoDecoder iVideoDecoder = null;
            byte b16 = 0;
            try {
                Surface surface = this.outputSurface;
                DecoderAssetTrack decoderAssetTrack = this.videoAsset;
                if (decoderAssetTrack.sourceType == 3) {
                    videoDecoder = new ImageDecoder();
                    try {
                        VideoDecoderTrack.this.free(surface);
                        videoDecoder.init(this.videoAsset.assetPath, ImageDecoder.IMAGE_DECODE_SIZE, null);
                    } catch (Exception e16) {
                        e = e16;
                        iVideoDecoder = videoDecoder;
                        Logger.e(VideoDecoderTrack.TAG, "createDecoder: ", e);
                        VideoDecoderTrack.this.tryReleaseDecoder(iVideoDecoder);
                        return;
                    }
                } else {
                    videoDecoder = new VideoDecoder(decoderAssetTrack.assetPath, surface, VideoDecoderTrack.this.surfaceCreator.videoTextureForSurface(this.outputSurface), VideoDecoderTrack.this.decoderFactory, VideoDecoderTrack.this.videoComposition);
                }
                videoDecoder.start(VideoDecoderTrack.this.getSegment(this.segmentIndex).getTimeRange(), VideoDecoderTrack.this.getSegment(this.segmentIndex).getDecoderStartTime());
                VideoDecoderTrack videoDecoderTrack = VideoDecoderTrack.this;
                videoDecoderTrack.nextDecoder = new DecoderWrapper();
                VideoDecoderTrack.this.nextDecoder.outputSurface = surface;
                VideoDecoderTrack.this.nextDecoder.decoder = videoDecoder;
                VideoDecoderTrack.this.nextDecoder.extractor = this.videoAsset;
                VideoDecoderTrack.this.nextDecoder.segmentIndex = this.segmentIndex;
                ((AverageTimeReporter) VideoDecoderTrack.this.preReadReporters.get(this.segmentIndex)).add(videoDecoder.getPreReadCost());
                Logger.d(VideoDecoderTrack.TAG, "DecoderCreateThread success - " + this.videoAsset.assetPath);
            } catch (Exception e17) {
                e = e17;
            }
        }

        private void releaseNextDecoder() {
            synchronized (VideoDecoderTrack.this.nextDecoderLock) {
                if (VideoDecoderTrack.this.nextDecoder != null) {
                    VideoDecoderTrack.this.nextDecoder.release();
                    VideoDecoderTrack.this.nextDecoder = null;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str = VideoDecoderTrack.TAG;
            StringBuilder sb6 = new StringBuilder("DecoderCreateThread start - ");
            sb6.append(this.videoAsset.assetPath);
            sb6.append(" - ");
            sb6.append(this.outputSurface != null);
            Logger.d(str, sb6.toString());
            if (VideoDecoderTrack.this.isReleased) {
                VideoDecoderTrack.this.decoderCreateThread = null;
                return;
            }
            synchronized (VideoDecoderTrack.this.nextDecoderLock) {
                checkCreateDecoder();
            }
            VideoDecoderTrack.this.decoderCreateThread = null;
            if (VideoDecoderTrack.this.isReleased) {
                releaseNextDecoder();
            }
            Logger.d(VideoDecoderTrack.TAG, "DecoderCreateThread finish - " + this.videoAsset.assetPath);
        }

        private DecoderCreateThread(DecoderAssetTrack decoderAssetTrack, Surface surface, int i16) {
            super("DecoderCreateThread " + decoderAssetTrack.assetPath);
            this.videoAsset = decoderAssetTrack;
            this.outputSurface = surface;
            this.segmentIndex = i16;
        }
    }

    public class DecoderThread extends ReActionHandlerThread {
        private static final String NAME = "VideoDecoder";

        private void doActionInDecoderLock() {
            if (VideoDecoderTrack.this.nextFrame == null) {
                return;
            }
            if (VideoDecoderTrack.this.lastSampleState.isInvalid()) {
                VideoDecoderTrack.this.logVerbose("DecoderThread doAction: CMTime.CMTimeZero");
                VideoDecoderTrack videoDecoderTrack = VideoDecoderTrack.this;
                videoDecoderTrack.nextFrame = videoDecoderTrack.doReadSample(CMTime.CMTimeZero, true);
            } else if (VideoDecoderTrack.this.lastSampleState.getStateCode() >= 0) {
                VideoDecoderTrack.this.logVerbose("DecoderThread doAction: lastSampleTime.add(frameDuration) ");
                CMSampleState state = VideoDecoderTrack.this.nextFrame.getState();
                if (state != null) {
                    VideoDecoderTrack videoDecoderTrack2 = VideoDecoderTrack.this;
                    videoDecoderTrack2.nextFrame = videoDecoderTrack2.doReadSample(state.getTime(), true);
                } else {
                    Logger.e(VideoDecoderTrack.TAG, "frame state is null");
                    VideoDecoderTrack.this.nextFrame = new CMSampleBuffer(CMSampleState.fromError(-211L));
                }
            }
        }

        @Override // com.tencent.tav.decoder.thread.ReActionHandlerThread
        public void doAction() {
            synchronized (VideoDecoderTrack.this.nextFrameDecoderLock) {
                doActionInDecoderLock();
            }
        }

        private DecoderThread() {
            super(NAME);
        }
    }

    public class DecoderWrapper {
        IVideoDecoder decoder;
        DecoderAssetTrack extractor;
        Surface outputSurface;
        int segmentIndex;

        private DecoderWrapper() {
            this.segmentIndex = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            Logger.d(VideoDecoderTrack.TAG, "Video DecoderWrapper release: ");
            VideoDecoderTrack.this.tryReleaseDecoder(this.decoder);
        }
    }

    public class ReleaseDecoderThread extends Thread {
        private IVideoDecoder decoder;

        public ReleaseDecoderThread(IVideoDecoder iVideoDecoder) {
            super("ReleaseDecoderThread");
            this.decoder = iVideoDecoder;
        }

        private void doRelease() {
            if (this.decoder != null) {
                Logger.d(VideoDecoderTrack.TAG, "ReleaseDecoderThread start");
                this.decoder.release(true);
                VideoDecoderTrack.this.free(this.decoder.outputSurface());
                this.decoder = null;
                Logger.d(VideoDecoderTrack.TAG, "ReleaseDecoderThread end");
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            doRelease();
        }

        @Override // java.lang.Thread
        public void start() {
            if (!(this.decoder instanceof VideoDecoder)) {
                doRelease();
            }
            super.start();
        }
    }

    public VideoDecoderTrack(AssetTrack assetTrack, IDecoderFactory iDecoderFactory) {
        CMTime cMTime = CMTime.CMTimeZero;
        this.currentSegmentStartTime = cMTime;
        this.lastSampleState = new CMSampleState();
        this.decoderCreateThread = null;
        this.nextDecoderLock = new Object();
        this.currentDecoderLock = new Object();
        this.nextFrameDecoderLock = new Object();
        this.isReleased = false;
        this.nextFrame = null;
        this.currentFrame = null;
        this.duration = cMTime;
        this.decoderThread = new DecoderThread();
        this.surfaceCreator = null;
        this.decodeReporter = new AverageTimeReporter();
        this._speed = 1.0f;
        this.started = false;
        this.decodeError = false;
        this.decodeException = null;
        this.decoderFactory = iDecoderFactory;
        this.trackId = assetTrack.getTrackID();
        List segments = assetTrack.getSegments();
        ArrayList arrayList = new ArrayList();
        this.preReadReporters.clear();
        Iterator it = segments.iterator();
        while (it.hasNext()) {
            arrayList.add(new DecoderTrackSegment(assetTrack, (AssetTrackSegment) it.next()));
            this.preReadReporters.add(new AverageTimeReporter());
        }
        setTrackSegments(arrayList);
        setFrameRate(getFrameRate() > 0 ? getFrameRate() : (int) assetTrack.getNominalFrameRate());
        setVolume(assetTrack.getPreferredVolume());
        setDecodeType(IDecoder.DecodeType.Video);
        if (assetTrack.getTimeRange() != null) {
            clipRangeAndClearRange(assetTrack.getTimeRange().m292clone());
        }
    }

    private void clipRangeAndRemoveRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || cMTimeRange.getDurationUs() <= 0 || this.segments.size() == 0) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        int iFindSegmentIndexAt = findSegmentIndexAt(start, false);
        if (iFindSegmentIndexAt == -1) {
            return;
        }
        int iFindSegmentIndexAt2 = findSegmentIndexAt(end, false);
        if (iFindSegmentIndexAt2 == -1) {
            iFindSegmentIndexAt2 = this.segments.size() - 1;
        } else if (getSegmentStartTime(iFindSegmentIndexAt2) == end) {
            iFindSegmentIndexAt2--;
        }
        CMTime segmentStartTime = getSegmentStartTime(iFindSegmentIndexAt);
        CMTime segmentStartTime2 = getSegmentStartTime(iFindSegmentIndexAt2);
        DecoderTrackSegment segment = getSegment(iFindSegmentIndexAt);
        DecoderTrackSegment segment2 = getSegment(iFindSegmentIndexAt2);
        if (segment2.getTimeRange().getDurationUs() > 0 && !getSegmentStartTime(iFindSegmentIndexAt2 + 1).smallThan(cMTimeRange.getEnd())) {
            CMTime cMTimeSub = cMTimeRange.getEnd().sub(segmentStartTime2);
            segment2.setTimeRange(new CMTimeRange(segment2.getTimeRange().getStart(), cMTimeSub.divide((segment2.getScaledDuration().getTimeUs() * 1.0f) / segment2.getTimeRange().getDurationUs())));
            segment2.setScaledDuration(cMTimeSub);
        }
        if (segment.getTimeRange().getDurationUs() > 0) {
            CMTime cMTimeSub2 = cMTimeRange.getStart().sub(segmentStartTime);
            CMTime cMTimeDivide = cMTimeSub2.divide((segment.getScaledDuration().getTimeUs() * 1.0f) / segment.getTimeRange().getDurationUs());
            segment.setTimeRange(new CMTimeRange(segment.getTimeRange().getStart().add(cMTimeDivide), segment.getTimeRange().getDuration().sub(cMTimeDivide)));
            segment.setScaledDuration(segment.getScaledDuration().sub(cMTimeSub2));
        }
        for (int size = this.segments.size() - 1; size >= 0; size--) {
            if (size > iFindSegmentIndexAt2 || size < iFindSegmentIndexAt) {
                this.segments.remove(size);
            }
        }
        if (getSegmentStartTime(iFindSegmentIndexAt2 + 1).smallThan(cMTimeRange.getEnd())) {
            this.segments.add(new DecoderTrackSegment(new CMTimeRange(CMTime.CMTimeZero, end.sub(segment2.getScaledDuration().add(segmentStartTime2))), (DecoderAssetTrack) null));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:130|74|(11:76|(2:78|79)|119|81|(4:83|127|84|85)(1:88)|89|90|121|91|139|112)|80|119|81|(0)(0)|89|90|121|91|139|112) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d8, code lost:
    
        r5.release(true);
        free(r5.outputSurface());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ac, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ae, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014d A[Catch: Exception -> 0x01b2, all -> 0x01fd, TryCatch #7 {, blocks: (B:4:0x0007, B:9:0x0010, B:13:0x002a, B:16:0x003a, B:18:0x0040, B:20:0x004c, B:22:0x005a, B:23:0x0074, B:44:0x00cb, B:74:0x0149, B:76:0x014d, B:78:0x0153, B:81:0x0160, B:83:0x0165, B:84:0x016a, B:89:0x018a, B:91:0x0190, B:99:0x01b6, B:106:0x01e7, B:108:0x01eb, B:110:0x01f3, B:104:0x01e4, B:88:0x0176, B:45:0x00cc, B:47:0x00e8, B:49:0x00f0, B:51:0x00f6, B:52:0x00f8, B:73:0x0148, B:53:0x00f9, B:55:0x00fd, B:57:0x0101, B:59:0x0105, B:61:0x010d, B:62:0x0118, B:65:0x012b, B:66:0x0141, B:69:0x0144, B:24:0x0075, B:26:0x0079, B:28:0x0081, B:30:0x0087, B:32:0x008f, B:33:0x009a, B:36:0x00ad, B:37:0x00c3, B:40:0x00c6, B:101:0x01d8), top: B:129:0x0007, inners: #3, #4, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0165 A[Catch: Exception -> 0x01ae, all -> 0x01fd, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ae, blocks: (B:81:0x0160, B:83:0x0165, B:89:0x018a, B:88:0x0176), top: B:119:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0176 A[Catch: Exception -> 0x01ae, all -> 0x01fd, TRY_ENTER, TryCatch #0 {Exception -> 0x01ae, blocks: (B:81:0x0160, B:83:0x0165, B:89:0x018a, B:88:0x0176), top: B:119:0x0160 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized com.tencent.tav.decoder.IVideoDecoder createDecoder(com.tencent.tav.decoder.DecoderTrackSegment r17, com.tencent.tav.coremedia.CMTime r18) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.decoder.VideoDecoderTrack.createDecoder(com.tencent.tav.decoder.DecoderTrackSegment, com.tencent.tav.coremedia.CMTime):com.tencent.tav.decoder.IVideoDecoder");
    }

    private void createNextDecoder(int i16) {
        int i17;
        ArrayList<DecoderTrackSegment> arrayList = this.segments;
        if (arrayList == null || !PRE_READ || (i17 = i16 + 1) >= arrayList.size() || this.decoderCreateThread != null) {
            return;
        }
        DecoderAssetTrack videoAsset = getSegment(i17).getVideoAsset();
        if (videoAsset != null) {
            DecoderWrapper decoderWrapper = this.nextDecoder;
            if (decoderWrapper == null || !ExtractorUtils.isSameExtractor(decoderWrapper.extractor, videoAsset)) {
                createDecoder(videoAsset, i17);
                return;
            }
            return;
        }
        DecoderWrapper decoderWrapper2 = this.nextDecoder;
        if (decoderWrapper2 == null || decoderWrapper2.segmentIndex == i16) {
            return;
        }
        decoderWrapper2.decoder.start(getSegment(i16).getTimeRange());
        this.nextDecoder.segmentIndex = i16;
    }

    private CMSampleBuffer createSampleBuffer(boolean z16) {
        CMSampleBuffer cMSampleBuffer = this.currentFrame;
        if (cMSampleBuffer != null) {
            return createSampleBuffer(this.lastSampleState, cMSampleBuffer.getTextureInfo(), z16);
        }
        CMSampleState cMSampleState = this.lastSampleState;
        IVideoDecoder iVideoDecoder = this.currentDecoder;
        return createSampleBuffer(cMSampleState, iVideoDecoder == null ? null : iVideoDecoder.getTextureInfo(), z16);
    }

    private synchronized CMSampleBuffer doReadSample(CMTime cMTime) {
        return doReadSample(cMTime, false);
    }

    private int findSegmentIndexAt(CMTime cMTime, boolean z16) {
        boolean z17;
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        Iterator<DecoderTrackSegment> it = this.segments.iterator();
        boolean z18 = false;
        int i16 = 0;
        while (true) {
            z17 = true;
            if (!it.hasNext()) {
                break;
            }
            CMTime scaledDuration = it.next().getScaledDuration();
            if (cMTime.compare(cMTimeAdd) >= 0 && cMTime.smallThan(cMTimeAdd.add(scaledDuration))) {
                z18 = true;
                break;
            }
            cMTimeAdd = cMTimeAdd.add(scaledDuration);
            i16++;
        }
        if (z18 || cMTime != cMTimeAdd || i16 <= 0 || !z16) {
            z17 = z18;
        } else {
            i16--;
        }
        if (z17) {
            return i16;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void free(Surface surface) {
        if (surface != null) {
            try {
                this.surfaceCreator.free(surface);
            } catch (Exception unused) {
            }
        }
    }

    private DecoderTrackSegment getCurrentSegment() {
        return getSegment(this.segmentIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DecoderTrackSegment getSegment(int i16) {
        return this.segments.get(i16);
    }

    private CMTime getSegmentStartTime(int i16) {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i17 = 0; i17 < i16 && i17 < this.segments.size(); i17++) {
            cMTimeAdd = CMTime.add(cMTimeAdd, getSegment(i17).getScaledDuration());
        }
        return cMTimeAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logVerbose(String str) {
        Logger.v(TAG, str);
    }

    private boolean needSwitchNextFrame(CMSampleBuffer cMSampleBuffer, CMSampleBuffer cMSampleBuffer2, CMTime cMTime) {
        if (cMSampleBuffer == null) {
            return true;
        }
        CMTime time = cMSampleBuffer2.getTime();
        CMTime cMTime2 = CMTime.CMTimeZero;
        if (time.smallThan(cMTime2)) {
            return true;
        }
        long timeUs = cMSampleBuffer2.getTime().getTimeUs();
        long timeUs2 = cMTime.getTimeUs();
        if (cMSampleBuffer2.isNewFrame()) {
            for (int i16 = 0; i16 < this.segmentIndex && i16 < this.segments.size(); i16++) {
                cMTime2.add(this.segments.get(i16).getScaledDuration());
            }
            if (cMTime.bigThan(cMSampleBuffer.getTime()) && !cMTime.smallThan(cMTime2)) {
                return true;
            }
        }
        return Math.abs(timeUs2) >= Math.abs(timeUs);
    }

    private boolean nextSegment(boolean z16) {
        Logger.d(TAG, "nextSegment:" + z16);
        int i16 = this.segmentIndex + 1;
        this.segmentIndex = i16;
        this._outputSurface = null;
        if (i16 >= this.segments.size()) {
            this.segmentIndex = -1;
            return false;
        }
        CMTime segmentStartTime = getSegmentStartTime(this.segmentIndex);
        this.currentSegmentStartTime = segmentStartTime;
        this.lastSampleState = new CMSampleState(segmentStartTime);
        DecoderTrackSegment currentSegment = getCurrentSegment();
        if (currentSegment.getVideoAsset() != null) {
            synchronized (this.currentDecoderLock) {
                IVideoDecoder iVideoDecoder = this.currentDecoder;
                if (iVideoDecoder != null && iVideoDecoder.getSourcePath() != null) {
                    new ReleaseDecoderThread(this.currentDecoder).start();
                    this.currentDecoder = null;
                }
            }
            IVideoDecoder iVideoDecoderCreateDecoder = createDecoder(currentSegment, z16 ? getCurrentSegment().getDecoderStartTime() : CMTime.CMTimeInvalid);
            synchronized (this.currentDecoderLock) {
                this.currentDecoder = iVideoDecoderCreateDecoder;
                if (iVideoDecoderCreateDecoder != null && iVideoDecoderCreateDecoder.hasTrack()) {
                    if (z16) {
                        this.currentDecoder.seekTo(currentSegment.getDecoderStartTime());
                    }
                    this._outputSurface = this.currentDecoder.outputSurface();
                }
            }
        } else {
            Logger.d(TAG, "nextSegment: videoAsset is null");
            synchronized (this.currentDecoderLock) {
                if (this.currentDecoder != null) {
                    new ReleaseDecoderThread(this.currentDecoder).start();
                    this.currentDecoder = null;
                }
            }
        }
        if (currentSegment.getScaledDuration().getTimeUs() > 0) {
            this._speed = (currentSegment.getTimeRange().getDurationUs() * 1.0f) / currentSegment.getScaledDuration().getTimeUs();
        }
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("nextSegment:");
        sb6.append(this.currentDecoder == null);
        sb6.append(" ");
        sb6.append(this._speed);
        Logger.d(str, sb6.toString());
        return true;
    }

    private void release(Surface surface) {
        if (surface != null) {
            try {
                surface.release();
            } catch (Exception unused) {
            }
        }
    }

    private void releaseDecoder() {
        if (this.currentDecoder == null) {
            return;
        }
        synchronized (this.currentDecoderLock) {
            IVideoDecoder iVideoDecoder = this.currentDecoder;
            if (iVideoDecoder != null && iVideoDecoder.getSourcePath() != null) {
                this.decodeReporter.add(this.currentDecoder.getDecodePerformance());
                new ReleaseDecoderThread(this.currentDecoder).start();
                this.currentDecoder = null;
            }
        }
    }

    private CMTime segmentsDuration() {
        return getSegmentStartTime(this.segments.size());
    }

    private CMSampleBuffer switchToNextFrame() {
        VideoTexture texture;
        this.currentFrame = createSampleBuffer(this.nextFrame.getState(), this.nextFrame.getTextureInfo(), this.nextFrame.isNewFrame());
        if (this.nextFrame.isNewFrame()) {
            CMSampleBuffer cMSampleBuffer = this.nextFrame;
            if ((cMSampleBuffer instanceof CacheSampleBuffer) && (texture = ((CacheSampleBuffer) cMSampleBuffer).getTexture()) != null && !Thread.currentThread().getName().equals("VideoDecoder")) {
                logVerbose("readSample: awaitNewImage: " + this.nextFrame.getTime());
                try {
                    texture.awaitNewImage();
                } catch (Throwable th6) {
                    Logger.e(TAG, "readSample: videoTexture.awaitNewImage() error", th6);
                    return createSampleBuffer(CMSampleState.fromError(-3L));
                }
            }
        }
        this.nextFrame = createSampleBuffer(new CMSampleState());
        if (!this.currentFrame.getTime().smallThan(CMTime.CMTimeZero)) {
            return null;
        }
        this.lastSampleState = this.currentFrame.getState();
        return createSampleBuffer(this.currentFrame.getState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryReleaseDecoder(IVideoDecoder iVideoDecoder) {
        if (iVideoDecoder != null) {
            try {
                iVideoDecoder.release(true);
                free(iVideoDecoder.outputSurface());
            } catch (Exception e16) {
                Logger.e(TAG, "tryReleaseDecoder Exception, ignore", e16);
            }
        }
    }

    private boolean unNeedReDecoderNextFrame(CMTime cMTime) {
        CMSampleBuffer cMSampleBuffer = this.nextFrame;
        boolean z16 = cMSampleBuffer != null && cMSampleBuffer.getTime().bigThan(cMTime);
        CMSampleBuffer cMSampleBuffer2 = this.nextFrame;
        return z16 || (cMSampleBuffer2 != null && this.currentFrame != null && cMSampleBuffer2.getTime().bigThan(this.currentFrame.getTime()));
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public synchronized void asyncReadNextSample(CMTime cMTime) {
        if (unNeedReDecoderNextFrame(cMTime)) {
            return;
        }
        if (this.isReleased) {
            return;
        }
        this.nextFrame = new CMSampleBuffer(cMTime);
        synchronized (this.decoderThread) {
            this.decoderThread.action();
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void clipRangeAndClearRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || cMTimeRange.getDurationUs() <= 0 || this.segments.size() == 0) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        CMTime cMTimeSegmentsDuration = segmentsDuration();
        clipRangeAndRemoveRange(cMTimeRange);
        if (start.getValue() != 0) {
            this.segments.add(0, new DecoderTrackSegment(new CMTimeRange(CMTime.CMTimeZero, start), (DecoderAssetTrack) null));
        }
        if (end.getTimeUs() < cMTimeSegmentsDuration.getTimeUs()) {
            this.segments.add(new DecoderTrackSegment(new CMTimeRange(end, new CMTime(cMTimeSegmentsDuration.getTimeSeconds() - end.getTimeSeconds())), (DecoderAssetTrack) null));
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getCurrentSampleTime() {
        return this.lastSampleState.getTime();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public AverageTimeReporter getDecodePerformance() {
        return this.decodeReporter;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getDuration() {
        CMTime cMTime = this.duration;
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        if (cMTime == cMTimeAdd) {
            Iterator<DecoderTrackSegment> it = this.segments.iterator();
            while (it.hasNext()) {
                cMTimeAdd = cMTimeAdd.add(it.next().getScaledDuration());
            }
            this.duration = cMTimeAdd;
        }
        return this.duration;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getFrameDuration() {
        return this.frameDuration;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getFrameRate() {
        return this.frameRate;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public long getLaggingTime() {
        long jMax = 0;
        for (int i16 = 1; i16 < this.preReadReporters.size(); i16++) {
            jMax += Math.max(0L, this.preReadReporters.get(i16).average() - (this.segments.get(i16).getScaledDuration().getTimeUs() / 1000));
        }
        return jMax;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getTrackId() {
        return this.trackId;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample() {
        return this.lastSampleState.isInvalid() ? readSample(CMTime.CMTimeZero) : readSample(this.lastSampleState.getTime().add(this.frameDuration));
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer seekTo(CMTime cMTime, boolean z16, boolean z17) {
        logVerbose("seekTo:[time " + cMTime + "] [needRead " + z16 + "] [quickSeek " + z17 + "]");
        synchronized (this.nextFrameDecoderLock) {
            this.currentFrame = null;
            this.nextFrame = null;
        }
        synchronized (this) {
            if (this.started && !this.isReleased) {
                int iFindSegmentIndexAt = findSegmentIndexAt(cMTime, true);
                if (iFindSegmentIndexAt == -1) {
                    this.segmentIndex = -1;
                    Logger.e(TAG, "seekTo: [failed] [index " + iFindSegmentIndexAt + "]");
                    return null;
                }
                CMTime segmentStartTime = getSegmentStartTime(iFindSegmentIndexAt);
                if (this.segmentIndex != iFindSegmentIndexAt || this.currentDecoder == null) {
                    this.segmentIndex = iFindSegmentIndexAt - 1;
                    nextSegment(false);
                }
                CMTime cMTimeMulti = cMTime.sub(segmentStartTime).multi(this._speed);
                DecoderTrackSegment currentSegment = getCurrentSegment();
                IVideoDecoder iVideoDecoder = this.currentDecoder;
                if (iVideoDecoder == null) {
                    this.lastSampleState = new CMSampleState(cMTime);
                    Logger.e(TAG, "seekTo: [failed] [currentDecoder == null]");
                    return null;
                }
                iVideoDecoder.seekTo(currentSegment.getDecoderStartTime().add(cMTimeMulti), z17);
                if (cMTime.bigThan(this.frameDuration)) {
                    this.lastSampleState = new CMSampleState(cMTime.sub(this.frameDuration));
                } else {
                    this.lastSampleState = new CMSampleState(cMTime);
                }
                CMSampleBuffer sample = z16 ? readSample() : null;
                this.currentFrame = null;
                this.nextFrame = null;
                logVerbose("seekTo: [success] [lastSampleState " + this.lastSampleState + "] [sampleBuffer " + sample + "]");
                return sample;
            }
            Logger.e(TAG, "seekTo: [failed] [started " + this.started + "] [isReleased " + this.isReleased + "]");
            return null;
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setDecodeType(IDecoder.DecodeType decodeType) {
        this.decodeType = decodeType;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setFrameRate(int i16) {
        this.frameRate = i16;
        this.frameDuration = new CMTime(600 / i16, 600);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setTrackSegments(List<DecoderTrackSegment> list) {
        if (this.segments == null) {
            this.segments = new ArrayList<>();
        }
        this.segments.clear();
        this.segments.addAll(list);
    }

    public void setVideoComposition(VideoComposition videoComposition) {
        this.videoComposition = videoComposition;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setVolume(float f16) {
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start() {
        start(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized CMSampleBuffer doReadSample(CMTime cMTime, boolean z16) {
        IVideoDecoder iVideoDecoder;
        logVerbose("doReadSample: step 1 ");
        if (this.isReleased) {
            return createSampleBuffer(-100L);
        }
        if (cMTime == null) {
            return createSampleBuffer(-3L);
        }
        if (this.segmentIndex == -1) {
            return this.lastSampleState.getStateCode() >= -1 ? createSampleBuffer(-1L) : createSampleBuffer(-100L);
        }
        DecoderTrackSegment currentSegment = getCurrentSegment();
        CMSampleState cMSampleStateFromError = CMSampleState.fromError(-1L);
        boolean z17 = false;
        boolean z18 = false;
        while (true) {
            logVerbose("doReadSample: step 2 ");
            if (this.currentDecoder == null) {
                this.lastSampleState = new CMSampleState(this.lastSampleState.getTime().add(this.frameDuration));
                if (this.lastSampleState.getTime().smallThan(this.currentSegmentStartTime.add(currentSegment.getScaledDuration()))) {
                    IDecoderTrack.SurfaceCreator surfaceCreator = this.surfaceCreator;
                    return surfaceCreator == null ? createSampleBuffer(this.lastSampleState) : createSampleBuffer(this.lastSampleState, surfaceCreator.videoTextureForSurface(this._outputSurface), false);
                }
            } else {
                CMTime cMTimeLimitMin = cMTime.sub(this.currentSegmentStartTime).multi(this._speed).limitMin(CMTime.CMTimeZero);
                if (cMTimeLimitMin.getTimeUs() > currentSegment.getScaledDuration().getTimeUs() * this._speed) {
                    cMSampleStateFromError = CMSampleState.fromError(-1L);
                } else {
                    CMTime cMTimeAdd = cMTimeLimitMin.add(currentSegment.getDecoderStartTime());
                    IVideoDecoder iVideoDecoder2 = this.currentDecoder;
                    cMSampleStateFromError = iVideoDecoder2 == null ? CMSampleState.fromError(-100L) : iVideoDecoder2.readSample(cMTimeAdd);
                    z18 = true;
                }
            }
            if (!cMSampleStateFromError.stateMatchingTo(-1) && !cMSampleStateFromError.getTime().bigThan(currentSegment.getTimeRange().getDuration())) {
                if (cMSampleStateFromError.getStateCode() < 0) {
                    return !cMSampleStateFromError.stateMatchingTo(-3) ? createSampleBuffer(this.lastSampleState) : createSampleBuffer(cMSampleStateFromError);
                }
                logVerbose("doReadSample: step 3 ");
                CMTime cMTimeSub = cMSampleStateFromError.getTime().sub(currentSegment.getDecoderStartTime());
                if (cMTimeSub.bigThan(currentSegment.getTimeRange().getDuration())) {
                    cMTimeSub = currentSegment.getTimeRange().getDuration();
                }
                CMSampleState cMSampleState = new CMSampleState(this.currentSegmentStartTime.add(cMTimeSub.divide(this._speed)), cMSampleStateFromError.performance);
                logVerbose("readSample: currentTime = " + cMTime + "  sampleState = " + cMSampleState);
                return createSampleBuffer(cMSampleState, true);
            }
            if (currentSegment.getScaledDuration().add(this.currentSegmentStartTime).sub(this.frameDuration).bigThan(cMTime)) {
                if (z18 && (iVideoDecoder = this.currentDecoder) != null && iVideoDecoder.isLastFrameValid()) {
                    z17 = true;
                }
                return createSampleBuffer(new CMSampleState(cMTime), z17);
            }
            if (z16) {
                Logger.d(TAG, "async read finish , skip it!");
                return null;
            }
            if (!nextSegment(true)) {
                return createSampleBuffer(CMSampleState.fromError(-1L), false);
            }
            currentSegment = getCurrentSegment();
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public synchronized void release() {
        this.decoderThread.release();
        Logger.d(TAG, "release: start " + this);
        this.isReleased = true;
        this.segments.clear();
        IVideoDecoder iVideoDecoder = this.currentDecoder;
        if (iVideoDecoder != null) {
            this.decodeReporter.add(iVideoDecoder.getDecodePerformance());
            this.currentDecoder.release(true);
            release(this.currentDecoder.outputSurface());
            this.currentDecoder = null;
        }
        synchronized (this.nextDecoderLock) {
            DecoderWrapper decoderWrapper = this.nextDecoder;
            if (decoderWrapper != null) {
                decoderWrapper.release();
                this.nextDecoder = null;
            }
        }
        CMSampleBuffer cMSampleBuffer = this.currentFrame;
        if (cMSampleBuffer != null && cMSampleBuffer.getTextureInfo() != null) {
            this.currentFrame.getTextureInfo().release();
        }
        CMSampleBuffer cMSampleBuffer2 = this.nextFrame;
        if (cMSampleBuffer2 != null && (cMSampleBuffer2 instanceof CacheSampleBuffer) && ((CacheSampleBuffer) cMSampleBuffer2).getTexture() != null) {
            ((CacheSampleBuffer) this.nextFrame).getTexture().release();
        }
        Logger.d(TAG, "release: finish");
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator) {
        start(surfaceCreator, null);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator, CMTimeRange cMTimeRange) {
        Logger.d(TAG, "VideoDecoderTrack start:" + cMTimeRange);
        if (this.segments.size() == 0) {
            release();
            return;
        }
        this.isReleased = false;
        this.started = true;
        this.surfaceCreator = surfaceCreator;
        this.segmentIndex = -1;
        this.decoderThread.start();
        clipRangeAndRemoveRange(cMTimeRange);
        nextSegment(true);
        Logger.d(TAG, "VideoDecoderTrack start finish:");
    }

    private CMSampleBuffer createSampleBuffer(CMSampleState cMSampleState, boolean z16) {
        IVideoDecoder iVideoDecoder = this.currentDecoder;
        if (iVideoDecoder instanceof VideoDecoder) {
            return createSampleBuffer(cMSampleState, this.surfaceCreator.videoTextureForSurface(this._outputSurface), z16);
        }
        return createSampleBuffer(cMSampleState, iVideoDecoder == null ? null : iVideoDecoder.getTextureInfo(), z16);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample(CMTime cMTime) {
        CMSampleBuffer cMSampleBufferSwitchToNextFrame;
        CMSampleBuffer cMSampleBuffer;
        logVerbose("readSample: start expectFrameTime = " + cMTime);
        if (this.isReleased) {
            releaseDecoder();
            return createSampleBuffer(CMSampleState.fromError(-100L));
        }
        if (cMTime.bigThan(getDuration())) {
            releaseDecoder();
            return createSampleBuffer(CMSampleState.fromError(-1L));
        }
        if (this.decodeError) {
            Logger.w(TAG, "skip this frame by decode error, expectFrameTime = " + cMTime);
            return new CMSampleBuffer(CMSampleState.fromExportError(-3L, -201, "", this.decodeException));
        }
        CMSampleBuffer cMSampleBuffer2 = this.currentFrame;
        if (cMSampleBuffer2 != null && cMSampleBuffer2.getTime().getTimeUs() >= 0 && this.currentFrame.getTextureInfo() != null && !this.currentFrame.getTime().smallThan(cMTime)) {
            CMSampleState cMSampleState = new CMSampleState(cMTime);
            this.lastSampleState = cMSampleState;
            CMSampleBuffer cMSampleBufferCreateSampleBuffer = createSampleBuffer(cMSampleState, this.currentFrame.getTextureInfo(), false);
            cMSampleBufferCreateSampleBuffer.getState().performance.stage = CMPerformance.CMPerformanceStage.DECODE_JUMP;
            String str = TAG;
            StringBuilder sb6 = new StringBuilder("skip frame by jump, expectFrameTime = ");
            sb6.append(cMTime);
            sb6.append(" currentFrame = ");
            CMSampleBuffer cMSampleBuffer3 = this.currentFrame;
            sb6.append(cMSampleBuffer3 == null ? CMTime.CMTimeZero : cMSampleBuffer3.getTime());
            Logger.i(str, sb6.toString());
            return cMSampleBufferCreateSampleBuffer;
        }
        logVerbose("readSample: step 1 ");
        CMTime cMTimeAdd = cMTime.sub(this.frameDuration).add(new CMTime(1L, cMTime.timeScale));
        if (findSegmentIndexAt(cMTime, false) == this.segmentIndex && (cMSampleBuffer = this.nextFrame) != null && cMSampleBuffer.getState().getStateCode() >= 0 && this.decodeType == IDecoder.DecodeType.Video) {
            synchronized (this.nextFrameDecoderLock) {
                CMSampleBuffer cMSampleBuffer4 = this.nextFrame;
                if (cMSampleBuffer4 == null || cMSampleBuffer4.getState().getStateCode() < -1 || (this.nextFrame.getTextureInfo() == null && this.nextFrame.getSampleByteBuffer() == null)) {
                    logVerbose("readSample:" + cMTimeAdd + " nextFrame not hit time");
                    this.nextFrame = doReadSample(cMTimeAdd);
                }
            }
        } else {
            logVerbose("readSample:" + cMTimeAdd + " nextFrame not hit");
            if (findSegmentIndexAt(cMTime, false) != this.segmentIndex) {
                this.nextFrame = doReadSample(cMTime);
            } else {
                this.nextFrame = doReadSample(cMTimeAdd);
            }
        }
        logVerbose("readSample: step 2 ");
        boolean zNeedSwitchNextFrame = needSwitchNextFrame(this.currentFrame, this.nextFrame, cMTime);
        String str2 = TAG;
        StringBuilder sb7 = new StringBuilder("readSample: needSwitch: ");
        sb7.append(zNeedSwitchNextFrame);
        sb7.append(" expectFrameTime = ");
        sb7.append(cMTime);
        sb7.append(" currentFrame = ");
        CMSampleBuffer cMSampleBuffer5 = this.currentFrame;
        sb7.append(cMSampleBuffer5 == null ? CMTime.CMTimeZero : cMSampleBuffer5.getTime());
        sb7.append("  nextFrame = ");
        sb7.append(this.nextFrame);
        Logger.i(str2, sb7.toString());
        if (zNeedSwitchNextFrame && (cMSampleBufferSwitchToNextFrame = switchToNextFrame()) != null) {
            return cMSampleBufferSwitchToNextFrame;
        }
        logVerbose("readSample: step 3 ");
        createNextDecoder(this.segmentIndex);
        CMSampleState cMSampleState2 = new CMSampleState(cMTime);
        this.lastSampleState = cMSampleState2;
        cMSampleState2.performance = this.currentFrame.getState().performance;
        logVerbose("readSample: step 4 ");
        return createSampleBuffer(zNeedSwitchNextFrame);
    }

    private CMSampleBuffer createSampleBuffer(long j16) {
        return createSampleBuffer(CMSampleState.fromError(j16));
    }

    private CMSampleBuffer createSampleBuffer(CMSampleState cMSampleState) {
        return new CMSampleBuffer(cMSampleState);
    }

    private CMSampleBuffer createSampleBuffer(CMSampleState cMSampleState, VideoTexture videoTexture, boolean z16) {
        CacheSampleBuffer cacheSampleBuffer = new CacheSampleBuffer(cMSampleState, videoTexture == null ? null : videoTexture.getTextureInfo(), z16);
        cacheSampleBuffer.setTexture(videoTexture);
        return cacheSampleBuffer;
    }

    private CMSampleBuffer createSampleBuffer(CMSampleState cMSampleState, TextureInfo textureInfo, boolean z16) {
        return new CMSampleBuffer(cMSampleState, textureInfo, z16);
    }

    private void createDecoder(DecoderAssetTrack decoderAssetTrack, int i16) {
        CGSize cGSize;
        try {
            IDecoderTrack.SurfaceCreator surfaceCreator = this.surfaceCreator;
            if (surfaceCreator == null || (cGSize = decoderAssetTrack.size) == null) {
                return;
            }
            DecoderCreateThread decoderCreateThread = new DecoderCreateThread(decoderAssetTrack, surfaceCreator.createOutputSurface((int) cGSize.width, (int) cGSize.height, decoderAssetTrack.preferRotation), i16);
            this.decoderCreateThread = decoderCreateThread;
            decoderCreateThread.start();
        } catch (Exception e16) {
            Logger.e(TAG, "createNextDecoder: try start DecoderCreateThread", e16);
        }
    }
}
