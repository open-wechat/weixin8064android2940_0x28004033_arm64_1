package com.tencent.qqmusic.mediaplayer;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mars.Mars;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes11.dex */
public enum NativeLibs {
    nlog("NLog", 1),
    audioCommon("audio_common", 1),
    QmNativeDataSource("QmNativeDataSource", 1),
    formatDetector("FormatDetector", 1),
    codecFactory("codec_factory", 3),
    decoderJni("qqmusic_decoder_jni", 3),
    xFFmpeg("xffmpeg", 3),
    cppShared("c++_shared", 3),
    stlportShared("stlport_shared", 3),
    xlog(Mars.libMarsXlog, 3);

    private static final SparseArray<String> SUFFIX;
    private static final String TAG = "NativeLibs";
    private boolean mHasLoadSoSuccess;
    private final String name;
    private final long supportedAbi;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        SUFFIX = sparseArray;
        sparseArray.put(1, "");
        sparseArray.put(2, "");
    }

    NativeLibs(String str, long j16) {
        this.name = str;
        this.supportedAbi = j16;
    }

    public static boolean loadAll(NativeLibs... nativeLibsArr) {
        return loadAll(Arrays.asList(nativeLibsArr));
    }

    private boolean loadLibrary(String str) {
        boolean zLoad = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Logger.i(TAG, "[loadLibrary] loading: " + str);
            zLoad = AudioPlayerConfigure.getSoLibraryLoader().load(str);
        } catch (Throwable th6) {
            Logger.e(TAG, "[loadLibrary] failed: " + str, th6);
        }
        if (zLoad) {
            Logger.i(TAG, "[loadLibrary] succeed: " + str);
        } else {
            Logger.e(TAG, "[loadLibrary] failed: " + str);
        }
        return zLoad;
    }

    public String getName() {
        return this.name;
    }

    public boolean load() {
        if (this.mHasLoadSoSuccess) {
            return true;
        }
        boolean zLoadLibrary = loadLibrary(getName());
        this.mHasLoadSoSuccess = zLoadLibrary;
        return zLoadLibrary;
    }

    public boolean supportAbi(int i16) {
        long j16 = i16;
        return (this.supportedAbi & j16) == j16;
    }

    public static boolean loadAll(Iterable<NativeLibs> iterable) {
        Iterator<NativeLibs> it = iterable.iterator();
        while (it.hasNext()) {
            if (!it.next().load()) {
                return false;
            }
        }
        return true;
    }
}
