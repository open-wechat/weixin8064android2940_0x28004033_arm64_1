package com.tencent.qqmusic.mediaplayer.util;

import com.tencent.qqmusic.mediaplayer.AudioPlayerConfigure;
import com.tencent.qqmusic.mediaplayer.NativeLibs;

/* loaded from: classes11.dex */
public class Util4NativeCommon {
    private static final String TAG = "Util4NativeCommon";

    static {
        try {
            AudioPlayerConfigure.getSoLibraryLoader().load(NativeLibs.audioCommon.getName());
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
        }
    }

    public static native boolean isSupportARMv7();

    public static native boolean isSupportNeon();
}
