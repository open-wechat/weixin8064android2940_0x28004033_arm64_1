package t1;

/* loaded from: classes5.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f360150a = new Object();

    public static final void a(int i16, int i17) {
        if (i16 >= 0 && i16 < i17) {
            return;
        }
        throw new IndexOutOfBoundsException("index (" + i16 + ") is out of bound of [0, " + i17 + ')');
    }
}
