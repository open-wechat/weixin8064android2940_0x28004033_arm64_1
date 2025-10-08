package com.tencent.live.plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import com.google.gson.i;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.TXBeautyManager;
import com.tencent.liteav.device.TXDeviceManager;
import com.tencent.live.TXLivePluginDef;
import com.tencent.live.TXLivePluginManager;
import com.tencent.live.beauty.custom.ITXCustomBeautyProcesser;
import com.tencent.live.beauty.custom.ITXCustomBeautyProcesserFactory;
import com.tencent.live.beauty.custom.TXCustomBeautyDef;
import com.tencent.live.utils.AndroidUtils;
import com.tencent.live.utils.EnumUtils;
import com.tencent.live.utils.Logger;
import com.tencent.live.utils.MethodUtils;
import com.tencent.live.view.V2LiveRenderViewFactory;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePusher;
import com.tencent.live2.V2TXLivePusherObserver;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.live2.impl.V2TXLivePusherImpl;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import ie0.a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oa.b;
import org.json.JSONException;
import org.json.JSONObject;
import u3.j;

/* loaded from: classes14.dex */
public class V2TXLivePusherPlugin implements MethodChannel.MethodCallHandler {
    private static final String TAG = "V2TXLivePusherPlugin";
    private static final int TC_COMPONENT_PUSHER = 1;
    private static final int TC_FRAMEWORK_LIVE = 23;
    private byte _hellAccFlag_;
    private MethodChannel mChannel;
    private Context mContext;
    private ITXCustomBeautyProcesser mCustomBeautyProcesser;
    private FlutterPlugin.FlutterAssets mFlutterAssets;
    private String mIdentifier;
    private BinaryMessenger mMessenger;
    private V2TXLivePusher mPusher;
    private TXAudioEffectManager mTXAudioEffectManager;
    private TXBeautyManager mTXBeautyManager;
    private TXDeviceManager mTXDeviceManager;
    private V2LiveRenderViewFactory mTXRenderViewFactory;

    /* renamed from: com.tencent.live.plugin.V2TXLivePusherPlugin$1 */
    /* loaded from: classes11.dex */
    public class AnonymousClass1 extends Thread {
        private byte _hellAccFlag_;
        final /* synthetic */ String val$imageUrl;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                ArrayList arrayList = new ArrayList();
                arrayList.add(inputStream);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                V2TXLivePusherPlugin.this.mPusher.startVirtualCamera(bitmapDecodeStream);
            } catch (IOException e16) {
                e16.toString();
            }
        }
    }

    /* renamed from: com.tencent.live.plugin.V2TXLivePusherPlugin$2 */
    /* loaded from: classes11.dex */
    public class AnonymousClass2 extends Thread {
        private byte _hellAccFlag_;
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ MethodChannel.Result val$result;
        final /* synthetic */ float val$scale;
        final /* synthetic */ float val$x;
        final /* synthetic */ float val$y;

        public AnonymousClass2(String str, float f16, float f17, float f18, MethodChannel.Result result) {
            str = str;
            f = f16;
            f = f17;
            f = f18;
            result = result;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                ArrayList arrayList = new ArrayList();
                arrayList.add(inputStream);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                result.success(Integer.valueOf(V2TXLivePusherPlugin.this.mPusher.setWatermark(bitmapDecodeStream, f, f, f)));
            } catch (IOException e16) {
                e16.toString();
            }
        }
    }

    /* renamed from: com.tencent.live.plugin.V2TXLivePusherPlugin$3 */
    /* loaded from: classes11.dex */
    public class AnonymousClass3 extends Thread {
        private byte _hellAccFlag_;
        final /* synthetic */ String val$imageUrl;

        public AnonymousClass3(String str) {
            str = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                ArrayList arrayList = new ArrayList();
                arrayList.add(inputStream);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$3", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin$3", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                V2TXLivePusherPlugin.this.mTXBeautyManager.setFilter(bitmapDecodeStream);
            } catch (IOException e16) {
                TXCLog.e(V2TXLivePusherPlugin.TAG, "|method=setFilter|error=" + e16);
            }
        }
    }

    /* renamed from: com.tencent.live.plugin.V2TXLivePusherPlugin$4 */
    public class AnonymousClass4 implements TXAudioEffectManager.TXMusicPlayObserver {
        public AnonymousClass4() {
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onComplete(int i16, int i17) {
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onPlayProgress(int i16, long j16, long j17) {
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onStart(int i16, int i17) {
        }
    }

    /* renamed from: com.tencent.live.plugin.V2TXLivePusherPlugin$5 */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType;
        static final /* synthetic */ int[] $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyPixelFormat;

        static {
            int[] iArr = new int[TXCustomBeautyDef.TXCustomBeautyPixelFormat.values().length];
            $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyPixelFormat = iArr;
            try {
                iArr[TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatUnknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyPixelFormat[TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatI420.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyPixelFormat[TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatTexture2D.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[TXCustomBeautyDef.TXCustomBeautyBufferType.values().length];
            $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType = iArr2;
            try {
                iArr2[TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeUnknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType[TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeByteBuffer.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType[TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeByteArray.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType[TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeTexture.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public class V2TXLivePusherObserverImpl extends V2TXLivePusherObserver {
        public V2TXLivePusherObserverImpl() {
        }

        public void invokeListener(TXLivePluginDef.V2TXLivePusherObserverType v2TXLivePusherObserverType, Map map) {
            v2TXLivePusherObserverType.getName();
            HashMap map2 = new HashMap();
            map2.put("type", v2TXLivePusherObserverType.getName());
            if (map != null) {
                map2.put("params", map);
            }
            if (V2TXLivePusherPlugin.this.mChannel != null) {
                V2TXLivePusherPlugin.this.mChannel.invokeMethod("onPusherListener", map2);
            }
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onCaptureFirstAudioFrame() {
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onCaptureFirstAudioFrame"), Collections.emptyMap());
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onCaptureFirstVideoFrame() {
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onCaptureFirstVideoFrame"), Collections.emptyMap());
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onError(int i16, String str, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(i16));
            map.put("errMsg", str);
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onError"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onGLContextCreated() {
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onGLContextDestroyed() {
            ITXCustomBeautyProcesserFactory beautyProcesserFactory = TXLivePluginManager.getBeautyProcesserFactory();
            if (beautyProcesserFactory != null) {
                beautyProcesserFactory.destroyCustomBeautyProcesser();
            }
            V2TXLivePusherPlugin.this.mCustomBeautyProcesser = null;
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onMicrophoneVolumeUpdate(int i16) {
            HashMap map = new HashMap();
            map.put("volume", Integer.valueOf(i16));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onMicrophoneVolumeUpdate"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public int onProcessVideoFrame(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame, V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame2) {
            if (V2TXLivePusherPlugin.this.mCustomBeautyProcesser == null) {
                return TXLivePluginDef.ErrorCode.CODE_VALUEISNULL;
            }
            TXCustomBeautyDef.TXCustomBeautyVideoFrame tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame = V2TXLivePusherPlugin.createCustomBeautyVideoFrame(v2TXLiveVideoFrame);
            TXCustomBeautyDef.TXCustomBeautyVideoFrame tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2 = V2TXLivePusherPlugin.createCustomBeautyVideoFrame(v2TXLiveVideoFrame2);
            V2TXLivePusherPlugin.this.mCustomBeautyProcesser.onProcessVideoFrame(tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame, tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2);
            TXCustomBeautyDef.TXThirdTexture tXThirdTexture = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.texture;
            if (tXThirdTexture != null) {
                v2TXLiveVideoFrame2.texture.textureId = tXThirdTexture.textureId;
            }
            v2TXLiveVideoFrame2.data = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.data;
            v2TXLiveVideoFrame2.buffer = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.buffer;
            v2TXLiveVideoFrame2.width = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.width;
            v2TXLiveVideoFrame2.height = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.height;
            v2TXLiveVideoFrame2.rotation = tXCustomBeautyVideoFrameCreateCustomBeautyVideoFrame2.rotation;
            return 0;
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onPushStatusUpdate(V2TXLiveDef.V2TXLivePushStatus v2TXLivePushStatus, String str, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("status", v2TXLivePushStatus.name());
            map.put("errMsg", str);
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onPushStatusUpdate"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onScreenCaptureStarted() {
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onScreenCaptureStarted"), Collections.emptyMap());
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onScreenCaptureStopped(int i16) {
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onScreenCaptureStopped"), Collections.emptyMap());
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onSetMixTranscodingConfig(int i16, String str) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(i16));
            map.put("errMsg", str);
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onSetMixTranscodingConfig"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onSnapshotComplete(Bitmap bitmap) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            HashMap map = new HashMap();
            map.put("image", byteArray);
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onSnapshotComplete"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onStatisticsUpdate(V2TXLiveDef.V2TXLivePusherStatistics v2TXLivePusherStatistics) {
            HashMap map = new HashMap();
            map.put("appCpu", Integer.valueOf(v2TXLivePusherStatistics.appCpu));
            map.put("systemCpu", Integer.valueOf(v2TXLivePusherStatistics.systemCpu));
            map.put("width", Integer.valueOf(v2TXLivePusherStatistics.width));
            map.put("height", Integer.valueOf(v2TXLivePusherStatistics.height));
            map.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Integer.valueOf(v2TXLivePusherStatistics.fps));
            map.put("videoBitrate", Integer.valueOf(v2TXLivePusherStatistics.videoBitrate));
            map.put("audioBitrate", Integer.valueOf(v2TXLivePusherStatistics.audioBitrate));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onStatisticsUpdate"), map);
        }

        @Override // com.tencent.live2.V2TXLivePusherObserver
        public void onWarning(int i16, String str, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(i16));
            map.put("errMsg", str);
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onWarning"), map);
        }
    }

    public class V2TXMusicPlayObserverImpl implements TXAudioEffectManager.TXMusicPlayObserver {
        public V2TXMusicPlayObserverImpl() {
        }

        public void invokeListener(TXLivePluginDef.V2TXLivePusherObserverType v2TXLivePusherObserverType, Map map) {
            v2TXLivePusherObserverType.getName();
            HashMap map2 = new HashMap();
            map2.put("type", v2TXLivePusherObserverType.getName());
            if (map != null) {
                map2.put("params", map);
            }
            if (V2TXLivePusherPlugin.this.mChannel != null) {
                V2TXLivePusherPlugin.this.mChannel.invokeMethod("onPusherListener", map2);
            }
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onComplete(int i16, int i17) {
            HashMap map = new HashMap();
            map.put(d4.COL_ID, Integer.valueOf(i16));
            map.put("errCode", Integer.valueOf(i17));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onMusicObserverComplete"), map);
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onPlayProgress(int i16, long j16, long j17) {
            HashMap map = new HashMap();
            map.put(d4.COL_ID, Integer.valueOf(i16));
            map.put("progressMs", Long.valueOf(j16));
            map.put("durationMs", Long.valueOf(j17));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onMusicObserverPlayProgress"), map);
        }

        @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
        public void onStart(int i16, int i17) {
            HashMap map = new HashMap();
            map.put(d4.COL_ID, Integer.valueOf(i16));
            map.put("errCode", Integer.valueOf(i17));
            invokeListener(TXLivePluginDef.V2TXLivePusherObserverType.getByName("onMusicObserverStart"), map);
        }
    }

    public V2TXLivePusherPlugin(String str, int i16, BinaryMessenger binaryMessenger, Context context, FlutterPlugin.FlutterAssets flutterAssets, V2LiveRenderViewFactory v2LiveRenderViewFactory) {
        this.mMessenger = binaryMessenger;
        this.mIdentifier = str;
        this.mContext = context;
        this.mFlutterAssets = flutterAssets;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "pusher_" + this.mIdentifier);
        this.mChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        if (i16 == 0) {
            this.mPusher = new V2TXLivePusherImpl(this.mContext, V2TXLiveDef.V2TXLiveMode.TXLiveMode_RTMP);
        } else {
            this.mPusher = new V2TXLivePusherImpl(this.mContext, V2TXLiveDef.V2TXLiveMode.TXLiveMode_RTC);
        }
        this.mPusher.setObserver(new V2TXLivePusherObserverImpl());
        this.mTXRenderViewFactory = v2LiveRenderViewFactory;
        this.mTXBeautyManager = this.mPusher.getBeautyManager();
        this.mTXDeviceManager = this.mPusher.getDeviceManager();
        this.mTXAudioEffectManager = this.mPusher.getAudioEffectManager();
    }

    private static V2TXLiveDef.V2TXLiveBufferType convertV2LiveBufferType(TXCustomBeautyDef.TXCustomBeautyBufferType tXCustomBeautyBufferType) {
        int i16 = AnonymousClass5.$SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyBufferType[tXCustomBeautyBufferType.ordinal()];
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeUnknown : V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeTexture : V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteArray : V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteBuffer : V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeUnknown;
    }

    private static final V2TXLiveDef.V2TXLivePixelFormat convertV2LivePixelFormat(TXCustomBeautyDef.TXCustomBeautyPixelFormat tXCustomBeautyPixelFormat) {
        int i16 = AnonymousClass5.$SwitchMap$com$tencent$live$beauty$custom$TXCustomBeautyDef$TXCustomBeautyPixelFormat[tXCustomBeautyPixelFormat.ordinal()];
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatUnknown : V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatTexture2D : V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatI420 : V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatUnknown;
    }

    public static TXCustomBeautyDef.TXCustomBeautyVideoFrame createCustomBeautyVideoFrame(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame) {
        TXCustomBeautyDef.TXCustomBeautyVideoFrame tXCustomBeautyVideoFrame = new TXCustomBeautyDef.TXCustomBeautyVideoFrame();
        V2TXLiveDef.V2TXLivePixelFormat v2TXLivePixelFormat = v2TXLiveVideoFrame.pixelFormat;
        if (v2TXLivePixelFormat == V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatUnknown) {
            tXCustomBeautyVideoFrame.pixelFormat = TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatUnknown;
        } else if (v2TXLivePixelFormat == V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatI420) {
            tXCustomBeautyVideoFrame.pixelFormat = TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatI420;
        } else if (v2TXLivePixelFormat == V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatTexture2D) {
            tXCustomBeautyVideoFrame.pixelFormat = TXCustomBeautyDef.TXCustomBeautyPixelFormat.TXCustomBeautyPixelFormatTexture2D;
        }
        V2TXLiveDef.V2TXLiveBufferType v2TXLiveBufferType = v2TXLiveVideoFrame.bufferType;
        if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeUnknown) {
            tXCustomBeautyVideoFrame.bufferType = TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeUnknown;
        } else if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteArray) {
            tXCustomBeautyVideoFrame.bufferType = TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeByteArray;
        } else if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteBuffer) {
            tXCustomBeautyVideoFrame.bufferType = TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeByteBuffer;
        } else if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeTexture) {
            tXCustomBeautyVideoFrame.bufferType = TXCustomBeautyDef.TXCustomBeautyBufferType.TXCustomBeautyBufferTypeTexture;
        }
        if (v2TXLiveVideoFrame.texture != null) {
            TXCustomBeautyDef.TXThirdTexture tXThirdTexture = new TXCustomBeautyDef.TXThirdTexture();
            tXCustomBeautyVideoFrame.texture = tXThirdTexture;
            V2TXLiveDef.V2TXLiveTexture v2TXLiveTexture = v2TXLiveVideoFrame.texture;
            tXThirdTexture.textureId = v2TXLiveTexture.textureId;
            tXThirdTexture.eglContext10 = v2TXLiveTexture.eglContext10;
            tXThirdTexture.eglContext14 = v2TXLiveTexture.eglContext14;
        }
        tXCustomBeautyVideoFrame.data = v2TXLiveVideoFrame.data;
        tXCustomBeautyVideoFrame.buffer = v2TXLiveVideoFrame.buffer;
        tXCustomBeautyVideoFrame.width = v2TXLiveVideoFrame.width;
        tXCustomBeautyVideoFrame.height = v2TXLiveVideoFrame.height;
        tXCustomBeautyVideoFrame.rotation = v2TXLiveVideoFrame.rotation;
        return tXCustomBeautyVideoFrame;
    }

    private V2TXLiveDef.V2TXLiveTranscodingConfig getMixTranscodingConfigByMap(Map map) {
        List list;
        if (map == null || map.isEmpty()) {
            return null;
        }
        V2TXLiveDef.V2TXLiveTranscodingConfig v2TXLiveTranscodingConfig = new V2TXLiveDef.V2TXLiveTranscodingConfig();
        if (map.containsKey(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH)) {
            v2TXLiveTranscodingConfig.videoWidth = ((Integer) map.get(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH)).intValue();
        }
        if (map.containsKey(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT)) {
            v2TXLiveTranscodingConfig.videoHeight = ((Integer) map.get(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT)).intValue();
        }
        if (map.containsKey("videoBitrate")) {
            v2TXLiveTranscodingConfig.videoBitrate = ((Integer) map.get("videoBitrate")).intValue();
        }
        if (map.containsKey("videoFramerate")) {
            v2TXLiveTranscodingConfig.videoFramerate = ((Integer) map.get("videoFramerate")).intValue();
        }
        if (map.containsKey("videoGOP")) {
            v2TXLiveTranscodingConfig.videoGOP = ((Integer) map.get("videoGOP")).intValue();
        }
        if (map.containsKey("backgroundColor")) {
            v2TXLiveTranscodingConfig.backgroundColor = ((Integer) map.get("backgroundColor")).intValue();
        }
        if (map.containsKey(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE)) {
            v2TXLiveTranscodingConfig.backgroundImage = (String) map.get(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE);
        }
        if (map.containsKey("audioSampleRate")) {
            v2TXLiveTranscodingConfig.audioSampleRate = ((Integer) map.get("audioSampleRate")).intValue();
        }
        if (map.containsKey("audioBitrate")) {
            v2TXLiveTranscodingConfig.audioBitrate = ((Integer) map.get("audioBitrate")).intValue();
        }
        if (map.containsKey("audioChannels")) {
            v2TXLiveTranscodingConfig.audioChannels = ((Integer) map.get("audioChannels")).intValue();
        }
        if (map.containsKey("mixStreams") && (list = (List) map.get("mixStreams")) != null && list.size() > 0) {
            v2TXLiveTranscodingConfig.mixStreams = getV2TXLiveMixStreamByList(list);
        }
        if (v2TXLiveTranscodingConfig.mixStreams == null) {
            v2TXLiveTranscodingConfig.mixStreams = new ArrayList<>();
        }
        if (map.containsKey("outputStreamId")) {
            v2TXLiveTranscodingConfig.outputStreamId = (String) map.get("outputStreamId");
        }
        return v2TXLiveTranscodingConfig;
    }

    private ArrayList<V2TXLiveDef.V2TXLiveMixStream> getV2TXLiveMixStreamByList(List list) {
        ArrayList<V2TXLiveDef.V2TXLiveMixStream> arrayList = new ArrayList<>();
        if (list == null) {
            return arrayList;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            Map map = (Map) list.get(i16);
            V2TXLiveDef.V2TXLiveMixStream v2TXLiveMixStream = new V2TXLiveDef.V2TXLiveMixStream();
            if (map.containsKey("userId")) {
                v2TXLiveMixStream.userId = (String) map.get("userId");
            }
            if (map.containsKey("streamId")) {
                v2TXLiveMixStream.streamId = (String) map.get("streamId");
            }
            if (map.containsKey("x")) {
                v2TXLiveMixStream.f28718x = ((Integer) map.get("x")).intValue();
            }
            if (map.containsKey("y")) {
                v2TXLiveMixStream.f28719y = ((Integer) map.get("y")).intValue();
            }
            if (map.containsKey("width")) {
                v2TXLiveMixStream.width = ((Integer) map.get("width")).intValue();
            }
            if (map.containsKey("height")) {
                v2TXLiveMixStream.height = ((Integer) map.get("height")).intValue();
            }
            if (map.containsKey("zOrder")) {
                v2TXLiveMixStream.zOrder = ((Integer) map.get("zOrder")).intValue();
            }
            if (map.containsKey("inputType")) {
                v2TXLiveMixStream.inputType = EnumUtils.getV2TXLiveMixInputType(((Integer) map.get("inputType")).intValue());
            }
            arrayList.add(v2TXLiveMixStream);
        }
        return arrayList;
    }

    private void setFramework() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(HostConstants.FRAMEWORK_APPID, 23);
            jSONObject.put("component", 1);
            this.mPusher.setProperty(V2TXLiveDefInner.TXLivePropertyKey.kV2SetFramework, jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void destroy() {
        this.mPusher.setObserver(null);
        this.mChannel.setMethodCallHandler(null);
    }

    public void enableCameraAutoFocus(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXDeviceManager.enableCameraAutoFocus(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue())));
    }

    public void enableCameraTorch(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.mTXDeviceManager.enableCameraTorch(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue())));
    }

    public void enableCustomAudioCapture(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.enableCustomAudioCapture(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue())));
    }

    public void enableCustomVideoCapture(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.enableCustomVideoCapture(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue())));
    }

    public void enableCustomVideoProcess(MethodCall methodCall, MethodChannel.Result result) {
        boolean zBooleanValue = ((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue();
        ITXCustomBeautyProcesserFactory beautyProcesserFactory = TXLivePluginManager.getBeautyProcesserFactory();
        if (beautyProcesserFactory == null) {
            result.error("Missing parameter", "beautyInstance is null!!!", Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_VALUEISNULL));
            return;
        }
        ITXCustomBeautyProcesser iTXCustomBeautyProcesserCreateCustomBeautyProcesser = beautyProcesserFactory.createCustomBeautyProcesser();
        this.mCustomBeautyProcesser = iTXCustomBeautyProcesserCreateCustomBeautyProcesser;
        TXCustomBeautyDef.TXCustomBeautyBufferType supportedBufferType = iTXCustomBeautyProcesserCreateCustomBeautyProcesser.getSupportedBufferType();
        result.success(Integer.valueOf(this.mPusher.enableCustomVideoProcess(zBooleanValue, convertV2LivePixelFormat(this.mCustomBeautyProcesser.getSupportedPixelFormat()), convertV2LiveBufferType(supportedBufferType))));
    }

    public void enableSharpnessEnhancement(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.enableSharpnessEnhancement(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue());
        result.success(null);
    }

    public void enableVoiceEarMonitor(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.enableVoiceEarMonitor(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue());
        result.success(null);
    }

    public void enableVolumeEvaluation(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.enableVolumeEvaluation(((Integer) MethodUtils.getMethodParams(methodCall, result, "intervalMs")).intValue())));
    }

    public void getAudioEffectManager(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager = this.mPusher.getAudioEffectManager();
        result.success(0);
    }

    public void getBeautyManager(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager = this.mPusher.getBeautyManager();
        result.success(0);
    }

    public void getCameraZoomMaxRatio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Float.valueOf(this.mTXDeviceManager.getCameraZoomMaxRatio()));
    }

    public void getDeviceManager(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXDeviceManager = this.mPusher.getDeviceManager();
        result.success(0);
    }

    public void getMusicCurrentPosInMS(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Long.valueOf(this.mTXAudioEffectManager.getMusicCurrentPosInMS(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue())));
    }

    public void getMusicDurationInMS(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Long.valueOf(this.mTXAudioEffectManager.getMusicDurationInMS((String) MethodUtils.getParamCanBeNull(methodCall, result, ConstantsKinda.INTENT_LITEAPP_PATH))));
    }

    public void isAutoFocusEnabled(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.mTXDeviceManager.isAutoFocusEnabled()));
    }

    public void isFrontCamera(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.mTXDeviceManager.isFrontCamera()));
    }

    public void isPushing(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.isPushing()));
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Logger.pusherPrint(this.mPusher, 2, "V2TXLivePusherPlugin, onMethodCall -> method:" + methodCall.method + ", arguments:" + methodCall.arguments);
        try {
            V2TXLivePusherPlugin.class.getDeclaredMethod(methodCall.method, MethodCall.class, MethodChannel.Result.class).invoke(this, methodCall, result);
        } catch (IllegalAccessException e16) {
            Logger.pusherPrint(this.mPusher, 4, "V2TXLivePusherPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e16);
        } catch (NoSuchMethodException e17) {
            Logger.pusherPrint(this.mPusher, 4, "V2TXLivePusherPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e17);
        } catch (Exception e18) {
            Logger.pusherPrint(this.mPusher, 4, "V2TXLivePusherPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e18);
        }
    }

    public void pauseAudio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.pauseAudio()));
    }

    public void pausePlayMusic(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.pausePlayMusic(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue());
        result.success(null);
    }

    public void pauseVideo(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.pauseVideo()));
    }

    public void resumeAudio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.resumeAudio()));
    }

    public void resumePlayMusic(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.resumePlayMusic(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue());
        result.success(null);
    }

    public void resumeVideo(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.resumeVideo()));
    }

    public void seekMusicToPosInMS(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.seekMusicToPosInMS(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue(), ((Integer) MethodUtils.getParamCanBeNull(methodCall, result, "pts")).intValue());
        result.success(null);
    }

    public int sendCustomAudioFrame(V2TXLiveDef.V2TXLiveAudioFrame v2TXLiveAudioFrame) {
        return -1;
    }

    public int sendCustomVideoFrame(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame) {
        return -1;
    }

    public void sendSeiMessage(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.sendSeiMessage(((Integer) MethodUtils.getMethodParams(methodCall, result, "payloadType")).intValue(), (byte[]) MethodUtils.getMethodParams(methodCall, result, "data"))));
    }

    public void setAllMusicVolume(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setAllMusicVolume(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, "volume")).intValue());
        result.success(null);
    }

    public void setAudioQuality(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.setAudioQuality(EnumUtils.getV2TXLiveAudioQuality(((Integer) MethodUtils.getMethodParams(methodCall, result, "quality")).intValue()))));
    }

    public void setAudioRoute(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXDeviceManager.setAudioRoute(EnumUtils.getTXAudioRoute(((Integer) MethodUtils.getMethodParams(methodCall, result, TencentExtraKeys.LOCATION_KEY_ROUTE)).intValue()))));
    }

    public void setBeautyLevel(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setBeautyLevel(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "beautyLevel")));
        result.success(null);
    }

    public void setBeautyStyle(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setBeautyStyle(((Integer) MethodUtils.getMethodParams(methodCall, result, V2TXJSAdapterConstants.PUSHER_KEY_BEAUTY_STYLE)).intValue());
        result.success(null);
    }

    public void setCameraFocusPosition(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXDeviceManager.setCameraFocusPosition(((Integer) MethodUtils.getMethodParams(methodCall, result, "x")).intValue(), ((Integer) MethodUtils.getMethodParams(methodCall, result, "y")).intValue());
        result.success(null);
    }

    public void setCameraZoomRatio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXDeviceManager.setCameraZoomRatio(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "value")))));
    }

    public void setChinLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setChinLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "chinLevel")).intValue())));
    }

    public void setEncoderMirror(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.setEncoderMirror(((Boolean) MethodUtils.getMethodParams(methodCall, result, V2TXJSAdapterConstants.PUSHER_KEY_MIRROR)).booleanValue())));
    }

    public void setEyeAngleLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setEyeAngleLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "eyeAngleLevel")).intValue())));
    }

    public void setEyeDistanceLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setEyeDistanceLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "eyeDistanceLevel")).intValue())));
    }

    public void setEyeLightenLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setEyeLightenLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "eyeLightenLevel")).intValue())));
    }

    public void setEyeScaleLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setEyeScaleLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "eyeScaleLevel")).intValue())));
    }

    public void setFaceBeautyLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setFaceBeautyLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "faceBeautyLevel")).intValue())));
    }

    public void setFaceNarrowLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setFaceNarrowLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, b.LEVEL)).intValue())));
    }

    public void setFaceShortLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setFaceShortLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "faceShortLevel")).intValue())));
    }

    public void setFaceSlimLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setFaceSlimLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "faceSlimLevel")).intValue())));
    }

    public void setFaceVLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setFaceVLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "faceVLevel")).intValue())));
    }

    public void setFilter(MethodCall methodCall, MethodChannel.Result result) throws IOException {
        Bitmap bitmapDecodeStream;
        String str = (String) MethodUtils.getMethodParams(methodCall, result, "type");
        String str2 = (String) MethodUtils.getMethodParams(methodCall, result, "imageUrl");
        if (str.equals("network")) {
            new Thread() { // from class: com.tencent.live.plugin.V2TXLivePusherPlugin.3
                private byte _hellAccFlag_;
                final /* synthetic */ String val$imageUrl;

                public AnonymousClass3(String str22) {
                    str = str22;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws IOException {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(inputStream);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$3", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                        a.e(obj, bitmapDecodeStream2, "com/tencent/live/plugin/V2TXLivePusherPlugin$3", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        V2TXLivePusherPlugin.this.mTXBeautyManager.setFilter(bitmapDecodeStream2);
                    } catch (IOException e16) {
                        TXCLog.e(V2TXLivePusherPlugin.TAG, "|method=setFilter|error=" + e16);
                    }
                }
            }.start();
        } else {
            try {
                if (str22.startsWith("/")) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str22);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "setFilter", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                    bitmapDecodeStream = BitmapFactory.decodeFile((String) arrayList.get(0));
                    a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin", "setFilter", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                } else {
                    InputStream inputStreamOpen = this.mContext.getAssets().open(this.mFlutterAssets.getAssetFilePathByName(str22));
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(inputStreamOpen);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    a.d(obj2, arrayList2.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "setFilter", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                    bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList2.get(0));
                    a.e(obj2, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin", "setFilter", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                }
                this.mTXBeautyManager.setFilter(bitmapDecodeStream);
            } catch (Exception e16) {
                TXCLog.e(TAG, "|method=setFilter|error=" + e16);
            }
        }
        result.success(null);
    }

    public void setFilterStrength(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setFilterStrength(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "strength")));
        result.success(null);
    }

    public void setForeheadLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setForeheadLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "foreheadLevel")).intValue())));
    }

    public void setGreenScreenFile(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setGreenScreenFile((String) MethodUtils.getMethodParams(methodCall, result, ConstantsKinda.INTENT_LITEAPP_PATH))));
    }

    public void setLipsThicknessLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setLipsThicknessLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "lipsThicknessLevel")).intValue())));
    }

    public void setMixTranscodingConfig(MethodCall methodCall, MethodChannel.Result result) {
        V2TXLiveDef.V2TXLiveTranscodingConfig mixTranscodingConfigByMap = getMixTranscodingConfigByMap((Map) MethodUtils.getMethodParams(methodCall, result, "config"));
        new i().g(mixTranscodingConfigByMap);
        result.success(Integer.valueOf(this.mPusher.setMixTranscodingConfig(mixTranscodingConfigByMap)));
    }

    public void setMotionMute(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setMotionMute(((Boolean) MethodUtils.getMethodParams(methodCall, result, "motionMute")).booleanValue());
        result.success(null);
    }

    public void setMotionTmpl(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setMotionTmpl((String) MethodUtils.getMethodParams(methodCall, result, "tmplPath"));
        result.success(null);
    }

    public void setMouthShapeLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setMouthShapeLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "mouthShapeLevel")).intValue())));
    }

    public void setMusicObserver(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setMusicObserver(((Integer) MethodUtils.getMethodParams(methodCall, result, "musicId")).intValue(), new TXAudioEffectManager.TXMusicPlayObserver() { // from class: com.tencent.live.plugin.V2TXLivePusherPlugin.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public void onComplete(int i16, int i17) {
            }

            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public void onPlayProgress(int i16, long j16, long j17) {
            }

            @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
            public void onStart(int i16, int i17) {
            }
        });
        result.success(null);
    }

    public void setMusicPitch(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setMusicPitch(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue(), Float.parseFloat((String) MethodUtils.getParamCanBeNull(methodCall, result, "pitch")));
        result.success(null);
    }

    public void setMusicPlayoutVolume(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setMusicPlayoutVolume(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue(), ((Integer) MethodUtils.getParamCanBeNull(methodCall, result, "volume")).intValue());
        result.success(null);
    }

    public void setMusicPublishVolume(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setMusicPublishVolume(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue(), ((Integer) MethodUtils.getParamCanBeNull(methodCall, result, "volume")).intValue());
        result.success(null);
    }

    public void setMusicSpeedRate(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setMusicSpeedRate(((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue(), Float.parseFloat((String) MethodUtils.getParamCanBeNull(methodCall, result, "speedRate")));
        result.success(null);
    }

    public void setNosePositionLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setNosePositionLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "nosePositionLevel")).intValue())));
    }

    public void setNoseSlimLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setNoseSlimLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "noseSlimLevel")).intValue())));
    }

    public void setNoseWingLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setNoseWingLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "noseWingLevel")).intValue())));
    }

    public void setObserver(V2TXLivePusherObserver v2TXLivePusherObserver) {
    }

    public void setPounchRemoveLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setPounchRemoveLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "pounchRemoveLevel")).intValue())));
    }

    public void setProperty(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        result.success(Integer.valueOf(this.mPusher.setProperty((String) MethodUtils.getMethodParams(methodCall, result, "key"), MethodUtils.getMethodParams(methodCall, result, "value"))));
    }

    public void setRenderMirror(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.setRenderMirror(EnumUtils.getV2TXLiveMirrorType(((Integer) MethodUtils.getMethodParams(methodCall, result, "mirrorType")).intValue()))));
    }

    public void setRenderRotation(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.setRenderRotation(EnumUtils.getV2TXLiveRotation(((Integer) MethodUtils.getMethodParams(methodCall, result, "rotation")).intValue()))));
    }

    public int setRenderView(MethodCall methodCall, MethodChannel.Result result) {
        int renderView = this.mPusher.setRenderView((TXCloudVideoView) this.mTXRenderViewFactory.getViewById(((Integer) MethodUtils.getMethodParams(methodCall, result, d4.COL_ID)).intValue()).getView());
        result.success(Integer.valueOf(renderView));
        return renderView;
    }

    public void setRuddyLevel(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setRuddyLevel(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "ruddyLevel")));
        result.success(null);
    }

    public void setSmileLinesRemoveLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setSmileLinesRemoveLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "smileLinesRemoveLevel")).intValue())));
    }

    public void setSystemVolumeType(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXDeviceManager.setSystemVolumeType(EnumUtils.getTXSystemVolumeType(((Integer) MethodUtils.getMethodParams(methodCall, result, "type")).intValue()))));
    }

    public void setToothWhitenLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setToothWhitenLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "toothWhitenLevel")).intValue())));
    }

    public void setVideoQuality(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) MethodUtils.getMethodParams(methodCall, result, "videoFps")).intValue();
        int iIntValue2 = ((Integer) MethodUtils.getMethodParams(methodCall, result, "videoBitrate")).intValue();
        int iIntValue3 = ((Integer) MethodUtils.getMethodParams(methodCall, result, "minVideoBitrate")).intValue();
        int iIntValue4 = ((Integer) MethodUtils.getMethodParams(methodCall, result, "videoResolution")).intValue();
        int iIntValue5 = ((Integer) MethodUtils.getMethodParams(methodCall, result, "videoResolutionMode")).intValue();
        V2TXLiveDef.V2TXLiveVideoResolution v2TXLiveVideoResolution = EnumUtils.getV2TXLiveVideoResolution(iIntValue4);
        V2TXLiveDef.V2TXLiveVideoResolutionMode v2TXLiveVideoResolutionMode = EnumUtils.getV2TXLiveVideoResolutionMode(iIntValue5);
        V2TXLiveDef.V2TXLiveVideoEncoderParam v2TXLiveVideoEncoderParam = new V2TXLiveDef.V2TXLiveVideoEncoderParam(v2TXLiveVideoResolution);
        v2TXLiveVideoEncoderParam.minVideoBitrate = iIntValue3;
        v2TXLiveVideoEncoderParam.videoBitrate = iIntValue2;
        v2TXLiveVideoEncoderParam.videoFps = iIntValue;
        v2TXLiveVideoEncoderParam.videoResolutionMode = v2TXLiveVideoResolutionMode;
        result.success(Integer.valueOf(this.mPusher.setVideoQuality(v2TXLiveVideoEncoderParam)));
    }

    public void setVoiceCaptureVolume(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setVoiceCaptureVolume(((Integer) MethodUtils.getMethodParams(methodCall, result, "volume")).intValue());
        result.success(null);
    }

    public void setVoiceChangerType(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setVoiceChangerType(EnumUtils.getTXVoiceChangerType(((Integer) MethodUtils.getMethodParams(methodCall, result, "type")).intValue()));
        result.success(null);
    }

    public void setVoiceEarMonitorVolume(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setVoiceEarMonitorVolume(((Integer) MethodUtils.getMethodParams(methodCall, result, "volume")).intValue());
        result.success(null);
    }

    public void setVoicePitch(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setVoicePitch(Double.parseDouble((String) MethodUtils.getMethodParams(methodCall, result, "pitch")));
        result.success(null);
    }

    public void setVoiceReverbType(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXAudioEffectManager.setVoiceReverbType(EnumUtils.getTXVoiceReverbType(((Integer) MethodUtils.getMethodParams(methodCall, result, "type")).intValue()));
        result.success(null);
    }

    public void setWatermark(MethodCall methodCall, MethodChannel.Result result) throws NumberFormatException, IOException {
        Bitmap bitmapDecodeFile;
        String str = (String) MethodUtils.getMethodParams(methodCall, result, "image");
        String str2 = (String) MethodUtils.getMethodParams(methodCall, result, "type");
        float f16 = Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "x"));
        float f17 = Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "y"));
        float f18 = Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "scale"));
        if (str2.equals("network")) {
            new Thread() { // from class: com.tencent.live.plugin.V2TXLivePusherPlugin.2
                private byte _hellAccFlag_;
                final /* synthetic */ String val$imageUrl;
                final /* synthetic */ MethodChannel.Result val$result;
                final /* synthetic */ float val$scale;
                final /* synthetic */ float val$x;
                final /* synthetic */ float val$y;

                public AnonymousClass2(String str3, float f162, float f172, float f182, MethodChannel.Result result2) {
                    str = str3;
                    f = f162;
                    f = f172;
                    f = f182;
                    result = result2;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws IOException {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(inputStream);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                        a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        result.success(Integer.valueOf(V2TXLivePusherPlugin.this.mPusher.setWatermark(bitmapDecodeStream, f, f, f)));
                    } catch (IOException e16) {
                        e16.toString();
                    }
                }
            }.start();
            return;
        }
        try {
            if (str3.startsWith("/")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str3);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "setWatermark", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
                a.e(obj, bitmapDecodeFile, "com/tencent/live/plugin/V2TXLivePusherPlugin", "setWatermark", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
            } else {
                InputStream inputStreamOpen = this.mContext.getAssets().open(this.mFlutterAssets.getAssetFilePathByName(str3));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(inputStreamOpen);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                a.d(obj2, arrayList2.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "setWatermark", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList2.get(0));
                a.e(obj2, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin", "setWatermark", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                bitmapDecodeFile = bitmapDecodeStream;
            }
            result2.success(Integer.valueOf(this.mPusher.setWatermark(bitmapDecodeFile, f162, f172, f182)));
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public void setWhitenessLevel(MethodCall methodCall, MethodChannel.Result result) {
        this.mTXBeautyManager.setWhitenessLevel(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "whitenessLevel")));
        result.success(null);
    }

    public void setWrinkleRemoveLevel(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXBeautyManager.setWrinkleRemoveLevel(((Integer) MethodUtils.getMethodParams(methodCall, result, "wrinkleRemoveLevel")).intValue())));
    }

    public void showDebugView(MethodCall methodCall, MethodChannel.Result result) {
        this.mPusher.showDebugView(((Boolean) MethodUtils.getMethodParams(methodCall, result, "isShow")).booleanValue());
        result.success(0);
    }

    public void snapshot(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.snapshot()));
    }

    public void startCamera(MethodCall methodCall, MethodChannel.Result result) {
        if (j.a(this.mContext, "android.permission.CAMERA") != 0) {
            result.success(-1314);
        } else {
            result.success(Integer.valueOf(this.mPusher.startCamera(((Boolean) MethodUtils.getMethodParams(methodCall, result, "frontCamera")).booleanValue())));
        }
    }

    public void startMicrophone(MethodCall methodCall, MethodChannel.Result result) {
        if (j.a(this.mContext, "android.permission.RECORD_AUDIO") != 0) {
            result.success(-1317);
        } else {
            result.success(Integer.valueOf(this.mPusher.startMicrophone()));
        }
    }

    public void startPlayMusic(MethodCall methodCall, MethodChannel.Result result) {
        TXAudioEffectManager.AudioMusicParam audioMusicParam = (TXAudioEffectManager.AudioMusicParam) new i().b((String) MethodUtils.getParamCanBeNull(methodCall, result, "musicParam"), TXAudioEffectManager.AudioMusicParam.class);
        this.mTXAudioEffectManager.setMusicObserver(audioMusicParam.f27776id, new V2TXMusicPlayObserverImpl());
        result.success(Boolean.valueOf(this.mTXAudioEffectManager.startPlayMusic(audioMusicParam)));
    }

    public void startPush(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        setFramework();
        result.success(Integer.valueOf(this.mPusher.startPush((String) MethodUtils.getMethodParams(methodCall, result, "url"))));
    }

    public void startScreenCapture(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.startScreenCapture()));
    }

    public void startVirtualCamera(MethodCall methodCall, MethodChannel.Result result) throws IOException {
        Bitmap bitmapDecodeStream;
        String str = (String) MethodUtils.getMethodParams(methodCall, result, "type");
        String str2 = (String) MethodUtils.getMethodParams(methodCall, result, "imageUrl");
        if (str.equals("network")) {
            new Thread() { // from class: com.tencent.live.plugin.V2TXLivePusherPlugin.1
                private byte _hellAccFlag_;
                final /* synthetic */ String val$imageUrl;

                public AnonymousClass1(String str22) {
                    str = str22;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws IOException {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(inputStream);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                        a.e(obj, bitmapDecodeStream2, "com/tencent/live/plugin/V2TXLivePusherPlugin$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                        V2TXLivePusherPlugin.this.mPusher.startVirtualCamera(bitmapDecodeStream2);
                    } catch (IOException e16) {
                        e16.toString();
                    }
                }
            }.start();
        } else {
            try {
                if (str22.startsWith("/")) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str22);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "startVirtualCamera", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                    bitmapDecodeStream = BitmapFactory.decodeFile((String) arrayList.get(0));
                    a.e(obj, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin", "startVirtualCamera", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                } else {
                    InputStream inputStreamOpen = this.mContext.getAssets().open(this.mFlutterAssets.getAssetFilePathByName(str22));
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(inputStreamOpen);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    a.d(obj2, arrayList2.toArray(), "com/tencent/live/plugin/V2TXLivePusherPlugin", "startVirtualCamera", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                    bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList2.get(0));
                    a.e(obj2, bitmapDecodeStream, "com/tencent/live/plugin/V2TXLivePusherPlugin", "startVirtualCamera", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                }
                this.mPusher.startVirtualCamera(bitmapDecodeStream);
            } catch (Exception e16) {
                e16.toString();
            }
        }
        result.success(null);
    }

    public void stopCamera(MethodCall methodCall, MethodChannel.Result result) {
        this.mPusher.stopCamera();
        result.success(0);
    }

    public void stopMicrophone(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.stopMicrophone()));
    }

    public void stopPlayMusic(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) MethodUtils.getParamCanBeNull(methodCall, result, d4.COL_ID)).intValue();
        this.mTXAudioEffectManager.setMusicObserver(iIntValue, null);
        this.mTXAudioEffectManager.stopPlayMusic(iIntValue);
        result.success(null);
    }

    public void stopPush(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.stopPush()));
    }

    public void stopScreenCapture(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.stopScreenCapture()));
    }

    public void stopVirtualCamera(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPusher.stopVirtualCamera()));
    }

    public void switchCamera(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mTXDeviceManager.switchCamera(((Boolean) MethodUtils.getMethodParams(methodCall, result, "isFrontCamera")).booleanValue())));
    }
}
