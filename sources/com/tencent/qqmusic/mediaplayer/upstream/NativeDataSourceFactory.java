package com.tencent.qqmusic.mediaplayer.upstream;

import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.NativeLibs;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class NativeDataSourceFactory {
    private static final String TAG = "NativeDataSourceFactory";
    private static final boolean soLoaded;

    static {
        boolean zLoadAll = NativeLibs.loadAll(Arrays.asList(NativeLibs.audioCommon, NativeLibs.formatDetector, NativeLibs.codecFactory, NativeLibs.decoderJni, NativeLibs.cppShared, NativeLibs.stlportShared, NativeLibs.xlog, NativeLibs.xFFmpeg));
        soLoaded = zLoadAll;
        if (zLoadAll) {
            return;
        }
        Logger.e(TAG, "[static initializer] failed to load so!");
    }

    public static INativeDataSource fileDataSource(final String str) {
        return new INativeDataSource() { // from class: com.tencent.qqmusic.mediaplayer.upstream.NativeDataSourceFactory.1
            @Override // com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource
            public AudioFormat.AudioType getAudioType() {
                return null;
            }

            @Override // com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource
            public long getNativeInstance() {
                if (!NativeDataSourceFactory.soLoaded) {
                    Logger.w(NativeDataSourceFactory.TAG, "[getNativeInstance] so not loaded properly!");
                    return 0L;
                }
                try {
                    return NativeDataSourceFactory.localFile(str, 0);
                } catch (Throwable th6) {
                    Logger.e(NativeDataSourceFactory.TAG, "[getNativeInstance] failed to create native data source!", th6);
                    return 0L;
                }
            }
        };
    }

    public static native long localFile(String str, int i16);

    public static INativeDataSource fileDataSource(final String str, final int i16) {
        return new INativeDataSource() { // from class: com.tencent.qqmusic.mediaplayer.upstream.NativeDataSourceFactory.2
            @Override // com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource
            public AudioFormat.AudioType getAudioType() {
                return null;
            }

            @Override // com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource
            public long getNativeInstance() {
                if (!NativeDataSourceFactory.soLoaded) {
                    Logger.w(NativeDataSourceFactory.TAG, "[getNativeInstance] so not loaded properly!");
                    return 0L;
                }
                try {
                    return NativeDataSourceFactory.localFile(str, i16 > 0 ? 1 : 0);
                } catch (Throwable th6) {
                    Logger.e(NativeDataSourceFactory.TAG, "[getNativeInstance] failed to create native data source!", th6);
                    return 0L;
                }
            }
        };
    }
}
