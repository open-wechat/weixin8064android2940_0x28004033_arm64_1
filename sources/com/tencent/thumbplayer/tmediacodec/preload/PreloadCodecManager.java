package com.tencent.thumbplayer.tmediacodec.preload;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.thumbplayer.tmediacodec.TCodecManager;
import com.tencent.thumbplayer.tmediacodec.TMediaCodec;
import com.tencent.thumbplayer.tmediacodec.preload.glrender.OutputSurface;
import com.tencent.thumbplayer.tmediacodec.reuse.ReusePolicy;
import com.tencent.thumbplayer.tmediacodec.util.LogUtils;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;
import java.util.Set;

/* loaded from: classes13.dex */
public final class PreloadCodecManager {
    private static final String TAG = "PreloadCodecManager";
    private boolean mIsPreloaded;

    private MediaFormat getPreloadMediaFormat(String str) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        ReusePolicy reusePolicy = TCodecManager.getInstance().getReusePolicy();
        int i16 = reusePolicy.initWidth;
        int i17 = reusePolicy.initHeight;
        int iMax = Math.max(0, TUtils.getCodecMaxInputSize(str, i16, i17));
        mediaFormat.setInteger("width", 1);
        mediaFormat.setInteger("height", 1);
        mediaFormat.setInteger("rotation-degrees", 0);
        mediaFormat.setInteger("max-input-size", Math.max(iMax, 0));
        mediaFormat.setInteger("max-width", i16);
        mediaFormat.setInteger("max-height", i17);
        return mediaFormat;
    }

    private Surface getSurface() {
        return new OutputSurface(1, 1).getSurface();
    }

    public static boolean isInvalidMimeType(String str) {
        return TextUtils.equals(str, "video/avc") || TextUtils.equals(str, "video/hevc");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void preloadCodecByMimeType(String str) {
        Surface surface = getSurface();
        if (surface == null) {
            LogUtils.w(TAG, "preloadCodecByMimeType sampleMimeType:" + str + " failed...");
            return;
        }
        try {
            TMediaCodec tMediaCodecCreateDecoderByType = TMediaCodec.createDecoderByType(str);
            tMediaCodecCreateDecoderByType.configure(getPreloadMediaFormat(str), surface, (MediaCrypto) null, 0);
            tMediaCodecCreateDecoderByType.start();
            tMediaCodecCreateDecoderByType.stop();
            tMediaCodecCreateDecoderByType.release();
            LogUtils.d(TAG, "preloadCodecByMimeType sampleMimeType:" + str + " surface:" + surface + " success");
        } catch (Throwable th6) {
            LogUtils.w(TAG, "preloadCodecByMimeType sampleMimeType:" + str + " exception...", th6);
        }
    }

    public final void preload(final Set<String> set) {
        if (!this.mIsPreloaded) {
            ThreadManager.execute(new Runnable() { // from class: com.tencent.thumbplayer.tmediacodec.preload.PreloadCodecManager.1
                @Override // java.lang.Runnable
                public void run() {
                    for (String str : set) {
                        if (PreloadCodecManager.isInvalidMimeType(str)) {
                            PreloadCodecManager.this.preloadCodecByMimeType(str);
                        }
                    }
                }
            });
            return;
        }
        LogUtils.w(TAG, "preload codec return, for isPreload:" + this.mIsPreloaded + " apiLevel:" + Build.VERSION.SDK_INT);
    }
}
