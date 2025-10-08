package androidx.media;

import android.util.SparseIntArray;
import p5.e;

/* loaded from: classes11.dex */
public class AudioAttributesCompat implements e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7368b = 0;

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f7369a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public AudioAttributesCompat() {
    }

    public static int c(boolean z16, int i16, int i17) {
        if ((i16 & 1) == 1) {
            return z16 ? 1 : 7;
        }
        if ((i16 & 4) == 4) {
            return z16 ? 0 : 6;
        }
        switch (i17) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z16 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z16) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i17 + " in audio attributes");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f7369a;
        return audioAttributesImpl == null ? audioAttributesCompat.f7369a == null : audioAttributesImpl.equals(audioAttributesCompat.f7369a);
    }

    public int hashCode() {
        return this.f7369a.hashCode();
    }

    public String toString() {
        return this.f7369a.toString();
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f7369a = audioAttributesImpl;
    }
}
