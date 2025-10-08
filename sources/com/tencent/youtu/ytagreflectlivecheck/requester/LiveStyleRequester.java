package com.tencent.youtu.ytagreflectlivecheck.requester;

import android.os.Build;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface;

/* loaded from: classes13.dex */
public interface LiveStyleRequester {

    public static class LiveStyleAndroidData {
        public float lux = 0.0f;
        public String build_brand = Build.BRAND;
        public String build_model = Build.MODEL;
        public String build_hardware = Build.HARDWARE;
        public String build_display = Build.DISPLAY;
        public String build_product = Build.PRODUCT;
        public String build_device = Build.DEVICE;
        public String android_apilevel = "" + Build.VERSION.SDK_INT;
        public String android_version = Build.VERSION.RELEASE;
    }

    public static class SeleceData {
        public LiveStyleAndroidData android_data;
        public int platform = 2;
        public int protocal = 1;
        public String version = YTAGReflectLiveCheckInterface.VERSION;
        public String reflect_param = " version 2 ";
        public int change_point_num = 2;

        public SeleceData(float f16) {
            LiveStyleAndroidData liveStyleAndroidData = new LiveStyleAndroidData();
            this.android_data = liveStyleAndroidData;
            liveStyleAndroidData.lux = f16;
        }
    }

    public static class YTLiveStyleReq {
        public String app_id;
        public SeleceData select_data;

        public YTLiveStyleReq(float f16, String str) {
            this.select_data = new SeleceData(f16);
            this.app_id = str;
        }
    }
}
