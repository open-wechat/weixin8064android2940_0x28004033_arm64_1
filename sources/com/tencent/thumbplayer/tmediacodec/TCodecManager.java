package com.tencent.thumbplayer.tmediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaDescrambler;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.TMediaCodec;
import com.tencent.thumbplayer.tmediacodec.codec.AudioCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.CodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.DirectCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.VideoCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperManager;
import com.tencent.thumbplayer.tmediacodec.preload.PreloadCodecManager;
import com.tencent.thumbplayer.tmediacodec.reuse.ReuseHelper;
import com.tencent.thumbplayer.tmediacodec.reuse.ReusePolicy;
import com.tencent.thumbplayer.tmediacodec.util.ILogProxy;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* loaded from: classes13.dex */
public final class TCodecManager {
    public static final String TAG = "TCodecManager";
    private static final TCodecManager mInstance = new TCodecManager();
    private static boolean mIsDebugVersion = false;
    private static boolean mIsLeakFixed = true;
    private boolean mConfigMethodCalled;
    private ReusePolicy mReusePolicy = ReusePolicy.DEFAULT;
    private boolean mGlobalReuseEnable = true;
    private final HashMap<TMediaCodec, CodecWrapper> mCodecMap = new HashMap<>();
    private final PreloadCodecManager mPreloadCodecManager = new PreloadCodecManager();
    private final CodecWrapperManager mVideoCodecManager = new CodecWrapperManager();
    private final CodecWrapperManager mAudioCodecManager = new CodecWrapperManager();
    private boolean mAllowKeepPool = true;

    private void changeToReuseDisable() {
        this.mVideoCodecManager.clearAndReleaseAll();
        this.mAudioCodecManager.clearAndReleaseAll();
    }

    private CodecWrapper createDirectCodecWrapper(MediaFormat mediaFormat, TMediaCodec tMediaCodec) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "createDirectCodecWrapper mediaFormat:" + mediaFormat + " createBy:" + tMediaCodec.getCreateBy() + " nameOrType:" + tMediaCodec.getNameOrType());
        }
        return tMediaCodec.getCreateBy() == TMediaCodec.CreateBy.CreateByName ? new DirectCodecWrapper(MediaCodec.createByCodecName(tMediaCodec.getNameOrType())) : new DirectCodecWrapper(MediaCodec.createDecoderByType(tMediaCodec.getNameOrType()));
    }

    private CodecWrapper createNewReuseCodecWrapper(MediaFormat mediaFormat, TMediaCodec tMediaCodec) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "createNewReuseCodecWrapper mediaFormat:" + mediaFormat + " createBy:" + tMediaCodec.getCreateBy() + " nameOrType:" + tMediaCodec.getNameOrType());
        }
        String string = mediaFormat.getString("mime");
        FormatWrapper formatWrapperCreate = FormatWrapper.create(mediaFormat);
        ReuseHelper.initFormatWrapper(formatWrapperCreate, mediaFormat);
        return tMediaCodec.getCreateBy() == TMediaCodec.CreateBy.CreateByName ? ReuseCodecWrapper.create(MediaCodec.createByCodecName(tMediaCodec.getNameOrType()), string, formatWrapperCreate) : ReuseCodecWrapper.create(MediaCodec.createDecoderByType(string), string, formatWrapperCreate);
    }

    private CodecWrapper getCodec(MediaFormat mediaFormat, TMediaCodec tMediaCodec, Surface surface) {
        boolean zIsVideo = tMediaCodec.isVideo();
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "getCodec isVideo:" + zIsVideo + " codecFinalReuseEnable:" + tMediaCodec.codecFinalReuseEnable);
        }
        if (!tMediaCodec.codecFinalReuseEnable) {
            tMediaCodec.isReUsed = false;
            if (LogUtils.isLogEnable()) {
                LogUtils.d(TAG, "getCodec return DirectCodecWrapper for mediaFormat:" + mediaFormat + " codecFinalReuseEnable:false surface:" + surface);
            }
            return createDirectCodecWrapper(mediaFormat, tMediaCodec);
        }
        FormatWrapper formatWrapperCreate = FormatWrapper.create(mediaFormat);
        CodecWrapper codecWrapperObtainCodecWrapper = obtainCodecWrapper(zIsVideo, formatWrapperCreate);
        FormatWrapper.dumpCsdArray(formatWrapperCreate.initializationData);
        if (codecWrapperObtainCodecWrapper != null) {
            ReuseHelper.ReuseType reuseTypeCanReuseType = codecWrapperObtainCodecWrapper.canReuseType(formatWrapperCreate);
            if (reuseTypeCanReuseType == ReuseHelper.ReuseType.KEEP_CODEC_RESULT_YES_WITHOUT_RECONFIGURATION || reuseTypeCanReuseType == ReuseHelper.ReuseType.KEEP_CODEC_RESULT_YES_WITH_RECONFIGURATION) {
                if (LogUtils.isLogEnable()) {
                    LogUtils.d(TAG, "getCodec reuse, isVideo:" + zIsVideo + " reuseType:" + reuseTypeCanReuseType);
                }
                codecWrapperObtainCodecWrapper.attachThread();
                codecWrapperObtainCodecWrapper.prepareToReUse();
                tMediaCodec.isReUsed = true;
                return codecWrapperObtainCodecWrapper;
            }
            if (reuseTypeCanReuseType == ReuseHelper.ReuseType.KEEP_CODEC_RESULT_NO && LogUtils.isLogEnable()) {
                LogUtils.w(TAG, "getCodec not reuse, isVideo:" + zIsVideo + " reuseType:" + reuseTypeCanReuseType);
            }
        }
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "getCodec not reuse, for can't find reUseAble CodecWrapper. isVideo:" + zIsVideo);
        }
        tMediaCodec.isReUsed = false;
        CodecWrapper codecWrapperCreateNewReuseCodecWrapper = createNewReuseCodecWrapper(mediaFormat, tMediaCodec);
        codecWrapperCreateNewReuseCodecWrapper.attachThread();
        this.mCodecMap.put(tMediaCodec, codecWrapperCreateNewReuseCodecWrapper);
        return codecWrapperCreateNewReuseCodecWrapper;
    }

    public static TCodecManager getInstance() {
        return mInstance;
    }

    public static void init() {
    }

    public static boolean isDebug() {
        return mIsDebugVersion;
    }

    public static boolean isLeakFixed() {
        return mIsLeakFixed;
    }

    private CodecWrapper obtainCodecWrapper(boolean z16, FormatWrapper formatWrapper) {
        return (z16 ? this.mVideoCodecManager : this.mAudioCodecManager).obtainCodecWrapper(formatWrapper);
    }

    private void onCodecRunning(CodecWrapper codecWrapper) {
        if (isGlobalReuseEnable()) {
            if (codecWrapper instanceof VideoCodecWrapper) {
                this.mVideoCodecManager.transToRunning((ReuseCodecWrapper) codecWrapper);
            } else if (codecWrapper instanceof AudioCodecWrapper) {
                this.mAudioCodecManager.transToRunning((ReuseCodecWrapper) codecWrapper);
            }
        }
    }

    public static void setIsDebug(boolean z16) {
        mIsDebugVersion = z16;
    }

    public static void setLeakFixed(boolean z16) {
        mIsLeakFixed = z16;
    }

    public final void clearAndReleaseKeepPool() {
        this.mAllowKeepPool = false;
        this.mVideoCodecManager.clearAndReleaseKeepPool();
        this.mAudioCodecManager.clearAndReleaseKeepPool();
    }

    public final CodecWrapper configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16, TMediaCodec tMediaCodec) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "configureStart videoPoolInfo:" + this.mVideoCodecManager.getDumpInfo() + ", audioPoolInfo:" + this.mAudioCodecManager.getDumpInfo());
        }
        this.mConfigMethodCalled = true;
        this.mAllowKeepPool = true;
        CodecWrapper codec = getCodec(mediaFormat, tMediaCodec, surface);
        onCodecRunning(codec);
        codec.setCodecCallback(tMediaCodec.getCodecCallback());
        codec.configure(mediaFormat, surface, mediaCrypto, i16);
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "configureEnd   videoPoolInfo:" + this.mVideoCodecManager.getDumpInfo() + ", audioPoolInfo:" + this.mAudioCodecManager.getDumpInfo());
        }
        return codec;
    }

    public final ReusePolicy getReusePolicy() {
        return this.mReusePolicy;
    }

    public final boolean isAllowKeepPool() {
        return this.mAllowKeepPool;
    }

    public final boolean isGlobalReuseEnable() {
        return this.mGlobalReuseEnable;
    }

    public final boolean isVideoKeepPoolFull() {
        return this.mVideoCodecManager.isKeepPoolFull();
    }

    public final void preloadCodec(String str, String str2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (PreloadCodecManager.isInvalidMimeType(str)) {
            linkedHashSet.add(str);
        }
        if (PreloadCodecManager.isInvalidMimeType(str2)) {
            linkedHashSet.add(str2);
        }
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "preloadCodec mimeTypeSet:" + linkedHashSet);
        }
        this.mPreloadCodecManager.preload(linkedHashSet);
    }

    public final void recycleCodecFromRunning(CodecWrapper codecWrapper) {
        if (isGlobalReuseEnable()) {
            if (codecWrapper instanceof VideoCodecWrapper) {
                this.mVideoCodecManager.transToKeep((ReuseCodecWrapper) codecWrapper);
            } else if (codecWrapper instanceof AudioCodecWrapper) {
                this.mAudioCodecManager.transToKeep((ReuseCodecWrapper) codecWrapper);
            }
        }
    }

    public final void removeCodecFromRunningPool(CodecWrapper codecWrapper) {
        if (isGlobalReuseEnable()) {
            if (codecWrapper instanceof VideoCodecWrapper) {
                this.mVideoCodecManager.removeFromRunning((ReuseCodecWrapper) codecWrapper);
            } else if (codecWrapper instanceof AudioCodecWrapper) {
                this.mAudioCodecManager.removeFromRunning((ReuseCodecWrapper) codecWrapper);
            }
        }
    }

    public boolean reuseEnable(TMediaCodec tMediaCodec, Surface surface) {
        boolean zIsGlobalReuseEnable = isGlobalReuseEnable();
        boolean zIsReuseEnable = tMediaCodec.isReuseEnable();
        boolean zIsVideo = tMediaCodec.isVideo();
        boolean z16 = zIsGlobalReuseEnable && zIsReuseEnable;
        boolean z17 = !TUtils.codecNeedsSetOutputSurfaceWorkaround();
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "reuseEnable getCodec isVideo:" + zIsVideo + " reuseEnable:" + z16 + " globalReuseEnable:" + zIsGlobalReuseEnable + " mediaCodecReuseEnable:" + zIsReuseEnable + " canUseSetOutputSurfaceAPI:" + z17 + " ,surface:" + surface);
        }
        return z16 && zIsVideo && z17 && surface != null;
    }

    public final void setGlobalReuseEnable(boolean z16) {
        if (this.mGlobalReuseEnable != z16) {
            this.mGlobalReuseEnable = z16;
            if (!this.mConfigMethodCalled || z16) {
                return;
            }
            changeToReuseDisable();
        }
    }

    public final void setLogEnable(boolean z16) {
        LogUtils.setLogEnable(z16);
    }

    public final void setLogLevel(int i16) {
        LogUtils.setLogLevel(i16);
    }

    public final void setLogProxy(ILogProxy iLogProxy) {
        LogUtils.setLogProxy(iLogProxy);
    }

    public final void setReusePolicy(ReusePolicy reusePolicy) {
        this.mReusePolicy = reusePolicy;
    }

    public final CodecWrapper configure(MediaFormat mediaFormat, Surface surface, int i16, MediaDescrambler mediaDescrambler, TMediaCodec tMediaCodec) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "configureStart videoPoolInfo:" + this.mVideoCodecManager.getDumpInfo() + ", audioPoolInfo:" + this.mAudioCodecManager.getDumpInfo());
        }
        this.mConfigMethodCalled = true;
        this.mAllowKeepPool = true;
        CodecWrapper codec = getCodec(mediaFormat, tMediaCodec, surface);
        codec.setCodecCallback(tMediaCodec.getCodecCallback());
        onCodecRunning(codec);
        codec.configure(mediaFormat, surface, i16, mediaDescrambler);
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "configureEnd   videoPoolInfo:" + this.mVideoCodecManager.getDumpInfo() + ", audioPoolInfo:" + this.mAudioCodecManager.getDumpInfo());
        }
        return codec;
    }
}
