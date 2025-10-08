package h3;

/* loaded from: classes5.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f258608a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f258609b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f258610c;

    static {
        a(0);
        a(50);
        f258608a = 50;
        a(-1);
        f258609b = -1;
        a(100);
        f258610c = 100;
    }

    public static int a(int i16) {
        boolean z16 = true;
        if (!(i16 >= 0 && i16 < 101) && i16 != -1) {
            z16 = false;
        }
        if (z16) {
            return i16;
        }
        throw new IllegalStateException("topRatio should be in [0..100] range or -1".toString());
    }
}
