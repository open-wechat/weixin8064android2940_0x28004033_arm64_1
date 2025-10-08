package com.tencent.qqmusic.mediaplayer.codec.flac;

import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.codec.IAudioRecognition;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.upstream.FileDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import com.tencent.wxmm.v2encoder;
import java.io.IOException;

/* loaded from: classes11.dex */
public class FLACRecognition implements IAudioRecognition {
    public static final String TAG = "FLACRecognition";

    private boolean checkFormatBySoftDecoder(String str) {
        NativeDecoder nativeDecoder = new NativeDecoder();
        boolean z16 = false;
        try {
            try {
            } catch (Throwable th6) {
                try {
                    Logger.e(TAG, th6);
                    nativeDecoder.release();
                } finally {
                    try {
                        nativeDecoder.release();
                    } catch (Throwable th7) {
                        Logger.e(TAG, th7);
                    }
                }
            }
        } catch (Throwable th8) {
            Logger.e(TAG, th8);
        }
        if (nativeDecoder.init(str, false) != 0) {
            nativeDecoder.release();
            return false;
        }
        AudioInformation audioInformation = nativeDecoder.getAudioInformation();
        if (audioInformation != null) {
            if (audioInformation.getAudioType() == AudioFormat.AudioType.FLAC) {
                z16 = true;
            }
        }
        return z16;
    }

    public static boolean isFlac(IDataSource iDataSource) {
        int i16;
        boolean z16;
        int at5;
        byte[] bArr = new byte[10];
        try {
            iDataSource.readAt(0L, bArr, 0, 10);
        } catch (IOException unused) {
        }
        if (bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) {
            int i17 = ((bArr[6] & 127) << 21) + ((bArr[7] & 127) << 14) + ((bArr[8] & 127) << 7) + (bArr[9] & 127);
            if ((bArr[5] & v2encoder.enumCODEC_vcodec2) > 0) {
                i16 = i17 + 20;
                z16 = true;
            } else {
                i16 = i17 + 10;
                z16 = false;
            }
            if (!z16) {
                byte[] bArr2 = new byte[1];
                try {
                    at5 = iDataSource.readAt(i16, bArr2, 0, 1);
                } catch (IOException unused2) {
                    at5 = 0;
                }
                while (bArr2[0] == 0 && at5 == 1) {
                    i16++;
                    try {
                        at5 = iDataSource.readAt(i16, bArr2, 0, 1);
                    } catch (IOException unused3) {
                    }
                }
            }
        } else {
            i16 = 0;
        }
        byte[] bArr3 = new byte[4];
        try {
            iDataSource.readAt(i16, bArr3, 0, 4);
        } catch (IOException unused4) {
        }
        return bArr3[0] == 102 && bArr3[1] == 76 && bArr3[2] == 97 && bArr3[3] == 67;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.IAudioRecognition
    public AudioFormat.AudioType getAudioType(String str, byte[] bArr) {
        if ((bArr == null || bArr.length <= 0 || !new String(bArr).startsWith("flaC")) && !checkFormatBySoftDecoder(str)) {
            return AudioFormat.AudioType.UNSUPPORT;
        }
        return AudioFormat.AudioType.FLAC;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.IAudioRecognition
    public AudioFormat.AudioType guessAudioType(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.toLowerCase().contains(".flac")) {
                return AudioFormat.AudioType.FLAC;
            }
            FileDataSource fileDataSource = new FileDataSource(str);
            boolean zIsFlac = false;
            try {
                fileDataSource.open();
                zIsFlac = isFlac(fileDataSource);
                fileDataSource.close();
            } catch (IOException unused) {
            }
            if (zIsFlac) {
                return AudioFormat.AudioType.FLAC;
            }
        }
        return AudioFormat.AudioType.UNSUPPORT;
    }
}
