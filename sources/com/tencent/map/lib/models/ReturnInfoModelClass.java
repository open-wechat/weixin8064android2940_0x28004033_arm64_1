package com.tencent.map.lib.models;

import com.tencent.map.lib.models.CommonParamsModelClass;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.List;
import oa.b;

/* loaded from: classes11.dex */
public class ReturnInfoModelClass {

    public static class BaseBooleanReturnInfo extends ReturnStatus {
        public boolean value;

        public BaseBooleanReturnInfo(boolean z16) {
            this.status = b.SUCCESS;
            this.value = z16;
        }
    }

    public static class BaseFloatReturnInfo extends ReturnStatus {
        public float value;

        public BaseFloatReturnInfo(float f16) {
            this.status = b.SUCCESS;
            this.value = f16;
        }
    }

    public static class BaseIntReturnInfo extends ReturnStatus {
        public int value;

        public BaseIntReturnInfo(int i16) {
            this.status = b.SUCCESS;
            this.value = i16;
        }
    }

    public static class BaseStringReturnInfo extends ReturnStatus {
        public String value;

        public BaseStringReturnInfo(String str) {
            this.status = b.SUCCESS;
            this.value = str;
        }
    }

    public static class ErrorReturnInfo extends ReturnStatus {
        public int errorCode;
        public String errorMsg;

        public enum ErrorMsg {
            success(0, LiteAppCenter.FRAMEWORK_TYPE_NONE),
            jsonparse(1, "json parse error"),
            unsupported(2, "unsupported function"),
            internal(3, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR),
            invalidparam(4, "invalid param error");

            private int errorCode;
            private String errorMsg;

            ErrorMsg(int i16, String str) {
                this.errorCode = i16;
                this.errorMsg = str;
            }

            public final ErrorMsg bindErrorMsg(String str) {
                this.errorMsg += APLogFileUtil.SEPARATOR_LOG + str;
                return this;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            public final String getErrorMsg() {
                return this.errorMsg;
            }
        }

        public ErrorReturnInfo(ErrorMsg errorMsg) {
            this.status = StateEvent.ProcessResult.FAILED;
            this.errorCode = errorMsg.getErrorCode();
            this.errorMsg = errorMsg.getErrorMsg();
        }
    }

    public static class MaterialVariantsReturnInfo extends ReturnStatus {
        public CommonParamsModelClass.MaterialVariantsInfoParams value;

        public MaterialVariantsReturnInfo(List<CommonParamsModelClass.MaterialVariantInfo> list) {
            CommonParamsModelClass.MaterialVariantsInfoParams materialVariantsInfoParams = new CommonParamsModelClass.MaterialVariantsInfoParams();
            this.value = materialVariantsInfoParams;
            materialVariantsInfoParams.materialVariantInfoList = list;
        }
    }

    public static class PositionReturnInfo extends ReturnStatus {
        public CommonParamsModelClass.PositionParams value;

        public PositionReturnInfo(LatLng latLng) {
            CommonParamsModelClass.PositionParams positionParams = new CommonParamsModelClass.PositionParams();
            this.value = positionParams;
            positionParams.lat = latLng.latitude;
            positionParams.lng = latLng.longitude;
            positionParams.altitude = latLng.altitude;
        }
    }

    public static class ReturnStatus extends JsonComposer {
        public String status = b.SUCCESS;
    }

    public static class RotationReturnInfo extends ReturnStatus {
        public CommonParamsModelClass.RotationParams value;

        public RotationReturnInfo(float f16, float f17, float f18) {
            CommonParamsModelClass.RotationParams rotationParams = new CommonParamsModelClass.RotationParams();
            this.value = rotationParams;
            rotationParams.rotationX = f16;
            rotationParams.rotationY = f17;
            rotationParams.rotationZ = f18;
        }
    }

    public static class SkeletonAnimationReturnInfo extends ReturnStatus {
        public CommonParamsModelClass.SkeletonAnimationParams value;

        public SkeletonAnimationReturnInfo(List<CommonParamsModelClass.AnimationInfo> list) {
            CommonParamsModelClass.SkeletonAnimationParams skeletonAnimationParams = new CommonParamsModelClass.SkeletonAnimationParams();
            this.value = skeletonAnimationParams;
            skeletonAnimationParams.animationInfoList = list == null ? new ArrayList<>() : list;
        }
    }
}
