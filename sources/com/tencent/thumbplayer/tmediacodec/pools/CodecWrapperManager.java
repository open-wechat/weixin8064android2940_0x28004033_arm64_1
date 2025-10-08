package com.tencent.thumbplayer.tmediacodec.pools;

import com.tencent.thumbplayer.tmediacodec.callback.CodecCallback;
import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;

/* loaded from: classes13.dex */
public final class CodecWrapperManager implements CodecWrapperTransformation {
    public static final String TAG = "CodecWrapperManager";
    private final CodecWrapperPool mKeepCodecPool;
    private final CodecWrapperPool mRunningCodecPool;

    public CodecWrapperManager() {
        CodecWrapperPool codecWrapperPool = new CodecWrapperPool(2, "keep");
        this.mKeepCodecPool = codecWrapperPool;
        this.mRunningCodecPool = new CodecWrapperPool(Integer.MAX_VALUE, "running");
        codecWrapperPool.setActionCallback(new PoolActionCallback() { // from class: com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperManager.2
            @Override // com.tencent.thumbplayer.tmediacodec.pools.PoolActionCallback
            public void onErase(ReuseCodecWrapper reuseCodecWrapper) {
                if (LogUtils.isLogEnable()) {
                    LogUtils.d(CodecWrapperManager.TAG, "onErase codecWrapper:" + reuseCodecWrapper);
                }
                reuseCodecWrapper.recycle();
            }
        });
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperTransformation
    public void clearAndReleaseAll() {
        if (LogUtils.isLogEnable()) {
            LogUtils.i(TAG, "clearAndReleaseAll");
        }
        this.mRunningCodecPool.clear();
        this.mKeepCodecPool.clear();
    }

    public void clearAndReleaseKeepPool() {
        this.mKeepCodecPool.clear();
    }

    public final String getDumpInfo() {
        return "runningPool:" + this.mRunningCodecPool + " keepPool:" + this.mKeepCodecPool;
    }

    public boolean isKeepPoolFull() {
        return this.mKeepCodecPool.isFull();
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperTransformation
    public ReuseCodecWrapper obtainCodecWrapper(FormatWrapper formatWrapper) {
        ReuseCodecWrapper reuseCodecWrapperObtain = this.mKeepCodecPool.obtain(formatWrapper);
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "obtainCodecWrapper codecWrapper:" + reuseCodecWrapperObtain);
        }
        return reuseCodecWrapperObtain;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperTransformation
    public void removeFromRunning(ReuseCodecWrapper reuseCodecWrapper) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "removeFromRunning codecWrapper:" + reuseCodecWrapper);
        }
        this.mRunningCodecPool.remove(reuseCodecWrapper);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperTransformation
    public void transToKeep(ReuseCodecWrapper reuseCodecWrapper) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "transTokeep codecWrapper:" + reuseCodecWrapper);
        }
        this.mRunningCodecPool.remove(reuseCodecWrapper);
        this.mKeepCodecPool.put(reuseCodecWrapper);
        CodecCallback callback = reuseCodecWrapper.getCallback();
        if (callback != null) {
            callback.onTransToKeepPool();
        }
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperTransformation
    public void transToRunning(final ReuseCodecWrapper reuseCodecWrapper) {
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "transToRunning codecWrapper:" + reuseCodecWrapper);
        }
        this.mKeepCodecPool.remove(reuseCodecWrapper);
        this.mRunningCodecPool.put(reuseCodecWrapper);
        ThreadManager.postOnSubThread(new Runnable() { // from class: com.tencent.thumbplayer.tmediacodec.pools.CodecWrapperManager.1
            @Override // java.lang.Runnable
            public void run() {
                CodecCallback callback = reuseCodecWrapper.getCallback();
                if (callback != null) {
                    callback.onTransToRunningPool();
                }
            }
        });
    }
}
