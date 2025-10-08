package com.tencent.youtu.ytposedetect;

import android.content.Context;
import android.hardware.Camera;
import com.tencent.youtu.ytcommon.tools.YTCameraSetting;
import com.tencent.youtu.ytcommon.tools.YTException;
import com.tencent.youtu.ytposedetect.data.YTActRefData;
import com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface;
import com.tencent.youtu.ytposedetect.manager.PoseDetectProcessManager;

/* loaded from: classes13.dex */
public class YTPoseDetectInterface {
    private static final String TAG = "YoutuFaceDetect";
    public static final String VERSION = "3.5.6.4";
    private static PoseDetectResult mCheckResult;
    private static int mInitModel;
    private static boolean mIsStarted;
    public static int mModelRetainCount;
    private static PoseDetectProcessManager mPoseDetectProcessManager;

    /* renamed from: com.tencent.youtu.ytposedetect.YTPoseDetectInterface$1 */
    public class AnonymousClass1 implements PoseDetectResult {
        @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
        public void onFailed(int i16, String str, String str2) {
            YTPoseDetectInterface.noticeFailed(i16, str, str2);
        }

        @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
        public void onSuccess() {
            YTPoseDetectInterface.noticeSuccess();
        }
    }

    public interface PoseDetectGetBestImage {
        void onGetBestImage(byte[] bArr, int i16, int i17);
    }

    /* loaded from: classes10.dex */
    public interface PoseDetectGetImage {
        void onGetImage(byte[] bArr, int i16, int i17);
    }

    /* loaded from: classes10.dex */
    public interface PoseDetectLiveType {
        public static final int LIVETYPE_BLINK_EYE = 1;
        public static final int LIVETYPE_NOD_HEAD = 3;
        public static final int LIVETYPE_OPEN_MOUTH = 2;
        public static final int LIVETYPE_SHAKE_HEAD = 4;
        public static final int LIVETYPE_SILENCE = 5;
    }

    public interface PoseDetectOnFrame {
        public static final int DETECT_AUTH_FAILED = 1;
        public static final int DETECT_NOT_CALL_START = 3;
        public static final int DETECT_NOT_INIT_MODEL = 2;
        public static final int DETECT_SUCCESS = 0;

        void onCanReflect();

        void onFailed(int i16, String str, String str2);

        void onRecordingDone(byte[][] bArr, int i16, int i17);

        void onSuccess(int i16);
    }

    public interface PoseDetectResult {
        public static final int ERROR_AUTH_FAILED = 1;
        public static final int ERROR_NOT_INIT_MODEL = 2;
        public static final int SUCCESS = 0;

        void onFailed(int i16, String str, String str2);

        void onSuccess();
    }

    public interface PoseDetectSafetyLevel {
        public static final int SAFETY_COUNT = 3;
        public static final int SAFETY_HIGH = 2;
        public static final int SAFETY_LOW = 1;
        public static final int SAFETY_RECOMMAND = 0;
    }

    /* loaded from: classes10.dex */
    public class PoseImage {
        byte[] data;
        int height;
        int width;

        public PoseImage() {
        }
    }

    public static YTActRefData getActReflectData() {
        return YTPoseDetectJNIInterface.getActionReflectData(YTCameraSetting.getRotateTag(mPoseDetectProcessManager.mCameraRotate, 1));
    }

    public static void getBestImage(PoseDetectGetBestImage poseDetectGetBestImage, boolean z16) {
        int rotateTag = z16 ? YTCameraSetting.getRotateTag(mPoseDetectProcessManager.mCameraRotate, 1) : 1;
        byte[] bestImage = YTPoseDetectJNIInterface.getBestImage(rotateTag);
        if (rotateTag == 5 || rotateTag == 6 || rotateTag == 7 || rotateTag == 8) {
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            poseDetectGetBestImage.onGetBestImage(bestImage, poseDetectProcessManager.mDesiredPreviewHeight, poseDetectProcessManager.mDesiredPreviewWidth);
        } else {
            PoseDetectProcessManager poseDetectProcessManager2 = mPoseDetectProcessManager;
            poseDetectGetBestImage.onGetBestImage(bestImage, poseDetectProcessManager2.mDesiredPreviewWidth, poseDetectProcessManager2.mDesiredPreviewHeight);
        }
    }

    public static YTPoseImage getEyeImage(int i16) {
        YTPoseImage yTPoseImage = new YTPoseImage();
        yTPoseImage.yuvRotateData = YTPoseDetectJNIInterface.getEyeImage(i16);
        if (i16 == 5 || i16 == 6 || i16 == 7 || i16 == 8) {
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager.mDesiredPreviewHeight;
            yTPoseImage.height = poseDetectProcessManager.mDesiredPreviewWidth;
        } else {
            PoseDetectProcessManager poseDetectProcessManager2 = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager2.mDesiredPreviewWidth;
            yTPoseImage.height = poseDetectProcessManager2.mDesiredPreviewHeight;
        }
        return yTPoseImage;
    }

    public static YTPoseImage getMouthImage(int i16) {
        YTPoseImage yTPoseImage = new YTPoseImage();
        yTPoseImage.yuvRotateData = YTPoseDetectJNIInterface.getMouthImage(i16);
        if (i16 == 5 || i16 == 6 || i16 == 7 || i16 == 8) {
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager.mDesiredPreviewHeight;
            yTPoseImage.height = poseDetectProcessManager.mDesiredPreviewWidth;
        } else {
            PoseDetectProcessManager poseDetectProcessManager2 = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager2.mDesiredPreviewWidth;
            yTPoseImage.height = poseDetectProcessManager2.mDesiredPreviewHeight;
        }
        return yTPoseImage;
    }

    public static String getVersion() {
        return "jar3.5.6.4_native" + YTPoseDetectJNIInterface.getVersion();
    }

    public static int initModel() {
        try {
            YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.initModel] ---");
            if (mInitModel > 0) {
                YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.initModel] has already inited.");
                mInitModel++;
                return 0;
            }
            int iInitModel = YTPoseDetectJNIInterface.initModel("");
            if (iInitModel != 0) {
                return iInitModel;
            }
            PoseDetectProcessManager poseDetectProcessManager = new PoseDetectProcessManager();
            mPoseDetectProcessManager = poseDetectProcessManager;
            poseDetectProcessManager.initAll();
            mInitModel++;
            return 0;
        } catch (Exception e16) {
            YTPoseDetectJNIInterface.nativeLog(TAG, "initModel failed. message: " + e16.getMessage());
            YTException.report(e16);
            return 10;
        }
    }

    public static boolean isDetecting() {
        PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
        return poseDetectProcessManager != null && poseDetectProcessManager.mIsDetecting;
    }

    public static void noticeFailed(int i16, String str, String str2) {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.noticeFailed] resultCode: " + i16 + " \r\nmessage: " + str + " \r\ntips: " + str2);
        mPoseDetectProcessManager.restoreCamera();
        mCheckResult.onFailed(i16, str, str2);
        mCheckResult = null;
        mIsStarted = false;
    }

    public static void noticeSuccess() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.noticeSuccess] ---");
        mCheckResult.onSuccess();
        mCheckResult = null;
        mIsStarted = true;
    }

    public static void poseDetect(float[] fArr, float[] fArr2, int i16, byte[] bArr, Camera camera, float f16, float f17, float f18, PoseDetectOnFrame poseDetectOnFrame, int i17) {
        if (mInitModel <= 0) {
            poseDetectOnFrame.onFailed(2, "Not init model on poseDetect.", "Call YTPoseDetectInterface.initModel() before.");
            return;
        }
        if (!mIsStarted) {
            poseDetectOnFrame.onFailed(3, "Not call start() interface before.", "Call YTPoseDetectInterface.start() before.");
            return;
        }
        poseDetectOnFrame.onSuccess(mPoseDetectProcessManager.poseDetect(fArr, fArr2, i16, bArr, f16, f17, f18, i17));
        if (YTPoseDetectJNIInterface.canReflect()) {
            poseDetectOnFrame.onCanReflect();
        }
        if (YTPoseDetectJNIInterface.isRecordingDone()) {
            byte[][] frameList = YTPoseDetectJNIInterface.getFrameList();
            int rotateTag = YTCameraSetting.getRotateTag(mPoseDetectProcessManager.mCameraRotate, 1);
            YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.poseDetect] list num: " + frameList.length);
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            int i18 = poseDetectProcessManager.mDesiredPreviewWidth;
            int i19 = poseDetectProcessManager.mDesiredPreviewHeight;
            if (i17 == 1 && (rotateTag == 5 || rotateTag == 6 || rotateTag == 7 || rotateTag == 8)) {
                i18 = i19;
                i19 = i18;
            }
            poseDetectOnFrame.onRecordingDone(frameList, i18, i19);
        }
    }

    public static void releaseModel() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTFacePreviewInterface.finalize] ---");
        int i16 = mInitModel - 1;
        mInitModel = i16;
        if (i16 <= 0) {
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            if (poseDetectProcessManager != null) {
                poseDetectProcessManager.clearAll();
            }
            YTPoseDetectJNIInterface.releaseAll();
            mInitModel = 0;
        }
    }

    public static void reset() {
        YTPoseDetectJNIInterface.resetDetect();
    }

    public static void setSafetyLevel(int i16) {
        if (i16 < 0 || i16 >= 3) {
            return;
        }
        YTPoseDetectJNIInterface.setSafetyLevel(i16);
    }

    public static int start(Context context, Camera camera, int i16, PoseDetectResult poseDetectResult) {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.start] ---");
        if (poseDetectResult == null) {
            return -1;
        }
        mCheckResult = poseDetectResult;
        if (mInitModel > 0) {
            mPoseDetectProcessManager.start(context, camera, i16, new PoseDetectResult() { // from class: com.tencent.youtu.ytposedetect.YTPoseDetectInterface.1
                @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
                public void onFailed(int i162, String str, String str2) {
                    YTPoseDetectInterface.noticeFailed(i162, str, str2);
                }

                @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
                public void onSuccess() {
                    YTPoseDetectInterface.noticeSuccess();
                }
            });
            return 0;
        }
        noticeFailed(2, "Not init model.", "Call YTPoseDetectInterface.initModel() before.");
        return 0;
    }

    public static void stop() {
        YTPoseDetectJNIInterface.nativeLog(TAG, "[YTPoseDetectInterface.stop] ---");
        PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
        if (poseDetectProcessManager != null) {
            poseDetectProcessManager.stop();
        }
        mIsStarted = false;
    }

    public static YTPoseImage getBestImage(int i16) {
        YTPoseImage yTPoseImage = new YTPoseImage();
        yTPoseImage.yuvRotateData = YTPoseDetectJNIInterface.getBestImage(i16);
        if (i16 != 5 && i16 != 6 && i16 != 7 && i16 != 8) {
            PoseDetectProcessManager poseDetectProcessManager = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager.mDesiredPreviewWidth;
            yTPoseImage.height = poseDetectProcessManager.mDesiredPreviewHeight;
        } else {
            PoseDetectProcessManager poseDetectProcessManager2 = mPoseDetectProcessManager;
            yTPoseImage.width = poseDetectProcessManager2.mDesiredPreviewHeight;
            yTPoseImage.height = poseDetectProcessManager2.mDesiredPreviewWidth;
        }
        return yTPoseImage;
    }
}
