package ph5;

/* loaded from: classes5.dex */
public abstract class r {
    public static final void a(int i16, int i17) {
        if (i16 <= i17) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i16 + ") is greater than size (" + i17 + ").");
    }
}
