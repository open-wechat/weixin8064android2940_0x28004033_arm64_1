package com.tencent.rtmp;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class TXLivePushConfig implements Serializable {
    public static final int DEFAULT_MAX_VIDEO_BITRATE = 1200;
    public static final int DEFAULT_MIN_VIDEO_BITRATE = 800;
    public int mAudioBitrate;
    public String mAudioPreProcessFuncName;
    public String mAudioPreProcessLibrary;
    public HashMap<String, String> mMetaData;
    public String mVideoPreProcessFuncName;
    public String mVideoPreProcessLibrary;
    public Bitmap mWatermark;
    public int mCustomModeType = 0;
    public int mAudioSample = 48000;
    public int mAudioChannels = 1;
    public int mVideoFPS = 20;
    public TXVideoResolution mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_540_960;
    public int mVideoBitrate = 1200;
    public int mMaxVideoBitrate = 1500;
    public int mMinVideoBitrate = 800;
    public int mBeautyLevel = 0;
    public int mWhiteningLevel = 0;
    public int mRuddyLevel = 0;
    public int mEyeScaleLevel = 0;
    public int mFaceSlimLevel = 0;
    public int mConnectRetryCount = 3;
    public int mConnectRetryInterval = 3;
    public int mWatermarkX = 0;
    public int mWatermarkY = 0;
    public float mWatermarkXF = 0.0f;
    public float mWatermarkYF = 0.0f;
    public float mWatermarkWidth = -1.0f;
    public int mVideoEncodeGop = 3;
    public boolean mVideoEncoderXMirror = false;
    public boolean mEnableHighResolutionCapture = false;
    public boolean mEnableVideoHardEncoderMainProfile = true;
    public boolean mFrontCamera = true;
    public boolean mAutoAdjustBitrate = false;
    public int mAutoAdjustStrategy = 0;
    public int mHardwareAccel = 2;
    public boolean mTouchFocus = true;
    public boolean mEnableZoom = false;
    public int mHomeOrientation = 1;
    public Bitmap mPauseImg = null;
    public int mPauseTime = 300;
    public int mPauseFps = 5;
    public int mPauseFlag = 1;
    public boolean mEnableAec = false;
    public boolean mEnableAgc = false;
    public boolean mEnableAns = false;
    public boolean mEnableAudioPreview = false;
    public boolean mEnableScreenCaptureAutoRotate = false;
    public boolean mEnablePureAudioPush = false;
    public boolean mEnableNearestIP = true;
    public int mVolumeType = 0;
    public int mLocalVideoMirrorType = 0;
    public int mRtmpChannelType = 0;

    @Deprecated
    public void enableAEC(boolean z16) {
        this.mEnableAec = z16;
    }

    @Deprecated
    public void enableAGC(boolean z16) {
        this.mEnableAgc = z16;
    }

    public void enableANS(boolean z16) {
        this.mEnableAns = z16;
    }

    public void enableAudioEarMonitoring(boolean z16) {
        this.mEnableAudioPreview = z16;
    }

    @Deprecated
    public void enableHighResolutionCaptureMode(boolean z16) {
        this.mEnableHighResolutionCapture = z16;
    }

    @Deprecated
    public void enableNearestIP(boolean z16) {
        this.mEnableNearestIP = z16;
    }

    public void enablePureAudioPush(boolean z16) {
        this.mEnablePureAudioPush = z16;
    }

    public void enableScreenCaptureAutoRotate(boolean z16) {
        this.mEnableScreenCaptureAutoRotate = z16;
    }

    public void enableVideoHardEncoderMainProfile(boolean z16) {
        this.mEnableVideoHardEncoderMainProfile = z16;
    }

    public void setAudioChannels(int i16) {
        this.mAudioChannels = i16;
    }

    public void setAudioSampleRate(int i16) {
        this.mAudioSample = i16;
    }

    public void setAutoAdjustBitrate(boolean z16) {
        this.mAutoAdjustBitrate = z16;
    }

    public void setAutoAdjustStrategy(int i16) {
        this.mAutoAdjustStrategy = i16;
    }

    @Deprecated
    public void setBeautyFilter(int i16, int i17, int i18) {
        this.mBeautyLevel = i16;
        this.mWhiteningLevel = i17;
        this.mRuddyLevel = i18;
    }

    public void setConnectRetryCount(int i16) {
        this.mConnectRetryCount = i16;
    }

    public void setConnectRetryInterval(int i16) {
        this.mConnectRetryInterval = i16;
    }

    public void setCustomModeType(int i16) {
        this.mCustomModeType = i16;
    }

    public void setEnableZoom(boolean z16) {
        this.mEnableZoom = z16;
    }

    @Deprecated
    public void setEyeScaleLevel(int i16) {
        this.mEyeScaleLevel = i16;
    }

    @Deprecated
    public void setFaceSlimLevel(int i16) {
        this.mFaceSlimLevel = i16;
    }

    @Deprecated
    public void setFrontCamera(boolean z16) {
        this.mFrontCamera = z16;
    }

    public void setHardwareAcceleration(int i16) {
        if (i16 < 0) {
            i16 = 2;
        }
        this.mHardwareAccel = i16 <= 2 ? i16 : 2;
    }

    public void setHomeOrientation(int i16) {
        this.mHomeOrientation = i16;
    }

    public void setLocalVideoMirrorType(int i16) {
        this.mLocalVideoMirrorType = i16;
    }

    public void setMaxVideoBitrate(int i16) {
        this.mMaxVideoBitrate = i16;
    }

    public void setMetaData(HashMap<String, String> map) {
        this.mMetaData = map;
    }

    public void setMinVideoBitrate(int i16) {
        this.mMinVideoBitrate = i16;
    }

    public void setPauseFlag(int i16) {
        this.mPauseFlag = i16;
    }

    public void setPauseImg(Bitmap bitmap) {
        this.mPauseImg = bitmap;
    }

    @Deprecated
    public void setRtmpChannelType(int i16) {
        this.mRtmpChannelType = i16;
    }

    public void setTouchFocus(boolean z16) {
        this.mTouchFocus = z16;
    }

    public void setVideoBitrate(int i16) {
        this.mVideoBitrate = i16;
    }

    public void setVideoEncodeGop(int i16) {
        this.mVideoEncodeGop = i16;
    }

    public void setVideoEncoderXMirror(boolean z16) {
        this.mVideoEncoderXMirror = z16;
    }

    public void setVideoFPS(int i16) {
        this.mVideoFPS = i16;
    }

    public void setVideoResolution(int i16) {
        if (i16 == 30) {
            this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_1080_1920;
            return;
        }
        if (i16 == 31) {
            this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_1920_1080;
            return;
        }
        switch (i16) {
            case 0:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_360_640;
                break;
            case 1:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_540_960;
                break;
            case 2:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_720_1280;
                break;
            case 3:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_640_360;
                break;
            case 4:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_960_540;
                break;
            case 5:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_1280_720;
                break;
            case 6:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_320_480;
                break;
            case 7:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_180_320;
                break;
            case 8:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_270_480;
                break;
            case 9:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_320_180;
                break;
            case 10:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_480_270;
                break;
            case 11:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_240_320;
                break;
            case 12:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_360_480;
                break;
            case 13:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_480_640;
                break;
            case 14:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_320_240;
                break;
            case 15:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_480_360;
                break;
            case 16:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_640_480;
                break;
            case 17:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_480_480;
                break;
            case 18:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_270_270;
                break;
            case 19:
                this.mVideoResolution = TXVideoResolution.RESOLUTION_TYPE_160_160;
                break;
        }
    }

    public void setVolumeType(int i16) {
        this.mVolumeType = i16;
    }

    public void setWatermark(Bitmap bitmap, int i16, int i17) {
        this.mWatermark = bitmap;
        this.mWatermarkX = i16;
        this.mWatermarkY = i17;
    }

    public String toString() {
        return "[resolution:" + this.mVideoResolution + "][fps:" + this.mVideoFPS + "][gop:" + this.mVideoEncodeGop + "][bitrate:" + this.mVideoBitrate + "][maxBitrate:" + this.mMaxVideoBitrate + "][minBitrate:" + this.mMinVideoBitrate + "][highCapture:" + this.mEnableHighResolutionCapture + "][hwAcc:" + this.mHardwareAccel + "][homeOrientation:" + this.mHomeOrientation + "][volumeType:" + this.mVolumeType + "][earMonitor:" + this.mEnableAudioPreview + "][agc:" + this.mEnableAgc + "][ans:" + this.mEnableAns + "][aec:" + this.mEnableAec + "][sample:" + this.mAudioSample + "][pureAudioPush:" + this.mEnablePureAudioPush + "]";
    }

    @Deprecated
    public void setPauseImg(int i16, int i17) {
        this.mPauseTime = i16;
        this.mPauseFps = i17;
    }

    public void setWatermark(Bitmap bitmap, float f16, float f17, float f18) {
        this.mWatermark = bitmap;
        this.mWatermarkXF = f16;
        this.mWatermarkYF = f17;
        this.mWatermarkWidth = f18;
    }
}
