package com.tencent.youtu.sdkkitframework.framework;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.widget.RelativeLayout;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.net.YtSDKKitNetHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class YtSDKKitFramework {
    private static final String TAG = "YtSDKKitFramework";
    private static YtSDKKitFramework instance = null;
    private static final String version = "1.0.8.111.1-wx";
    private IYtSDKKitFrameworkEventListener eventListener;
    private Rect previewRect = new Rect(0, 0, 480, 640);
    private Rect detectRect = new Rect(10, 60, 470, 580);
    private int networkRequestTimeoutMS = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YtSDKStats.getInstance().reset();
            YtFSM.getInstance().reset();
        }
    }

    public interface IYTBaseFunctionListener {
        String base64Encode(byte[] bArr, int i16);

        byte[] getVoiceData();
    }

    public interface IYTReflectListener {
        float onGetAppBrightness();

        void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f16);

        void onReflectStart(long j16);
    }

    public interface IYtSDKKitFrameworkEventListener {
        void onFrameworkEvent(HashMap<String, Object> map);

        void onNetworkRequestEvent(String str, String str2, HashMap<String, String> map, IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser);
    }

    /* loaded from: classes11.dex */
    public interface IYtSDKKitNetResponseParser {
        void onNetworkResponseEvent(HashMap<String, String> map, Exception exc);
    }

    public enum YtFrameworkFireEventType {
        YT_EVENT_TRIGGER_BEGIN_LIVENESS,
        YT_EVENT_TRIGGER_CANCEL_LIVENESS
    }

    public enum YtSDKKitFrameworkWorkMode {
        YT_FW_UNKNOWN(0),
        YT_FW_OCR_TYPE(1),
        YT_FW_SILENT_TYPE(2),
        YT_FW_ACTION_TYPE(3),
        YT_FW_REFLECT_TYPE(4),
        YT_FW_ACTREFLECT_TYPE(5),
        YT_FW_LIPREAD_TYPE(6),
        YT_FW_DETECTONLY_TYPE(7),
        YT_FW_OCR_VIID_TYPE(8);

        private static HashMap<Integer, YtSDKKitFrameworkWorkMode> map = new HashMap<>();
        private int value;

        static {
            for (YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode : values()) {
                map.put(Integer.valueOf(ytSDKKitFrameworkWorkMode.value), ytSDKKitFrameworkWorkMode);
            }
        }

        YtSDKKitFrameworkWorkMode(int i16) {
            this.value = i16;
        }

        public int getValue() {
            return this.value;
        }

        public static YtSDKKitFrameworkWorkMode valueOf(int i16) {
            return map.get(Integer.valueOf(i16)) == null ? YT_FW_UNKNOWN : map.get(Integer.valueOf(i16));
        }
    }

    public static class YtSDKPlatformContext {
        public IYTBaseFunctionListener baseFunctionListener;
        public Handler cameraHandler;
        public Context currentAppContext;
        public Camera currentCamera;
        public int currentCameraId;
        public int currentRotateState;
        public int imageToComapreType = 0;
        public Bitmap imageToCompare;
        public RelativeLayout reflectLayout;
        public IYTReflectListener reflectListener;
    }

    private YtSDKKitFramework() {
    }

    public static synchronized void clearInstance() {
        instance = null;
    }

    public static synchronized YtSDKKitFramework getInstance() {
        if (instance == null) {
            instance = new YtSDKKitFramework();
        }
        return instance;
    }

    private YtFSMBaseState parseStateFrom(String str, JSONObject jSONObject) {
        YtFSMBaseState ytFSMBaseState;
        YtFSMBaseState ytFSMBaseState2 = null;
        try {
            ytFSMBaseState = (YtFSMBaseState) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            ytFSMBaseState.loadStateWith(str, jSONObject);
            return ytFSMBaseState;
        } catch (Throwable th7) {
            th = th7;
            ytFSMBaseState2 = ytFSMBaseState;
            YtLogger.e(TAG, "Parse state " + str + "failed:" + th.getMessage());
            return ytFSMBaseState2;
        }
    }

    public int deInit() {
        YtLogger.i(TAG, "sdkkit framework 1.0.8.111.1-wx deinit");
        YtSDKKitNetHelper.clearInstance();
        YtFSM.getInstance().stop();
        YtFSM.clearInstance();
        YtSDKStats.getInstance().exitState();
        YtSDKStats.clearInstance();
        return 0;
    }

    public void doPause() {
        YtFSM.getInstance().handlePauseEvent();
    }

    public void doResume() {
        YtFSM.getInstance().handleResumeEvent();
    }

    public void fireEvent(YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        YtFSM.getInstance().handleEvent(ytFrameworkFireEventType, obj);
    }

    public Rect getDetectRect() {
        return this.detectRect;
    }

    public int getNetworkRequestTimeoutMS() {
        return this.networkRequestTimeoutMS;
    }

    public YtSDKPlatformContext getPlatformContext() {
        return YtFSM.getInstance().getContext();
    }

    public Rect getPreviewRect() {
        return this.previewRect;
    }

    public int init(YtSDKPlatformContext ytSDKPlatformContext, JSONObject jSONObject, YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode, ArrayList<String> arrayList, IYtSDKKitFrameworkEventListener iYtSDKKitFrameworkEventListener) throws JSONException {
        int i16;
        String str = TAG;
        YtLogger.i(str, "sdkkit framework 1.0.8.111.1-wx init");
        if (ytSDKPlatformContext == null) {
            YtLogger.e(str, "Context cannot be null");
            return -1;
        }
        if (arrayList.isEmpty()) {
            YtLogger.e(str, "Pipeline state name cannot be empty");
            return -1;
        }
        if (iYtSDKKitFrameworkEventListener == null) {
            YtLogger.e(str, "Event listener cannot be null");
            return -1;
        }
        YtFSM.getInstance().stop();
        YtFSM.getInstance().setEventListener(iYtSDKKitFrameworkEventListener);
        YtFSM.getInstance().setContext(ytSDKPlatformContext);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            YtFSM.getInstance().registerState(parseStateFrom(it.next(), jSONObject));
        }
        if (jSONObject.has("thread_priority")) {
            try {
                i16 = jSONObject.getInt("thread_priority");
            } catch (JSONException e16) {
                YtLogger.e(TAG, "failed to get priority " + e16.getLocalizedMessage());
            }
        } else {
            i16 = -20;
        }
        YtFSM.getInstance().start(arrayList.get(0), ytSDKKitFrameworkWorkMode, i16);
        return 0;
    }

    public void reset() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                YtSDKStats.getInstance().reset();
                YtFSM.getInstance().reset();
            }
        });
    }

    public void setDetectRect(Rect rect) {
        this.detectRect = rect;
    }

    public void setNetworkRequestTimeoutMS(int i16) {
        if (i16 < 0) {
            i16 = 0;
        }
        this.networkRequestTimeoutMS = i16;
    }

    public void setPreviewRect(Rect rect) {
        this.previewRect = rect;
    }

    public void updateSDKSetting(JSONObject jSONObject) {
        YtFSM.getInstance().updateSDKSetting(jSONObject);
    }

    public int updateWithFrameData(byte[] bArr, int i16, int i17, int i18) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= 946684800000L) {
            return ErrorCode.YT_SDK_TIMETICK_ERROR;
        }
        YtFSM.getInstance().update(bArr, i16, i17, i18, jCurrentTimeMillis);
        return 0;
    }

    public String version() {
        return version;
    }
}
