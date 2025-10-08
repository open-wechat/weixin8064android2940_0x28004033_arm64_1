package com.tencent.skyline.jni;

import android.graphics.Bitmap;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.skyline.SkylineLog;
import com.tencent.skyline.jni.ISkylineResourceLoader;

/* loaded from: classes8.dex */
public final class SkylineResourceLoader {
    private static final String TAG = "SkylineResourceLoader";
    public boolean isInit = true;
    private ISkylineResourceLoader mDelegate;

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeNotifyBitmapLoad(int i16, Bitmap bitmap, int i17, int i18);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeNotifyResourceLoad(long j16, byte[] bArr);

    public void init() {
        SkylineLog.i(TAG, APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        synchronized (this) {
            this.isInit = true;
        }
    }

    public void initResourceLoader(ISkylineResourceLoader iSkylineResourceLoader) {
        this.mDelegate = iSkylineResourceLoader;
    }

    public Bitmap loadBitmap(String str) {
        ISkylineResourceLoader iSkylineResourceLoader = this.mDelegate;
        if (iSkylineResourceLoader != null) {
            return iSkylineResourceLoader.loadBitmap(str);
        }
        return null;
    }

    public void loadBitmapAsync(final int i16, String str) {
        ISkylineResourceLoader iSkylineResourceLoader = this.mDelegate;
        if (iSkylineResourceLoader != null) {
            iSkylineResourceLoader.loadBitmapAsync(str, new ISkylineResourceLoader.BitmapLoadCallback() { // from class: com.tencent.skyline.jni.SkylineResourceLoader.2
                @Override // com.tencent.skyline.jni.ISkylineResourceLoader.BitmapLoadCallback
                public void onBitmapLoaded(Bitmap bitmap) {
                    if (bitmap != null) {
                        SkylineResourceLoader.this.nativeNotifyBitmapLoad(i16, bitmap, bitmap.getWidth(), bitmap.getHeight());
                        return;
                    }
                    SkylineLog skylineLog = SkylineLog.INSTANCE;
                    SkylineLog.e(SkylineResourceLoader.TAG, "requestId:" + i16 + " resource is null, return");
                    SkylineResourceLoader.this.nativeNotifyBitmapLoad(i16, null, 0, 0);
                }
            });
        } else {
            nativeNotifyBitmapLoad(i16, null, 0, 0);
        }
    }

    public byte[] loadResource(String str) {
        ISkylineResourceLoader iSkylineResourceLoader = this.mDelegate;
        return iSkylineResourceLoader != null ? iSkylineResourceLoader.loadResource(str) : new byte[0];
    }

    public void loadResourceAsync(final long j16, String str) {
        synchronized (this) {
            if (!this.isInit) {
                SkylineLog.w(TAG, "isInit is false, ignore");
                return;
            }
            ISkylineResourceLoader iSkylineResourceLoader = this.mDelegate;
            if (iSkylineResourceLoader != null) {
                iSkylineResourceLoader.loadResourceAsync(str, new ISkylineResourceLoader.ResourceLoadCallback() { // from class: com.tencent.skyline.jni.SkylineResourceLoader.1
                    @Override // com.tencent.skyline.jni.ISkylineResourceLoader.ResourceLoadCallback
                    public void onResourceLoaded(byte[] bArr) {
                        synchronized (SkylineResourceLoader.this) {
                            SkylineResourceLoader skylineResourceLoader = SkylineResourceLoader.this;
                            if (!skylineResourceLoader.isInit) {
                                SkylineLog.w(SkylineResourceLoader.TAG, "isInit is false, ignore");
                                return;
                            }
                            if (bArr == null) {
                                SkylineLog.e(SkylineResourceLoader.TAG, "resource is null, return");
                                SkylineResourceLoader.this.nativeNotifyResourceLoad(j16, new byte[0]);
                            } else {
                                skylineResourceLoader.nativeNotifyResourceLoad(j16, bArr);
                            }
                        }
                    }
                });
            } else {
                nativeNotifyResourceLoad(j16, new byte[0]);
            }
        }
    }

    public void release() {
        SkylineLog.i(TAG, "release");
        synchronized (this) {
            this.isInit = false;
        }
    }
}
