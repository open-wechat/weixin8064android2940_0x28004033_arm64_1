package com.tencent.qqmusic.mediaplayer;

import android.media.AudioTrack;
import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.codec.BaseDecoder;
import com.tencent.qqmusic.mediaplayer.codec.IAudioRecognition;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class AudioRecognition {
    private static final int READ_FILE_HEADER_SIZE = 64;
    private static String TAG = "AudioRecognition";
    private static HashMap<String, AudioFormat.AudioType> mRecognitionResultCache = new HashMap<>();
    private static HashMap<String, AudioFormat.AudioType> mGuessFormatResultCache = new HashMap<>();

    public static int calcBitDept(long j16, long j17, int i16, long j18) {
        if (0 == j17 || i16 == 0) {
            return 0;
        }
        double d16 = (j16 * 1000.0f) / ((i16 * j17) * j18);
        int iRound = (int) Math.round(d16);
        Logger.i(TAG, "byteNumbers = " + j16 + ",time = " + j17 + ",channels = " + i16 + ",sampleRate = " + j18 + ",bitDept = " + d16);
        return iRound;
    }

    public static int getAudioBitDept(BaseDecoder baseDecoder, AudioInformation audioInformation) {
        int minBufferSize = 0;
        boolean z16 = audioInformation.getAudioType() == AudioFormat.AudioType.FLAC;
        if (z16) {
            try {
                minBufferSize = (int) baseDecoder.getMinBufferSize();
            } catch (Throwable th6) {
                Logger.e(TAG, th6);
            }
        }
        int minBufferSize2 = AudioTrack.getMinBufferSize((int) audioInformation.getSampleRate(), audioInformation.getChannels(), 2);
        if (!z16) {
            if (minBufferSize2 % 2048 != 0) {
                minBufferSize2 = ((minBufferSize2 / 2048) + 1) * 2048;
            }
            minBufferSize = minBufferSize2;
        }
        int iDecodeData = baseDecoder.decodeData(minBufferSize, new byte[minBufferSize]);
        if (iDecodeData <= 0) {
            iDecodeData = minBufferSize * 2;
        }
        return calcBitDept(iDecodeData, baseDecoder.getCurrentTime(), audioInformation.getChannels(), audioInformation.getSampleRate());
    }

    public static NativeDecoder getDecoderFormFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        NativeDecoder nativeDecoder = new NativeDecoder();
        if (nativeDecoder.init(str, false) == 0) {
            return nativeDecoder;
        }
        return null;
    }

    public static AudioFormat.AudioType guessFormat(String str) {
        HashMap<String, AudioFormat.AudioType> map = mGuessFormatResultCache;
        if (map != null && map.containsKey(str)) {
            return mGuessFormatResultCache.get(str);
        }
        Iterator<AudioFormat.AudioType> it = MediaCodecFactory.getSupportAudioType().iterator();
        while (it.hasNext()) {
            IAudioRecognition iAudioRecognitionCreateDecoderByType = MediaCodecFactory.createDecoderByType(it.next());
            if (iAudioRecognitionCreateDecoderByType != null) {
                AudioFormat.AudioType audioTypeGuessAudioType = iAudioRecognitionCreateDecoderByType.guessAudioType(str);
                if (AudioFormat.isAudioType(audioTypeGuessAudioType)) {
                    mGuessFormatResultCache.put(str, audioTypeGuessAudioType);
                    return audioTypeGuessAudioType;
                }
            }
        }
        return AudioFormat.AudioType.UNSUPPORT;
    }

    public static AudioFormat.AudioType recognitionAudioFormatByExtensions(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (mRecognitionResultCache.containsKey(str)) {
            AudioFormat.AudioType audioType = mRecognitionResultCache.get(str);
            Logger.w(TAG, "Get from cache " + audioType + ",filepath = " + str + ",retType = " + audioType);
            return audioType;
        }
        AudioFormat.AudioType audioTypeGuessFormat = guessFormat(str);
        if (!AudioFormat.isAudioType(audioTypeGuessFormat)) {
            Logger.i(TAG, "recognitionAudioFormatByExtensions guessAudioType = null,so recognitionAudioFormatExactly filepath = " + str);
            try {
                audioTypeGuessFormat = recognitionAudioFormatExactly(str);
            } catch (IOException e16) {
                Logger.e(TAG, e16);
            }
        }
        Logger.i(TAG, "recognitionAudioFormatByExtensions filepath = " + str + ",guessAudioType = " + audioTypeGuessFormat);
        return audioTypeGuessFormat;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x013f A[EDGE_INSN: B:171:0x013f->B:149:0x013f BREAK  A[LOOP:0: B:132:0x00d5->B:173:0x00d5], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.qqmusic.mediaplayer.AudioFormat.AudioType recognitionAudioFormatExactly(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.AudioRecognition.recognitionAudioFormatExactly(java.lang.String):com.tencent.qqmusic.mediaplayer.AudioFormat$AudioType");
    }
}
