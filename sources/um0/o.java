package um0;

import android.media.MediaFormat;

/* loaded from: classes13.dex */
public abstract class o {
    public static final int a(MediaFormat mediaFormat, String key, int i16) {
        kotlin.jvm.internal.o.g(mediaFormat, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        try {
            return mediaFormat.getInteger(key);
        } catch (Exception unused) {
            return i16;
        }
    }
}
