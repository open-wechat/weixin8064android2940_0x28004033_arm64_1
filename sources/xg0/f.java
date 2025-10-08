package xg0;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a */
    public final e[] f423345a;

    /* renamed from: b */
    public int f423346b;

    /* renamed from: c */
    public final Object f423347c = new Object();

    public f(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f423345a = new e[i16];
    }
}
