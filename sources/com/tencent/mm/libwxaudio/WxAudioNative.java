package com.tencent.mm.libwxaudio;

import android.content.res.AssetManager;

/* loaded from: classes8.dex */
public class WxAudioNative {
    public static int INIT_ERROR = -1002;
    public static int NEW_WXAUDIO_ERROR = -1000;
    public static int REPEAT_WXAUDIO_ERROR = -1001;
    public static String TAG = "MicroMsg.WebAudio.WxAudioNative";
    private boolean initCallBackFlag = false;
    volatile long mNativeInst;

    public interface NativeAudioPcmCallback {
        void onPcmCallback(String str, byte[] bArr, int i16, int i17, int i18, int i19);
    }

    public interface NativeCallBackInterface {
        public static final String KEY_GET_FILE_PATH_CACHE_DIR = "CACHE_DIR";

        String getFilePath(String str);

        void onCallBack(long j16, String str);
    }

    public WxAudioNative(long j16, long j17, long j18) {
        this.mNativeInst = 0L;
        this.mNativeInst = initBindingWxAudio(j16, j17, j18);
    }

    private native void destroyBindingWxAudio(long j16);

    public static native void forcePauseAllPlayer(long j16, boolean z16);

    public static native void forceResumeAllPlayer(long j16, boolean z16);

    public static native void initAndroidAssetMgr(AssetManager assetManager);

    private native long initBindingWxAudio(long j16, long j17, long j18);

    private native int initCallBack(long j16, NativeCallBackInterface nativeCallBackInterface);

    public static native void registerAudioPcmCallback(long j16, NativeAudioPcmCallback nativeAudioPcmCallback);

    private native void setJsAsyncCall(long j16, long j17);

    public static native void setMute(long j16, boolean z16);

    private native void testBindingWxAudio(long j16);

    public static native void unregisterAudioPcmCallback(long j16);

    private native void updateNativeInterface(long j16, long j17);

    public int InitCallBack(final NativeCallBackInterface nativeCallBackInterface) {
        if (this.mNativeInst == -1) {
            return NEW_WXAUDIO_ERROR;
        }
        if (this.initCallBackFlag) {
            return REPEAT_WXAUDIO_ERROR;
        }
        int iInitCallBack = initCallBack(this.mNativeInst, new NativeCallBackInterface(this) { // from class: com.tencent.mm.libwxaudio.WxAudioNative.1
            @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
            public String getFilePath(String str) {
                return nativeCallBackInterface.getFilePath(str);
            }

            @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
            public void onCallBack(long j16, String str) {
                nativeCallBackInterface.onCallBack(j16, str);
            }
        });
        if (iInitCallBack != 0) {
            return INIT_ERROR;
        }
        this.initCallBackFlag = true;
        return iInitCallBack;
    }

    public void destroyWebAudioContext() {
        if (this.mNativeInst != -1 && this.initCallBackFlag) {
            this.initCallBackFlag = false;
            destroyBindingWxAudio(this.mNativeInst);
            this.mNativeInst = -1L;
        }
    }

    public void forcePauseAllPlayer(boolean z16) {
        if (this.mNativeInst == -1) {
            return;
        }
        forcePauseAllPlayer(this.mNativeInst, z16);
    }

    public void forceResumeAllPlayer(boolean z16) {
        if (this.mNativeInst == -1) {
            return;
        }
        forceResumeAllPlayer(this.mNativeInst, z16);
    }

    public void registerAudioPcmCallback(NativeAudioPcmCallback nativeAudioPcmCallback) {
        if (this.mNativeInst == -1) {
            return;
        }
        registerAudioPcmCallback(this.mNativeInst, nativeAudioPcmCallback);
    }

    public int setJsAsyncCall(long j16) {
        if (this.mNativeInst == -1) {
            return NEW_WXAUDIO_ERROR;
        }
        setJsAsyncCall(this.mNativeInst, j16);
        return 0;
    }

    public void setMute(boolean z16) {
        if (this.mNativeInst == -1) {
            return;
        }
        setMute(this.mNativeInst, z16);
    }

    public void testBind() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingWxAudio(this.mNativeInst);
    }

    public void unregisterAudioPcmCallback() {
        if (this.mNativeInst == -1) {
            return;
        }
        unregisterAudioPcmCallback(this.mNativeInst);
    }

    public void update(long j16) {
        if (this.mNativeInst == -1) {
            return;
        }
        updateNativeInterface(this.mNativeInst, j16);
    }

    public void forcePauseAllPlayer() {
        forcePauseAllPlayer(true);
    }
}
