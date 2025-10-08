package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class f extends b {

    /* renamed from: c, reason: collision with root package name */
    public static f f6239c;

    public f(kotlin.jvm.internal.i iVar) {
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i16) {
        int length = d().length();
        if (length <= 0 || i16 >= length) {
            return null;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        while (i16 < length && d().charAt(i16) == '\n' && !f(i16)) {
            i16++;
        }
        if (i16 >= length) {
            return null;
        }
        int i17 = i16 + 1;
        while (i17 < length && !e(i17)) {
            i17++;
        }
        return c(i16, i17);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i16) {
        int length = d().length();
        if (length <= 0 || i16 <= 0) {
            return null;
        }
        if (i16 > length) {
            i16 = length;
        }
        while (i16 > 0 && d().charAt(i16 - 1) == '\n' && !e(i16)) {
            i16--;
        }
        if (i16 <= 0) {
            return null;
        }
        int i17 = i16 - 1;
        while (i17 > 0 && !f(i17)) {
            i17--;
        }
        return c(i17, i16);
    }

    public final boolean e(int i16) {
        return i16 > 0 && d().charAt(i16 + (-1)) != '\n' && (i16 == d().length() || d().charAt(i16) == '\n');
    }

    public final boolean f(int i16) {
        return d().charAt(i16) != '\n' && (i16 == 0 || d().charAt(i16 - 1) == '\n');
    }
}
