package com.tencent.qqmusic.mediaplayer.util;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class StreamUtils {
    public static long skipForBufferStream(InputStream inputStream, long j16) throws IOException {
        if (inputStream == null || j16 <= 0) {
            return 0L;
        }
        long j17 = j16;
        long jSkip = 0;
        do {
            j17 -= jSkip;
            jSkip = inputStream.skip(j17);
            if (jSkip <= 0) {
                break;
            }
        } while (jSkip < j17);
        return jSkip > 0 ? j16 : j16 - j17;
    }
}
