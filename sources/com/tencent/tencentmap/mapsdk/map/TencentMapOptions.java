package com.tencent.tencentmap.mapsdk.map;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public class TencentMapOptions {
    public static final int GL_MAP_VIEW = 0;
    public static final int MAP_RENDER_LAYER = 2;
    public static final int TEXTURE_MAP_VIEW = 1;
    private Object mExtSurface;
    private int mExtSurfaceHeight;
    private int mExtSurfaceWidth;
    private Object mProtocolDataDesc;
    private int mProtocolFrom;
    private String mSubId;
    private String mSubKey;
    private TencentMap.OnAuthResultCallback onAuthResultCallback;
    private int mMapType = 0;
    private boolean enableHandDrawMap = false;
    private boolean isMutipleInfowindowEnabled = false;
    private boolean enableMSAA = false;
    private boolean enableLogger = false;

    @Deprecated
    public TencentMapOptions enableHandDrawMap(boolean z16) {
        setHandDrawMapEnable(z16);
        return this;
    }

    public boolean enableMSAA() {
        return this.enableMSAA;
    }

    public Object getExtSurface() {
        return this.mExtSurface;
    }

    public final int getExtSurfaceHeight() {
        return this.mExtSurfaceHeight;
    }

    public final int getExtSurfaceWidth() {
        return this.mExtSurfaceWidth;
    }

    public int getMapType() {
        return this.mMapType;
    }

    public TencentMap.OnAuthResultCallback getOnAuthResultCallback() {
        return this.onAuthResultCallback;
    }

    public final Object getProtocolDataDesc() {
        return this.mProtocolDataDesc;
    }

    public final int getProtocolFrom() {
        return this.mProtocolFrom;
    }

    public final String getSubId() {
        return this.mSubId;
    }

    public final String getSubKey() {
        return this.mSubKey;
    }

    public boolean isEnableLogger() {
        return this.enableLogger;
    }

    public boolean isHandDrawMapEnable() {
        return this.enableHandDrawMap;
    }

    public boolean isMutipleInfowindowEnabled() {
        return this.isMutipleInfowindowEnabled;
    }

    public void setEnableLogger(boolean z16) {
        this.enableLogger = z16;
    }

    public void setEnableMSAA(boolean z16) {
        this.enableMSAA = z16;
    }

    public void setExtSurface(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture) && !(obj instanceof SurfaceHolder)) {
            throw new IllegalArgumentException("Parameter Surface should be Surface,SurfaceTexture or SurfaceHolder");
        }
        this.mExtSurface = obj;
    }

    public final void setExtSurfaceDimension(int i16, int i17) {
        this.mExtSurfaceWidth = i16;
        this.mExtSurfaceHeight = i17;
    }

    public void setHandDrawMapEnable(boolean z16) {
        this.enableHandDrawMap = z16;
    }

    public void setMapType(int i16) {
        if (i16 < 0 || i16 > 2) {
            return;
        }
        this.mMapType = i16;
    }

    public void setMutipleInfowindowEnabled(boolean z16) {
        this.isMutipleInfowindowEnabled = z16;
    }

    public void setOnAuthResultCallback(TencentMap.OnAuthResultCallback onAuthResultCallback) {
        this.onAuthResultCallback = onAuthResultCallback;
    }

    public final void setServiceProtocol(int i16, Object obj) {
        this.mProtocolFrom = i16;
        this.mProtocolDataDesc = obj;
    }

    public final void setSubInfo(String str, String str2) {
        this.mSubId = str2;
        this.mSubKey = str;
    }
}
