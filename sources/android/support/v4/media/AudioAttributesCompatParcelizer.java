package android.support.v4.media;

import androidx.media.AudioAttributesCompat;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(p5.c cVar) {
        return androidx.media.AudioAttributesCompatParcelizer.read(cVar);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, p5.c cVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, cVar);
    }
}
