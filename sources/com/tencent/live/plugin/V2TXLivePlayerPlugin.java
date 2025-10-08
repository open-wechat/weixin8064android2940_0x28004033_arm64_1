package com.tencent.live.plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.live.TXLivePluginDef;
import com.tencent.live.utils.AndroidUtils;
import com.tencent.live.utils.EnumUtils;
import com.tencent.live.utils.Logger;
import com.tencent.live.utils.MethodUtils;
import com.tencent.live.view.V2LiveRenderViewFactory;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePlayer;
import com.tencent.live2.V2TXLivePlayerObserver;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.live2.impl.V2TXLivePlayerImpl;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class V2TXLivePlayerPlugin implements MethodChannel.MethodCallHandler {
    private static final String TAG = "V2TXLivePlayerPlugin";
    private static final int TC_COMPONENT_PUSHER = 1;
    private static final int TC_FRAMEWORK_LIVE = 23;
    private MethodChannel mChannel;
    private Context mContext;
    private String mIdentifier;
    private BinaryMessenger mMessenger;
    private V2TXLivePlayer mPlayer;
    private Surface mSurface;
    private TextureRegistry.SurfaceTextureEntry mSurfaceTextureEntry;
    private V2LiveRenderViewFactory mTXRenderViewFactory;
    private TextureRegistry mTextureRegistry;
    private int mRenderWidth = 0;
    private int mRenderHeight = 0;
    private int mVideoWidth = 0;
    private int mVideoHeight = 0;

    public class V2TXLivePlayerObserverImpl extends V2TXLivePlayerObserver {
        public V2TXLivePlayerObserverImpl() {
        }

        public void invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType v2TXLivePlayerObserverType, Map map) {
            v2TXLivePlayerObserverType.getName();
            HashMap map2 = new HashMap();
            map2.put("type", v2TXLivePlayerObserverType.getName());
            if (map != null) {
                map2.put("params", map);
            }
            V2TXLivePlayerPlugin.this.mChannel.invokeMethod("onPlayerListener", map2);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onAudioLoading(V2TXLivePlayer v2TXLivePlayer, Bundle bundle) {
            HashMap map = new HashMap();
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onAudioLoading"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onAudioPlaying(V2TXLivePlayer v2TXLivePlayer, boolean z16, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("firstPlay", Boolean.valueOf(z16));
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onAudioPlaying"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onConnected(V2TXLivePlayer v2TXLivePlayer, Bundle bundle) {
            HashMap map = new HashMap();
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onConnected"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onError(V2TXLivePlayer v2TXLivePlayer, int i16, String str, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(i16));
            map.put("errMsg", str);
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onError"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onPlayoutVolumeUpdate(V2TXLivePlayer v2TXLivePlayer, int i16) {
            HashMap map = new HashMap();
            map.put("volume", Integer.valueOf(i16));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onPlayoutVolumeUpdate"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onReceiveSeiMessage(V2TXLivePlayer v2TXLivePlayer, int i16, byte[] bArr) {
            HashMap map = new HashMap();
            map.put("payloadType", Integer.valueOf(i16));
            map.put("data", bArr);
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onReceiveSeiMessage"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onRenderVideoFrame(V2TXLivePlayer v2TXLivePlayer, V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame) {
            HashMap map = new HashMap();
            map.put("videoFrame", MethodUtils.handleVideoFrame(v2TXLiveVideoFrame));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onRenderVideoFrame"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onSnapshotComplete(V2TXLivePlayer v2TXLivePlayer, Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            HashMap map = new HashMap();
            map.put("image", byteArray);
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onSnapshotComplete"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onStatisticsUpdate(V2TXLivePlayer v2TXLivePlayer, V2TXLiveDef.V2TXLivePlayerStatistics v2TXLivePlayerStatistics) {
            HashMap map = new HashMap();
            map.put("appCpu", Integer.valueOf(v2TXLivePlayerStatistics.appCpu));
            map.put("systemCpu", Integer.valueOf(v2TXLivePlayerStatistics.systemCpu));
            map.put("width", Integer.valueOf(v2TXLivePlayerStatistics.width));
            map.put("height", Integer.valueOf(v2TXLivePlayerStatistics.height));
            map.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Integer.valueOf(v2TXLivePlayerStatistics.fps));
            map.put("videoBitrate", Integer.valueOf(v2TXLivePlayerStatistics.videoBitrate));
            map.put("audioBitrate", Integer.valueOf(v2TXLivePlayerStatistics.audioBitrate));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onStatisticsUpdate"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onVideoLoading(V2TXLivePlayer v2TXLivePlayer, Bundle bundle) {
            HashMap map = new HashMap();
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onVideoLoading"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onVideoPlaying(V2TXLivePlayer v2TXLivePlayer, boolean z16, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("firstPlay", Boolean.valueOf(z16));
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onVideoPlaying"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onVideoResolutionChanged(V2TXLivePlayer v2TXLivePlayer, int i16, int i17) {
            if (i16 != V2TXLivePlayerPlugin.this.mVideoWidth || i17 != V2TXLivePlayerPlugin.this.mVideoHeight) {
                V2TXLivePlayerPlugin.this.mVideoWidth = i16;
                V2TXLivePlayerPlugin.this.mVideoHeight = i17;
                V2TXLivePlayerPlugin.this.updateDefaultBufferSize();
            }
            HashMap map = new HashMap();
            map.put("width", Integer.valueOf(i16));
            map.put("height", Integer.valueOf(i17));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onVideoResolutionChanged"), map);
        }

        @Override // com.tencent.live2.V2TXLivePlayerObserver
        public void onWarning(V2TXLivePlayer v2TXLivePlayer, int i16, String str, Bundle bundle) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(i16));
            map.put("errMsg", str);
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, AndroidUtils.getMapByBundle(bundle));
            invokeListener(TXLivePluginDef.V2TXLivePlayerObserverType.getByName("onWarning"), map);
        }
    }

    public V2TXLivePlayerPlugin(String str, BinaryMessenger binaryMessenger, Context context, V2LiveRenderViewFactory v2LiveRenderViewFactory, TextureRegistry textureRegistry) {
        this.mMessenger = binaryMessenger;
        this.mIdentifier = str;
        this.mContext = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "player_" + this.mIdentifier);
        this.mChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        V2TXLivePlayerImpl v2TXLivePlayerImpl = new V2TXLivePlayerImpl(this.mContext);
        this.mPlayer = v2TXLivePlayerImpl;
        v2TXLivePlayerImpl.setObserver(new V2TXLivePlayerObserverImpl());
        this.mTXRenderViewFactory = v2LiveRenderViewFactory;
        this.mTextureRegistry = textureRegistry;
    }

    private void setFramework() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(HostConstants.FRAMEWORK_APPID, 23);
            jSONObject.put("component", 1);
            this.mPlayer.setProperty(V2TXLiveDefInner.TXLivePropertyKey.kV2SetFramework, jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void updateDefaultBufferSize() {
        int i16;
        int i17;
        int i18;
        Logger.playerPrint(this.mPlayer, 2, "V2TXLivePlayerPlugin, updateDefaultBufferSize: mRenderWidth-" + this.mRenderWidth + ", mRenderHeight-" + this.mRenderHeight + ", mVideoWidth-" + this.mVideoWidth + ", mVideoHeight-" + this.mVideoHeight);
        if (this.mSurfaceTextureEntry != null && (i16 = this.mRenderHeight) > 0 && (i17 = this.mRenderWidth) > 0) {
            int i19 = this.mVideoWidth;
            float fMax = 1.0f;
            if (i19 > 0 && (i18 = this.mVideoHeight) > 0) {
                fMax = Math.max(Math.max(i18 / i16, i19 / i17), 1.0f);
            }
            this.mSurfaceTextureEntry.surfaceTexture().setDefaultBufferSize((int) (this.mRenderWidth * fMax), (int) (this.mRenderHeight * fMax));
        }
    }

    public void destroy() {
        this.mPlayer.setObserver(null);
        this.mChannel.setMethodCallHandler(null);
        this.mSurface = null;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.mSurfaceTextureEntry;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
            this.mSurfaceTextureEntry = null;
        }
    }

    public void enableObserveVideoFrame(MethodCall methodCall, MethodChannel.Result result) {
        boolean zBooleanValue = ((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue();
        int iIntValue = ((Integer) MethodUtils.getMethodParams(methodCall, result, "pixelFormat")).intValue();
        int iIntValue2 = ((Integer) MethodUtils.getMethodParams(methodCall, result, "bufferType")).intValue();
        result.success(Integer.valueOf(this.mPlayer.enableObserveVideoFrame(zBooleanValue, EnumUtils.getV2TXLivePixelFormat(iIntValue), EnumUtils.getV2TXLiveBufferType(iIntValue2))));
    }

    public void enablePictureInPicture(MethodCall methodCall, MethodChannel.Result result) {
        Logger.playerPrint(this.mPlayer, 4, "V2TXLivePlayerPlugin, Not support PictureInPicture");
        result.success(-4);
    }

    public void enableReceiveSeiMessage(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.enableReceiveSeiMessage(((Boolean) MethodUtils.getMethodParams(methodCall, result, "enable")).booleanValue(), ((Integer) MethodUtils.getMethodParams(methodCall, result, "payloadType")).intValue())));
    }

    public void enableVolumeEvaluation(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.enableVolumeEvaluation(((Integer) MethodUtils.getMethodParams(methodCall, result, "intervalMs")).intValue())));
    }

    public void getTextureId(MethodCall methodCall, MethodChannel.Result result) {
        Logger.playerPrint(this.mPlayer, 2, "V2TXLivePlayerPlugin, getTextureId: method-" + methodCall.method + ", arguments-" + methodCall.arguments);
        if (this.mSurfaceTextureEntry == null) {
            this.mSurfaceTextureEntry = this.mTextureRegistry.createSurfaceTexture();
        }
        long jId = this.mSurfaceTextureEntry.id();
        this.mSurface = new Surface(this.mSurfaceTextureEntry.surfaceTexture());
        updateDefaultBufferSize();
        this.mPlayer.setProperty(V2TXLiveDefInner.TXLivePropertyKey.kV2SetSurface, this.mSurface);
        Logger.playerPrint(this.mPlayer, 2, "V2TXLivePlayerPlugin, getTextureId: " + jId);
        result.success(Long.valueOf(jId));
    }

    public void isPlaying(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.isPlaying()));
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Logger.playerPrint(this.mPlayer, 2, "V2TXLivePlayerPlugin, onMethodCall -> method:" + methodCall.method + ", arguments:" + methodCall.arguments);
        try {
            V2TXLivePlayerPlugin.class.getDeclaredMethod(methodCall.method, MethodCall.class, MethodChannel.Result.class).invoke(this, methodCall, result);
        } catch (IllegalAccessException e16) {
            Logger.playerPrint(this.mPlayer, 4, "V2TXLivePlayerPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e16);
        } catch (NoSuchMethodException e17) {
            Logger.playerPrint(this.mPlayer, 4, "V2TXLivePlayerPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e17);
        } catch (Exception e18) {
            Logger.playerPrint(this.mPlayer, 4, "V2TXLivePlayerPlugin, method=" + methodCall.method + "|arguments=" + methodCall.arguments + "|error=" + e18);
        }
    }

    public void pauseAudio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.pauseAudio()));
    }

    public void pauseVideo(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.pauseVideo()));
    }

    public void resumeAudio(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.resumeAudio()));
    }

    public void resumeVideo(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.resumeVideo()));
    }

    public void setCacheParams(MethodCall methodCall, MethodChannel.Result result) throws NumberFormatException {
        result.success(Integer.valueOf(this.mPlayer.setCacheParams(Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "minTime")), Float.parseFloat((String) MethodUtils.getMethodParams(methodCall, result, "maxTime")))));
    }

    public void setObserver(V2TXLivePlayerObserver v2TXLivePlayerObserver) {
    }

    public void setPlayoutVolume(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.setPlayoutVolume(((Integer) MethodUtils.getMethodParams(methodCall, result, "volume")).intValue())));
    }

    public void setProperty(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        result.success(Integer.valueOf(this.mPlayer.setProperty((String) MethodUtils.getMethodParams(methodCall, result, "key"), MethodUtils.getMethodParams(methodCall, result, "value"))));
    }

    public void setRenderFillMode(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.setRenderFillMode(EnumUtils.getV2TXLiveFillMode(((Integer) MethodUtils.getMethodParams(methodCall, result, "mode")).intValue()))));
    }

    public void setRenderRotation(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.setRenderRotation(EnumUtils.getV2TXLiveRotation(((Integer) MethodUtils.getMethodParams(methodCall, result, "rotation")).intValue()))));
    }

    public int setRenderView(MethodCall methodCall, MethodChannel.Result result) {
        int renderView = this.mPlayer.setRenderView((TXCloudVideoView) this.mTXRenderViewFactory.getViewById(((Integer) MethodUtils.getMethodParams(methodCall, result, d4.COL_ID)).intValue()).getView());
        result.success(Integer.valueOf(renderView));
        return renderView;
    }

    public void setTextureSize(MethodCall methodCall, MethodChannel.Result result) {
        Logger.playerPrint(this.mPlayer, 2, "V2TXLivePlayerPlugin, setTextureSize: method-" + methodCall.method + ", arguments-" + methodCall.arguments);
        Double d16 = (Double) methodCall.argument("width");
        Double d17 = (Double) methodCall.argument("height");
        if (d16 == null || d17 == null || d16.doubleValue() <= 0.0d || d17.doubleValue() <= 0.0d) {
            result.success(null);
            return;
        }
        if (this.mRenderWidth == d16.intValue() && this.mRenderHeight == d17.intValue()) {
            result.success(null);
            return;
        }
        this.mRenderWidth = d16.intValue();
        this.mRenderHeight = d17.intValue();
        updateDefaultBufferSize();
        result.success(null);
    }

    public void showDebugView(MethodCall methodCall, MethodChannel.Result result) {
        this.mPlayer.showDebugView(((Boolean) MethodUtils.getMethodParams(methodCall, result, "isShow")).booleanValue());
        result.success(0);
    }

    public void snapshot(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.snapshot()));
    }

    public void startLivePlay(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        setFramework();
        result.success(Integer.valueOf(this.mPlayer.startLivePlay((String) MethodUtils.getMethodParams(methodCall, result, "url"))));
    }

    public void stopPlay(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Integer.valueOf(this.mPlayer.stopPlay()));
    }
}
