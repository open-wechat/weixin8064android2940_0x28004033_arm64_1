package com.tencent.tav.decoder.ofs;

import android.view.Surface;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.AssetTrackSegment;
import com.tencent.tav.codec.IDecoderFactory;
import com.tencent.tav.core.composition.VideoComposition;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.DecoderAssetTrack;
import com.tencent.tav.decoder.DecoderTrackSegment;
import com.tencent.tav.decoder.IDecoder;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.IVideoDecoder;
import com.tencent.tav.decoder.ImageDecoder;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.VideoDecoder;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.ExtractorUtils;
import com.tencent.tav.report.AverageTimeReporter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class OptimizedFrameSamplingVideoDecoderTrack implements IDecoderTrack {
    public static boolean LOG_VERBOSE = false;
    public static boolean PRE_READ = true;
    private static final String TAG = "OFSVDecoderTrack";
    private Surface _outputSurface;
    private IVideoDecoder currentDecoder;
    private final Object currentDecoderLock;
    private CMTime currentSegmentStartTime;
    private boolean decodeError;
    private Exception decodeException;
    private final AverageTimeReporter decodeReporter;
    private DecoderCreateThread decoderCreateThread;
    private IDecoderFactory decoderFactory;
    private CMTime duration;
    private boolean isReleased;
    private CMSampleState lastSampleState;
    private DecoderWrapper nextDecoder;
    private final Object nextDecoderLock;
    private final Object nextFrameDecoderLock;
    private final ArrayList<AverageTimeReporter> preReadReporters;
    private int segmentIndex;
    private boolean started;
    private IDecoderTrack.SurfaceCreator surfaceCreator;
    private final int trackId;
    private VideoComposition videoComposition;
    private CMTime outputFrameDuration = new CMTime(1, 30);
    private ArrayList<DecoderTrackSegment> segments = new ArrayList<>();

    public class DecoderCreateThread extends Thread {
        private Surface outputSurface;
        private int segmentIndex;
        DecoderAssetTrack videoAsset;

        private void checkCreateDecoder() {
            if (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder == null || !ExtractorUtils.isSameExtractor(OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.extractor, this.videoAsset)) {
                if (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder == null) {
                    createDecoder();
                    return;
                }
                Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "DecoderCreateThread create - " + this.videoAsset.assetPath);
                if (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.decoder != null && OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.decoder != OptimizedFrameSamplingVideoDecoderTrack.this.currentDecoder) {
                    releaseNextDecoder();
                }
                createDecoder();
            }
        }

        private void createDecoder() {
            IVideoDecoder optimizedFrameSamplingVideoDecoder;
            if (OptimizedFrameSamplingVideoDecoderTrack.this.segments == null || this.segmentIndex >= OptimizedFrameSamplingVideoDecoderTrack.this.segments.size()) {
                return;
            }
            IVideoDecoder iVideoDecoder = null;
            byte b16 = 0;
            try {
                Surface surface = this.outputSurface;
                DecoderAssetTrack decoderAssetTrack = this.videoAsset;
                if (decoderAssetTrack.sourceType == 3) {
                    optimizedFrameSamplingVideoDecoder = new ImageDecoder();
                    try {
                        OptimizedFrameSamplingVideoDecoderTrack.this.free(surface);
                        optimizedFrameSamplingVideoDecoder.init(this.videoAsset.assetPath, ImageDecoder.IMAGE_DECODE_SIZE, null);
                    } catch (Exception e16) {
                        e = e16;
                        iVideoDecoder = optimizedFrameSamplingVideoDecoder;
                        Logger.e(OptimizedFrameSamplingVideoDecoderTrack.TAG, "createDecoder: ", e);
                        OptimizedFrameSamplingVideoDecoderTrack.this.tryReleaseDecoder(iVideoDecoder);
                        return;
                    }
                } else {
                    optimizedFrameSamplingVideoDecoder = new OptimizedFrameSamplingVideoDecoder(decoderAssetTrack.assetPath, (RenderContext) OptimizedFrameSamplingVideoDecoderTrack.this.surfaceCreator, surface, OptimizedFrameSamplingVideoDecoderTrack.this.surfaceCreator.videoTextureForSurface(this.outputSurface), OptimizedFrameSamplingVideoDecoderTrack.this.decoderFactory, OptimizedFrameSamplingVideoDecoderTrack.this.videoComposition, OptimizedFrameSamplingVideoDecoderTrack.this.outputFrameDuration);
                }
                optimizedFrameSamplingVideoDecoder.start(OptimizedFrameSamplingVideoDecoderTrack.this.getSegment(this.segmentIndex).getTimeRange(), OptimizedFrameSamplingVideoDecoderTrack.this.getSegment(this.segmentIndex).getDecoderStartTime());
                OptimizedFrameSamplingVideoDecoderTrack optimizedFrameSamplingVideoDecoderTrack = OptimizedFrameSamplingVideoDecoderTrack.this;
                optimizedFrameSamplingVideoDecoderTrack.nextDecoder = new DecoderWrapper();
                OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.outputSurface = surface;
                OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.decoder = optimizedFrameSamplingVideoDecoder;
                OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.extractor = this.videoAsset;
                OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.segmentIndex = this.segmentIndex;
                ((AverageTimeReporter) OptimizedFrameSamplingVideoDecoderTrack.this.preReadReporters.get(this.segmentIndex)).add(optimizedFrameSamplingVideoDecoder.getPreReadCost());
                Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "DecoderCreateThread success - " + this.videoAsset.assetPath);
            } catch (Exception e17) {
                e = e17;
            }
        }

        private void releaseNextDecoder() {
            synchronized (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoderLock) {
                if (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder != null) {
                    OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder.release();
                    OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoder = null;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            StringBuilder sb6 = new StringBuilder("DecoderCreateThread start - ");
            sb6.append(this.videoAsset.assetPath);
            sb6.append(" - ");
            sb6.append(this.outputSurface != null);
            Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, sb6.toString());
            if (OptimizedFrameSamplingVideoDecoderTrack.this.isReleased) {
                OptimizedFrameSamplingVideoDecoderTrack.this.decoderCreateThread = null;
                return;
            }
            synchronized (OptimizedFrameSamplingVideoDecoderTrack.this.nextDecoderLock) {
                checkCreateDecoder();
            }
            OptimizedFrameSamplingVideoDecoderTrack.this.decoderCreateThread = null;
            if (OptimizedFrameSamplingVideoDecoderTrack.this.isReleased) {
                releaseNextDecoder();
            }
            Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "DecoderCreateThread finish - " + this.videoAsset.assetPath);
        }

        private DecoderCreateThread(DecoderAssetTrack decoderAssetTrack, Surface surface, int i16) {
            super("DecoderCreateThread " + decoderAssetTrack.assetPath);
            this.videoAsset = decoderAssetTrack;
            this.outputSurface = surface;
            this.segmentIndex = i16;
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
            Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "Video DecoderWrapper release: ");
            OptimizedFrameSamplingVideoDecoderTrack.this.tryReleaseDecoder(this.decoder);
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
                Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "ReleaseDecoderThread start");
                this.decoder.release(true);
                OptimizedFrameSamplingVideoDecoderTrack.this.free(this.decoder.outputSurface());
                this.decoder = null;
                Logger.d(OptimizedFrameSamplingVideoDecoderTrack.TAG, "ReleaseDecoderThread end");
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

    public OptimizedFrameSamplingVideoDecoderTrack(AssetTrack assetTrack, IDecoderFactory iDecoderFactory) {
        ArrayList<AverageTimeReporter> arrayList = new ArrayList<>();
        this.preReadReporters = arrayList;
        this.segmentIndex = -1;
        CMTime cMTime = CMTime.CMTimeZero;
        this.currentSegmentStartTime = cMTime;
        this.lastSampleState = new CMSampleState();
        this.decoderCreateThread = null;
        this.nextDecoderLock = new Object();
        this.currentDecoderLock = new Object();
        this.nextFrameDecoderLock = new Object();
        this.isReleased = false;
        this.duration = cMTime;
        this.surfaceCreator = null;
        this.decodeReporter = new AverageTimeReporter();
        this.started = false;
        this.decodeError = false;
        this.decodeException = null;
        this.decoderFactory = iDecoderFactory;
        this.trackId = assetTrack.getTrackID();
        List segments = assetTrack.getSegments();
        ArrayList arrayList2 = new ArrayList();
        arrayList.clear();
        Iterator it = segments.iterator();
        while (it.hasNext()) {
            arrayList2.add(new DecoderTrackSegment(assetTrack, (AssetTrackSegment) it.next()));
            this.preReadReporters.add(new AverageTimeReporter());
        }
        setTrackSegments(arrayList2);
        setFrameRate(getFrameRate() > 0 ? getFrameRate() : (int) assetTrack.getNominalFrameRate());
        setVolume(assetTrack.getPreferredVolume());
        setDecodeType(IDecoder.DecodeType.Video);
        if (assetTrack.getTimeRange() != null) {
            clipRangeAndClearRange(assetTrack.getTimeRange().m292clone());
        }
    }

    private CMTime ceilAlignToOutputFrameDuration(CMTime cMTime) {
        return this.outputFrameDuration.multi((int) Math.ceil(cMTime.getTimeSeconds() / this.outputFrameDuration.getTimeSeconds()));
    }

    private void clipRangeAndRemoveRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || cMTimeRange.getDurationUs() <= 0 || this.segments.isEmpty()) {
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
        updateTotalDuration();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(2:129|74)|(12:76|(2:78|79)|136|81|82|(5:133|84|140|85|86)(4:91|92|142|93)|94|95|127|96|151|120)|80|136|81|82|(0)(0)|94|95|127|96|151|120) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:129|74|(12:76|(2:78|79)|136|81|82|(5:133|84|140|85|86)(4:91|92|142|93)|94|95|127|96|151|120)|80|136|81|82|(0)(0)|94|95|127|96|151|120) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f3, code lost:
    
        r5.release(true);
        free(r5.outputSurface());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0202 A[Catch: all -> 0x0218, TryCatch #5 {, blocks: (B:4:0x0007, B:9:0x0010, B:13:0x002a, B:16:0x003a, B:18:0x0040, B:20:0x004c, B:22:0x005a, B:23:0x0074, B:44:0x00cb, B:74:0x0149, B:76:0x014d, B:78:0x0153, B:81:0x0160, B:84:0x0165, B:85:0x016a, B:94:0x019d, B:96:0x01a3, B:107:0x01d1, B:114:0x0202, B:116:0x0206, B:118:0x020e, B:112:0x01ff, B:91:0x017c, B:93:0x0199, B:45:0x00cc, B:47:0x00e8, B:49:0x00f0, B:51:0x00f6, B:52:0x00f8, B:73:0x0148, B:53:0x00f9, B:55:0x00fd, B:57:0x0101, B:59:0x0105, B:61:0x010d, B:62:0x0118, B:65:0x012b, B:66:0x0141, B:69:0x0144, B:24:0x0075, B:26:0x0079, B:28:0x0081, B:30:0x0087, B:32:0x008f, B:33:0x009a, B:36:0x00ad, B:37:0x00c3, B:40:0x00c6, B:109:0x01f3), top: B:135:0x0007, inners: #3, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014d A[Catch: Exception -> 0x01cd, all -> 0x0218, TryCatch #2 {Exception -> 0x01cd, blocks: (B:74:0x0149, B:76:0x014d, B:78:0x0153), top: B:129:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017c A[Catch: Exception -> 0x01c7, all -> 0x0218, TRY_ENTER, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x0007, B:9:0x0010, B:13:0x002a, B:16:0x003a, B:18:0x0040, B:20:0x004c, B:22:0x005a, B:23:0x0074, B:44:0x00cb, B:74:0x0149, B:76:0x014d, B:78:0x0153, B:81:0x0160, B:84:0x0165, B:85:0x016a, B:94:0x019d, B:96:0x01a3, B:107:0x01d1, B:114:0x0202, B:116:0x0206, B:118:0x020e, B:112:0x01ff, B:91:0x017c, B:93:0x0199, B:45:0x00cc, B:47:0x00e8, B:49:0x00f0, B:51:0x00f6, B:52:0x00f8, B:73:0x0148, B:53:0x00f9, B:55:0x00fd, B:57:0x0101, B:59:0x0105, B:61:0x010d, B:62:0x0118, B:65:0x012b, B:66:0x0141, B:69:0x0144, B:24:0x0075, B:26:0x0079, B:28:0x0081, B:30:0x0087, B:32:0x008f, B:33:0x009a, B:36:0x00ad, B:37:0x00c3, B:40:0x00c6, B:109:0x01f3), top: B:135:0x0007, inners: #3, #7, #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized com.tencent.tav.decoder.IVideoDecoder createDecoder(com.tencent.tav.decoder.DecoderTrackSegment r20, com.tencent.tav.coremedia.CMTime r21) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.decoder.ofs.OptimizedFrameSamplingVideoDecoderTrack.createDecoder(com.tencent.tav.decoder.DecoderTrackSegment, com.tencent.tav.coremedia.CMTime):com.tencent.tav.decoder.IVideoDecoder");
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

    private CMSampleBuffer createSampleBufferFromError(long j16) {
        return new CMSampleBuffer(CMSampleState.fromError(j16));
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
            CMTime segmentAlignedScaledDuration = getSegmentAlignedScaledDuration(it.next());
            if (cMTime.compare(cMTimeAdd) >= 0 && cMTime.smallThan(cMTimeAdd.add(segmentAlignedScaledDuration))) {
                z18 = true;
                break;
            }
            cMTimeAdd = cMTimeAdd.add(segmentAlignedScaledDuration);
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

    private CMTime getSegmentAlignedScaledDuration(DecoderTrackSegment decoderTrackSegment) {
        return ceilAlignToOutputFrameDuration(decoderTrackSegment.getScaledDuration());
    }

    private CMTime getSegmentStartTime(int i16) {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i17 = 0; i17 < i16 && i17 < this.segments.size(); i17++) {
            cMTimeAdd = CMTime.add(cMTimeAdd, getSegmentAlignedScaledDuration(getSegment(i17)));
        }
        return cMTimeAdd;
    }

    private void logVerbose(String str) {
        Logger.v(TAG, str);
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
        StringBuilder sb6 = new StringBuilder("nextSegment:");
        sb6.append(this.currentDecoder == null);
        Logger.d(TAG, sb6.toString());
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

    private void updateTotalDuration() {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        Iterator<DecoderTrackSegment> it = this.segments.iterator();
        while (it.hasNext()) {
            cMTimeAdd = cMTimeAdd.add(getSegmentAlignedScaledDuration(it.next()));
        }
        this.duration = cMTimeAdd;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public synchronized void asyncReadNextSample(CMTime cMTime) {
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
        if (this.duration == CMTime.CMTimeZero) {
            updateTotalDuration();
        }
        return this.duration;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getFrameDuration() {
        return this.outputFrameDuration;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getFrameRate() {
        return (int) (1.0f / this.outputFrameDuration.getTimeSeconds());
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
        return this.lastSampleState.isInvalid() ? readSample(CMTime.CMTimeZero) : readSample(this.lastSampleState.getTime().add(this.outputFrameDuration));
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer seekTo(CMTime cMTime, boolean z16, boolean z17) {
        logVerbose("seekTo:[time " + cMTime + "] [needRead " + z16 + "] [quickSeek " + z17 + "]");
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
                CMTime cMTimeSub = cMTime.sub(segmentStartTime);
                DecoderTrackSegment currentSegment = getCurrentSegment();
                IVideoDecoder iVideoDecoder = this.currentDecoder;
                if (iVideoDecoder == null) {
                    this.lastSampleState = new CMSampleState(cMTime);
                    Logger.e(TAG, "seekTo: [failed] [currentDecoder == null]");
                    return null;
                }
                iVideoDecoder.seekTo(currentSegment.getDecoderStartTime().add(cMTimeSub), z17);
                if (cMTime.bigThan(this.outputFrameDuration)) {
                    this.lastSampleState = new CMSampleState(cMTime.sub(this.outputFrameDuration));
                } else {
                    this.lastSampleState = new CMSampleState(cMTime);
                }
                CMSampleBuffer sample = z16 ? readSample() : null;
                logVerbose("seekTo: [success] [lastSampleState " + this.lastSampleState + "] [sampleBuffer " + sample + "]");
                return sample;
            }
            Logger.e(TAG, "seekTo: [failed] [started " + this.started + "] [isReleased " + this.isReleased + "]");
            return null;
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setDecodeType(IDecoder.DecodeType decodeType) {
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setFrameRate(int i16) {
        this.outputFrameDuration = new CMTime(600 / i16, 600);
        updateTotalDuration();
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

    private CMSampleBuffer createSampleBufferFromError(long j16, String str, Throwable th6) {
        return new CMSampleBuffer(CMSampleState.fromError(j16, str, th6));
    }

    private synchronized CMSampleBuffer doReadSample(CMTime cMTime, boolean z16) {
        CMSampleBuffer cMSampleBufferCreateSampleBufferFromError;
        logVerbose("doReadSample: step 1 ");
        if (this.isReleased) {
            return createSampleBufferFromError(-100L);
        }
        if (cMTime == null) {
            return createSampleBufferFromError(-3L);
        }
        if (this.segmentIndex == -1) {
            return this.lastSampleState.getStateCode() >= -1 ? createSampleBufferFromError(-1L) : createSampleBufferFromError(-100L);
        }
        DecoderTrackSegment currentSegment = getCurrentSegment();
        while (true) {
            logVerbose("doReadSample: step 2 ");
            if (this.currentDecoder == null) {
                if (this.lastSampleState.isInvalid()) {
                    this.lastSampleState = new CMSampleState(CMTime.CMTimeZero);
                } else {
                    this.lastSampleState = new CMSampleState(this.lastSampleState.getTime().add(this.outputFrameDuration));
                }
                if (this.lastSampleState.getTime().smallThan(this.currentSegmentStartTime.add(getSegmentAlignedScaledDuration(currentSegment)))) {
                    return createSampleBufferFromError(-3L, "Failed to create decoder", null);
                }
                cMSampleBufferCreateSampleBufferFromError = createSampleBufferFromError(-1L);
            } else {
                CMTime cMTimeLimitMin = cMTime.sub(this.currentSegmentStartTime).limitMin(CMTime.CMTimeZero);
                if (cMTimeLimitMin.smallThan(getSegmentAlignedScaledDuration(currentSegment))) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    CMTime cMTimeAdd = cMTimeLimitMin.add(currentSegment.getDecoderStartTime());
                    IVideoDecoder iVideoDecoder = this.currentDecoder;
                    cMSampleBufferCreateSampleBufferFromError = iVideoDecoder == null ? createSampleBufferFromError(-100L) : iVideoDecoder.readVideoSampleBuffer(cMTimeAdd);
                    Logger.v(TAG, "readVideoSampleBuffer cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    cMSampleBufferCreateSampleBufferFromError = createSampleBufferFromError(-1L);
                }
            }
            if (!cMSampleBufferCreateSampleBufferFromError.getState().stateMatchingTo(-1)) {
                if (cMSampleBufferCreateSampleBufferFromError.getState().getStateCode() < 0) {
                    return cMSampleBufferCreateSampleBufferFromError;
                }
                logVerbose("doReadSample: step 3 ");
                CMSampleState state = cMSampleBufferCreateSampleBufferFromError.getState();
                CMTime cMTimeSub = state.getTime().sub(currentSegment.getDecoderStartTime());
                if (cMTimeSub.bigThan(currentSegment.getTimeRange().getDuration())) {
                    cMTimeSub = currentSegment.getTimeRange().getDuration();
                }
                CMSampleState cMSampleState = new CMSampleState(this.currentSegmentStartTime.add(cMTimeSub), state.performance);
                logVerbose("readSample: currentTime = " + cMTime + "  sampleState = " + cMSampleState);
                return new CMSampleBuffer(cMSampleState, cMSampleBufferCreateSampleBufferFromError.getTextureInfo());
            }
            if (z16) {
                Logger.d(TAG, "async read finish , skip it!");
                return null;
            }
            if (!nextSegment(true)) {
                return createSampleBufferFromError(-1L);
            }
            currentSegment = getCurrentSegment();
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public synchronized void release() {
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
        clipRangeAndRemoveRange(cMTimeRange);
        nextSegment(true);
        Logger.d(TAG, "VideoDecoderTrack start finish:");
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample(CMTime cMTime) {
        logVerbose("readSample: start expectFrameTime = " + cMTime);
        if (this.isReleased) {
            releaseDecoder();
            return createSampleBufferFromError(-100L);
        }
        if (cMTime.bigThan(getDuration())) {
            releaseDecoder();
            return createSampleBufferFromError(-1L);
        }
        if (this.decodeError) {
            Logger.w(TAG, "skip this frame by decode error, expectFrameTime = " + cMTime);
            return new CMSampleBuffer(CMSampleState.fromExportError(-3L, -201, "", this.decodeException));
        }
        CMSampleBuffer cMSampleBufferDoReadSample = doReadSample(cMTime);
        createNextDecoder(this.segmentIndex);
        CMSampleState cMSampleState = new CMSampleState(cMTime);
        this.lastSampleState = cMSampleState;
        cMSampleState.performance = cMSampleBufferDoReadSample.getState().performance;
        logVerbose("readSample: step 4 ");
        return cMSampleBufferDoReadSample;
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
