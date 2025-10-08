package com.tencent.rtmp;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes3.dex */
public class TXLivePlayConfig implements Serializable {
    private static final long serialVersionUID = 1;
    protected Map<String, String> mHeaders;
    float mCacheTime = 5.0f;
    float mMaxAutoAdjustCacheTime = 5.0f;
    float mMinAutoAdjustCacheTime = 1.0f;
    int mVideoBlockThreshold = 800;
    int mConnectRetryCount = 3;
    int mConnectRetryInterval = 3;
    boolean mAutoAdjustCacheTime = true;
    boolean mEnableAec = false;
    boolean mEnableMessage = false;
    boolean mEnableMetaData = false;
    String mFlvSessionKey = "";
    boolean mEnableNearestIP = true;
    int mRtmpChannelType = 0;

    public float getCacheTime() {
        return this.mCacheTime;
    }

    public int getConnectRetryCount() {
        return this.mConnectRetryCount;
    }

    public int getConnectRetryInterval() {
        return this.mConnectRetryInterval;
    }

    public String getFlvSessionKey() {
        return this.mFlvSessionKey;
    }

    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    public float getMaxAutoAdjustCacheTime() {
        return this.mMaxAutoAdjustCacheTime;
    }

    public float getMinAutoAdjustCacheTime() {
        return this.mMinAutoAdjustCacheTime;
    }

    public int getRtmpChannelType() {
        return this.mRtmpChannelType;
    }

    public int getVideoBlockThreshold() {
        return this.mVideoBlockThreshold;
    }

    public boolean isAutoAdjustCacheTime() {
        return this.mAutoAdjustCacheTime;
    }

    public boolean isEnableAec() {
        return this.mEnableAec;
    }

    public boolean isEnableMessage() {
        return this.mEnableMessage;
    }

    public boolean isEnableMetaData() {
        return this.mEnableMetaData;
    }

    public boolean isEnableNearestIP() {
        return this.mEnableNearestIP;
    }

    public void setAutoAdjustCacheTime(boolean z16) {
        this.mAutoAdjustCacheTime = z16;
    }

    public void setCacheTime(float f16) {
        this.mCacheTime = f16;
    }

    public void setConnectRetryCount(int i16) {
        this.mConnectRetryCount = i16;
    }

    public void setConnectRetryInterval(int i16) {
        this.mConnectRetryInterval = i16;
    }

    @Deprecated
    public void setEnableAEC(boolean z16) {
        this.mEnableAec = z16;
    }

    public void setEnableMessage(boolean z16) {
        this.mEnableMessage = z16;
    }

    public void setEnableMetaData(boolean z16) {
        this.mEnableMetaData = z16;
    }

    @Deprecated
    public void setEnableNearestIP(boolean z16) {
        this.mEnableNearestIP = z16;
    }

    public void setFlvSessionKey(String str) {
        this.mFlvSessionKey = str;
    }

    @Deprecated
    public void setHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }

    public void setMaxAutoAdjustCacheTime(float f16) {
        this.mMaxAutoAdjustCacheTime = f16;
    }

    public void setMinAutoAdjustCacheTime(float f16) {
        this.mMinAutoAdjustCacheTime = f16;
    }

    @Deprecated
    public void setRtmpChannelType(int i16) {
        this.mRtmpChannelType = i16;
    }

    public void setVideoBlockThreshold(int i16) {
        this.mVideoBlockThreshold = i16;
    }

    public String toString() {
        return "{mCacheTime=" + this.mCacheTime + ", mMaxAutoAdjustCacheTime=" + this.mMaxAutoAdjustCacheTime + ", mMinAutoAdjustCacheTime=" + this.mMinAutoAdjustCacheTime + ", mAutoAdjustCacheTime=" + this.mAutoAdjustCacheTime + ", mVideoBlockThreshold=" + this.mVideoBlockThreshold + ", mConnectRetryCount=" + this.mConnectRetryCount + ", mConnectRetryInterval=" + this.mConnectRetryInterval + ", mEnableAec=" + this.mEnableAec + ", mEnableMessage=" + this.mEnableMessage + ", mEnableMetaData=" + this.mEnableMetaData + '}';
    }
}
