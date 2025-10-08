package com.tencent.xweb;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import gg5.w3;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class XWebExtendPluginClient extends com.tencent.xweb.compatible.a {
    public static final String NATIVE_VIEW_TYPE = "native_view";
    private static final String TAG = "XWebExtendPluginClient";
    private final HashMap<Integer, j2> mNativeViewClientMap = new HashMap<>();
    public WebView obj;

    public XWebExtendPluginClient(i2 i2Var) {
        super.init(i2Var);
    }

    @Override // com.tencent.xweb.compatible.a
    public void initPSWebView(com.tencent.xweb.pinus.sdk.WebView webView) {
        super.initPSWebView(webView);
    }

    public k2 onNativeViewReady(int i16) {
        return null;
    }

    public void onPluginDestroy(String str, int i16) {
        if (NATIVE_VIEW_TYPE.equals(str) && this.mNativeViewClientMap.containsKey(Integer.valueOf(i16))) {
            this.mNativeViewClientMap.get(Integer.valueOf(i16)).getClass();
            this.mNativeViewClientMap.remove(Integer.valueOf(i16));
        }
    }

    public void onPluginManagerDestroy() {
        w3.f(TAG, "[onPluginManagerDestroy]");
        Iterator<j2> it = this.mNativeViewClientMap.values().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        this.mNativeViewClientMap.clear();
    }

    public void onPluginReady(String str, int i16, SurfaceTexture surfaceTexture) {
    }

    public void onPluginReadyForGPUProcess(String str, int i16, Surface surface) {
    }

    public void onPluginScreenshotTaken(String str, int i16, Bitmap bitmap) {
    }

    public void onPluginSizeChanged(String str, int i16, int i17, int i18, SurfaceTexture surfaceTexture) {
        if (NATIVE_VIEW_TYPE.equals(str)) {
            if (!this.mNativeViewClientMap.containsKey(Integer.valueOf(i16))) {
                onNativeViewReady(i16);
                w3.c(TAG, "onPluginSizeChanged, onNativeViewReady return null");
                return;
            }
            this.mNativeViewClientMap.get(Integer.valueOf(i16)).a(i17, i18);
        }
        w3.f(TAG, "onPluginSizeChanged type:" + str + ", embedId:" + i16 + ", width:" + i17 + ", height:" + i18);
        if (surfaceTexture == null || i17 <= 0 || i18 <= 0) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(i17, i18);
    }

    public void onPluginSizeChangedForGPUProcess(String str, int i16, int i17, int i18, Surface surface) {
        if (NATIVE_VIEW_TYPE.equals(str)) {
            if (this.mNativeViewClientMap.containsKey(Integer.valueOf(i16))) {
                this.mNativeViewClientMap.get(Integer.valueOf(i16)).a(i17, i18);
            } else {
                onNativeViewReady(i16);
                w3.c(TAG, "onPluginSizeChanged onNativeViewReady return null");
            }
        }
    }

    public void onPluginTouch(String str, int i16, String str2) {
    }

    public void setPluginTextureScale(String str, int i16, float f16, float f17) {
        if (this.xwebType == 1) {
            this.psWebview.setPluginTextureScale(str, i16, f16, f17);
        }
    }

    public void takePluginScreenshot(String str, int i16) {
        if (this.xwebType == 1) {
            this.psWebview.takePluginScreenshot(str, i16);
        }
    }

    public void onPluginTouch(String str, int i16, MotionEvent motionEvent) {
        if (NATIVE_VIEW_TYPE.equals(str) && this.mNativeViewClientMap.containsKey(Integer.valueOf(i16))) {
            this.mNativeViewClientMap.get(Integer.valueOf(i16)).f204307a.dispatchTouchEvent(motionEvent);
        }
    }
}
