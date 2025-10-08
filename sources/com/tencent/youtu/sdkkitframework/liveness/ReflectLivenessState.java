package com.tencent.youtu.sdkkitframework.liveness;

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mapsdk.internal.rv;
import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.TimeoutCounter;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.liveness.SilentLivenessState;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectSettings;
import com.tencent.youtu.ytagreflectlivecheck.data.YTActReflectData;
import com.tencent.youtu.ytagreflectlivecheck.data.YTActReflectImage;
import com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.DataPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.FullPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawImgData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ActionReflectReq;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ColorImgData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ReflectColorData;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.ReflectLiveReq;
import com.tencent.youtu.ytagreflectlivecheck.jni.model.YTImageInfo;
import com.tencent.youtu.ytagreflectlivecheck.notice.YTReflectNotice;
import com.tencent.youtu.ytagreflectlivecheck.requester.LiveStyleRequester;
import com.tencent.youtu.ytfacetrack.YTFaceTrack;
import com.tencent.youtu.ytfacetrack.param.YTFaceTrackParam;
import com.tencent.youtu.ytposedetect.data.YTActRefData;
import com.tencent.youtu.ytposedetect.data.YTActRefImage;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ReflectLivenessState extends YtFSMBaseState {
    private static final String TAG = "ReflectLivenessState";
    private YTActRefData actRefData;
    private String appId;
    private String colorData;
    private YTFaceTrack.FaceStatus[] faceStatus;
    private YTFaceTrackParam mOriginParam;
    private String randomColorData;
    int reflectImagesShortenStrategy;
    private LiveStyleRequester.SeleceData seleceData;
    private String legitimateReflectVersion = "3.6.9.1";
    private SilentLivenessState.FacePreviewingAdvise poseState = SilentLivenessState.FacePreviewingAdvise.ADVISE_NAN;
    private ReflectProcessType currentProcessType = ReflectProcessType.RPT_TIPWAIT;
    private int continuousDetectCount = 0;
    private YtSDKKitCommon.StateNameHelper.StateClassName nextStateName = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
    private boolean isLoadResourceOnline = false;
    private boolean needCheckFaces = true;
    private int simiThreshold = 70;
    private int securityLevel = 2;
    private boolean needLocalConfig = false;
    private int stableFrameCount = 5;
    private int backendProtoType = 0;
    private boolean needCheckPose = false;
    private String extraConfig = "";
    private int changePointNum = 2;
    private boolean needRandom = false;
    private boolean needManualTrigger = false;
    private String controlConfig = "";
    private int actReflectUXMode = 0;
    private TimeoutCounter tipsTimer = new TimeoutCounter("reflect tips timeout counter");
    private boolean needCheckMultiFaces = false;

    /* renamed from: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState$12, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType;

        static {
            int[] iArr = new int[ReflectProcessType.values().length];
            $SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType = iArr;
            try {
                iArr[ReflectProcessType.RPT_TIPWAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType[ReflectProcessType.RPT_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType[ReflectProcessType.RPT_REFLECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType[ReflectProcessType.RPT_FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum ReflectProcessType {
        RPT_TIPWAIT,
        RPT_INIT,
        RPT_REFLECT,
        RPT_FINISH
    }

    private void clearData() {
        this.currentProcessType = ReflectProcessType.RPT_TIPWAIT;
        this.continuousDetectCount = 0;
        this.poseState = SilentLivenessState.FacePreviewingAdvise.ADVISE_NAN;
        this.needCheckFaces = true;
        YTAGReflectLiveCheckInterface.cancel();
        this.nextStateName = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
    }

    private ActionReflectReq getActionReflectLiveReq(FullPack fullPack, YTActReflectData yTActReflectData, String str) {
        ActionReflectReq actionReflectReq = new ActionReflectReq();
        actionReflectReq.app_id = YTAGReflectLiveCheckInterface.mAppId;
        actionReflectReq.color_data = str;
        actionReflectReq.platform = 2;
        actionReflectReq.select_data = yTActReflectData.select_data;
        if (fullPack != null) {
            actionReflectReq.reflect_data = translation(fullPack.AGin);
        }
        actionReflectReq.live_image = new YTImageInfo(yTActReflectData.best);
        actionReflectReq.eye_image = new YTImageInfo(yTActReflectData.eye);
        actionReflectReq.mouth_image = new YTImageInfo(yTActReflectData.mouth);
        actionReflectReq.compare_image = null;
        actionReflectReq.mode = 0;
        actionReflectReq.session_id = null;
        return actionReflectReq;
    }

    private ReflectLiveReq getReflectLiveReq(FullPack fullPack, String str) {
        ReflectLiveReq reflectLiveReq = new ReflectLiveReq();
        reflectLiveReq.color_data = str;
        reflectLiveReq.platform = 2;
        if (fullPack != null) {
            reflectLiveReq.reflect_data = translation(fullPack.AGin);
            reflectLiveReq.live_image = null;
        }
        reflectLiveReq.compare_image = null;
        reflectLiveReq.session_id = null;
        reflectLiveReq.app_id = YTAGReflectLiveCheckInterface.mAppId;
        return reflectLiveReq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFailure(int i16, String str, String str2) {
        String str3 = TAG;
        YtLogger.e(str3, "failed :" + ("message:" + str + "\ntips:" + str2 + "\ncode:" + i16));
        String strConvertAdvise = SilentLivenessState.convertAdvise(this.poseState);
        String strMakeMessageJson = CommonUtils.makeMessageJson(4194304, strConvertAdvise, str);
        YtSDKStats.getInstance().reportError(i16, strConvertAdvise);
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
        map.put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
        map.put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
        map.put(StateEvent.Name.ERROR_CODE, 4194304);
        map.put(StateEvent.Name.ERROR_REASON_CODE, Integer.valueOf(i16));
        map.put(StateEvent.Name.MESSAGE, strMakeMessageJson);
        YtFSM.getInstance().sendFSMEvent(map);
        this.currentProcessType = ReflectProcessType.RPT_FINISH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccess(FullPack fullPack) {
        if (this.currentProcessType == ReflectProcessType.RPT_TIPWAIT) {
            return;
        }
        if (YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE) {
            try {
                YTActRefImage yTActRefImage = this.actRefData.best;
                YTActReflectImage yTActReflectImage = new YTActReflectImage(yTActRefImage.image, yTActRefImage.xys, yTActRefImage.checksum);
                YTActRefImage yTActRefImage2 = this.actRefData.eye;
                YTActReflectImage yTActReflectImage2 = new YTActReflectImage(yTActRefImage2.image, yTActRefImage2.xys, yTActRefImage2.checksum);
                YTActRefImage yTActRefImage3 = this.actRefData.mouth;
                ActionReflectReq actionReflectLiveReq = getActionReflectLiveReq(fullPack, new YTActReflectData(yTActReflectImage, yTActReflectImage2, new YTActReflectImage(yTActRefImage3.image, yTActRefImage3.xys, yTActRefImage3.checksum), this.seleceData), this.colorData);
                actionReflectLiveReq.app_id = this.appId;
                Bitmap bitmapImageScale = YtFSM.getInstance().getContext().imageToCompare;
                if (bitmapImageScale != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int width = bitmapImageScale.getWidth();
                    int height = bitmapImageScale.getHeight();
                    int i16 = width > height ? width : height;
                    if (i16 > 640) {
                        bitmapImageScale = imageScale(bitmapImageScale, (width * 640) / i16, (height * 640) / i16);
                        YtLogger.i(TAG, "resize image. from w:" + width + " h:" + height + " to w:" + bitmapImageScale.getWidth() + " h:" + bitmapImageScale.getHeight());
                    }
                    bitmapImageScale.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
                    actionReflectLiveReq.compare_image = new YTImageInfo(new YTActReflectImage(byteArrayOutputStream.toByteArray(), null, null));
                }
                actionReflectLiveReq.color_data = this.colorData;
                this.stateData.put("reflect_request_object", actionReflectLiveReq);
            } catch (Exception e16) {
                YtLogger.e(TAG, "handle success failed: " + e16.getLocalizedMessage());
            }
        } else {
            ReflectLiveReq reflectLiveReq = getReflectLiveReq(fullPack, this.colorData);
            Bitmap bitmapImageScale2 = YtFSM.getInstance().getContext().imageToCompare;
            if (bitmapImageScale2 != null) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                int width2 = bitmapImageScale2.getWidth();
                int height2 = bitmapImageScale2.getHeight();
                int i17 = width2 > height2 ? width2 : height2;
                if (i17 > 640) {
                    bitmapImageScale2 = imageScale(bitmapImageScale2, (width2 * 640) / i17, (height2 * 640) / i17);
                    YtLogger.i(TAG, "resize image. from w:" + width2 + " h:" + height2 + " to w:" + bitmapImageScale2.getWidth() + " h:" + bitmapImageScale2.getHeight());
                }
                bitmapImageScale2.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream2);
                reflectLiveReq.compare_image = new String(Base64.encode(byteArrayOutputStream2.toByteArray(), 2));
            }
            YtLogger.i(TAG, "on Request...");
            reflectLiveReq.color_data = this.colorData;
            reflectLiveReq.select_data = this.seleceData;
            this.stateData.put("reflect_request_object", reflectLiveReq);
        }
        this.nextStateName = YtSDKKitCommon.StateNameHelper.StateClassName.REFLECTION_END_CAMERA_RISK_STATE;
    }

    private static Bitmap imageScale(Bitmap bitmap, int i16, int i17) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i16 / width, i17 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private void setupRequset() {
    }

    private void startReflect() {
        YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.10
            {
                put(StateEvent.Name.UI_TIPS, StringCode.FL_POSE_KEEP);
            }
        });
        YTFaceTrackParam yTFaceTrackParam = this.mOriginParam;
        String str = TAG;
        YtLogger.i(str, "param: " + yTFaceTrackParam);
        yTFaceTrackParam.detect_interval = -1;
        YTFaceTrack.getInstance().SetFaceTrackParam(yTFaceTrackParam);
        this.currentProcessType = ReflectProcessType.RPT_REFLECT;
        setupRequset();
        YTAGReflectSettings aGSettings = YTAGReflectLiveCheckInterface.getAGSettings();
        aGSettings.safetylevel = this.securityLevel;
        aGSettings.isEncodeReflectData = false;
        aGSettings.isActionReflect = YtFSM.getInstance().getWorkMode() == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE;
        YTAGReflectLiveCheckInterface.setAGSettings(aGSettings);
        YtLogger.i(str, "Settings: safetyLevel " + aGSettings.safetylevel);
        YtLogger.i(str, "Settings: isEncodeReflectData " + aGSettings.isEncodeReflectData);
        YtLogger.i(str, "Settings: isActionReflect " + aGSettings.isActionReflect);
        YtSDKKitFramework.YtSDKPlatformContext context = YtFSM.getInstance().getContext();
        YTAGReflectLiveCheckInterface.start(context.currentAppContext, context.currentCamera, context.currentCameraId, this.colorData, new YTAGReflectLiveCheckInterface.LightLiveCheckResult() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.11
            @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.LightLiveCheckResult
            public void onFailed(int i16, String str2, String str3) {
                ReflectLivenessState.this.handleFailure(i16, str2, str3);
            }

            @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.LightLiveCheckResult
            public void onSuccess(FullPack fullPack) {
                YtLogger.i(ReflectLivenessState.TAG, "on start succeed!!!!!");
                ReflectLivenessState.this.handleSuccess(fullPack);
            }
        });
    }

    private ReflectColorData translation(DataPack dataPack) {
        YtLogger.d(TAG, "translation reflectImagesShortenStrategy\uff1a" + this.reflectImagesShortenStrategy);
        int i16 = 0;
        if (this.reflectImagesShortenStrategy == 1) {
            int i17 = 0;
            while (true) {
                RawImgData[] rawImgDataArr = dataPack.videoData;
                if (i17 >= rawImgDataArr.length) {
                    break;
                }
                if (i17 > 2 && i17 < rawImgDataArr.length - 2 && i17 % 2 != 0) {
                    rawImgDataArr[i17].frameBuffer = new byte[0];
                }
                i17++;
            }
        }
        ReflectColorData reflectColorData = new ReflectColorData();
        ArrayList<ColorImgData> arrayList = new ArrayList<>();
        int i18 = 0;
        while (true) {
            RawImgData[] rawImgDataArr2 = dataPack.videoData;
            if (i18 >= rawImgDataArr2.length) {
                break;
            }
            arrayList.add(translation(rawImgDataArr2[i18]));
            i18++;
        }
        reflectColorData.setImages_data(arrayList);
        reflectColorData.setBegin_time(dataPack.beginTime);
        reflectColorData.setChangepoint_time(dataPack.changePointTime);
        reflectColorData.changepoint_time_list = new ArrayList<>();
        while (true) {
            long[] jArr = dataPack.changePointTimeList;
            if (i16 >= jArr.length) {
                break;
            }
            reflectColorData.changepoint_time_list.add(Long.valueOf(jArr[i16]));
            i16++;
        }
        reflectColorData.setOffset_sys(dataPack.offsetSys);
        reflectColorData.setFrame_num(dataPack.frameNum);
        reflectColorData.setLandmark_num(dataPack.landMarkNum);
        reflectColorData.setWidth(dataPack.width);
        reflectColorData.setHeight(dataPack.height);
        reflectColorData.version = YTAGReflectLiveCheckInterface.VERSION;
        try {
            reflectColorData.setLog(new String(dataPack.log, rv.f32703b));
        } catch (UnsupportedEncodingException unused) {
        }
        reflectColorData.setConfig_begin(dataPack.config_begin);
        return reflectColorData;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        YTFaceTrack.FaceStatus[] faceStatusArr;
        super.enter();
        YtFSMBaseState stateByName = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE));
        try {
            this.poseState = (SilentLivenessState.FacePreviewingAdvise) stateByName.getStateDataBy("pose_state");
            this.continuousDetectCount = ((Integer) stateByName.getStateDataBy("continuous_detect_count")).intValue();
            this.faceStatus = (YTFaceTrack.FaceStatus[]) stateByName.getStateDataBy("face_status");
            YtFSMBaseState stateByName2 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE));
            if (stateByName2 != null) {
                this.seleceData = (LiveStyleRequester.SeleceData) stateByName2.getStateDataBy("select_data");
                if (!this.needLocalConfig) {
                    this.colorData = (String) stateByName2.getStateDataBy("color_data");
                } else if (this.needRandom) {
                    this.colorData = this.randomColorData;
                }
                String str = (String) stateByName2.getStateDataBy("control_config");
                if (str != null) {
                    this.controlConfig = str;
                }
            }
            if (!this.controlConfig.isEmpty()) {
                String[] strArrSplit = this.controlConfig.split("&");
                if (strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1 && strArrSplit2[0].equals("actref_ux_mode")) {
                            this.actReflectUXMode = Integer.parseInt(strArrSplit2[1]);
                        }
                        if (strArrSplit2.length > 1 && strArrSplit2[0].equals("reflect_images_shorten_strategy")) {
                            this.reflectImagesShortenStrategy = Integer.parseInt(strArrSplit2[1]);
                        }
                    }
                }
            }
            YtFSMBaseState stateByName3 = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.ACTION_STATE));
            if (stateByName3 != null) {
                this.actRefData = (YTActRefData) stateByName3.getStateDataBy("act_reflect_data");
            }
            if (this.continuousDetectCount > this.stableFrameCount && this.poseState == SilentLivenessState.FacePreviewingAdvise.ADVISE_PASS && (faceStatusArr = this.faceStatus) != null && faceStatusArr.length > 0) {
                YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.8
                    {
                        put(StateEvent.Name.UI_TIPS, StringCode.FL_POSE_KEEP);
                    }
                });
            }
            if (this.actReflectUXMode == 2) {
                this.currentProcessType = ReflectProcessType.RPT_FINISH;
                handleSuccess(null);
            }
        } catch (Exception e16) {
            YtLogger.e(TAG, "reflection enter failed " + e16.getLocalizedMessage());
            CommonUtils.reportException("reflection enter failed ", e16);
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
        YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE)).handleStateAction("reset_timeout", null);
        this.tipsTimer.reset();
        YtFSM.getInstance().cleanUpQueue();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        super.handleEvent(ytFrameworkFireEventType, obj);
        if (this.needManualTrigger && ytFrameworkFireEventType == YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS) {
            clearData();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject) {
        super.loadStateWith(str, jSONObject);
        try {
            if (jSONObject.has("resource_online")) {
                this.isLoadResourceOnline = jSONObject.getBoolean("resource_online");
            }
            if (jSONObject.has("similarity_threshold")) {
                this.simiThreshold = jSONObject.getInt("similarity_threshold");
            } else {
                this.simiThreshold = 70;
            }
            if (jSONObject.has("reflect_security_level")) {
                this.securityLevel = jSONObject.getInt("reflect_security_level");
            }
            if (jSONObject.has("local_config_flag")) {
                this.needLocalConfig = jSONObject.getBoolean("local_config_flag");
            }
            if (jSONObject.has("color_data")) {
                this.colorData = jSONObject.getString("color_data");
            }
            if (jSONObject.has("stable_frame_num")) {
                this.stableFrameCount = jSONObject.getInt("stable_frame_num");
            }
            if (jSONObject.has("backend_proto_type")) {
                this.backendProtoType = jSONObject.getInt("backend_proto_type");
            }
            if (jSONObject.has("force_pose_check")) {
                this.needCheckPose = jSONObject.getBoolean("force_pose_check");
            }
            if (jSONObject.has("manual_trigger")) {
                this.needManualTrigger = jSONObject.getBoolean("manual_trigger");
            }
            if (jSONObject.has("reflect_tips_countdown_ms")) {
                this.tipsTimer.init(Math.max(0, Math.min(10000, jSONObject.getInt("reflect_tips_countdown_ms"))), false);
            }
            if (jSONObject.has("control_config")) {
                this.controlConfig = jSONObject.getString("control_config");
            }
        } catch (JSONException e16) {
            YtLogger.e(TAG, "Failed to parse json:" + e16.getLocalizedMessage());
        }
        String str2 = TAG;
        YtLogger.i(str2, "Reflection version:3.6.9.2");
        String[] strArrSplit = YTAGReflectLiveCheckInterface.VERSION.split("\\.");
        String str3 = this.legitimateReflectVersion;
        YtLogger.i(str2, "Wanted Reflection Version: " + str3);
        String[] strArrSplit2 = str3.split("\\.");
        if (Integer.parseInt(strArrSplit[0]) != Integer.parseInt(strArrSplit2[0])) {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.1
                {
                    put(StateEvent.Name.WARNING_TIPS, "\u53cd\u5149\u5e93\u7248\u672c\u5f02\u5e38\uff01\u76ee\u6807\u7248\u672c\uff1a" + ReflectLivenessState.this.legitimateReflectVersion + " \u5f53\u524d\u7248\u672c\uff1a3.6.9.2");
                }
            });
        } else if (Integer.parseInt(strArrSplit[1]) != Integer.parseInt(strArrSplit2[1])) {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.2
                {
                    put(StateEvent.Name.WARNING_TIPS, "\u53cd\u5149\u5e93\u7248\u672c\u5f02\u5e38\uff01\u76ee\u6807\u7248\u672c\uff1a" + ReflectLivenessState.this.legitimateReflectVersion + " \u5f53\u524d\u7248\u672c\uff1a3.6.9.2");
                }
            });
        } else if (Integer.parseInt(strArrSplit[2]) < Integer.parseInt(strArrSplit2[2])) {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.3
                {
                    put(StateEvent.Name.WARNING_TIPS, "\u53cd\u5149\u5e93\u7248\u672c\u8fc7\u4f4e\uff01\u76ee\u6807\u7248\u672c\uff1a" + ReflectLivenessState.this.legitimateReflectVersion + " \u5f53\u524d\u7248\u672c\uff1a3.6.9.2");
                }
            });
        }
        try {
            this.appId = jSONObject.getString(ConstantsKinda.INTENT_LITEAPP_APPID);
            if (jSONObject.has("extra_config")) {
                this.extraConfig = jSONObject.getString("extra_config");
            }
            if (jSONObject.has("change_point_num")) {
                this.changePointNum = jSONObject.getInt("change_point_num");
            }
            if (jSONObject.has("need_random_flag")) {
                this.needRandom = jSONObject.getBoolean("need_random_flag");
            }
            this.needCheckMultiFaces = jSONObject.optBoolean("need_check_multiface", false);
        } catch (JSONException e17) {
            YtLogger.e(TAG, "Failed to parse json:" + e17.getLocalizedMessage());
        }
        int iInitModel = YTAGReflectLiveCheckInterface.initModel(this.appId, YtSDKKitFramework.getInstance().version().split("-")[0]);
        if (iInitModel != 0) {
            YtLogger.e(TAG, "failed to init reflect sdk " + iInitModel);
            YtSDKStats.getInstance().reportError(iInitModel, "failed to init reflect sdk");
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>(iInitModel) { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.4
                final /* synthetic */ int val$initR;

                {
                    this.val$initR = iInitModel;
                    put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                    put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_REFLECT_INIT_FAILED));
                    put(StateEvent.Name.MESSAGE, CommonUtils.makeMessageJson(ErrorCode.YT_SDK_REFLECT_INIT_FAILED, StringCode.MSG_PARAM_ERROR, "Init YTReflect SDK failed with " + iInitModel));
                }
            });
        }
        this.mOriginParam = YTFaceTrack.getInstance().GetFaceTrackParam();
        YtLogger.i(TAG, "mOriginParam: " + this.mOriginParam);
        if (this.needRandom) {
            this.randomColorData = YTAGReflectLiveCheckJNIInterface.FRGenConfigData(this.changePointNum, this.extraConfig);
        }
        YTAGReflectLiveCheckInterface.setReflectNotice(new YTReflectNotice() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.5
            @Override // com.tencent.youtu.ytagreflectlivecheck.notice.YTReflectNotice
            public void onDelayCalc() {
                ReflectLivenessState.this.needCheckFaces = false;
            }
        });
        if (YtFSM.getInstance().getContext().reflectListener != null) {
            YTAGReflectLiveCheckInterface.setReflectListener(new YTAGReflectLiveCheckInterface.IYTReflectListener() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.6
                @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
                public float onGetAppBrightness() {
                    try {
                        return YtFSM.getInstance().getContext().reflectListener.onGetAppBrightness();
                    } catch (Exception e18) {
                        YtLogger.e(ReflectLivenessState.TAG, e18.getLocalizedMessage());
                        return -1.0f;
                    }
                }

                @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
                public void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f16) {
                    try {
                        if (!((YtFSMBaseState) ReflectLivenessState.this).stateData.containsKey("refcontrol_begin")) {
                            ((YtFSMBaseState) ReflectLivenessState.this).stateData.put("refcontrol_begin", String.valueOf(System.currentTimeMillis() * 1000));
                        }
                        YtFSM.getInstance().getContext().reflectListener.onReflectEvent(colorMatrixColorFilter, f16);
                    } catch (Exception e18) {
                        YtLogger.e(ReflectLivenessState.TAG, e18.getLocalizedMessage());
                    }
                }

                @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.IYTReflectListener
                public void onReflectStart(long j16) {
                    try {
                        YtFSM.getInstance().getContext().reflectListener.onReflectStart(j16);
                    } catch (Exception e18) {
                        YtLogger.e(ReflectLivenessState.TAG, e18.getLocalizedMessage());
                    }
                }
            });
        } else {
            YTAGReflectLiveCheckInterface.setReflectListener(null);
        }
        YTAGReflectLiveCheckJNIInterface.configNativeLog(true);
        YTAGReflectLiveCheckJNIInterface.updateParam("log_level", "3");
        YTAGReflectLiveCheckJNIInterface.setLoggerListener(new YTAGReflectLiveCheckJNIInterface.IYtLoggerListener() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.7
            @Override // com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface.IYtLoggerListener
            public void log(String str4, String str5) {
                YtLogger.i(str4, str5);
            }
        });
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        super.moveToNextState();
        if (this.nextStateName == YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE) {
            YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(this.nextStateName));
        } else {
            YTFaceTrack.getInstance().SetFaceTrackParam(this.mOriginParam);
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(this.nextStateName));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        clearData();
        super.reset();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void unload() {
        super.unload();
        YTAGReflectLiveCheckInterface.cancel();
        YTAGReflectLiveCheckInterface.releaseModel();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void update(byte[] bArr, int i16, int i17, int i18, long j16) {
        SilentLivenessState.FacePreviewingAdvise facePreviewingAdvise;
        YTFaceTrack.FaceStatus[] faceStatusArr;
        SilentLivenessState.FacePreviewingAdvise facePreviewingAdvise2;
        super.update(bArr, i16, i17, i18, j16);
        int i19 = AnonymousClass12.$SwitchMap$com$tencent$youtu$sdkkitframework$liveness$ReflectLivenessState$ReflectProcessType[this.currentProcessType.ordinal()];
        if (i19 != 1) {
            if (i19 == 2) {
                if (this.continuousDetectCount > this.stableFrameCount && (((facePreviewingAdvise = this.poseState) == SilentLivenessState.FacePreviewingAdvise.ADVISE_PASS || facePreviewingAdvise == SilentLivenessState.FacePreviewingAdvise.ADVISE_INBUFFER_PASS) && (faceStatusArr = this.faceStatus) != null && faceStatusArr.length > 0)) {
                    startReflect();
                }
                this.nextStateName = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
            } else if (i19 == 3) {
                String str = TAG;
                StringBuilder sb6 = new StringBuilder("reflect continuous_detect_count ");
                sb6.append(this.continuousDetectCount);
                sb6.append("pass flag ");
                SilentLivenessState.FacePreviewingAdvise facePreviewingAdvise3 = this.poseState;
                SilentLivenessState.FacePreviewingAdvise facePreviewingAdvise4 = SilentLivenessState.FacePreviewingAdvise.ADVISE_PASS;
                sb6.append(facePreviewingAdvise3 != facePreviewingAdvise4);
                YtLogger.i(str, sb6.toString());
                YtLogger.i(str, "reflect pose state " + this.poseState);
                if (this.needCheckFaces && ((this.needCheckPose && (facePreviewingAdvise2 = this.poseState) != facePreviewingAdvise4 && facePreviewingAdvise2 != SilentLivenessState.FacePreviewingAdvise.ADVISE_INBUFFER_PASS) || ((this.needCheckMultiFaces && this.poseState == SilentLivenessState.FacePreviewingAdvise.ADVISE_NO_FACE) || this.poseState == SilentLivenessState.FacePreviewingAdvise.ADVISE_NO_FACE))) {
                    YtLogger.i(str, "reflect cancel:" + this.continuousDetectCount);
                    YTAGReflectLiveCheckInterface.cancel();
                    handleFailure(-1, "\u68c0\u6d4b\u5f02\u5e38", "\u8bf7\u4fdd\u6301\u59ff\u6001");
                }
                if (this.faceStatus != null) {
                    int i26 = YtFSM.getInstance().getContext().currentRotateState;
                    YTFaceTrack.FaceStatus faceStatus = this.faceStatus[0];
                    YTAGReflectLiveCheckInterface.pushImageData(bArr, i16, i17, j16, i26, faceStatus.xys, faceStatus.pitch, faceStatus.yaw, faceStatus.roll);
                }
            }
        } else if (!this.tipsTimer.isRunning() || this.tipsTimer.checkTimeout()) {
            this.tipsTimer.cancel();
            this.currentProcessType = ReflectProcessType.RPT_INIT;
        } else if (this.continuousDetectCount <= 1) {
            this.tipsTimer.reset();
        } else {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState.9
                {
                    put(StateEvent.Name.UI_TIPS, StringCode.FL_REFLECT_PREPARE);
                }
            });
        }
        moveToNextState();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void updateSDKSetting(JSONObject jSONObject) {
        try {
            this.needCheckPose = jSONObject.optBoolean("force_pose_check", this.needCheckPose);
            this.needCheckMultiFaces = jSONObject.optBoolean("need_check_multiface", this.needCheckMultiFaces);
        } catch (Exception e16) {
            YtLogger.e(TAG, e16.getLocalizedMessage());
        }
    }

    private ColorImgData translation(RawImgData rawImgData) {
        ColorImgData colorImgData = new ColorImgData();
        colorImgData.setImage(new String(Base64.encode(rawImgData.frameBuffer, 2)));
        colorImgData.checksum = rawImgData.checksum;
        colorImgData.setCapture_time(rawImgData.captureTime);
        colorImgData.setX(rawImgData.f204646x);
        colorImgData.setY(rawImgData.f204647y);
        return colorImgData;
    }
}
