package wc5;

import android.content.Context;
import com.tencent.qbar.QbarNative$QbarAiModelParam;
import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f390539a = "";

    /* renamed from: b, reason: collision with root package name */
    public static String f390540b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f390541c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f390542d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f390543e = null;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f390544f = false;

    /* renamed from: g, reason: collision with root package name */
    public static String f390545g = null;

    /* renamed from: h, reason: collision with root package name */
    public static String f390546h = null;

    /* renamed from: i, reason: collision with root package name */
    public static volatile boolean f390547i = false;

    /* renamed from: j, reason: collision with root package name */
    public static String f390548j = null;

    /* renamed from: k, reason: collision with root package name */
    public static String f390549k = null;

    /* renamed from: l, reason: collision with root package name */
    public static volatile int f390550l = 1;

    /* renamed from: m, reason: collision with root package name */
    public static volatile boolean f390551m = true;

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f390552n = true;

    /* renamed from: o, reason: collision with root package name */
    public static volatile boolean f390553o = true;

    /* renamed from: p, reason: collision with root package name */
    public static volatile boolean f390554p;

    public static QbarNative$QbarAiModelParam a(Context context) {
        try {
            QbarNative$QbarAiModelParam qbarNative$QbarAiModelParam = new QbarNative$QbarAiModelParam();
            if (f390550l == 1) {
                qbarNative$QbarAiModelParam.detect_model_param_path_ = "";
                qbarNative$QbarAiModelParam.superresolution_model_param_path_ = "";
                qbarNative$QbarAiModelParam.detect_model_bin_path_ = f390541c;
                qbarNative$QbarAiModelParam.detectModelVersion = f390540b;
                qbarNative$QbarAiModelParam.superresolution_model_bin_path_ = f390543e;
                qbarNative$QbarAiModelParam.superResolutionModelVersion = f390542d;
                qbarNative$QbarAiModelParam.enable_seg = f390544f;
                if (f390544f) {
                    qbarNative$QbarAiModelParam.qbar_segmentation_model_path_ = f390546h;
                } else {
                    qbarNative$QbarAiModelParam.qbar_segmentation_model_path_ = "";
                }
                qbarNative$QbarAiModelParam.det_model_use_fp16 = f390554p;
                qbarNative$QbarAiModelParam.enable_reverse_cls = f390547i;
                if (f390547i) {
                    qbarNative$QbarAiModelParam.qbar_reverse_cls_model_path_ = f390549k;
                } else {
                    qbarNative$QbarAiModelParam.qbar_reverse_cls_model_path_ = "";
                }
            } else {
                qbarNative$QbarAiModelParam.detect_model_bin_path_ = "";
                qbarNative$QbarAiModelParam.detect_model_param_path_ = "";
                qbarNative$QbarAiModelParam.superresolution_model_bin_path_ = "";
                qbarNative$QbarAiModelParam.superresolution_model_param_path_ = "";
                qbarNative$QbarAiModelParam.detectModelVersion = "";
                qbarNative$QbarAiModelParam.superResolutionModelVersion = "";
            }
            Log.i("ScanUtil", "getAiModelParam detectModelBinPath: %s, detectModelParamPath: %s, srModelBinPath: %S, srModelParamPath: %s, currentDetectModelVersion: %s, currentSRModelVersion: %s,enableSeg: %s, segmentationModelPath: %s, segmentationModelVersion: %s, detectModeUseFp16: %s, enableReverseCls: %s, reverseClsModelPath: %s, reverseClsModelVersion: %s", qbarNative$QbarAiModelParam.detect_model_bin_path_, qbarNative$QbarAiModelParam.detect_model_param_path_, qbarNative$QbarAiModelParam.superresolution_model_bin_path_, qbarNative$QbarAiModelParam.superresolution_model_param_path_, qbarNative$QbarAiModelParam.detectModelVersion, qbarNative$QbarAiModelParam.superResolutionModelVersion, Boolean.valueOf(qbarNative$QbarAiModelParam.enable_seg), qbarNative$QbarAiModelParam.qbar_segmentation_model_path_, f390545g, Boolean.valueOf(f390554p), Boolean.valueOf(qbarNative$QbarAiModelParam.enable_reverse_cls), qbarNative$QbarAiModelParam.qbar_reverse_cls_model_path_, f390548j);
            return qbarNative$QbarAiModelParam;
        } catch (Exception e16) {
            Log.e("ScanUtil", "copy qbar ai model file error! " + e16.getMessage());
            return null;
        }
    }

    public static String b(Context context) {
        try {
            String str = f390539a;
            if (str == null || str.isEmpty()) {
                f390539a = context.getFilesDir().getAbsolutePath() + "/qbar/";
            }
            Log.i("ScanUtil", "getQBarAIDataDir :" + f390539a);
            return f390539a;
        } catch (Exception e16) {
            Log.e("ScanUtil", "getQBarAIDataDir " + e16);
            return "";
        }
    }
}
