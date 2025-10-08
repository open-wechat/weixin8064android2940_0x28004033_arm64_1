package com.tencent.thumbplayer.tmediacodec.statistics;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class MediaCodecStatistics {
    private boolean mIsReuse;
    private boolean mIsReuseHasSet;
    private boolean mIsVideo;
    private long mLastTimeInMs;
    private boolean mReuseEnable;
    private final Map<String, Long> mStatisticsMap = new HashMap();
    private String mCacheResultData = "";

    public MediaCodecStatistics(boolean z16) {
        this.mIsVideo = z16;
    }

    private final void setIsReuse(boolean z16) {
        this.mIsReuse = z16;
        this.mIsReuseHasSet = true;
    }

    private final void setReuseEnable(boolean z16) {
        this.mReuseEnable = z16;
    }

    public final void configCodecEnd(boolean z16) {
        setIsReuse(z16);
        this.mStatisticsMap.put("configCodec", Long.valueOf(System.currentTimeMillis() - this.mLastTimeInMs));
    }

    public final void configCodecStart(boolean z16) {
        setReuseEnable(z16);
        this.mLastTimeInMs = System.currentTimeMillis();
    }

    public final void createByCodecEnd() {
        this.mStatisticsMap.put("createCodec", Long.valueOf(System.currentTimeMillis() - this.mLastTimeInMs));
    }

    public final void createByCodecStart() {
        this.mCacheResultData = "";
        this.mStatisticsMap.clear();
        this.mLastTimeInMs = System.currentTimeMillis();
    }

    public final String getData() {
        if (TextUtils.isEmpty(this.mCacheResultData)) {
            StringBuilder sb6 = new StringBuilder("{\"isVideo\":");
            sb6.append(this.mIsVideo + " ,");
            if (this.mIsReuseHasSet) {
                sb6.append("\"isReuse\":");
                sb6.append(this.mIsReuse + " ,");
            }
            sb6.append("\"reuseEnable\":");
            sb6.append(this.mReuseEnable + " ,");
            long jLongValue = 0;
            for (Map.Entry<String, Long> entry : this.mStatisticsMap.entrySet()) {
                if (entry != null) {
                    jLongValue += entry.getValue().longValue();
                }
                sb6.append("\"" + ((Object) entry.getKey()) + "\":");
                sb6.append(entry.getValue().longValue() + " ,");
            }
            sb6.append("\"totalCodec\":");
            sb6.append(jLongValue);
            sb6.append("}");
            this.mCacheResultData = sb6.toString();
        }
        return this.mCacheResultData;
    }

    public final void startCodecEnd() {
        this.mStatisticsMap.put("startCodec", Long.valueOf(System.currentTimeMillis() - this.mLastTimeInMs));
    }

    public final void startCodecStart() {
        this.mLastTimeInMs = System.currentTimeMillis();
    }
}
