package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes13.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f7370a;

    /* renamed from: b, reason: collision with root package name */
    public int f7371b;

    public AudioAttributesImplApi21() {
        this.f7371b = -1;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int a() {
        int i16 = this.f7371b;
        return i16 != -1 ? i16 : AudioAttributesCompat.c(false, this.f7370a.getFlags(), this.f7370a.getUsage());
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object b() {
        return this.f7370a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f7370a.equals(((AudioAttributesImplApi21) obj).f7370a);
        }
        return false;
    }

    public int hashCode() {
        return this.f7370a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f7370a;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i16) {
        this.f7370a = audioAttributes;
        this.f7371b = i16;
    }
}
