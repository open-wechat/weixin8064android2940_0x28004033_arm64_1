package androidx.media;

import p5.c;

/* loaded from: classes11.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(c cVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f7372a = cVar.f(audioAttributesImplBase.f7372a, 1);
        audioAttributesImplBase.f7373b = cVar.f(audioAttributesImplBase.f7373b, 2);
        audioAttributesImplBase.f7374c = cVar.f(audioAttributesImplBase.f7374c, 3);
        audioAttributesImplBase.f7375d = cVar.f(audioAttributesImplBase.f7375d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, c cVar) {
        cVar.getClass();
        cVar.j(audioAttributesImplBase.f7372a, 1);
        cVar.j(audioAttributesImplBase.f7373b, 2);
        cVar.j(audioAttributesImplBase.f7374c, 3);
        cVar.j(audioAttributesImplBase.f7375d, 4);
    }
}
