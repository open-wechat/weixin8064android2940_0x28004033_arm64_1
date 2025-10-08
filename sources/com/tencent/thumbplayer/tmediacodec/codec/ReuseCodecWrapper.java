package com.tencent.thumbplayer.tmediacodec.codec;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaDescrambler;
import android.media.MediaFormat;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.TCodecManager;
import com.tencent.thumbplayer.tmediacodec.callback.CodecCallback;
import com.tencent.thumbplayer.tmediacodec.preload.glrender.OutputSurface;
import com.tencent.thumbplayer.tmediacodec.reuse.ReuseHelper;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class ReuseCodecWrapper implements CodecWrapper {
    public static final int CANT_REUSE_LIMIT = 3;
    public static final int ID_HISTORY_LIMIT = 100;
    public static final int METHOD_DEQUEUE_INPUT_BUFFER = 0;
    public static final int METHOD_DEQUEUE_OUTPUT_BUFFER = 1;
    public static final int TRY_AGAIN_LATER_LIMIT = 100;
    private static final Map<Surface, ReuseCodecWrapper> mSurfaceMap = new ConcurrentHashMap();
    private final ReuseHelper.AdaptationWorkaroundMode mAdaptationMode;
    public boolean mAdaptive;
    private OutputSurface mBackupSurface;
    private CodecCallback mCallback;
    private int mCantReuseCount;
    private MediaCodecInfo.CodecCapabilities mCapabilities;
    private final MediaCodec mCodec;
    protected final CodecMaxValues mCodecMaxValues;
    protected final String mCodecName;
    public DecodeState mDecodeState = DecodeState.Started;
    private final int[] mDequeueInOutputTryAgainCount;
    private boolean mErrorHappened;
    public final FormatWrapper mFormat;
    private boolean mHasAlwaysTryAgainError;
    private boolean mHasConfigureCalled;
    private boolean mHasReused;
    private final HashSet<Integer> mHoldBufferOutIndex;
    public boolean mIsRecycled;
    private boolean mReleaseCalled;
    private ReuseHelper.ReuseType mReuseType;
    public boolean mSecure;
    private CodecState mState;
    private final Set<SurfaceTexture> mStoreToRelease;
    protected Surface mSurface;
    private final String mTag;
    private long mThreadId;
    private final ArrayList<Long> mThreadIdHistory;

    /* renamed from: com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ReuseCodecWrapper.this.mCodec.stop();
                    ReuseCodecWrapper.this.mCodec.release();
                } catch (Throwable th6) {
                    ReuseCodecWrapper.this.mCodec.release();
                    throw th6;
                }
            } catch (Throwable th7) {
                LogUtils.w(ReuseCodecWrapper.this.mTag, "recycle codec ignore error,", th7);
            }
            if (ReuseCodecWrapper.this.mCallback != null) {
                ReuseCodecWrapper.this.mCallback.onRealRelease();
            }
        }
    }

    /* renamed from: com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper$2 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType;

        static {
            int[] iArr = new int[ReuseHelper.ReuseType.values().length];
            $SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType = iArr;
            try {
                iArr[ReuseHelper.ReuseType.KEEP_CODEC_RESULT_NO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType[ReuseHelper.ReuseType.KEEP_CODEC_RESULT_YES_WITH_RECONFIGURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType[ReuseHelper.ReuseType.KEEP_CODEC_RESULT_YES_WITHOUT_RECONFIGURATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType[ReuseHelper.ReuseType.KEEP_CODEC_RESULT_YES_WITH_FLUSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum CodecState {
        Uninitialized,
        Configured,
        Error,
        Flushed,
        Running,
        EndOfStream,
        Released
    }

    public enum DecodeState {
        Started,
        DequeueIn,
        QueueIn,
        DequeueOut,
        ReleaseOut
    }

    public ReuseCodecWrapper(MediaCodec mediaCodec, FormatWrapper formatWrapper) {
        String str = "ReuseCodecWrapper[" + hashCode() + "]";
        this.mTag = str;
        this.mHoldBufferOutIndex = new HashSet<>();
        this.mThreadIdHistory = new ArrayList<>();
        this.mStoreToRelease = new LinkedHashSet();
        this.mDequeueInOutputTryAgainCount = new int[2];
        this.mState = CodecState.Uninitialized;
        this.mReuseType = ReuseHelper.ReuseType.KEEP_CODEC_RESULT_NO;
        boolean z16 = false;
        this.mErrorHappened = false;
        this.mHasAlwaysTryAgainError = false;
        this.mCantReuseCount = 0;
        this.mCodec = mediaCodec;
        this.mFormat = formatWrapper;
        this.mCodecMaxValues = new CodecMaxValues(formatWrapper.maxWidth, formatWrapper.maxHeight, formatWrapper.maxInputSize);
        String codeName = TUtils.getCodeName(mediaCodec);
        this.mCodecName = codeName;
        this.mAdaptationMode = ReuseHelper.codecAdaptationWorkaroundMode(codeName);
        boolean z17 = Build.VERSION.SDK_INT != 29 || formatWrapper.rotationDegrees == 0;
        LogUtils.d(str, "canCallGetCodecInfo:" + z17);
        if (z17) {
            this.mCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType(formatWrapper.sampleMimeType);
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.mCapabilities;
        this.mAdaptive = codecCapabilities != null && TUtils.isAdaptive(codecCapabilities);
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.mCapabilities;
        if (codecCapabilities2 != null && TUtils.isSecure(codecCapabilities2)) {
            z16 = true;
        }
        this.mSecure = z16;
    }

    private void bindingToBackupSurface() throws JSONException {
        if (this.mBackupSurface != null) {
            return;
        }
        OutputSurface outputSurface = new OutputSurface(1, 1);
        this.mBackupSurface = outputSurface;
        innerSetOutputSurface(outputSurface.getSurface(), true, true);
    }

    private String byte2HexString(Byte b16) {
        return String.format("%02X", Integer.valueOf(b16.intValue() & 255));
    }

    private int checkSurfaceState(Surface surface) {
        if (surface == null) {
            return CodecError.CONFIG_SURFACE_NULL;
        }
        if (surface.isValid()) {
            return 0;
        }
        return CodecError.CONFIG_SURFACE_NOT_VALID;
    }

    public static CodecWrapper create(MediaCodec mediaCodec, String str, FormatWrapper formatWrapper) {
        return TUtils.isVideo(str) ? new VideoCodecWrapper(mediaCodec, formatWrapper) : new AudioCodecWrapper(mediaCodec, formatWrapper);
    }

    private void dumpInputBuffer(int i16, int i17, int i18, long j16, int i19) {
        if (TCodecManager.isDebug()) {
            try {
                ByteBuffer byteBuffer = this.mCodec.getInputBuffers()[i16];
                StringBuilder sb6 = new StringBuilder("\n########################## " + this + " dumpInputBuffer ###################");
                for (int i26 = 0; i26 < 4; i26++) {
                    sb6.append("\n");
                    for (int i27 = 0; i27 < 16; i27++) {
                        sb6.append(" ");
                        sb6.append(byte2HexString(Byte.valueOf(byteBuffer.get((i26 * 4) + i17 + i27))));
                    }
                }
                if (LogUtils.isLogEnable()) {
                    LogUtils.v(this.mTag, sb6.toString());
                }
            } catch (Throwable th6) {
                LogUtils.e(this.mTag, "dumpInputBuffer error", th6);
            }
        }
    }

    private void handleCoreAPIException(int i16, String str, Throwable th6) throws JSONException {
        handleCoreAPIException(i16, str, th6, false, this.mSurface);
    }

    private void innerSetOutputSurface(Surface surface) throws JSONException {
        innerSetOutputSurface(surface, true, false);
    }

    private boolean isAlwaysTryAgain(int i16, int i17) {
        if (i17 != -1) {
            this.mDequeueInOutputTryAgainCount[i16] = 0;
            return false;
        }
        int[] iArr = this.mDequeueInOutputTryAgainCount;
        int i18 = iArr[i16] + 1;
        iArr[i16] = i18;
        return i18 > 100;
    }

    private boolean isNotMyThread() {
        return Thread.currentThread().getId() != this.mThreadId;
    }

    private void onReuseCodec() {
        int[] iArr = this.mDequeueInOutputTryAgainCount;
        iArr[0] = 0;
        iArr[1] = 0;
    }

    private final void processInputBufferWithReConfig(int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException {
        this.mCodec.queueInputBuffer(i16, i17, i18, j16, i19);
    }

    private final void queueInputBufferForAdaptation(int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException {
        int i26 = AnonymousClass2.$SwitchMap$com$tencent$thumbplayer$tmediacodec$reuse$ReuseHelper$ReuseType[this.mReuseType.ordinal()];
        if (i26 == 1) {
            LogUtils.w(this.mTag, "queueInputBufferForAdaptation error for KEEP_CODEC_RESULT_NO");
        } else if (i26 == 2) {
            processInputBufferWithReConfig(i16, i17, i18, j16, i19);
        } else {
            if (i26 != 3) {
                return;
            }
            this.mCodec.queueInputBuffer(i16, i17, i18, j16, i19);
        }
    }

    private void realConfigure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) throws JSONException {
        String str = null;
        try {
            if (LogUtils.isLogEnable()) {
                str = this + ", realConfigure mediaFormat:" + mediaFormat + " surface:" + surface + " crypto:" + mediaCrypto + " flags:" + i16 + " state:" + this.mState + " mHasConfigureCalled\uff1a" + this.mHasConfigureCalled;
                LogUtils.d(this.mTag, str);
            }
            this.mCodec.configure(mediaFormat, surface, mediaCrypto, i16);
            setSurface(surface);
            this.mState = CodecState.Configured;
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof IllegalStateException) ? th6 instanceof MediaCodec.CryptoException ? 10001 : 0 : 10000, str, th6, true, surface);
            throw th6;
        }
    }

    private void releaseCodecWhenError(int i16) throws JSONException {
        if (i16 < 40000) {
            LogUtils.e(this.mTag, this + "    releaseCodecWhenError, errorCode:" + i16);
            release();
        }
    }

    private void resetParam() {
        this.mHasAlwaysTryAgainError = false;
        this.mCantReuseCount = 0;
    }

    private void setSurface(Surface surface) {
        if (LogUtils.isLogEnable()) {
            LogUtils.i(this.mTag, this + ", oldSurface:" + this.mSurface + " CodecWrapperSetSurface surface:" + surface);
        }
        this.mSurface = surface;
    }

    private void trackDecodeApi(int i16, int i17) throws JSONException {
        if (this.mHasAlwaysTryAgainError || !isAlwaysTryAgain(i16, i17)) {
            return;
        }
        this.mHasAlwaysTryAgainError = true;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(", trackDecodeApi state:");
        sb6.append(this.mState);
        sb6.append("  surfaceState:");
        Surface surface = this.mSurface;
        sb6.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
        String string = sb6.toString();
        if (i16 == 0) {
            handleCoreAPIException(CodecError.DEQUEUEINPUTBUFFER_ALWAYS_RETURN_TRY_AGAIN, string, null);
        } else if (i16 == 1) {
            handleCoreAPIException(CodecError.DEQUEUEOUTPUTBUFFER_ALWAYS_RETURN_TRY_AGAIN, string, null);
        }
    }

    private void unBindingBackupSurface() {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(this.mTag, this + "unBindingBackupSurface");
        }
        OutputSurface outputSurface = this.mBackupSurface;
        if (outputSurface != null) {
            outputSurface.release();
        }
        this.mBackupSurface = null;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void attachThread() {
        long id6 = Thread.currentThread().getId();
        if (this.mThreadIdHistory.contains(Long.valueOf(id6))) {
            return;
        }
        this.mThreadId = id6;
        this.mThreadIdHistory.add(Long.valueOf(id6));
        if (this.mThreadIdHistory.size() > 100) {
            this.mThreadIdHistory.remove(0);
        }
    }

    public abstract ReuseHelper.ReuseType canReuse(FormatWrapper formatWrapper);

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public ReuseHelper.ReuseType canReuseType(FormatWrapper formatWrapper) {
        ReuseHelper.ReuseType reuseTypeCanReuse = canReuse(formatWrapper);
        this.mReuseType = reuseTypeCanReuse;
        return reuseTypeCanReuse;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) throws JSONException {
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method configure for isNotMyThread");
            return;
        }
        this.mHasConfigureCalled = true;
        this.mReleaseCalled = false;
        if (this.mState == CodecState.Uninitialized) {
            realConfigure(mediaFormat, surface, mediaCrypto, i16);
        } else if (surface != null) {
            onReuseCodec();
            innerSetOutputSurface(surface);
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public int dequeueInputBuffer(long j16) throws JSONException {
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method dequeueInputBuffer for isNotMyThread");
            return -1;
        }
        int i16 = 0;
        String str = null;
        try {
            int iDequeueInputBuffer = this.mCodec.dequeueInputBuffer(j16);
            if (LogUtils.isLogEnable()) {
                str = this + ", dequeueInputBuffer state:" + this.mState + " decodeState:" + this.mDecodeState + " , result=" + iDequeueInputBuffer;
                LogUtils.v(this.mTag, str);
            }
            this.mDecodeState = DecodeState.DequeueIn;
            this.mState = CodecState.Running;
            trackDecodeApi(0, iDequeueInputBuffer);
            return iDequeueInputBuffer;
        } catch (Throwable th6) {
            if (th6 instanceof IllegalStateException) {
                i16 = CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
            } else if (th6 instanceof IllegalArgumentException) {
                i16 = 40001;
            }
            handleCoreAPIException(i16, str, th6);
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo, long j16) throws JSONException {
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method dequeueOutputBuffer for isNotMyThread");
            return -1;
        }
        String str = null;
        try {
            int iDequeueOutputBuffer = this.mCodec.dequeueOutputBuffer(bufferInfo, j16);
            if (LogUtils.isLogEnable()) {
                str = this + ", dequeueOutputBuffer outIndex:" + iDequeueOutputBuffer;
                if (this instanceof VideoCodecWrapper) {
                    LogUtils.v(this.mTag, str);
                }
            }
            this.mHoldBufferOutIndex.add(Integer.valueOf(iDequeueOutputBuffer));
            this.mDecodeState = DecodeState.DequeueOut;
            trackDecodeApi(1, iDequeueOutputBuffer);
            return iDequeueOutputBuffer;
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof MediaCodec.CodecException) ? th6 instanceof IllegalStateException ? CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL : 0 : CodecError.DEQUEUEOUTPUTBUFFER_CODEC_EXCEPTION, str, th6);
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void flush() throws JSONException {
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "call method flush for isNotMyThread...");
        }
        String str = null;
        try {
            if (LogUtils.isLogEnable()) {
                str = this + ", flush state:" + this.mState;
                LogUtils.d(this.mTag, str);
            }
            this.mCodec.flush();
            this.mState = CodecState.Flushed;
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof MediaCodec.CodecException) ? th6 instanceof IllegalStateException ? CodecError.FLUSH_ILLEGAL : 0 : CodecError.FLUSH_CODECEXCEPTION, str, th6);
            throw th6;
        }
    }

    public final CodecCallback getCallback() {
        return this.mCallback;
    }

    public final MediaCodec getCodec() {
        return this.mCodec;
    }

    public String getCodecName() {
        return this.mCodecName;
    }

    public final FormatWrapper getFormat() {
        return this.mFormat;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public MediaCodec getMediaCodec() {
        return this.mCodec;
    }

    public boolean isNeedKeep() {
        return TCodecManager.isLeakFixed() ? !this.mErrorHappened && TCodecManager.getInstance().isGlobalReuseEnable() && TCodecManager.getInstance().isAllowKeepPool() : !this.mErrorHappened && TCodecManager.getInstance().isGlobalReuseEnable();
    }

    public final boolean isReleaseCalled() {
        return this.mReleaseCalled;
    }

    public boolean needToErase() {
        return this.mCantReuseCount >= 3;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void prepareToReUse() throws JSONException {
        resetParam();
        if (TCodecManager.isLeakFixed()) {
            if (this.mState == CodecState.Running) {
                try {
                    flush();
                } catch (IllegalStateException e16) {
                    LogUtils.e(this.mTag, "flush failed in prepareToReUse", e16);
                }
            }
        } else if (this.mState != CodecState.Flushed) {
            flush();
        }
        this.mHasReused = true;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) throws JSONException {
        String str;
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method queueInputBuffer for isNotMyThread");
            return;
        }
        if (LogUtils.isLogEnable()) {
            str = this + ", queueInputBuffer index:" + i16 + " offset:" + i17 + " size:" + i18 + " presentationTimeUs:" + j16 + " flags:" + i19 + " state:" + this.mState + " decodeState:" + this.mDecodeState;
            LogUtils.v(this.mTag, str);
        } else {
            str = null;
        }
        try {
            if (this.mHasReused) {
                queueInputBufferForAdaptation(i16, i17, i18, j16, i19);
            } else {
                this.mCodec.queueInputBuffer(i16, i17, i18, j16, i19);
            }
            this.mDecodeState = DecodeState.QueueIn;
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof MediaCodec.CodecException) ? !(th6 instanceof IllegalStateException) ? th6 instanceof MediaCodec.CryptoException ? CodecError.QUEUEINPUTBUFFER_CRYPTO_EXCEPTION : 0 : 50000 : CodecError.QUEUEINPUTBUFFER_CODEC_EXCEPTION, str, th6);
            throw th6;
        }
    }

    public final void recycle() {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(this.mTag, this + ", recycle isRecycled:" + this.mIsRecycled + "  mSurfaceMap.size:" + mSurfaceMap.size() + "...... stack:" + Log.getStackTraceString(new Throwable()));
        }
        if (this.mIsRecycled) {
            LogUtils.w(this.mTag, "ignore recycle for has isRecycled is true.");
            return;
        }
        this.mHasConfigureCalled = false;
        this.mIsRecycled = true;
        ThreadManager.runOnSubThread(new Runnable() { // from class: com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        ReuseCodecWrapper.this.mCodec.stop();
                        ReuseCodecWrapper.this.mCodec.release();
                    } catch (Throwable th6) {
                        ReuseCodecWrapper.this.mCodec.release();
                        throw th6;
                    }
                } catch (Throwable th7) {
                    LogUtils.w(ReuseCodecWrapper.this.mTag, "recycle codec ignore error,", th7);
                }
                if (ReuseCodecWrapper.this.mCallback != null) {
                    ReuseCodecWrapper.this.mCallback.onRealRelease();
                }
            }
        });
        this.mState = CodecState.Uninitialized;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void release() throws JSONException {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(this.mTag, this + " call release mHoldBufferOutIndex:" + this.mHoldBufferOutIndex + " mReleaseCalled:" + this.mReleaseCalled + " stack:" + Log.getStackTraceString(new Throwable()));
        }
        this.mReleaseCalled = true;
        this.mHasConfigureCalled = false;
        if (isNeedKeep()) {
            try {
                flush();
            } catch (IllegalStateException e16) {
                LogUtils.e(this.mTag, "flush failed for not in the Executing state.", e16);
            }
            bindingToBackupSurface();
            TCodecManager.getInstance().recycleCodecFromRunning(this);
            return;
        }
        if (LogUtils.isLogEnable()) {
            LogUtils.w(this.mTag, "Don't not keep the codec, release it ..., mErrorHappened:" + this.mErrorHappened);
        }
        TCodecManager.getInstance().removeCodecFromRunningPool(this);
        recycle();
        this.mState = CodecState.Released;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void releaseOutputBuffer(int i16, boolean z16) throws JSONException {
        String str;
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method releaseOutputBuffer for isNotMyThread");
            return;
        }
        if (LogUtils.isLogEnable()) {
            str = this + ", releaseOutputBuffer render:" + z16;
            LogUtils.v(this.mTag, str);
        } else {
            str = null;
        }
        try {
            this.mHoldBufferOutIndex.remove(Integer.valueOf(i16));
            this.mCodec.releaseOutputBuffer(i16, z16);
        } catch (Throwable th6) {
            if (this.mState != CodecState.Flushed) {
                LogUtils.w(this.mTag, this + ", releaseOutputBuffer failed, ignore e:", th6);
            }
            handleCoreAPIException(th6 instanceof MediaCodec.CodecException ? CodecError.RELEASEOUTPUTBUFFER_CODEC_EXCEPTION : th6 instanceof IllegalStateException ? CodecError.RELEASEOUTPUTBUFFER_ILLEGAL : 0, str, th6);
        }
        this.mDecodeState = DecodeState.ReleaseOut;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void reset() throws JSONException {
        String str = null;
        try {
            if (LogUtils.isLogEnable()) {
                str = this + ", callMsg state:" + this.mState;
                LogUtils.d(this.mTag, str);
            }
            if (isNeedKeep()) {
                return;
            }
            this.mCodec.reset();
            this.mState = CodecState.Uninitialized;
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof MediaCodec.CodecException) ? th6 instanceof IllegalStateException ? CodecError.RESET_ILLEGAL : 0 : CodecError.RESET_CODECEXCEPTION, str, th6);
            throw th6;
        }
    }

    public final void setCallback(CodecCallback codecCallback) {
        this.mCallback = codecCallback;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void setCodecCallback(CodecCallback codecCallback) {
        this.mCallback = codecCallback;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void setOutputSurface(Surface surface) throws JSONException {
        innerSetOutputSurface(surface, false, false);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void start() throws JSONException {
        CodecState codecState = this.mState;
        CodecState codecState2 = CodecState.Configured;
        if (codecState != codecState2) {
            LogUtils.d(this.mTag, "start ignore:" + this.mState);
            return;
        }
        String str = null;
        try {
            if (LogUtils.isLogEnable()) {
                str = this + ", start state:" + this.mState;
                LogUtils.d(this.mTag, str);
            }
            if (this.mState == codecState2) {
                this.mCodec.start();
                this.mState = CodecState.Running;
            }
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof MediaCodec.CodecException) ? th6 instanceof IllegalStateException ? 20000 : 0 : 20001, str, th6);
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void stop() {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(this.mTag, this + ", stop");
        }
        if (isNeedKeep()) {
            return;
        }
        if (LogUtils.isLogEnable()) {
            LogUtils.d(this.mTag, this + ", codec real stop");
        }
        try {
            this.mCodec.stop();
            this.mState = CodecState.Uninitialized;
        } catch (IllegalStateException e16) {
            this.mState = CodecState.Uninitialized;
            LogUtils.e(this.mTag, "stop failed", e16);
            throw e16;
        }
    }

    public String toString() {
        return super.toString() + " mReleaseCalled:" + this.mReleaseCalled + " isRecycled:" + this.mIsRecycled;
    }

    public void trackCantReuse() {
        this.mCantReuseCount++;
    }

    private void handleCoreAPIException(int i16, String str, Throwable th6, boolean z16, Surface surface) throws JSONException {
        int iCheckSurfaceState;
        this.mErrorHappened = true;
        String str2 = str + " handleCoreAPIException exception:" + (th6 == null ? "" : th6.getLocalizedMessage());
        if (z16 && (iCheckSurfaceState = checkSurfaceState(surface)) != 0) {
            i16 = iCheckSurfaceState;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16);
            jSONObject.put("exceptionMsg", str2);
            CodecCallback codecCallback = this.mCallback;
            if (codecCallback != null) {
                codecCallback.onReuseCodecAPIException(jSONObject.toString(), th6);
            }
        } catch (JSONException unused) {
        }
        LogUtils.e(this.mTag, "hasReused:" + this.mHasReused + "    errorCode:" + i16 + ", " + str2, th6);
        releaseCodecWhenError(i16);
    }

    private void innerSetOutputSurface(Surface surface, boolean z16, boolean z17) throws JSONException {
        String str;
        if (this.mSurface == surface) {
            LogUtils.w(this.mTag, this + ", innerSetOutputSurface error surface:" + surface + " is same, stack:" + Log.getStackTraceString(new Throwable()));
            return;
        }
        if (LogUtils.isLogEnable()) {
            str = this + " configure, call innerSetOutputSurface surface:" + surface + "  decodeState:" + this.mDecodeState + " callByInner:" + z16;
            LogUtils.d(this.mTag, str);
        } else {
            str = null;
        }
        String str2 = str;
        try {
            setSurface(surface);
            this.mCodec.setOutputSurface(surface);
            if (z17) {
                return;
            }
            unBindingBackupSurface();
        } catch (Throwable th6) {
            handleCoreAPIException(!(th6 instanceof IllegalStateException) ? th6 instanceof IllegalArgumentException ? 30001 : 0 : 30000, str2, th6, true, surface);
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void configure(MediaFormat mediaFormat, Surface surface, int i16, MediaDescrambler mediaDescrambler) throws JSONException {
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method configure for isNotMyThread");
            return;
        }
        this.mHasConfigureCalled = true;
        this.mReleaseCalled = false;
        if (this.mState == CodecState.Uninitialized) {
            realConfigure(mediaFormat, surface, i16, mediaDescrambler);
        } else if (surface != null) {
            onReuseCodec();
            innerSetOutputSurface(surface);
        }
    }

    private void realConfigure(MediaFormat mediaFormat, Surface surface, int i16, MediaDescrambler mediaDescrambler) throws JSONException {
        String str;
        int i17;
        if (LogUtils.isLogEnable()) {
            str = this + ", configure mediaFormat:" + mediaFormat + " surface:" + surface + " flags:" + i16 + " descrambler:" + mediaDescrambler + " state:" + this.mState + " mHasConfigureCalled\uff1a" + this.mHasConfigureCalled;
            LogUtils.d(this.mTag, str);
        } else {
            str = null;
        }
        String str2 = str;
        try {
            this.mCodec.configure(mediaFormat, surface, i16, mediaDescrambler);
            setSurface(surface);
            this.mState = CodecState.Configured;
        } catch (Throwable th6) {
            if (th6 instanceof MediaCodec.CodecException) {
                i17 = 10002;
            } else if (th6 instanceof IllegalStateException) {
                i17 = 10000;
            } else {
                i17 = th6 instanceof MediaCodec.CryptoException ? 10001 : 0;
            }
            handleCoreAPIException(i17, str2, th6, true, surface);
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper
    public void releaseOutputBuffer(int i16, long j16) throws JSONException {
        String str;
        int i17;
        if (isNotMyThread()) {
            LogUtils.w(this.mTag, "ignore call method releaseOutputBuffer for isNotMyThread");
            return;
        }
        if (LogUtils.isLogEnable()) {
            str = this + ", releaseOutputBuffer API21" + i16;
            if (this instanceof VideoCodecWrapper) {
                LogUtils.v(this.mTag, str);
            }
        } else {
            str = null;
        }
        this.mHoldBufferOutIndex.remove(Integer.valueOf(i16));
        try {
            this.mCodec.releaseOutputBuffer(i16, j16);
            this.mDecodeState = DecodeState.ReleaseOut;
        } catch (Throwable th6) {
            if (th6 instanceof MediaCodec.CodecException) {
                i17 = CodecError.RELEASEOUTPUTBUFFER_CODEC_EXCEPTION;
            } else {
                i17 = th6 instanceof IllegalStateException ? CodecError.RELEASEOUTPUTBUFFER_ILLEGAL : 0;
            }
            handleCoreAPIException(i17, str, th6);
            throw th6;
        }
    }
}
