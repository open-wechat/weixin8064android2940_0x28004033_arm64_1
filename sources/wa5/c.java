package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: b */
    public static final long f390230b = d.a(0, 0);

    /* renamed from: c */
    public static final /* synthetic */ int f390231c = 0;

    /* renamed from: a */
    public final long f390232a;

    public /* synthetic */ c(long j16) {
        this.f390232a = j16;
    }

    public static final int a(long j16) {
        return (int) (j16 & KeyboardMap.kValueMask);
    }

    public static String b(long j16) {
        return "(" + ((int) (j16 >> 32)) + ", " + a(j16) + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f390232a == ((c) obj).f390232a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390232a);
    }

    public String toString() {
        return b(this.f390232a);
    }
}
