package com.tencent.live.view;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import com.tencent.live.utils.Logger;
import com.tencent.rtmp.ui.TXCloudVideoView;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class V2LiveRenderView implements PlatformView, MethodChannel.MethodCallHandler {
    private static final String TAG = "V2LiveRenderView";
    private MethodChannel mChannel;
    private Context mContext;
    private DestroyViewListener mListener;
    private BinaryMessenger mMessenger;
    private TXCloudVideoView mRemoteView;
    private int mViewId;

    public V2LiveRenderView(int i16, Context context, BinaryMessenger binaryMessenger, DestroyViewListener destroyViewListener) throws JSONException {
        Logger.premierPrint(2, "V2LiveRenderView, V2LiveRenderView create viewId:" + i16);
        this.mContext = context;
        this.mMessenger = binaryMessenger;
        this.mViewId = i16;
        TXCloudVideoView tXCloudVideoView = new TXCloudVideoView(context);
        this.mRemoteView = tXCloudVideoView;
        tXCloudVideoView.addVideoView(new TextureView(context));
        MethodChannel methodChannel = new MethodChannel(this.mMessenger, "tx_Live_video_view_" + this.mViewId);
        this.mChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.mListener = destroyViewListener;
    }

    private void destroyRenderView() throws JSONException {
        Logger.premierPrint(2, "V2LiveRenderView, V2LiveRenderView destroy viewId:" + this.mViewId);
        DestroyViewListener destroyViewListener = this.mListener;
        if (destroyViewListener != null) {
            destroyViewListener.onDestroy(this.mViewId);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.mRemoteView;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        Logger.premierPrint(2, "V2LiveRenderView, V2LiveRenderView( " + this.mViewId + ")onMethodCall -> method:" + methodCall.method + ", arguments:" + methodCall.arguments);
        String str = methodCall.method;
        str.getClass();
        if (str.equals("destroyRenderView")) {
            destroyRenderView();
        }
    }
}
