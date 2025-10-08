package com.tencent.youtu.sdkkitframework.framework;

import com.tencent.youtu.sdkkitframework.common.YtLogger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class YtSDKKitCommon {

    public static class ProcessHelper {
        public static float calcEyeScore(float[] fArr) {
            float f16 = fArr[32] - fArr[40];
            float f17 = fArr[33] - fArr[41];
            float fSqrt = (float) Math.sqrt((f16 * f16) + (f17 * f17));
            float f18 = fArr[44];
            float f19 = fArr[40];
            float f26 = fArr[45];
            float f27 = fArr[41];
            float fAbs = (Math.abs(crossProduct(f16, f17, f18 - f19, f26 - f27)) + Math.abs(crossProduct(f16, f17, fArr[36] - f19, fArr[37] - f27))) / (fSqrt * fSqrt);
            float f28 = fArr[56] - fArr[48];
            float f29 = fArr[57] - fArr[49];
            float fSqrt2 = (float) Math.sqrt((f28 * f28) + (f29 * f29));
            float f36 = fArr[60];
            float f37 = fArr[56];
            float f38 = fArr[61];
            float f39 = fArr[57];
            return fAbs + ((Math.abs(crossProduct(f28, f29, f36 - f37, f38 - f39)) + Math.abs(crossProduct(f28, f29, fArr[52] - f37, fArr[53] - f39))) / (fSqrt2 * fSqrt2));
        }

        public static float calcMouthScore(float[] fArr) {
            return Math.abs(((fArr[129] + fArr[109]) / 2.0f) - ((fArr[119] + fArr[97]) / 2.0f)) / Math.abs(fArr[90] - fArr[102]);
        }

        public static float[] convert90PTo5P(float[] fArr) {
            YtLogger.i("ProcessHelper", "90 to 5 convert size:" + fArr.length);
            return new float[]{fArr[176], fArr[177], fArr[178], fArr[179], fArr[64], fArr[65], fArr[90], fArr[91], fArr[102], fArr[103]};
        }

        private static float crossProduct(float f16, float f17, float f18, float f19) {
            return (f16 * f19) - (f18 * f17);
        }

        public static float preCheckCloseEyeScore(float[] fArr) {
            float f16 = fArr[32] - fArr[40];
            float f17 = fArr[33] - fArr[41];
            float fSqrt = (float) Math.sqrt((f16 * f16) + (f17 * f17));
            float f18 = fArr[44];
            float f19 = fArr[40];
            float f26 = fArr[45];
            float f27 = fArr[41];
            float fAbs = (Math.abs(crossProduct(f16, f17, f18 - f19, f26 - f27)) + Math.abs(crossProduct(f16, f17, fArr[36] - f19, fArr[37] - f27))) / (fSqrt * fSqrt);
            float f28 = fArr[56] - fArr[48];
            float f29 = fArr[57] - fArr[49];
            float fSqrt2 = (float) Math.sqrt((f28 * f28) + (f29 * f29));
            float f36 = fArr[60];
            float f37 = fArr[56];
            float f38 = fArr[61];
            float f39 = fArr[57];
            float fAbs2 = (Math.abs(crossProduct(f28, f29, f36 - f37, f38 - f39)) + Math.abs(crossProduct(f28, f29, fArr[52] - f37, fArr[53] - f39))) / (fSqrt2 * fSqrt2);
            return fAbs > fAbs2 ? fAbs2 : fAbs;
        }
    }

    public static class StateNameHelper {
        private static HashMap<StateClassName, String> _stateNameMap = new HashMap<StateClassName, String>() { // from class: com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon.StateNameHelper.1
            {
                put(StateClassName.UNKNOWN_STATE, "com.tencent.youtu.sdkkitframework.liveness.Unknown");
                put(StateClassName.TIMEOUT_STATE, "com.tencent.youtu.sdkkitframework.framework.TimeoutState");
                put(StateClassName.IDLE_STATE, "com.tencent.youtu.sdkkitframework.framework.IdleState");
                put(StateClassName.SILENT_STATE, "com.tencent.youtu.sdkkitframework.liveness.SilentLivenessState");
                put(StateClassName.START_CAMERA_RISK_STATE, "com.tencent.youtu.sdkkitframework.liveness.StartCameraRiskState");
                put(StateClassName.ACTION_STATE, "com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState");
                put(StateClassName.REFLECTION_CAMERA_RISK_STATE, "com.tencent.youtu.sdkkitframework.liveness.ReflectionCameraRiskState");
                put(StateClassName.REFLECT_STATE, "com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState");
                put(StateClassName.REFLECTION_END_CAMERA_RISK_STATE, "com.tencent.youtu.sdkkitframework.liveness.ReflectionEndCameraRiskState");
                put(StateClassName.OCR_AUTO_DETECT_STATE, "com.tencent.youtu.sdkkitframework.ocr.OcrCardAutoDetectState");
                put(StateClassName.OCR_MANUAL_DETECT_STATE, "com.tencent.youtu.sdkkitframework.ocr.OcrCardManualDetectState");
                put(StateClassName.NET_FETCH_STATE, "com.tencent.youtu.sdkkitframework.liveness.NetFetchState");
                put(StateClassName.NET_LIVENESS_REQ_RESULT_STATE, "com.tencent.youtu.sdkkitframework.liveness.NetLivenessReqResultState");
                put(StateClassName.NET_OCR_REQ_RESULT_STATE, "com.tencent.youtu.sdkkitframework.ocr.NetOcrReqResultState");
                put(StateClassName.DETECTONLY_STATE, "com.tencent.youtu.sdkkitframework.liveness.DetectOnlyState");
                put(StateClassName.OCR_VIID_STATE, "com.tencent.youtu.sdkkitframework.ocr.OcrVideoIdentState");
            }
        };

        public enum StateClassName {
            UNKNOWN_STATE,
            TIMEOUT_STATE,
            IDLE_STATE,
            SILENT_STATE,
            ACTION_STATE,
            REFLECT_STATE,
            OCR_AUTO_DETECT_STATE,
            OCR_MANUAL_DETECT_STATE,
            NET_FETCH_STATE,
            NET_LIVENESS_REQ_RESULT_STATE,
            NET_OCR_REQ_RESULT_STATE,
            DETECTONLY_STATE,
            OCR_VIID_STATE,
            STATE_COUNT,
            START_CAMERA_RISK_STATE,
            REFLECTION_CAMERA_RISK_STATE,
            REFLECTION_END_CAMERA_RISK_STATE
        }

        public static String classNameOfState(StateClassName stateClassName) {
            return _stateNameMap.get(stateClassName);
        }

        public static StateClassName typeOfClassName(String str) {
            for (Map.Entry<StateClassName, String> entry : _stateNameMap.entrySet()) {
                if (entry.getValue().equals(str)) {
                    return entry.getKey();
                }
            }
            return StateClassName.UNKNOWN_STATE;
        }
    }
}
