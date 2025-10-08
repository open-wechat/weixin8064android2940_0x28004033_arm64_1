package com.tencent.youtu.ytagreflectlivecheck;

import android.content.Context;
import android.graphics.ColorMatrixColorFilter;
import android.hardware.Camera;
import com.tencent.youtu.ytagreflectlivecheck.jni.JNIUtils;
import com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.FullPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawYuvData;
import com.tencent.youtu.ytagreflectlivecheck.notice.YTReflectNotice;
import com.tencent.youtu.ytagreflectlivecheck.requester.LiveStyleRequester;
import com.tencent.youtu.ytagreflectlivecheck.requester.LiveStyleResponse;
import com.tencent.youtu.ytagreflectlivecheck.worker.SensorManagerWorker;
import com.tencent.youtu.ytagreflectlivecheck.worker.TimerWorker;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes13.dex */
public class YTAGReflectLiveCheckInterface {
    private static int ERRCODE_GET_ACTREFLECTDATA_FAILED = 4;
    private static int ERRCODE_JNI_DETECT_FAILED = 3;
    private static int ERRCODE_JSON_DECODE_FAILED = 2;
    private static int ERRCODE_NET_RETURN_PARSE_NULL = 0;
    private static int ERRCODE_UPLOAD_VIDEO_FAILED = 1;
    private static final String TAG = "YoutuLightLiveCheck";
    public static final String VERSION = "3.6.9.2";
    public static String mAppId = "";
    private static Camera mCamera;
    private static int mCameraRotatedTag;
    private static LightLiveCheckResult mCheckResult;
    private static String mColorSeq;
    private static TimerWorker mGetValueTimer;
    private static int mOnGetValueCount;
    private static IYTReflectListener mReflectListener;
    public static YTReflectNotice mReflectNotice;
    private static int mState;
    public static YTAGReflectSettings mAGSettings = new YTAGReflectSettings();
    private static int mInitModel = 0;
    private static Lock initLock = new ReentrantLock();
    private static GetLiveStyleResult getLiveStyleResultHandler = null;
    private static int mOverlayAlpha = 0;

    public interface GetLiveStyleResult {
        void onFailed(int i16, String str, String str2);

        void onSuccess(LiveStyleRequester.YTLiveStyleReq yTLiveStyleReq, LiveStyleResponse liveStyleResponse);
    }

    public interface IYTReflectListener {
        float onGetAppBrightness();

        void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f16);

        void onReflectStart(long j16);
    }

    public interface LightLiveCheckResult {
        public static final int AUTH_FAILED = 1;
        public static final int FINISH_ERRORBASE = 300;
        public static final int INIT_ERRORBASE = 100;
        public static final int NOT_INIT_MODEL = 2;
        public static final int NOT_SET_RGBREQUEST = 4;
        public static final int NOT_SET_UPLOADREQUEST = 5;
        public static final int REFLECT_ERRORBASE = 200;
        public static final int SUCCESS = 0;
        public static final int USER_CANCEL = 3;

        void onFailed(int i16, String str, String str2);

        void onSuccess(FullPack fullPack);
    }

    public interface LightLiveProcessState {
        public static final int GET_RGBCONFIG = 1;
        public static final int HANGUP = 0;
        public static final int REFLECTING = 2;
        public static final int UPLOAD = 3;
    }

    public interface YTSAFETYLEVEL {
        public static final int SAFETY_HIGH = 2;
        public static final int SAFETY_LOW = 1;
        public static final int SAFETY_RECOMMEND = 0;
    }

    public static /* synthetic */ int access$008() {
        int i16 = mOnGetValueCount;
        mOnGetValueCount = i16 + 1;
        return i16;
    }

    public static void cancel() {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.cancel] --- ");
        YTAGReflectLiveCheckJNIInterface.getInstance().FRRelease();
    }

    public static YTAGReflectSettings getAGSettings() {
        return mAGSettings;
    }

    public static int getLiveCheckType(Context context, GetLiveStyleResult getLiveStyleResult) {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType] --- start");
        int i16 = 1;
        if (getLiveStyleResult != null) {
            if (context == null) {
                getLiveStyleResult.onFailed(1, "Input context is null.", "You can try to input getActivity().getApplicationContext() and test again.");
                i16 = 2;
            } else {
                if (getLiveStyleResultHandler != null) {
                    YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType] repeated calls. this may cause the previous call lost callback.");
                }
                getLiveStyleResultHandler = getLiveStyleResult;
                mOnGetValueCount = 0;
                int iStart = SensorManagerWorker.getInstance().start(context, new SensorManagerWorker.OnGetValue() { // from class: com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.1
                    @Override // com.tencent.youtu.ytagreflectlivecheck.worker.SensorManagerWorker.OnGetValue
                    public void onGetValue(float f16) {
                        YTAGReflectLiveCheckInterface.access$008();
                        YTAGReflectLiveCheckJNIInterface.nativeLog(YTAGReflectLiveCheckInterface.TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType.onGetValue] get value: " + f16 + " mOnGetValueCount: " + YTAGReflectLiveCheckInterface.mOnGetValueCount);
                        if (YTAGReflectLiveCheckInterface.mOnGetValueCount > 1) {
                            YTAGReflectLiveCheckJNIInterface.nativeLog(YTAGReflectLiveCheckInterface.TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType.onGetValue] get value: " + f16);
                            if (YTAGReflectLiveCheckInterface.mGetValueTimer != null) {
                                YTAGReflectLiveCheckInterface.mGetValueTimer.cancel();
                                TimerWorker unused = YTAGReflectLiveCheckInterface.mGetValueTimer = null;
                            }
                            if (YTAGReflectLiveCheckInterface.getLiveStyleResultHandler != null) {
                                YTAGReflectLiveCheckInterface.getLiveStyleResultHandler.onSuccess(new LiveStyleRequester.YTLiveStyleReq(f16, YTAGReflectLiveCheckInterface.mAppId), new LiveStyleResponse());
                                GetLiveStyleResult unused2 = YTAGReflectLiveCheckInterface.getLiveStyleResultHandler = null;
                            }
                            SensorManagerWorker.getInstance().stop();
                        }
                    }
                });
                if (iStart == 1) {
                    YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType] Can't find light sensor.");
                    GetLiveStyleResult getLiveStyleResult2 = getLiveStyleResultHandler;
                    if (getLiveStyleResult2 != null) {
                        getLiveStyleResult2.onSuccess(new LiveStyleRequester.YTLiveStyleReq(-1.0f, mAppId), new LiveStyleResponse());
                        getLiveStyleResultHandler = null;
                    }
                } else if (iStart != 0) {
                    GetLiveStyleResult getLiveStyleResult3 = getLiveStyleResultHandler;
                    if (getLiveStyleResult3 != null) {
                        getLiveStyleResult3.onSuccess(new LiveStyleRequester.YTLiveStyleReq(SensorManagerWorker.getInstance().getLux(), mAppId), new LiveStyleResponse());
                        getLiveStyleResultHandler = null;
                    }
                } else {
                    long j16 = 3000;
                    TimerWorker timerWorker = new TimerWorker(j16, j16) { // from class: com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.2
                        @Override // com.tencent.youtu.ytagreflectlivecheck.worker.TimerWorker
                        public void onFinish() {
                            YTAGReflectLiveCheckJNIInterface.nativeLog(YTAGReflectLiveCheckInterface.TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType.onFinish] ");
                            if (YTAGReflectLiveCheckInterface.getLiveStyleResultHandler != null) {
                                YTAGReflectLiveCheckInterface.getLiveStyleResultHandler.onSuccess(new LiveStyleRequester.YTLiveStyleReq(-2.0f, YTAGReflectLiveCheckInterface.mAppId), new LiveStyleResponse());
                                GetLiveStyleResult unused = YTAGReflectLiveCheckInterface.getLiveStyleResultHandler = null;
                            }
                        }

                        @Override // com.tencent.youtu.ytagreflectlivecheck.worker.TimerWorker
                        public void onTick(long j17) {
                            YTAGReflectLiveCheckJNIInterface.nativeLog(YTAGReflectLiveCheckInterface.TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType.onTick] onTick");
                        }
                    };
                    mGetValueTimer = timerWorker;
                    timerWorker.start();
                }
                i16 = 0;
            }
        }
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.getLiveCheckType] --- finish. ret: " + i16);
        return i16;
    }

    public static RawYuvData[] getRawYuvDatas() {
        return YTAGReflectLiveCheckJNIInterface.getInstance().FRGetRawYuvDatas();
    }

    public static IYTReflectListener getReflectListener() {
        return mReflectListener;
    }

    public static synchronized int initModel(String str, String str2) {
        int i16;
        try {
            try {
                initLock.lock();
                if (mInitModel > 0) {
                    YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "initModel repeated calls.");
                } else {
                    mAppId = str;
                    if (str == null) {
                        mAppId = "";
                    }
                }
                mInitModel++;
                i16 = 0;
            } finally {
                initLock.unlock();
            }
        } catch (Exception e16) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "initModel failed. message: " + e16.getMessage());
            initLock.unlock();
            i16 = -1;
        }
        YTAGReflectLiveCheckJNIInterface.SetPipelineVersion(str2);
        return i16;
    }

    public static void onCameraChanged(int i16) {
        try {
            Camera.Parameters parameters = mCamera.getParameters();
            parameters.setExposureCompensation(i16);
            mCamera.setParameters(parameters);
        } catch (Exception e16) {
            e16.getLocalizedMessage();
        }
    }

    public static int[] onFetchCameraInfo() throws NumberFormatException {
        int exposureCompensation;
        int minExposureCompensation;
        int maxExposureCompensation = 0;
        try {
            Camera.Parameters parameters = mCamera.getParameters();
            exposureCompensation = parameters.getExposureCompensation();
            try {
                try {
                    exposureCompensation = Integer.parseInt(parameters.get("iso"));
                } catch (Exception e16) {
                    e16.getLocalizedMessage();
                }
                minExposureCompensation = parameters.getMinExposureCompensation();
                try {
                    maxExposureCompensation = parameters.getMaxExposureCompensation();
                } catch (Exception e17) {
                    e = e17;
                    e.getLocalizedMessage();
                    return new int[]{exposureCompensation, minExposureCompensation, maxExposureCompensation};
                }
            } catch (Exception e18) {
                e = e18;
                minExposureCompensation = 0;
                e.getLocalizedMessage();
                return new int[]{exposureCompensation, minExposureCompensation, maxExposureCompensation};
            }
        } catch (Exception e19) {
            e = e19;
            exposureCompensation = 0;
            minExposureCompensation = 0;
        }
        return new int[]{exposureCompensation, minExposureCompensation, maxExposureCompensation};
    }

    public static void onFinish() {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "on finished");
        int iFRDoDetectionYuvs = YTAGReflectLiveCheckJNIInterface.getInstance().FRDoDetectionYuvs(false, mCameraRotatedTag);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "on finished " + iFRDoDetectionYuvs);
        if (iFRDoDetectionYuvs == 0) {
            mCheckResult.onSuccess(YTAGReflectLiveCheckJNIInterface.getInstance().FRGetAGin());
            return;
        }
        mCheckResult.onFailed(-1, "JNI return failed.[" + iFRDoDetectionYuvs + "]", "Please make sure you have called the YTAGReflectLiveCheckInterface.onPreviewFrame during the hole reflecting process. Check log for more information. code: " + iFRDoDetectionYuvs);
    }

    public static void onScreenChanged(int i16, int i17, int i18, int i19, float f16) {
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(mOverlayAlpha != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, i17, 0.0f, 0.0f, 0.0f, 0.0f, i18, 0.0f, 0.0f, 0.0f, 0.0f, i19, 0.0f, 0.0f, 0.0f, i16, 0.0f} : new float[]{0.0f, 0.0f, 0.0f, 0.0f, i17, 0.0f, 0.0f, 0.0f, 0.0f, i18, 0.0f, 0.0f, 0.0f, 0.0f, i19, 0.0f, 0.0f, 0.0f, 0.0f, i16});
        IYTReflectListener iYTReflectListener = mReflectListener;
        if (iYTReflectListener == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection screen change failed:mReflectListener is null");
        } else {
            iYTReflectListener.onReflectEvent(colorMatrixColorFilter, f16);
        }
    }

    public static void onStateChanged(int i16) {
        mState = i16;
        try {
            if (i16 == 0) {
                Camera.Parameters parameters = mCamera.getParameters();
                parameters.setAutoWhiteBalanceLock(true);
                mCamera.setParameters(parameters);
                return;
            }
            if (i16 == 1) {
                YTReflectNotice yTReflectNotice = mReflectNotice;
                if (yTReflectNotice != null) {
                    yTReflectNotice.onDelayCalc();
                    return;
                }
                return;
            }
            if (i16 == 2) {
                try {
                    try {
                        Camera.Parameters parameters2 = mCamera.getParameters();
                        parameters2.setAutoWhiteBalanceLock(false);
                        mCamera.setParameters(parameters2);
                    } finally {
                        onFinish();
                    }
                } catch (Exception e16) {
                    YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "on finish get param failed:" + e16.getLocalizedMessage());
                }
            }
        } catch (Exception e17) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "on state changed failed:" + e17.getLocalizedMessage());
        }
    }

    public static void pushImageData(byte[] bArr, int i16, int i17, long j16, int i18, float[] fArr, float f16, float f17, float f18) {
        int i19 = mState;
        if (i19 != 0) {
            if (i19 == 1) {
                YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[ReflectController.onPreviewFrameReceived] record ios");
                YTAGReflectLiveCheckJNIInterface.getInstance().FRPushISOImgYuv(bArr, i16, i17);
                YTAGReflectLiveCheckJNIInterface.getInstance().FRPushISOCaptureTime(JNIUtils.getTimeval(j16));
                return;
            }
            return;
        }
        int iFRGetConfigBegin = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetConfigBegin() - 2;
        int iFRGetConfigEnd = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetConfigEnd() + 4;
        int iFRGetTriggerTime = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetTriggerTime();
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "onPreviewFrameReceived. beginFrame: " + iFRGetConfigBegin + " endFrame: " + iFRGetConfigEnd + " currentFrame: " + iFRGetTriggerTime);
        if (iFRGetTriggerTime <= iFRGetConfigBegin || iFRGetTriggerTime >= iFRGetConfigEnd) {
            return;
        }
        System.currentTimeMillis();
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "onPreviewFrameReceived. insertYuv and time");
        YTAGReflectLiveCheckJNIInterface.getInstance().FRPushYuv(bArr, i16, i17, j16, i18, fArr);
        YTAGReflectLiveCheckJNIInterface.getInstance().FRPushCaptureTime(JNIUtils.getTimeval(j16));
    }

    public static synchronized void releaseModel() {
        try {
            initLock.lock();
            int i16 = mInitModel - 1;
            mInitModel = i16;
            if (i16 <= 0) {
                mInitModel = 0;
                mReflectNotice = null;
                mReflectListener = null;
                TimerWorker timerWorker = mGetValueTimer;
                if (timerWorker != null) {
                    timerWorker.cancel();
                    mGetValueTimer = null;
                }
                getLiveStyleResultHandler = null;
                mCamera = null;
            }
            initLock.unlock();
            YTAGReflectLiveCheckJNIInterface.clearInstance();
        } catch (Throwable th6) {
            initLock.unlock();
            throw th6;
        }
    }

    public static void setAGSettings(YTAGReflectSettings yTAGReflectSettings) {
        mAGSettings = yTAGReflectSettings;
    }

    public static void setReflectListener(IYTReflectListener iYTReflectListener) {
        mReflectListener = iYTReflectListener;
    }

    public static void setReflectNotice(YTReflectNotice yTReflectNotice) {
        mReflectNotice = yTReflectNotice;
    }

    public static void setSafetyLevel(int i16) {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.setSafetyLevel] --- level: " + i16);
        mAGSettings.safetylevel = i16;
    }

    public static void setupConfig(String str, String str2) {
        if (str == "overlay_alpha") {
            try {
                mOverlayAlpha = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                mOverlayAlpha = 0;
            }
        }
    }

    public static void start(Context context, Camera camera, int i16, String str, LightLiveCheckResult lightLiveCheckResult) {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.start] ---");
        if (lightLiveCheckResult == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection start failed:checkResult is null");
            return;
        }
        mCheckResult = lightLiveCheckResult;
        if (mInitModel <= 0) {
            lightLiveCheckResult.onFailed(2, "Not init model.", "Call YTAGReflectLiveCheckInterface.initModel() before.");
            return;
        }
        mCameraRotatedTag = i16;
        mColorSeq = str;
        mCamera = camera;
        long[] jArr = new long[2];
        if (mReflectListener == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection start failed:mReflectListener is null");
        }
        IYTReflectListener iYTReflectListener = mReflectListener;
        YTAGReflectLiveCheckJNIInterface.getInstance().FRInit(false, str, mAGSettings.safetylevel, jArr, iYTReflectListener != null ? iYTReflectListener.onGetAppBrightness() : -1.0f);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "output duration ms" + jArr[0] + " " + jArr[1]);
        IYTReflectListener iYTReflectListener2 = mReflectListener;
        if (iYTReflectListener2 != null) {
            iYTReflectListener2.onReflectStart(jArr[0]);
        }
    }
}
