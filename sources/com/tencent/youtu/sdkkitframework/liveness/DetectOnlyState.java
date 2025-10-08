package com.tencent.youtu.sdkkitframework.liveness;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.FileUtils;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.ytfacetrack.YTFaceTrack;
import com.tencent.youtu.ytfacetrack.param.YTFaceDetectParam;
import com.tencent.youtu.ytfacetrack.param.YTFaceTrackParam;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class DetectOnlyState extends YtFSMBaseState {
    private static final String TAG = "DetectOnlyState";
    private boolean isLoadResourceOnline = false;
    private String resourceDownloadPath = "";
    private boolean needBigFaceMode = false;
    private int minFaceSize = 80;

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject) throws IOException {
        super.loadStateWith(str, jSONObject);
        try {
            if (jSONObject.has("resource_online")) {
                this.isLoadResourceOnline = jSONObject.getBoolean("resource_online");
            }
            if (jSONObject.has("resource_download_path")) {
                this.resourceDownloadPath = jSONObject.getString("resource_download_path");
            }
            if (jSONObject.has("need_big_face_mode")) {
                this.needBigFaceMode = jSONObject.getBoolean("need_big_face_mode");
            }
            if (jSONObject.has("min_face_size")) {
                this.minFaceSize = jSONObject.getInt("min_face_size");
            }
        } catch (Exception e16) {
            YtLogger.e(TAG, "Failed to parse json:" + e16.getLocalizedMessage());
        }
        if (!this.isLoadResourceOnline) {
            FileUtils.loadLibrary("YTFaceTrackPro2");
        }
        Context context = YtFSM.getInstance().getContext().currentAppContext;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (this.isLoadResourceOnline) {
            absolutePath = this.resourceDownloadPath;
            YtLogger.i(TAG, "Use online path:" + absolutePath);
        } else {
            YtLogger.i(TAG, "Use local path:" + absolutePath);
        }
        String[] strArr = {"net1_18.rpnmodel", "net1_18_bin.rpnproto", "net2_36.rpnmodel", "net2_36_bin.rpnproto"};
        if (!this.isLoadResourceOnline) {
            for (int i16 = 0; i16 < 4; i16++) {
                String str2 = strArr[i16];
                AssetManager assets = context.getAssets();
                FileUtils.copyAsset(assets, "FaceTrackModels/detector/" + str2, absolutePath + "/" + str2);
            }
        }
        String[] strArr2 = {"align.rpdm", "align.stb", "align_bin.rpdc", "eye.rpdm", "eye_bin.rpdc"};
        if (!this.isLoadResourceOnline) {
            for (int i17 = 0; i17 < 5; i17++) {
                String str3 = strArr2[i17];
                AssetManager assets2 = context.getAssets();
                FileUtils.copyAsset(assets2, "FaceTrackModels/ufa/" + str3, absolutePath + "/" + str3);
            }
        }
        String[] strArr3 = {"rotBasis.bin"};
        if (!this.isLoadResourceOnline) {
            String str4 = strArr3[0];
            AssetManager assets3 = context.getAssets();
            FileUtils.copyAsset(assets3, "FaceTrackModels/poseest/" + str4, absolutePath + "/" + str4);
        }
        int iGlobalInit = YTFaceTrack.GlobalInit(absolutePath + "/");
        if (iGlobalInit != 0) {
            YtSDKStats.getInstance().reportError(iGlobalInit, "failed to init face trace sdk");
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>(iGlobalInit) { // from class: com.tencent.youtu.sdkkitframework.liveness.DetectOnlyState.1
                final /* synthetic */ int val$r;

                {
                    this.val$r = iGlobalInit;
                    put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                    put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED));
                    put(StateEvent.Name.MESSAGE, CommonUtils.makeMessageJson(ErrorCode.YT_SDK_FACETRACE_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "\u68c0\u6d4b\u521d\u59cb\u5316\u5931\u8d25" + iGlobalInit));
                }
            });
            return;
        }
        YTFaceDetectParam yTFaceDetectParamGetFaceDetectParam = YTFaceTrack.getInstance().GetFaceDetectParam();
        String str5 = TAG;
        YtLogger.i(str5, "big face mode" + this.needBigFaceMode);
        yTFaceDetectParamGetFaceDetectParam.bigger_face_mode = this.needBigFaceMode;
        yTFaceDetectParamGetFaceDetectParam.min_face_size = this.minFaceSize;
        YTFaceTrack.getInstance().SetFaceDetectParam(yTFaceDetectParamGetFaceDetectParam);
        YTFaceTrackParam yTFaceTrackParamGetFaceTrackParam = YTFaceTrack.getInstance().GetFaceTrackParam();
        yTFaceTrackParamGetFaceTrackParam.need_pose_estimate = false;
        yTFaceTrackParamGetFaceTrackParam.single_detect_mode = true;
        yTFaceTrackParamGetFaceTrackParam.detect_interval = -1;
        YTFaceTrack.getInstance().SetFaceTrackParam(yTFaceTrackParamGetFaceTrackParam);
        YtLogger.i(str5, "Detect version:" + YTFaceTrack.Version);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void update(byte[] bArr, int i16, int i17, int i18, long j16) {
        super.update(bArr, i16, i17, i18, j16);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i17, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        Rect[] rectArrGetFaceRect = YTFaceTrack.getInstance().GetFaceRect(YTFaceTrack.getInstance().GetYTImageBitmap(bitmapCreateBitmap, 1));
        if (rectArrGetFaceRect == null) {
            YtSDKStats.getInstance().reportError(ErrorCode.YT_SDK_PARAM_ERROR, "detecet failed");
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.DetectOnlyState.2
                {
                    put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
                    put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
                    put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                    put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_PARAM_ERROR));
                    put(StateEvent.Name.MESSAGE, "{\"errorcode\":3145728,\"errormsg\":\"\u68c0\u6d4b\u5931\u8d25\"}");
                }
            });
            return;
        }
        String str = "[";
        for (int i19 = 0; i19 < rectArrGetFaceRect.length; i19++) {
            Rect rect = rectArrGetFaceRect[i19];
            int i26 = rect.left;
            int i27 = rect.top;
            str = str + "{\"rect\":{\"x\":" + i26 + ",\"y\":" + i27 + ",\"w\":" + (rect.right - i26) + ",\"h\":" + (rect.bottom - i27) + "}}";
            if (i19 < rectArrGetFaceRect.length - 1) {
                str = str + ",";
            }
        }
        String str2 = "{\"errorcode\":0,\"errormsg\":\"OK\",\"face_count\":" + rectArrGetFaceRect.length + ",\"face_rects\":" + (str + "]") + "}";
        YtSDKStats.getInstance().reportInfo("errorcode: 0, face_count: " + rectArrGetFaceRect.length);
        YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>(str2) { // from class: com.tencent.youtu.sdkkitframework.liveness.DetectOnlyState.3
            final /* synthetic */ String val$message;

            {
                this.val$message = str2;
                put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
                put(StateEvent.Name.UI_TIPS, StringCode.RST_SUCCEED);
                put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.SUCCEED);
                put(StateEvent.Name.ERROR_CODE, 0);
                put(StateEvent.Name.MESSAGE, str2);
            }
        });
    }
}
