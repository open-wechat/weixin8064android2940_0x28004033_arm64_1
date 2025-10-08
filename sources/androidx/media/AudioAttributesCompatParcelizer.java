package androidx.media;

import java.lang.reflect.InvocationTargetException;
import p5.c;
import p5.e;

/* loaded from: classes11.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(c cVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        e eVarH = audioAttributesCompat.f7369a;
        if (cVar.e(1)) {
            eVarH = cVar.h();
        }
        audioAttributesCompat.f7369a = (AudioAttributesImpl) eVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, c cVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        cVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f7369a;
        cVar.i(1);
        cVar.l(audioAttributesImpl);
    }
}
