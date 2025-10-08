package com.tencent.qqmusic.mediaplayer.audioplaylist.itemparser;

import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetDetector;
import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetMatch;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class AudioPlayListItemParser {
    public static final String TAG = "AudioListItemParser";
    protected CharsetDetector charsetDetector = new CharsetDetector();
    protected String mUri;

    public static String delSeprator(String str) {
        return str.substring(str.indexOf("\"") + 1, str.lastIndexOf("\""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003f -> B:28:0x0056). Please report as a decompilation issue!!! */
    public String guessCharsetEncoding(InputStream inputStream) throws Throwable {
        String name = "unicode";
        BufferedInputStream bufferedInputStream = null;
        BufferedInputStream bufferedInputStream2 = null;
        BufferedInputStream bufferedInputStream3 = null;
        bufferedInputStream = null;
        try {
        } catch (IOException e16) {
            Logger.e(TAG, "guess encoding close fis ex", e16);
            bufferedInputStream = bufferedInputStream;
        }
        try {
            try {
                BufferedInputStream bufferedInputStream4 = new BufferedInputStream(inputStream);
                try {
                    this.charsetDetector.setText(bufferedInputStream4);
                    CharsetMatch charsetMatchDetect = this.charsetDetector.detect();
                    if (charsetMatchDetect != null) {
                        int confidence = charsetMatchDetect.getConfidence();
                        name = charsetMatchDetect.getName();
                        Logger.i(TAG, "Audio list file encode: " + name + " ,confidence: " + confidence);
                        bufferedInputStream2 = confidence;
                    }
                    bufferedInputStream4.close();
                    bufferedInputStream = bufferedInputStream2;
                } catch (IOException e17) {
                    e = e17;
                    bufferedInputStream3 = bufferedInputStream4;
                    Logger.e(TAG, "guess encoding ex", e);
                    bufferedInputStream = bufferedInputStream3;
                    if (bufferedInputStream3 != null) {
                        bufferedInputStream3.close();
                        bufferedInputStream = bufferedInputStream3;
                    }
                    return name;
                } catch (Throwable th6) {
                    th = th6;
                    bufferedInputStream = bufferedInputStream4;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e18) {
                            Logger.e(TAG, "guess encoding close fis ex", e18);
                        }
                    }
                    throw th;
                }
            } catch (IOException e19) {
                e = e19;
            }
            return name;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public abstract boolean isParseSuccess();

    public abstract Iterator<TrackInfo> iterator();

    public abstract void parse();
}
