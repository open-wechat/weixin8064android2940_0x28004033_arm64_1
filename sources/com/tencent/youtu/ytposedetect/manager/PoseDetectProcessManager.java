package com.tencent.youtu.ytposedetect.manager;

import android.content.Context;
import android.hardware.Camera;
import com.tencent.youtu.ytcommon.tools.YTCameraSetting;
import com.tencent.youtu.ytcommon.tools.YTException;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;
import com.tencent.youtu.ytposedetect.jni.YTPoseDetectJNIInterface;

/* loaded from: classes13.dex */
public class PoseDetectProcessManager {
    private static final String TAG = "FaceDetectProcess";
    public int mCameraRotate;
    public boolean mIsDetecting = false;
    private Camera mCamera = null;
    private Camera.Parameters mCameraParameters = null;
    public int mDesiredPreviewWidth = 640;
    public int mDesiredPreviewHeight = 480;

    private int setCamera(Context context, Camera camera, int i16) throws InterruptedException {
        this.mCamera = camera;
        int i17 = 3;
        int i18 = 0;
        while (i17 > 0) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                this.mCameraParameters = parameters;
                this.mDesiredPreviewHeight = parameters.getPreviewSize().height;
                this.mDesiredPreviewWidth = this.mCameraParameters.getPreviewSize().width;
                YTPoseDetectJNIInterface.nativeLog(TAG, "[PoseDetectProcessManager.setCamera] mDesiredPreviewWidth: " + this.mDesiredPreviewWidth + " mDesiredPreviewHeight: " + this.mDesiredPreviewHeight);
                i17 = 0;
            } catch (Exception e16) {
                YTPoseDetectJNIInterface.nativeLog(TAG, "[PoseDetectProcessManager.setCamera] failed:" + e16 + " retry " + i17);
                i17 += -1;
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e17) {
                    YTPoseDetectJNIInterface.nativeLog(TAG, "[PoseDetectProcessManager.setCamera] sleep failed:" + e17);
                }
                if (i17 == 0) {
                    i18 = 3;
                }
            }
        }
        return i18;
    }

    public void clearAll() {
        restoreCamera();
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public void initAll() {
    }

    public int poseDetect(float[] fArr, float[] fArr2, int i16, byte[] bArr, float f16, float f17, float f18, int i17) {
        return YTPoseDetectJNIInterface.poseDetect(fArr, fArr2, i16, bArr, this.mDesiredPreviewWidth, this.mDesiredPreviewHeight, YTCameraSetting.getRotateTag(this.mCameraRotate, 1), f16, f17, f18, i17);
    }

    public void restoreCamera() {
        Camera.Parameters parameters;
        Camera camera = this.mCamera;
        if (camera == null || (parameters = this.mCameraParameters) == null) {
            return;
        }
        try {
            try {
                camera.setParameters(parameters);
            } catch (Exception e16) {
                YTPoseDetectJNIInterface.nativeLog(TAG, "restoreCamera failed. ");
                YTException.report(e16);
            }
        } finally {
            this.mCamera = null;
            this.mCameraParameters = null;
        }
    }

    public void start(Context context, Camera camera, int i16, YTPoseDetectInterface.PoseDetectResult poseDetectResult) {
        if (this.mIsDetecting) {
            YTPoseDetectJNIInterface.nativeLog(TAG, "Restart FaceDetect process. YTPoseDetectInterface.stop() should be called before the next start, or maybe camera's parameter may be setting wrong.");
        }
        int camera2 = setCamera(context, camera, i16);
        if (camera2 != 0) {
            poseDetectResult.onFailed(camera2, "set camera failed", "reset again");
            return;
        }
        this.mCameraRotate = YTCameraSetting.getVideoRotate(context, i16);
        this.mIsDetecting = true;
        poseDetectResult.onSuccess();
    }

    public void stop() {
        if (this.mIsDetecting) {
            this.mIsDetecting = false;
            restoreCamera();
            YTPoseDetectJNIInterface.resetDetect();
        }
    }
}
