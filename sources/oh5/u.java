package oh5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes6.dex */
public final class u implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f319922d;

    public static String a(int i16) {
        return String.valueOf(i16 & KeyboardMap.kValueMask);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return kotlin.jvm.internal.o.i(this.f319922d ^ Integer.MIN_VALUE, ((u) obj).f319922d ^ Integer.MIN_VALUE);
    }

    public boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f319922d == ((u) obj).f319922d;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f319922d);
    }

    public String toString() {
        return a(this.f319922d);
    }
}
