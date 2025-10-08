package com.tencent.qqmusic.mediaplayer;

import com.tencent.cso.CsoLoader;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class AudioPlayerConfigure {
    private static final String LIB_PREFIX = "lib";
    private static final String LIB_SUFFIX = ".so";
    private static final String TAG = "AudioPlayerConfigure";
    static ISoLibraryLoader mISoLibraryLoader = new ISoLibraryLoader() { // from class: com.tencent.qqmusic.mediaplayer.AudioPlayerConfigure.1
        private byte _hellAccFlag_;

        @Override // com.tencent.qqmusic.mediaplayer.ISoLibraryLoader
        public String findLibPath(String str) {
            if (!str.startsWith("lib")) {
                str = "lib".concat(str);
            }
            return !str.endsWith(AudioPlayerConfigure.LIB_SUFFIX) ? str.concat(AudioPlayerConfigure.LIB_SUFFIX) : str;
        }

        @Override // com.tencent.qqmusic.mediaplayer.ISoLibraryLoader
        public boolean load(String str) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/qqmusic/mediaplayer/AudioPlayerConfigure$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/qqmusic/mediaplayer/AudioPlayerConfigure$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            return true;
        }
    };
    static int minAudioTrackWaitTimeMs = 300;
    private static IAudioTrackCreator sAudioTrackCreator;
    private static boolean sIsNlogEnabled;

    /* renamed from: com.tencent.qqmusic.mediaplayer.AudioPlayerConfigure$1 */
    /* loaded from: classes10.dex */
    public static class AnonymousClass1 implements ISoLibraryLoader {
        private byte _hellAccFlag_;

        @Override // com.tencent.qqmusic.mediaplayer.ISoLibraryLoader
        public String findLibPath(String str) {
            if (!str.startsWith("lib")) {
                str = "lib".concat(str);
            }
            return !str.endsWith(AudioPlayerConfigure.LIB_SUFFIX) ? str.concat(AudioPlayerConfigure.LIB_SUFFIX) : str;
        }

        @Override // com.tencent.qqmusic.mediaplayer.ISoLibraryLoader
        public boolean load(String str) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/qqmusic/mediaplayer/AudioPlayerConfigure$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/qqmusic/mediaplayer/AudioPlayerConfigure$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            return true;
        }
    }

    public static boolean enableNativeLog(String str) {
        return enableNativeLog(NativeLibs.nlog.getName(), str);
    }

    private static byte[] findLibPath(byte[] bArr) {
        return mISoLibraryLoader.findLibPath(new String(bArr)).getBytes();
    }

    public static IAudioTrackCreator getAudioTrackCreator() {
        return sAudioTrackCreator;
    }

    public static ISoLibraryLoader getSoLibraryLoader() {
        return mISoLibraryLoader;
    }

    public static void setAudioTrackCreator(IAudioTrackCreator iAudioTrackCreator) {
        sAudioTrackCreator = iAudioTrackCreator;
    }

    public static void setAudioTrackMinWaitTimeMs(int i16) {
        minAudioTrackWaitTimeMs = i16;
    }

    public static void setLog(ILog iLog) {
        if (iLog != null) {
            iLog.i(TAG, "QQMusicAudioPlayer codec version:1.30.19");
        }
        Logger.setLog(iLog);
    }

    public static void setSoLibraryLoader(ISoLibraryLoader iSoLibraryLoader) {
        if (iSoLibraryLoader != null) {
            mISoLibraryLoader = iSoLibraryLoader;
        }
    }

    public static boolean enableNativeLog(String str, String str2) {
        if (sIsNlogEnabled) {
            return true;
        }
        String strFindLibPath = getSoLibraryLoader().findLibPath(str);
        Logger.i(TAG, "[enableNativeLog] loading log lib: " + strFindLibPath);
        boolean z16 = str2 == null;
        if (NLog.init(str, str2, 0) && NativeLog.init(strFindLibPath) == 0) {
            sIsNlogEnabled = true;
            NLog.setWriteCallback(z16);
            Logger.i(TAG, "[enableNativeLog] succeed");
        } else {
            Logger.e(TAG, "[enableNativeLog] failed");
        }
        return sIsNlogEnabled;
    }
}
