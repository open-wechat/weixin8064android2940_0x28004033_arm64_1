package com.tencent.thumbplayer.tmediacodec.pools;

import android.text.TextUtils;
import com.tencent.thumbplayer.tmediacodec.TCodecManager;
import com.tencent.thumbplayer.tmediacodec.codec.FormatWrapper;
import com.tencent.thumbplayer.tmediacodec.codec.ReuseCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.reuse.ReuseHelper;
import com.tencent.thumbplayer.tmediacodec.reuse.ReusePolicy;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public final class CodecWrapperPool implements Pool<ReuseCodecWrapper, FormatWrapper> {
    public static final String TAG = "CodecWrapperPool";
    private PoolActionCallback mActionCallback;
    private final int mCapacity;
    private final String mName;
    private final CopyOnWriteArraySet<ReuseCodecWrapper> storeSet = new CopyOnWriteArraySet<>();

    public CodecWrapperPool(int i16, String str) {
        this.mCapacity = i16;
        this.mName = str;
    }

    private ReuseCodecWrapper getFirstCodecWrapper() {
        Iterator<ReuseCodecWrapper> it = this.storeSet.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    private ReuseCodecWrapper getRemoveItem(ReuseCodecWrapper reuseCodecWrapper) {
        ReuseCodecWrapper reuseCodecWrapperReplaceSameTypeCodec;
        return (TCodecManager.getInstance().getReusePolicy().eraseType != ReusePolicy.EraseType.SAME || (reuseCodecWrapperReplaceSameTypeCodec = replaceSameTypeCodec(reuseCodecWrapper, this.storeSet.iterator())) == null) ? getFirstCodecWrapper() : reuseCodecWrapperReplaceSameTypeCodec;
    }

    private final ReuseCodecWrapper pickSuitableCodecWrapper(FormatWrapper formatWrapper) {
        Iterator<ReuseCodecWrapper> it = this.storeSet.iterator();
        while (it.hasNext()) {
            ReuseCodecWrapper next = it.next();
            if (!next.mIsRecycled && next.canReuse(formatWrapper) != ReuseHelper.ReuseType.KEEP_CODEC_RESULT_NO) {
                return next;
            }
            next.trackCantReuse();
            if (next.needToErase()) {
                remove(next);
            }
        }
        return null;
    }

    private ReuseCodecWrapper replaceSameTypeCodec(ReuseCodecWrapper reuseCodecWrapper, Iterator it) {
        while (it.hasNext()) {
            ReuseCodecWrapper reuseCodecWrapper2 = (ReuseCodecWrapper) it.next();
            if (TextUtils.equals(reuseCodecWrapper.getCodecName(), reuseCodecWrapper2.getCodecName())) {
                return reuseCodecWrapper2;
            }
        }
        return null;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public void clear() {
        LogUtils.i(TAG, "CodecWrapperPool clear:" + this.storeSet);
        Iterator<ReuseCodecWrapper> it = this.storeSet.iterator();
        while (it.hasNext()) {
            ReuseCodecWrapper next = it.next();
            PoolActionCallback poolActionCallback = this.mActionCallback;
            if (poolActionCallback != null) {
                poolActionCallback.onErase(next);
            }
        }
        this.storeSet.clear();
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public boolean isEmpty() {
        return this.storeSet.isEmpty();
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public boolean isFull() {
        return this.storeSet.size() == this.mCapacity;
    }

    public final void setActionCallback(PoolActionCallback poolActionCallback) {
        this.mActionCallback = poolActionCallback;
    }

    public String toString() {
        return "size:" + this.storeSet.size() + " elements:" + this.storeSet;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public ReuseCodecWrapper obtain(FormatWrapper formatWrapper) {
        ReuseCodecWrapper reuseCodecWrapperPickSuitableCodecWrapper = pickSuitableCodecWrapper(formatWrapper);
        if (LogUtils.isLogEnable()) {
            LogUtils.d(TAG, "obtain codecWrapper:" + reuseCodecWrapperPickSuitableCodecWrapper);
        }
        if (reuseCodecWrapperPickSuitableCodecWrapper == null) {
            return null;
        }
        this.storeSet.remove(reuseCodecWrapperPickSuitableCodecWrapper);
        return reuseCodecWrapperPickSuitableCodecWrapper;
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public void put(ReuseCodecWrapper reuseCodecWrapper) {
        if (isFull()) {
            remove(getRemoveItem(reuseCodecWrapper));
        }
        this.storeSet.add(reuseCodecWrapper);
    }

    @Override // com.tencent.thumbplayer.tmediacodec.pools.Pool
    public void remove(ReuseCodecWrapper reuseCodecWrapper) {
        if (this.storeSet.remove(reuseCodecWrapper)) {
            PoolActionCallback poolActionCallback = this.mActionCallback;
            if (poolActionCallback != null) {
                poolActionCallback.onErase(reuseCodecWrapper);
                return;
            }
            return;
        }
        LogUtils.w(TAG, "pool:" + this.mName + " remove " + reuseCodecWrapper + " not found");
    }
}
