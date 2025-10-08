package com.tencent.qqmusic.mediaplayer.utils;

import android.media.AudioTrack;
import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.AudioRecognition;
import com.tencent.qqmusic.mediaplayer.audioplaylist.AudioPlayListItemInfo;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.seektable.NativeSeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.TrackDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;

/* loaded from: classes11.dex */
public class AudioUtil {
    private static final int DEFAULT_DECODE_BUFFER_SIZE = 8192;
    private static final String TAG = "AudioUtil";

    public static int getDecodeBufferSize(NativeDecoder nativeDecoder) {
        AudioInformation audioInformation = nativeDecoder.getAudioInformation();
        int minBufferSize = (audioInformation == null || audioInformation.getAudioType() != AudioFormat.AudioType.FLAC) ? 0 : (int) nativeDecoder.getMinBufferSize();
        if (minBufferSize <= 0) {
            return 8192;
        }
        return minBufferSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getDecodeBufferSizeForPlay(com.tencent.qqmusic.mediaplayer.codec.NativeDecoder r6) {
        /*
            int r0 = getDecodeBufferSize(r6)
            com.tencent.qqmusic.mediaplayer.AudioInformation r6 = r6.getAudioInformation()
            if (r6 == 0) goto L43
            com.tencent.qqmusic.mediaplayer.AudioFormat$AudioType r1 = r6.getAudioType()
            com.tencent.qqmusic.mediaplayer.AudioFormat$AudioType r2 = com.tencent.qqmusic.mediaplayer.AudioFormat.AudioType.FLAC
            if (r1 != r2) goto L13
            goto L43
        L13:
            int r1 = r6.getChannels()
            r2 = 2
            r3 = 1
            if (r1 != r3) goto L1d
            r1 = 4
            goto L2f
        L1d:
            r4 = 12
            if (r1 != r2) goto L23
        L21:
            r1 = r4
            goto L2f
        L23:
            r5 = 6
            if (r1 != r5) goto L29
            r1 = 252(0xfc, float:3.53E-43)
            goto L2f
        L29:
            r5 = 8
            if (r1 != r5) goto L21
            r1 = 1020(0x3fc, float:1.43E-42)
        L2f:
            int r4 = r6.getBitDepth()
            if (r4 != r3) goto L36
            r2 = 3
        L36:
            long r3 = r6.getSampleRate()
            int r6 = (int) r3
            int r6 = android.media.AudioTrack.getMinBufferSize(r6, r1, r2)
            int r0 = java.lang.Math.max(r6, r0)
        L43:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.utils.AudioUtil.getDecodeBufferSizeForPlay(com.tencent.qqmusic.mediaplayer.codec.NativeDecoder):int");
    }

    public static NativeDecoder getDecoder(String str, boolean z16, long j16, long j17) {
        return z16 ? getDecoderFromTrack(str, j16, j17) : AudioRecognition.getDecoderFormFile(str);
    }

    public static NativeDecoder getDecoderFromTrack(String str, long j16, long j17) {
        if (TextUtils.isEmpty(str) || j16 >= j17) {
            return null;
        }
        NativeDecoder nativeDecoder = new NativeDecoder();
        TrackInfo trackInfo = new TrackInfo(AudioPlayListItemInfo.TYPE_CUE);
        trackInfo.setFilePath(str);
        trackInfo.setStartPosition(j16);
        trackInfo.setEndPostion(j17);
        try {
            TrackDataSource trackDataSource = new TrackDataSource(trackInfo);
            if (nativeDecoder.init(trackDataSource) != 0) {
                Logger.e(TAG, "init decoder from track failed!");
                return null;
            }
            long jSeek = new NativeSeekTable(nativeDecoder).seek(j17);
            if (jSeek <= 0) {
                Logger.e(TAG, "endPos from track <= 0");
                return null;
            }
            trackDataSource.setEndBytePosition(jSeek);
            nativeDecoder.seekTo((int) j16);
            return nativeDecoder;
        } catch (Exception e16) {
            Logger.e(TAG, e16);
            return null;
        }
    }

    public static int getPlaybackHeadPositionSafely(AudioTrack audioTrack) {
        if (audioTrack != null) {
            try {
                return audioTrack.getPlaybackHeadPosition();
            } catch (Exception e16) {
                Logger.e(TAG, "getPlaybackHeadPositionSafely", e16);
            }
        }
        return 0;
    }
}
