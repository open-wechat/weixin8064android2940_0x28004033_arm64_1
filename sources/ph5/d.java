package ph5;

/* loaded from: classes5.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, int i17, int i18) {
        if (i16 < 0 || i17 > i18) {
            throw new IndexOutOfBoundsException("fromIndex: " + i16 + ", toIndex: " + i17 + ", size: " + i18);
        }
        if (i16 <= i17) {
            return;
        }
        throw new IllegalArgumentException("fromIndex: " + i16 + " > toIndex: " + i17);
    }
}
